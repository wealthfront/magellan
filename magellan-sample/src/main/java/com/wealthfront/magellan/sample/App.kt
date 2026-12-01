package com.wealthfront.magellan.sample

import android.app.Application
import com.wealthfront.magellan.sample.App.Provider.appGraph
import dev.zacsweers.metro.createGraphFactory

class App : Application() {

  override fun onCreate() {
    super.onCreate()
    appGraph = createGraphFactory<AppGraph.Factory>().create(applicationContext)
  }

  object Provider {
    lateinit var appGraph: AppGraph
  }
}
