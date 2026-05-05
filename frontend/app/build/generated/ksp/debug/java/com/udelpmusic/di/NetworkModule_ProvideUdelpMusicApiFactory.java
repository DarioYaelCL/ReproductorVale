package com.udelpmusic.di;

import com.udelpmusic.data.remote.UdelpMusicApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class NetworkModule_ProvideUdelpMusicApiFactory implements Factory<UdelpMusicApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideUdelpMusicApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public UdelpMusicApi get() {
    return provideUdelpMusicApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideUdelpMusicApiFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideUdelpMusicApiFactory(retrofitProvider);
  }

  public static UdelpMusicApi provideUdelpMusicApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideUdelpMusicApi(retrofit));
  }
}
