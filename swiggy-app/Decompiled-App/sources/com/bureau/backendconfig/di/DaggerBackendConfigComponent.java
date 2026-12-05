package com.bureau.backendconfig.di;

import android.content.Context;
import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.base.Environment;
import dagger.internal.e;
import defpackage.i0;
import defpackage.y;

/* JADX INFO: loaded from: classes3.dex */
public final class DaggerBackendConfigComponent implements BackendConfigComponent {
    private final DaggerBackendConfigComponent backendConfigComponent;
    private javax.inject.a backendConfigRemoteDataSourceProvider;
    private javax.inject.a backendConfigRepositoryProvider;
    private javax.inject.a backendConfigStorageProvider;
    private javax.inject.a bureauBackendConfigInternalProvider;
    private javax.inject.a contextProvider;
    private javax.inject.a credIdProvider;
    private javax.inject.a currentTimeProvider;
    private javax.inject.a environmentProvider;
    private javax.inject.a provideBackendConfigNetworkServiceProvider;
    private javax.inject.a provideGsonProvider;

    private DaggerBackendConfigComponent(b bVar, Context context, String str, Environment environment) {
        this.backendConfigComponent = this;
        initialize(bVar, context, str, environment);
    }

    public static BackendConfigComponent.Factory factory() {
        return new a();
    }

    private void initialize(b bVar, Context context, String str, Environment environment) {
        dagger.internal.c cVarA = dagger.internal.c.a(environment);
        this.environmentProvider = cVarA;
        int i2 = 0;
        this.provideBackendConfigNetworkServiceProvider = dagger.internal.b.b(new c(i2, bVar, cVarA));
        dagger.internal.c cVarA2 = dagger.internal.c.a(str);
        this.credIdProvider = cVarA2;
        this.backendConfigRemoteDataSourceProvider = dagger.internal.b.b(new com.bureau.backendconfig.data.local.c(this.provideBackendConfigNetworkServiceProvider, cVarA2));
        dagger.internal.c cVarA3 = dagger.internal.c.a(context);
        this.contextProvider = cVarA3;
        this.backendConfigStorageProvider = dagger.internal.b.b(new com.bureau.backendconfig.data.local.c(cVarA3, this.environmentProvider));
        this.provideGsonProvider = dagger.internal.b.b(new y(bVar, 1));
        e eVarB = dagger.internal.b.b(new defpackage.c(this.contextProvider, 8));
        this.currentTimeProvider = eVarB;
        e eVarB2 = dagger.internal.b.b(new i0(this.backendConfigRemoteDataSourceProvider, this.backendConfigStorageProvider, this.provideGsonProvider, eVarB, 1));
        this.backendConfigRepositoryProvider = eVarB2;
        this.bureauBackendConfigInternalProvider = dagger.internal.b.b(new com.bureau.backendconfig.a(eVarB2, i2));
    }

    @Override // com.bureau.backendconfig.di.BackendConfigComponent
    public BureauBackendConfigInternal bureauBackendConfig() {
        return (BureauBackendConfigInternal) this.bureauBackendConfigInternalProvider.get();
    }

    public /* synthetic */ DaggerBackendConfigComponent(b bVar, Context context, String str, Environment environment, int i2) {
        this(bVar, context, str, environment);
    }

    @Override // com.bureau.backendconfig.di.BackendConfigComponent, dagger.android.b
    public void inject(BureauBackendConfigInternal bureauBackendConfigInternal) {
    }
}
