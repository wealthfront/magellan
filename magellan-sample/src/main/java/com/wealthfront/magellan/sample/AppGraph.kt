package com.wealthfront.magellan.sample

import android.content.Context
import com.wealthfront.magellan.navigation.LoggingNavigableListener
import com.wealthfront.magellan.navigation.NavigationTraverser
import com.wealthfront.magellan.view.DialogComponent
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@DependencyGraph(AppScope::class)
interface AppGraph {

  fun inject(mainActivity: MainActivity)

  fun inject(expedition: Expedition)

  fun inject(firstJourney: FirstJourney)

  fun inject(secondJourney: SecondJourney)

  fun inject(detailStep: DetailStep)

  @Provides
  @SingleIn(AppScope::class)
  fun provideExpedition(): Expedition {
    return Expedition()
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideNavigationTraverser(expedition: Expedition): NavigationTraverser {
    return NavigationTraverser(expedition)
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideLoggingNavigableListener(navigationTraverser: NavigationTraverser): LoggingNavigableListener {
    return LoggingNavigableListener(navigationTraverser)
  }

  @Provides
  fun provideDialogComponent(): DialogComponent {
    return DialogComponent()
  }

  @DependencyGraph.Factory
  fun interface Factory {
    fun create(@Provides context: Context): AppGraph
  }
}
