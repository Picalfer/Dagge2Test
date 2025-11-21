package com.example.dagge2test.di.modules

import com.example.dagge2test.Computer
import com.example.dagge2test.Motherboard
import com.example.dagge2test.Processor
import com.example.dagge2test.RAM
import dagger.Module
import dagger.Provides
import javax.inject.Singleton


@Module
class ComputerProvider {

    @Provides
    fun provideCompute(
        processor: Processor,
        motherboard: Motherboard,
        ram: RAM
    ): Computer {
        return Computer(
            processor = processor,
            motherboard = motherboard,
            ram = ram
        )
    }

    @Provides
    fun provideProcessor(): Processor {
        return Processor()
    }

    @Provides
    fun provideMotherboard(): Motherboard {
        return Motherboard()
    }

    @Provides
    fun provideRam(): RAM {
        return RAM()
    }
}