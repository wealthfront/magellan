package com.wealthfront.magellan.sample.migration

import android.app.Application
import dev.zacsweers.metro.createGraph

class TestSampleApplication : Application(), AppGraphContainer {

  private lateinit var appGraph: TestAppGraph

  override fun onCreate() {
    super.onCreate()
    appGraph = createGraph<TestAppGraph>()
  }

  override fun injector(): AppGraph {
    return appGraph
  }
}
