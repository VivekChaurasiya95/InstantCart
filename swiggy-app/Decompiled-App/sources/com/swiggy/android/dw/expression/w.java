package com.swiggy.android.dw.expression;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TokenType f25459a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25461d;

    public w(TokenType tokenType, String str, int i2, String str2) {
        tokenType.getClass();
        this.f25459a = tokenType;
        this.b = str;
        this.f25460c = i2;
        this.f25461d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f25459a == wVar.f25459a && this.b.equals(wVar.b) && this.f25460c == wVar.f25460c && Intrinsics.e(this.f25461d, wVar.f25461d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f25460c, defpackage.w.b(this.f25459a.hashCode() * 31, 31, this.b), 31);
        String str = this.f25461d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Token(type=");
        sb.append(this.f25459a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", position=");
        return com.google.android.gms.internal.ads.a.h(sb, this.f25460c, ", literal=", this.f25461d, ")");
    }
}
