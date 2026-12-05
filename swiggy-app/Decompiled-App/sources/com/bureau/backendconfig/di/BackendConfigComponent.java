package com.bureau.backendconfig.di;

import android.content.Context;
import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.base.Environment;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/bureau/backendconfig/di/BackendConfigComponent;", "Ldagger/android/b;", "Lcom/bureau/backendconfig/BureauBackendConfigInternal;", "bureauBackendConfig", "()Lcom/bureau/backendconfig/BureauBackendConfigInternal;", "Factory", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface BackendConfigComponent extends dagger.android.b {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/bureau/backendconfig/di/BackendConfigComponent$Factory;", "", CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "Lcom/bureau/backendconfig/di/BackendConfigComponent;", LogCategory.CONTEXT, "Landroid/content/Context;", "credId", "", PaymentConstants.ENV, "Lcom/bureau/base/Environment;", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Factory {
        @NotNull
        BackendConfigComponent create(@NotNull Context context, @NotNull String credId, @NotNull Environment environment);
    }

    @NotNull
    BureauBackendConfigInternal bureauBackendConfig();

    @Override // dagger.android.b
    /* synthetic */ void inject(Object obj);
}
