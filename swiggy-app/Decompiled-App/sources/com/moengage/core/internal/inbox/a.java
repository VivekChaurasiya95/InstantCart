package com.moengage.core.internal.inbox;

import com.moengage.core.internal.logger.g;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24129a = 0;

    static {
        try {
            Class.forName("com.moengage.inbox.core.internal.InboxHandlerImpl").newInstance().getClass();
            throw new ClassCastException();
        } catch (Throwable unused) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.featureusage.a(8), 7);
        }
    }
}
