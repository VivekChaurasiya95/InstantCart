package in.swiggy.dls.componentkit.restaurantcollection;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.onelabel.f f81806a;
    public final in.swiggy.dls.componentkit.overlay.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f81807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f81808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f81809e;

    public a(in.swiggy.android.dls.onelabel.f fVar, in.swiggy.dls.componentkit.overlay.d dVar, Boolean bool, Map map, Function1 function1) {
        this.f81806a = fVar;
        this.b = dVar;
        this.f81807c = bool;
        this.f81808d = map;
        this.f81809e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!Intrinsics.e(this.f81806a, aVar.f81806a) || !Intrinsics.e(this.b, aVar.b) || !this.f81807c.equals(aVar.f81807c)) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2) && this.f81808d.equals(aVar.f81808d) && this.f81809e.equals(aVar.f81809e);
    }

    public final int hashCode() {
        in.swiggy.android.dls.onelabel.f fVar = this.f81806a;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        in.swiggy.dls.componentkit.overlay.d dVar = this.b;
        return this.f81809e.hashCode() + androidx.activity.a.d(this.f81808d, (Boolean.FALSE.hashCode() + ((this.f81807c.hashCode() + ((iHashCode + (dVar != null ? dVar.f81472a.hashCode() : 0)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        Boolean bool = Boolean.FALSE;
        StringBuilder sb = new StringBuilder("OfferOverlayDetails(oneLabel=");
        sb.append(this.f81806a);
        sb.append(", offerData=");
        sb.append(this.b);
        sb.append(", isPromoted=");
        a1.z(sb, this.f81807c, ", isSpecial=", bool, ", xpMetaData=");
        sb.append(this.f81808d);
        sb.append(", validateOffersVisibilityMismatch=");
        sb.append(this.f81809e);
        sb.append(")");
        return sb.toString();
    }
}
