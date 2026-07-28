package com.warehub.wms.feature.packing.domain.usecase;

import com.warehub.wms.feature.packing.domain.repository.PackingRepository;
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
public final class GetOrderUseCase_Factory implements Factory<GetOrderUseCase> {
  private final Provider<PackingRepository> repositoryProvider;

  public GetOrderUseCase_Factory(Provider<PackingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetOrderUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetOrderUseCase_Factory create(Provider<PackingRepository> repositoryProvider) {
    return new GetOrderUseCase_Factory(repositoryProvider);
  }

  public static GetOrderUseCase newInstance(PackingRepository repository) {
    return new GetOrderUseCase(repository);
  }
}
