package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f18699a;
    public final ImmutableList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f18704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f18705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f18707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f18708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18709l;

    public c0(b0 b0Var) {
        this.f18699a = ImmutableMap.c(b0Var.f18679a);
        this.b = b0Var.b.K();
        String str = b0Var.f18681d;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        this.f18700c = str;
        this.f18701d = b0Var.f18682e;
        this.f18702e = b0Var.f18683f;
        this.f18704g = b0Var.f18684g;
        this.f18705h = b0Var.f18685h;
        this.f18703f = b0Var.f18680c;
        this.f18706i = b0Var.f18686i;
        this.f18707j = b0Var.f18688k;
        this.f18708k = b0Var.f18689l;
        this.f18709l = b0Var.f18687j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0.class == obj.getClass()) {
            c0 c0Var = (c0) obj;
            if (this.f18703f == c0Var.f18703f && this.f18699a.equals(c0Var.f18699a) && this.b.equals(c0Var.b) && this.f18701d.equals(c0Var.f18701d) && this.f18700c.equals(c0Var.f18700c) && this.f18702e.equals(c0Var.f18702e) && com.google.android.exoplayer2.util.x.a(this.f18709l, c0Var.f18709l) && com.google.android.exoplayer2.util.x.a(this.f18704g, c0Var.f18704g) && com.google.android.exoplayer2.util.x.a(this.f18707j, c0Var.f18707j) && com.google.android.exoplayer2.util.x.a(this.f18708k, c0Var.f18708k) && com.google.android.exoplayer2.util.x.a(this.f18705h, c0Var.f18705h) && com.google.android.exoplayer2.util.x.a(this.f18706i, c0Var.f18706i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = (defpackage.w.b(defpackage.w.b(defpackage.w.b((this.b.hashCode() + ((this.f18699a.hashCode() + 217) * 31)) * 31, 31, this.f18701d), 31, this.f18700c), 31, this.f18702e) + this.f18703f) * 31;
        String str = this.f18709l;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f18704g;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.f18707j;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f18708k;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f18705h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f18706i;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }
}
