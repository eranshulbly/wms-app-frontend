package com.warehub.wms.di;

import com.warehub.wms.feature.packing.data.remote.api.PackingApi;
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
    "cast",
    "deprecation"
})
public final class NetworkModule_ProvidePackingApiFactory implements Factory<PackingApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvidePackingApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public PackingApi get() {
    return providePackingApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvidePackingApiFactory create(Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvidePackingApiFactory(retrofitProvider);
  }

  public static PackingApi providePackingApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.providePackingApi(retrofit));
  }
}
