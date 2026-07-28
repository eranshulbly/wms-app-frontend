package com.warehub.wms.feature.packing.data.repository;

import com.google.gson.Gson;
import com.warehub.wms.feature.packing.data.remote.api.PackingApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class PackingRepositoryImpl_Factory implements Factory<PackingRepositoryImpl> {
  private final Provider<PackingApi> apiProvider;

  private final Provider<Gson> gsonProvider;

  public PackingRepositoryImpl_Factory(Provider<PackingApi> apiProvider,
      Provider<Gson> gsonProvider) {
    this.apiProvider = apiProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public PackingRepositoryImpl get() {
    return newInstance(apiProvider.get(), gsonProvider.get());
  }

  public static PackingRepositoryImpl_Factory create(Provider<PackingApi> apiProvider,
      Provider<Gson> gsonProvider) {
    return new PackingRepositoryImpl_Factory(apiProvider, gsonProvider);
  }

  public static PackingRepositoryImpl newInstance(PackingApi api, Gson gson) {
    return new PackingRepositoryImpl(api, gson);
  }
}
