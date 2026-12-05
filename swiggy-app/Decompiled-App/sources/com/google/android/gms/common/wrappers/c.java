package com.google.android.gms.common.wrappers;

import android.content.Context;
import androidx.compose.ui.autofill.t;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f20906a;

    static {
        c cVar = new c();
        cVar.f20906a = null;
        b = cVar;
    }

    public static t a(Context context) {
        t tVar;
        c cVar = b;
        synchronized (cVar) {
            try {
                if (cVar.f20906a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    cVar.f20906a = new t(context);
                }
                tVar = cVar.f20906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }
}
