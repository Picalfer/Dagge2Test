package com.example.dagge2test.di

import com.example.dagge2test.MainActivity
import com.example.dagge2test.di.modules.ComputerProvider
import dagger.Component
import javax.inject.Singleton


@Singleton
@Component(
    modules = [
        ComputerProvider::class
    ]
)
interface AppComponent {
    fun inject(mainActivity: MainActivity)
}