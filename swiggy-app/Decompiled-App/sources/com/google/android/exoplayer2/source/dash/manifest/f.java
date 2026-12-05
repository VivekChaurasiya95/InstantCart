package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18354a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18355c;

    public f(String str, String str2, String str3) {
        this.f18354a = str;
        this.b = str2;
        this.f18355c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (x.a(this.f18354a, fVar.f18354a) && x.a(this.b, fVar.b) && x.a(this.f18355c, fVar.f18355c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f18354a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f18355c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
