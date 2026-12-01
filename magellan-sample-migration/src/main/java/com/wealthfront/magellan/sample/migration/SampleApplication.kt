package com.wealthfront.magellan.sample.migration

import android.app.Application
import android.content.Context
import dev.zacsweers.metro.createGraph

class SampleApplication : Application(), AppGraphContainer {

  private lateinit var appGraph: AppGraph

  override fun onCreate() {
    super.onCreate()
    appGraph = createGraph<SampleAppGraph>()
  }

  override fun injector(): AppGraph {
    return appGraph
  }

  companion object {
    @JvmStatic
    fun app(context: Context): AppGraphContainer {
      return context.applicationContext as AppGraphContainer
    }
  }
}
