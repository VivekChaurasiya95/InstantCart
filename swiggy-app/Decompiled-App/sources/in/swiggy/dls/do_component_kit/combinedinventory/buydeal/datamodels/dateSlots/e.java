package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82550a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f82552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CombinedInventoryDisplayType f82554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f82555g;

    public e(String str, String str2, TextColor textColor, ArrayList arrayList, boolean z, CombinedInventoryDisplayType combinedInventoryDisplayType, ArrayList arrayList2) {
        str.getClass();
        textColor.getClass();
        combinedInventoryDisplayType.getClass();
        this.f82550a = str;
        this.b = str2;
        this.f82551c = textColor;
        this.f82552d = arrayList;
        this.f82553e = z;
        this.f82554f = combinedInventoryDisplayType;
        this.f82555g = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f82550a, eVar.f82550a) && this.b.equals(eVar.b) && this.f82551c == eVar.f82551c && this.f82552d.equals(eVar.f82552d) && this.f82553e == eVar.f82553e && this.f82554f == eVar.f82554f && this.f82555g.equals(eVar.f82555g);
    }

    public final int hashCode() {
        return this.f82555g.hashCode() + ((this.f82554f.hashCode() + w.c(androidx.activity.a.c(this.f82552d, x0.c(this.f82551c, w.b(this.f82550a.hashCode() * 31, 31, this.b), 31), 29791), 31, this.f82553e)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DealDateAndSlotDataModel(title=", this.f82550a, ", secondaryTitle=", this.b, ", titleTextColour=");
        sbW.append(this.f82551c);
        sbW.append(", dateDataModel=");
        sbW.append(this.f82552d);
        sbW.append(", actionDateCallBack=null, selectedSlotDataModel=null, isOfferDefaultSelectionEnabled=");
        sbW.append(this.f82553e);
        sbW.append(", displayType=");
        sbW.append(this.f82554f);
        sbW.append(", slotTabStyling=");
        return a1.m(sbW, this.f82555g, ")");
    }
}
