package in.swiggy.koordinates.addressDefaulting.models;

import androidx.compose.animation.core.v1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.a f84788a;
    public final v1 b;

    public d(in.swiggy.koordinates.core.a aVar, v1 v1Var) {
        aVar.getClass();
        this.f84788a = aVar;
        this.b = v1Var;
    }

    public final in.swiggy.koordinates.core.a a() {
        return this.f84788a;
    }

    public final v1 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f84788a, dVar.f84788a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84788a.hashCode() * 31);
    }

    public final String toString() {
        return "GpsOff(defaultedAddress=" + this.f84788a + ", halfCardTriggerSource=" + this.b + ')';
    }
}
