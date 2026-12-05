package com.moengage.core.internal.model.remoteconfig;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24445a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moengage.core.internal.remoteconfig.b f24449f;

    public f(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, com.moengage.core.internal.remoteconfig.b bVar) {
        this.f24445a = z;
        this.b = z2;
        this.f24446c = z3;
        this.f24447d = z4;
        this.f24448e = z5;
        this.f24449f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f24445a == fVar.f24445a && this.b == fVar.b && this.f24446c == fVar.f24446c && this.f24447d == fVar.f24447d && this.f24448e == fVar.f24448e && this.f24449f.equals(fVar.f24449f);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24449f.f24493a) + w.c(w.c(w.c(w.c(Boolean.hashCode(this.f24445a) * 31, 31, this.b), 31, this.f24446c), 31, this.f24447d), 31, this.f24448e);
    }

    public final String toString() {
        return "RemoteModuleStatus(isInAppEnabled=" + this.f24445a + ", isGeofenceEnabled=" + this.b + ", isPushAmpEnabled=" + this.f24446c + ", isRttEnabled=" + this.f24447d + ", isCardsEnabled=" + this.f24448e + ", kmmModuleStatus=" + this.f24449f + ')';
    }
}
