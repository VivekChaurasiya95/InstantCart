package in.swiggy.android.dagger.location.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.dataModels.f f39932a;
    public final Float b;

    public c(in.swiggy.koordinates.compass.core.dataModels.f fVar, Float f2) {
        this.f39932a = fVar;
        this.b = f2;
    }

    public final Float a() {
        return this.b;
    }

    public final in.swiggy.koordinates.compass.core.dataModels.f b() {
        return this.f39932a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f39932a.equals(cVar.f39932a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f39932a.f84861a.hashCode() * 31;
        Float f2 = this.b;
        return iHashCode + (f2 == null ? 0 : f2.hashCode());
    }

    public final String toString() {
        return "CachedLocation(gpsResult=" + this.f39932a + ", deltaMeters=" + this.b + ")";
    }
}
