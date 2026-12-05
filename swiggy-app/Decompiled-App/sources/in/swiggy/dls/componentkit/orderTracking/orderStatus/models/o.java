package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f81354a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f81355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81356d;

    public o(f fVar, in.swiggy.android.tejas.feature.tracking.a aVar, List list, in.swiggy.android.dls.imageloading.e eVar) {
        aVar.getClass();
        list.getClass();
        this.f81354a = fVar;
        this.b = aVar;
        this.f81355c = list;
        this.f81356d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f81354a.equals(oVar.f81354a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f81355c, oVar.f81355c) && Intrinsics.e(this.f81356d, oVar.f81356d);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(androidx.activity.a.b(this.f81354a.hashCode() * 31, 31, this.b), 31, this.f81355c);
        in.swiggy.android.dls.imageloading.e eVar = this.f81356d;
        return iD + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "StatusHeaderConfig(callout=" + this.f81354a + ", getImageSpan=" + this.b + ", gradientColors=" + this.f81355c + ", iconImageData=" + this.f81356d + ")";
    }
}
