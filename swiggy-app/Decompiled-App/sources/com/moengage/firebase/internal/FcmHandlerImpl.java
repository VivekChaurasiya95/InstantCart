package com.moengage.firebase.internal;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.moengage.core.internal.lifecycle.m;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.push.fcm.FcmHandler;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/moengage/firebase/internal/FcmHandlerImpl;", "Lcom/moengage/core/internal/push/fcm/FcmHandler;", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "", "registerForPushToken", "(Landroid/content/Context;)V", "setupOnAppForeground", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "setup", "(Lcom/moengage/core/internal/model/t;)V", "", "Lcom/moengage/core/internal/model/p;", "getModuleInfo", "()Ljava/util/List;", "", "tag", "Ljava/lang/String;", "moe-push-firebase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FcmHandlerImpl implements FcmHandler {

    @NotNull
    private final String tag = "FCM_8.2.0_FcmHandlerImpl";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerForPushToken$lambda$0(FcmHandlerImpl fcmHandlerImpl) {
        return l.v(new StringBuilder(), fcmHandlerImpl.tag, " registerForPushToken() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$2(FcmHandlerImpl fcmHandlerImpl) {
        return l.v(new StringBuilder(), fcmHandlerImpl.tag, " setup(): ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$3(FcmHandlerImpl fcmHandlerImpl) {
        return l.v(new StringBuilder(), fcmHandlerImpl.tag, " setup(): ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setupOnAppForeground$lambda$1(FcmHandlerImpl fcmHandlerImpl) {
        return l.v(new StringBuilder(), fcmHandlerImpl.tag, " initialiseModule() : ");
    }

    @Override // com.moengage.core.internal.push.fcm.FcmHandler, com.moengage.core.internal.a
    @NotNull
    public List<p> getModuleInfo() {
        return z.c(new p("moe-push-firebase", "8.2.0", true));
    }

    @Override // com.moengage.core.internal.push.fcm.FcmHandler
    public void registerForPushToken(@NotNull Context context) {
        context.getClass();
        try {
            com.bumptech.glide.d.p0(context);
        } catch (Throwable th) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new c(this, 0), 4);
        }
    }

    @Override // com.moengage.core.internal.push.fcm.FcmHandler
    public void setup(@NotNull t sdkInstance) {
        sdkInstance.getClass();
        try {
            g.a(sdkInstance.a(), 0, null, null, new c(this, 2), 7);
            com.moengage.core.internal.notifier.c.b(sdkInstance, new com.moengage.firebase.internal.observer.c(sdkInstance, 0));
        } catch (Throwable th) {
            g.a(sdkInstance.a(), 1, th, null, new c(this, 3), 4);
        }
    }

    @Override // com.moengage.core.internal.push.fcm.FcmHandler
    public void setupOnAppForeground(@NotNull Context context) {
        context.getClass();
        try {
            e eVar = e.f24619a;
            synchronized (e.b) {
                Lazy lazy = g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.c(26), 7);
                m.f24167a.add(eVar);
            }
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new c(this, 1), 4);
        }
    }
}
