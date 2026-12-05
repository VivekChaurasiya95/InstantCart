package in.swiggy.android.widget.unserviceable.restaurant.compose;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.label.compose.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f78951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f78952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f78953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f78955h;

    public c(String str, BusinessLine businessLine, kotlinx.collections.immutable.implementations.immutableList.a aVar, f fVar, String str2, in.swiggy.android.dls.imageloading.a aVar2) {
        str.getClass();
        businessLine.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f78950c = str;
        this.f78951d = businessLine;
        this.f78952e = aVar;
        this.f78953f = fVar;
        this.f78954g = str2;
        this.f78955h = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f78950c, cVar.f78950c) && this.f78951d == cVar.f78951d && Intrinsics.e(this.f78952e, cVar.f78952e) && Intrinsics.e(this.f78953f, cVar.f78953f) && Intrinsics.e(this.f78954g, cVar.f78954g) && Intrinsics.e(this.f78955h, cVar.f78955h);
    }

    public final int hashCode() {
        int iHashCode = (this.f78952e.hashCode() + ((this.f78951d.hashCode() + (this.f78950c.hashCode() * 31)) * 31)) * 31;
        f fVar = this.f78953f;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str = this.f78954g;
        return this.f78955h.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "unserviceable_restaurant";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78950c;
    }

    public final String toString() {
        return "UnserviceableRestaurantUiItem(id=" + this.f78950c + ", businessLine=" + this.f78951d + ", imageUrls=" + this.f78952e + ", title=" + this.f78953f + ", ctaText=" + this.f78954g + ", imageBuilder=" + this.f78955h + ")";
    }
}
