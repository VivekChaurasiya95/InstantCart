package com.moengage.core.internal.model.database.entity;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24328a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24331e;

    public f(String str, String str2, long j2, String str3, long j3) {
        str2.getClass();
        str3.getClass();
        this.f24328a = str;
        this.b = str2;
        this.f24329c = j2;
        this.f24330d = j3;
        this.f24331e = str3;
    }

    public final String a() {
        return this.f24328a;
    }

    public final long b() {
        return this.f24330d;
    }

    public final String c() {
        return this.f24331e;
    }

    public final long d() {
        return this.f24329c;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f24328a.equals(fVar.f24328a) && Intrinsics.e(this.b, fVar.b) && this.f24329c == fVar.f24329c && this.f24330d == fVar.f24330d && Intrinsics.e(this.f24331e, fVar.f24331e);
    }

    public final int hashCode() {
        return this.f24331e.hashCode() + l.c(l.c(w.b(l.b(0, w.b(Long.hashCode(-1L) * 31, 31, this.f24328a), 31), 31, this.b), 31, this.f24329c), 31, this.f24330d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InboxEntity(id=-1, campaignId=");
        sb.append(this.f24328a);
        sb.append(", isClicked=0, tag=");
        sb.append(this.b);
        sb.append(", receivedTime=");
        sb.append(this.f24329c);
        sb.append(", expiry=");
        sb.append(this.f24330d);
        sb.append(", payload=");
        return l.t(sb, this.f24331e, ')');
    }
}
