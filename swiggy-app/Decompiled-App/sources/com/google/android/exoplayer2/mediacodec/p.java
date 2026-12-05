package com.google.android.exoplayer2.mediacodec;

import android.text.TextUtils;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17949a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17950c;

    public p(String str, boolean z, boolean z2) {
        this.f17949a = str;
        this.b = z;
        this.f17950c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != p.class) {
            return false;
        }
        p pVar = (p) obj;
        return TextUtils.equals(this.f17949a, pVar.f17949a) && this.b == pVar.b && this.f17950c == pVar.f17950c;
    }

    public final int hashCode() {
        return ((w.b(31, 31, this.f17949a) + (this.b ? 1231 : 1237)) * 31) + (this.f17950c ? 1231 : 1237);
    }
}
