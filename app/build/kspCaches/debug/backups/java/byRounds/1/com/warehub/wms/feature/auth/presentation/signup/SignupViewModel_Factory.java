package com.warehub.wms.feature.auth.presentation.signup;

import com.warehub.wms.feature.auth.domain.usecase.RegisterUseCase;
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
public final class SignupViewModel_Factory implements Factory<SignupViewModel> {
  private final Provider<RegisterUseCase> registerUseCaseProvider;

  public SignupViewModel_Factory(Provider<RegisterUseCase> registerUseCaseProvider) {
    this.registerUseCaseProvider = registerUseCaseProvider;
  }

  @Override
  public SignupViewModel get() {
    return newInstance(registerUseCaseProvider.get());
  }

  public static SignupViewModel_Factory create(Provider<RegisterUseCase> registerUseCaseProvider) {
    return new SignupViewModel_Factory(registerUseCaseProvider);
  }

  public static SignupViewModel newInstance(RegisterUseCase registerUseCase) {
    return new SignupViewModel(registerUseCase);
  }
}
