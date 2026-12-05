package in.swiggy.koordinates.addressDefaulting.models;

import androidx.compose.animation.core.v1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.a f84790a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1 f84791c;

    public f(in.swiggy.koordinates.core.a aVar, List list, v1 v1Var) {
        aVar.getClass();
        this.f84790a = aVar;
        this.b = list;
        this.f84791c = v1Var;
    }

    public final in.swiggy.koordinates.core.a a() {
        return this.f84790a;
    }

    public final v1 b() {
        return this.f84791c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f84790a, fVar.f84790a) && this.b.equals(fVar.b) && this.f84791c.equals(fVar.f84791c);
    }

    public final int hashCode() {
        return this.f84791c.hashCode() + androidx.camera.camera2.internal.l.d(this.f84790a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "GpsOnHalfCard(defaultedAddress=" + this.f84790a + ", defaultedList=" + this.b + ", halfCardTriggerSource=" + this.f84791c + ')';
    }
}
