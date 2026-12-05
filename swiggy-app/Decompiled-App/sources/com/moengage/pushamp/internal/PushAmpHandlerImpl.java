package com.moengage.pushamp.internal;

import android.content.Context;
import androidx.annotation.Keep;
import com.moengage.campaigns.core.internal.observers.j;
import com.moengage.core.internal.lifecycle.m;
import com.moengage.core.internal.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.push.pushamp.PushAmpHandler;
import in.juspay.hyper.constants.LogCategory;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/moengage/pushamp/internal/PushAmpHandlerImpl;", "Lcom/moengage/core/internal/push/pushamp/PushAmpHandler;", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "", "setupOnAppForeground", "(Landroid/content/Context;)V", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "setupPushAmpForBackgroundMode", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;)V", "clearData", "", "Lcom/moengage/core/internal/model/p;", "getModuleInfo", "()Ljava/util/List;", "setup", "push-amp_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PushAmpHandlerImpl implements PushAmpHandler {
    @Override // com.moengage.core.internal.push.pushamp.PushAmpHandler
    public void clearData(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        com.google.android.play.core.integrity.d dVar = g.f24635a;
        g.a(sdkInstance).a(context);
    }

    @Override // com.moengage.core.internal.push.pushamp.PushAmpHandler, com.moengage.core.internal.a
    @NotNull
    public List<p> getModuleInfo() {
        return z.c(new p("push-amp", "6.3.0", false));
    }

    @Override // com.moengage.core.internal.push.pushamp.PushAmpHandler
    public void setup(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        com.google.android.play.core.integrity.d dVar = g.f24635a;
        f fVarA = g.a(sdkInstance);
        synchronized (fVarA) {
            try {
                com.moengage.core.internal.logger.g.a(fVarA.f24632a.a(), 0, null, null, new e(fVarA, 0), 7);
                if (fVarA.f24634d == null) {
                    j jVar = new j(context, fVarA.f24632a, 1);
                    fVarA.f24634d = jVar;
                    LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
                    com.moengage.core.internal.notifier.c.c(fVarA.f24632a, jVar);
                    t tVar = fVarA.f24632a;
                    j jVar2 = fVarA.f24634d;
                    if (jVar2 == null) {
                        Intrinsics.l("stateObserver");
                        throw null;
                    }
                    com.moengage.core.internal.notifier.c.a(tVar, jVar2);
                    t tVar2 = fVarA.f24632a;
                    j jVar3 = fVarA.f24634d;
                    if (jVar3 == null) {
                        Intrinsics.l("stateObserver");
                        throw null;
                    }
                    com.moengage.core.internal.notifier.c.b(tVar2, jVar3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.moengage.core.internal.push.pushamp.PushAmpHandler
    public void setupOnAppForeground(@NotNull Context context) {
        context.getClass();
        h hVar = h.f24636a;
        synchronized (h.b) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new e(1), 7);
            m.f24167a.add(hVar);
        }
    }

    @Override // com.moengage.core.internal.push.pushamp.PushAmpHandler
    public void setupPushAmpForBackgroundMode(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        com.google.android.play.core.integrity.d dVar = g.f24635a;
        g.a(sdkInstance).c(context, false);
        a.b(context);
    }
}
