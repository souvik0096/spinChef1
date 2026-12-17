package com.example.myapplication

class ThisApplication private constructor() {

    companion object {
        val instanceApplication = ThisApplication()
    }

    // LOGIN COMPONENT
    private var instanceLoginComponent: LoginComponent? = null

    // INVENTORY COMPONENT
    private var instanceInventoryComponent: InventoryComponent? = null

    // SPIN COMPONENT
    private var instanceSpinComponent: SpinComponent? = null


    // GET LOGIN COMPONENT
    fun getLoginComponent(): LoginComponent {

        if (instanceLoginComponent == null) {
            instanceLoginComponent = LoginComponentImplementation()
        }

        return instanceLoginComponent!!

    }


    // GET INVENTORY COMPONENT
    fun getInventoryComponent(): InventoryComponent {

        if (instanceInventoryComponent == null) {
            instanceInventoryComponent = InventoryComponentImplementation()
        }

        return instanceInventoryComponent!!
    }


    // GET SPIN COMPONENT
    fun getSpinComponent(): SpinComponent {

        if (instanceSpinComponent == null) {
            instanceSpinComponent = SpinComponentImplementation()
        }

        return instanceSpinComponent!!
    }
}