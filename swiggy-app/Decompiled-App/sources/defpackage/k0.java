package defpackage;

import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.backendconfig.di.BackendConfigComponent;
import com.google.gson.internal.c;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendConfigComponent f87257a;

    public k0(BackendConfigComponent backendConfigComponent) {
        this.f87257a = backendConfigComponent;
    }

    @Override // javax.inject.a
    public final Object get() {
        BureauBackendConfigInternal bureauBackendConfigInternalBureauBackendConfig = this.f87257a.bureauBackendConfig();
        if (bureauBackendConfigInternalBureauBackendConfig != null) {
            return bureauBackendConfigInternalBureauBackendConfig;
        }
        c.s("Cannot return null from a non-@Nullable component method");
        return null;
    }
}
