package com.moengage.core.internal.push.pushamp;

import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.notifier.action.b;
import com.moengage.pushamp.internal.PushAmpHandlerImpl;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PushAmpHandler f24489a;

    static {
        try {
            Object objNewInstance = PushAmpHandlerImpl.class.newInstance();
            objNewInstance.getClass();
            f24489a = (PushAmpHandler) objNewInstance;
        } catch (Throwable unused) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(3, null, null, new b(15), 6);
        }
    }
}
