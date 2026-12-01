package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.navigation.LoggingNavigableListener
import com.wealthfront.magellan.navigation.NavigationTraverser
import com.wealthfront.magellan.sample.migration.api.RequestCountingInterceptor
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.jackson.JacksonConverterFactory

private const val DOG_BASE_URL = "https://dog.ceo/api/"

@BindingContainer
object AppBindings {

  @Provides
  @SingleIn(AppScope::class)
  fun provideExpedition(): Expedition {
    return Expedition()
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideNavigationTraverser(root: Expedition): NavigationTraverser {
    return NavigationTraverser(root)
  }

  @Provides
  fun provideLoggingNavigableListener(navigationTraverser: NavigationTraverser): LoggingNavigableListener {
    return LoggingNavigableListener(navigationTraverser)
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideRetrofit(httpClient: OkHttpClient): Retrofit {
    return Retrofit.Builder()
      .baseUrl(DOG_BASE_URL)
      .addConverterFactory(JacksonConverterFactory.create())
      .client(httpClient)
      .build()
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideHttpClient(): OkHttpClient {
    val interceptor = HttpLoggingInterceptor()
    interceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
    return OkHttpClient.Builder()
      .addInterceptor(interceptor)
      .addInterceptor(RequestCountingInterceptor())
      .build()
  }
}
