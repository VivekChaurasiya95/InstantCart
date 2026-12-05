package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import androidx.work.impl.model.p;
import com.google.android.gms.common.api.n;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.logging.a f20521a = new com.google.android.gms.common.logging.a("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        h.o0(context).p0();
        Set set = n.f20689a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            com.google.android.gms.common.api.internal.h.a();
        } else {
            ((n) it.next()).getClass();
            p.k();
        }
    }
}
