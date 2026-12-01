package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.sample.migration.api.DogApi
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import org.mockito.Mockito.mock

@BindingContainer
object TestDogApiBindings {

  @Provides
  @SingleIn(AppScope::class)
  fun provideDogApi(): DogApi {
    return mock(DogApi::class.java)
  }
}
