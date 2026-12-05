package com.swiggy.android.dw.expression;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f25437a;

    public a(u uVar) {
        uVar.getClass();
        this.f25437a = uVar;
    }

    public final boolean a() {
        return in.swiggy.android.feature.fingerprint.e.B(this.f25437a, false);
    }

    public final void b() {
        throw new IllegalArgumentException("Expected data model but found ".concat(in.swiggy.android.feature.fingerprint.e.x0(this.f25437a)).toString());
    }

    public final float c() {
        return (float) in.swiggy.android.feature.fingerprint.e.g0(this.f25437a).f25458a;
    }

    public final int d() {
        u uVar = this.f25437a;
        Long l2 = in.swiggy.android.feature.fingerprint.e.g0(uVar).b;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return (int) l2.longValue();
            }
        }
        kotlinx.io.a.x(uVar, "Expected integer but found ");
        return 0;
    }

    public final boolean e() {
        return Intrinsics.e(this.f25437a, r.f25455a);
    }

    public final String f() {
        String str;
        u uVar = this.f25437a;
        t tVar = uVar instanceof t ? (t) uVar : null;
        if (tVar != null && (str = tVar.f25457a) != null) {
            return str;
        }
        com.google.gson.internal.c.t("Expected string but found ".concat(in.swiggy.android.feature.fingerprint.e.x0(uVar)));
        return null;
    }
}
