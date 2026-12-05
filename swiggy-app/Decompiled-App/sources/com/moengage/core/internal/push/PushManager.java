package com.moengage.core.internal.push;

import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.notifier.action.b;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.core.internal.push.fcm.FcmHandler;
import com.moengage.firebase.a;
import com.moengage.firebase.internal.FcmHandlerImpl;
import com.moengage.pushbase.internal.PushBaseHandlerImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/moengage/core/internal/push/PushManager;", "", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PushManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PushBaseHandler f24487a;
    public static final FcmHandler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f24488c = LazyKt.lazy(new b(10));

    static {
        try {
            Object objNewInstance = PushBaseHandlerImpl.class.newInstance();
            objNewInstance.getClass();
            f24487a = (PushBaseHandler) objNewInstance;
        } catch (Throwable unused) {
            Lazy lazy = g.f24176c;
            a.q(3, null, null, new b(11), 6);
        }
        try {
            Object objNewInstance2 = FcmHandlerImpl.class.newInstance();
            objNewInstance2.getClass();
            b = (FcmHandler) objNewInstance2;
        } catch (Throwable unused2) {
            Lazy lazy2 = g.f24176c;
            a.q(3, null, null, new b(12), 6);
        }
    }
}
