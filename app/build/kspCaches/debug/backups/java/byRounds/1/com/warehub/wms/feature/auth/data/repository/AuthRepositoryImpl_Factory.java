package com.warehub.wms.feature.auth.data.repository;

import com.google.gson.Gson;
import com.warehub.wms.core.storage.TokenDataStore;
import com.warehub.wms.feature.auth.data.remote.api.AuthApi;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<AuthApi> authApiProvider;

  private final Provider<TokenDataStore> tokenDataStoreProvider;

  private final Provider<Gson> gsonProvider;

  public AuthRepositoryImpl_Factory(Provider<AuthApi> authApiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider, Provider<Gson> gsonProvider) {
    this.authApiProvider = authApiProvider;
    this.tokenDataStoreProvider = tokenDataStoreProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(authApiProvider.get(), tokenDataStoreProvider.get(), gsonProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<AuthApi> authApiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider, Provider<Gson> gsonProvider) {
    return new AuthRepositoryImpl_Factory(authApiProvider, tokenDataStoreProvider, gsonProvider);
  }

  public static AuthRepositoryImpl newInstance(AuthApi authApi, TokenDataStore tokenDataStore,
      Gson gson) {
    return new AuthRepositoryImpl(authApi, tokenDataStore, gson);
  }
}
