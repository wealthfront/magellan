package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.sample.migration.api.DogApi
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import retrofit2.Retrofit

@BindingContainer
object DogApiBindings {

  @Provides
  @SingleIn(AppScope::class)
  fun provideDogApi(retrofit: Retrofit): DogApi {
    return retrofit.create(DogApi::class.java)
  }
}
