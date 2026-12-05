package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18328a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18330d;

    public b(int i2, int i3, String str, String str2) {
        this.f18328a = str;
        this.b = str2;
        this.f18329c = i2;
        this.f18330d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f18329c == bVar.f18329c && this.f18330d == bVar.f18330d && com.google.common.base.n.b(this.f18328a, bVar.f18328a) && com.google.common.base.n.b(this.b, bVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18328a, this.b, Integer.valueOf(this.f18329c), Integer.valueOf(this.f18330d)});
    }
}
