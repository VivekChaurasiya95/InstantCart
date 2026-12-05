package com.bureau.backendconfig;

import androidx.annotation.Keep;
import com.bureau.backendconfig.models.BackendConfig;
import com.bureau.backendconfig.models.BackendConfigKt;
import com.bureau.backendconfig.models.Sks;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bureau/backendconfig/BureauBackendConfig;", "", "()V", "backendConfig", "Lcom/bureau/backendconfig/models/BackendConfig;", "getBackendConfig", "()Lcom/bureau/backendconfig/models/BackendConfig;", "setBackendConfig", "(Lcom/bureau/backendconfig/models/BackendConfig;)V", "isSubmitKillSwitchEnabled", "", "()Z", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BureauBackendConfig {

    @NotNull
    public static final BureauBackendConfig INSTANCE = new BureauBackendConfig();

    @NotNull
    private static BackendConfig backendConfig = BackendConfigKt.getDefaultBackendConfig();

    private BureauBackendConfig() {
    }

    @NotNull
    public final BackendConfig getBackendConfig() {
        return backendConfig;
    }

    public final boolean isSubmitKillSwitchEnabled() {
        Sks sks = backendConfig.getFeatureFlags().getSks();
        if (sks != null) {
            return sks.getEnabled();
        }
        return false;
    }

    public final void setBackendConfig(@NotNull BackendConfig backendConfig2) {
        backendConfig2.getClass();
        backendConfig = backendConfig2;
    }
}
