package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81775a;
    public final in.swiggy.android.dls.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.restaurantlist.datamodels.h f81776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81778e;

    public h(boolean z, in.swiggy.android.dls.c cVar, in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f81775a = z;
        this.b = cVar;
        this.f81776c = hVar;
        this.f81777d = str;
        this.f81778e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f81775a == hVar.f81775a && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f81776c, hVar.f81776c) && Intrinsics.e(this.f81777d, hVar.f81777d) && Intrinsics.e(this.f81778e, hVar.f81778e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f81775a) * 31;
        in.swiggy.android.dls.c cVar = this.b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVar = this.f81776c;
        return this.f81778e.hashCode() + w.b((iHashCode2 + (hVar != null ? hVar.hashCode() : 0)) * 31, 31, this.f81777d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayComponentsInfo(isPromoted=");
        sb.append(this.f81775a);
        sb.append(", favouriteInfo=");
        sb.append(this.b);
        sb.append(", extraActionInfo=");
        sb.append(this.f81776c);
        sb.append(", subText1=");
        sb.append(this.f81777d);
        sb.append(", subText2=");
        return androidx.camera.camera2.internal.l.v(sb, this.f81778e, ")");
    }
}
