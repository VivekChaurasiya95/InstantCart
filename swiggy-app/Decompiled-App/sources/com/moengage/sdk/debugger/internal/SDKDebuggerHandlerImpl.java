package com.moengage.sdk.debugger.internal;

import androidx.annotation.Keep;
import com.moengage.core.internal.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.c;
import com.payu.threedsbase.constants.APIConstants;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moengage/sdk/debugger/internal/SDKDebuggerHandlerImpl;", "<init>", "()V", "", "Lcom/moengage/core/internal/model/p;", "getModuleInfo", "()Ljava/util/List;", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "", "setup", "(Lcom/moengage/core/internal/model/t;)V", "sdk-debugger_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SDKDebuggerHandlerImpl implements com.moengage.core.internal.a {
    @Override // com.moengage.core.internal.a
    @NotNull
    public List<p> getModuleInfo() {
        return z.c(new p("sdk-debugger", APIConstants.BIN_INFO_VAR7_VALUE, true));
    }

    public void setup(@NotNull t sdkInstance) {
        sdkInstance.getClass();
        LinkedHashMap linkedHashMap = c.f24479a;
        c.b(sdkInstance, new com.moengage.firebase.internal.observer.c(sdkInstance, 1));
    }
}
