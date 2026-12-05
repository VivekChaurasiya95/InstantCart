package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82579a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82580c;

    public d(in.swiggy.android.dls.imageloading.e eVar, TextColor textColor, String str) {
        str.getClass();
        textColor.getClass();
        this.f82579a = str;
        this.b = textColor;
        this.f82580c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f82579a, dVar.f82579a) && this.b == dVar.b && Intrinsics.e(this.f82580c, dVar.f82580c);
    }

    public final int hashCode() {
        int iC = x0.c(this.b, this.f82579a.hashCode() * 31, 31);
        in.swiggy.android.dls.imageloading.e eVar = this.f82580c;
        return iC + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = h.s("DealOfferListItemHeaderDataModel(headerText=", this.f82579a, ", headerTextColor=", this.b, ", offerIcon=");
        sbS.append(this.f82580c);
        sbS.append(")");
        return sbS.toString();
    }
}
