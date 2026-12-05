package com.google.android.gms.auth.api.signin;

import android.content.Context;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.c;
import com.google.android.gms.dynamite.e;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f20487a = 1;

    public final synchronized int c() {
        int i2;
        try {
            i2 = f20487a;
            if (i2 == 1) {
                Context applicationContext = getApplicationContext();
                c cVar = c.f20694d;
                int iC = cVar.c(applicationContext, 12451000);
                if (iC == 0) {
                    i2 = 4;
                    f20487a = 4;
                } else if (cVar.b(applicationContext, iC, null) != null || e.a(applicationContext, "com.google.android.gms.auth.api.fallback") == 0) {
                    i2 = 2;
                    f20487a = 2;
                } else {
                    i2 = 3;
                    f20487a = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i2;
    }
}
