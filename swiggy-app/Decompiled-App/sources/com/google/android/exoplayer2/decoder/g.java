package com.google.android.exoplayer2.decoder;

import android.text.TextUtils;
import com.google.android.exoplayer2.o0;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17162a;
    public final o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f17163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17165e;

    public g(String str, o0 o0Var, o0 o0Var2, int i2, int i3) {
        com.google.android.exoplayer2.util.c.e(i2 == 0 || i3 == 0);
        if (TextUtils.isEmpty(str)) {
            kotlinx.io.a.w();
            throw null;
        }
        this.f17162a = str;
        o0Var.getClass();
        this.b = o0Var;
        o0Var2.getClass();
        this.f17163c = o0Var2;
        this.f17164d = i2;
        this.f17165e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f17164d == gVar.f17164d && this.f17165e == gVar.f17165e && this.f17162a.equals(gVar.f17162a) && this.b.equals(gVar.b) && this.f17163c.equals(gVar.f17163c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17163c.hashCode() + ((this.b.hashCode() + w.b((((527 + this.f17164d) * 31) + this.f17165e) * 31, 31, this.f17162a)) * 31);
    }
}
