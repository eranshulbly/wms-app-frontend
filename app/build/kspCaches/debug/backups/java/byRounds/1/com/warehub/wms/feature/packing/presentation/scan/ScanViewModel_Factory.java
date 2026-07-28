package com.warehub.wms.feature.packing.presentation.scan;

import com.warehub.wms.feature.packing.domain.usecase.GetOrderUseCase;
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
public final class ScanViewModel_Factory implements Factory<ScanViewModel> {
  private final Provider<GetOrderUseCase> getOrderProvider;

  public ScanViewModel_Factory(Provider<GetOrderUseCase> getOrderProvider) {
    this.getOrderProvider = getOrderProvider;
  }

  @Override
  public ScanViewModel get() {
    return newInstance(getOrderProvider.get());
  }

  public static ScanViewModel_Factory create(Provider<GetOrderUseCase> getOrderProvider) {
    return new ScanViewModel_Factory(getOrderProvider);
  }

  public static ScanViewModel newInstance(GetOrderUseCase getOrder) {
    return new ScanViewModel(getOrder);
  }
}
