package com.github.johnnysc.practicetdd.data

import java.net.UnknownHostException


interface ListRepository {
    suspend fun load(): LoadResult

    class CloudFirst(
        private val cloudDataSource: CloudDataSource,
        private val cacheDataSource: CacheDataSource,
        private val handleError: HandleError,
    ) : ListRepository {
        override suspend fun load(): LoadResult {
            val exception: Exception
            try {
                val data = cloudDataSource.load()
                cacheDataSource.save(data)
                return LoadResult.Success(data)
            } catch (e: UnknownHostException) {
                exception = e
            }

            val data = cacheDataSource.load()
            if (data.isNotEmpty())
                return LoadResult.Success(data)

            handleError.handle(exception)
            return LoadResult.Error("no internet")
        }
    }

    class CacheFirst(
        private val cloudDataSource: CloudDataSource,
        private val cacheDataSource: CacheDataSource,
        private val handleError: HandleError,
    ) : ListRepository {
        override suspend fun load(): LoadResult {
            val cache = cacheDataSource.load()

            if (cache.isEmpty()) {
                try {
                    val data = cloudDataSource.load()
                    if (data.isNotEmpty()) {
                        cacheDataSource.save(data)
                        return LoadResult.Success(data)
                    }
                } catch (e: UnknownHostException) {
                    handleError.handle(e)
                    return LoadResult.Error("no internet")
                }
            }

            return LoadResult.Success(cache)
        }
    }
}