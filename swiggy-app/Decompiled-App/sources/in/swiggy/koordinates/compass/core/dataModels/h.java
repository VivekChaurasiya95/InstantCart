package in.swiggy.koordinates.compass.core.dataModels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f84863a;

    public h(a aVar) {
        this.f84863a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f84863a, ((h) obj).f84863a);
    }

    public final int hashCode() {
        a aVar = this.f84863a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "TimeOut(lastKnownLocation=" + this.f84863a + ')';
    }
}
