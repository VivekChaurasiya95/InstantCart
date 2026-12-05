package com.moengage.pushbase.internal.richnotification;

import android.content.Context;
import android.os.Bundle;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.pushamp.internal.e;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RichNotificationHandlerImpl f24722a;

    static {
        try {
            Object objNewInstance = RichNotificationHandlerImpl.class.newInstance();
            objNewInstance.getClass();
            f24722a = (RichNotificationHandlerImpl) objNewInstance;
        } catch (Throwable unused) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(3, null, null, new e(17), 6);
        }
    }

    public static void a(Context context, Bundle bundle, t tVar) {
        context.getClass();
        bundle.getClass();
        RichNotificationHandlerImpl richNotificationHandlerImpl = f24722a;
        if (richNotificationHandlerImpl != null) {
            richNotificationHandlerImpl.onNotificationDismissed(context, bundle, tVar);
        }
    }
}
