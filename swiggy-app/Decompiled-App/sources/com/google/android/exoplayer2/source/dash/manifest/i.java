package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18362a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18365e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f18362a = str;
        this.b = str2;
        this.f18363c = str3;
        this.f18364d = str4;
        this.f18365e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return x.a(this.f18362a, iVar.f18362a) && x.a(this.b, iVar.b) && x.a(this.f18363c, iVar.f18363c) && x.a(this.f18364d, iVar.f18364d) && x.a(this.f18365e, iVar.f18365e);
    }

    public final int hashCode() {
        String str = this.f18362a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f18363c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f18364d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f18365e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
