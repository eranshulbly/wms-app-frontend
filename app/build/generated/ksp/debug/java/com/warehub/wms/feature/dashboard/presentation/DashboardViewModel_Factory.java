package com.warehub.wms.feature.dashboard.presentation;

import com.warehub.wms.core.storage.TokenDataStore;
import com.warehub.wms.feature.auth.domain.repository.AuthRepository;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<TokenDataStore> tokenDataStoreProvider;

  public DashboardViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<TokenDataStore> tokenDataStoreProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.tokenDataStoreProvider = tokenDataStoreProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(authRepositoryProvider.get(), tokenDataStoreProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<TokenDataStore> tokenDataStoreProvider) {
    return new DashboardViewModel_Factory(authRepositoryProvider, tokenDataStoreProvider);
  }

  public static DashboardViewModel newInstance(AuthRepository authRepository,
      TokenDataStore tokenDataStore) {
    return new DashboardViewModel(authRepository, tokenDataStore);
  }
}
