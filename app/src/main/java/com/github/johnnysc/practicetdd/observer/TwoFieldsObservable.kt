package com.github.johnnysc.practicetdd.observer


class TwoFieldsObservable(
    private val observer : TwoFieldsObjectObserver
) {

    private var id: Int? = null
    private var name: String? = null

    fun accept(id: Int? = null, name: String? = null) = synchronized(this) {

        if (id != null) {
            this.id = id
        }

        if (name != null) {
            this.name = name
        }

        if (this.id != null && this.name != null) {
            observer.notify(TwoFieldsObject(this.id!!, this.name!!))
            this.id = null
            this.name = null
        }
    }
}