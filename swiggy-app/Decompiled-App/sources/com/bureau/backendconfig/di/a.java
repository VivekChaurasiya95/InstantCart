package com.bureau.backendconfig.di;

import android.content.Context;
import com.bureau.base.Environment;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements BackendConfigComponent.Factory {
    @Override // com.bureau.backendconfig.di.BackendConfigComponent.Factory
    public final BackendConfigComponent create(Context context, String str, Environment environment) {
        context.getClass();
        str.getClass();
        environment.getClass();
        return new DaggerBackendConfigComponent(new b(), context, str, environment, 0);
    }
}
