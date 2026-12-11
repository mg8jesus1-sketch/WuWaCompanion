package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import com.jesus.wuwacompanion.WuWaApplication
import com.jesus.wuwacompanion.di.AppContainer

/** Acceso al contenedor de dependencias desde las fábricas de ViewModel. */
internal fun CreationExtras.appContainer(): AppContainer =
    (this[APPLICATION_KEY] as WuWaApplication).container
