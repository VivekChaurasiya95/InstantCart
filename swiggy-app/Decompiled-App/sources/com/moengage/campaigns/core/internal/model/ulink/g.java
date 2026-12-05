package com.moengage.campaigns.core.internal.model.ulink;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23867a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f23869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f23870e;

    public g(int i2, String str, long j2, f fVar, j jVar) {
        str.getClass();
        jVar.getClass();
        this.f23867a = i2;
        this.b = str;
        this.f23868c = j2;
        this.f23869d = fVar;
        this.f23870e = jVar;
    }

    public static g a(g gVar, f fVar) {
        int i2 = gVar.f23867a;
        String str = gVar.b;
        long j2 = gVar.f23868c;
        j jVar = gVar.f23870e;
        str.getClass();
        jVar.getClass();
        return new g(i2, str, j2, fVar, jVar);
    }

    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.f23868c;
    }

    public final f d() {
        return this.f23869d;
    }

    public final int e() {
        return this.f23867a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f23867a == gVar.f23867a && Intrinsics.e(this.b, gVar.b) && this.f23868c == gVar.f23868c && Intrinsics.e(this.f23869d, gVar.f23869d) && Intrinsics.e(this.f23870e, gVar.f23870e);
    }

    public final j f() {
        return this.f23870e;
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(w.b(Integer.hashCode(this.f23867a) * 31, 31, this.b), 31, this.f23868c);
        f fVar = this.f23869d;
        return this.f23870e.f23872a.hashCode() + ((iC + (fVar == null ? 0 : fVar.hashCode())) * 31);
    }

    public final String toString() {
        return "UniversalLinkClickMeta(id=" + this.f23867a + ", campaignInfo=" + this.b + ", clickTimestamp=" + this.f23868c + ", debugMeta=" + this.f23869d + ", metaData=" + this.f23870e + ')';
    }

    public /* synthetic */ g(String str, long j2, j jVar) {
        this(-1, str, j2, null, jVar);
    }
}
