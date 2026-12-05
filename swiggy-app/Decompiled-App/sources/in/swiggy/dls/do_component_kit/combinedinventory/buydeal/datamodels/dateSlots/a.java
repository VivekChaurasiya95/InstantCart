package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82512a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f82516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f82517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f82518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f82519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SlotDateDisplayType f82520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f82521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f82522l;

    public a(String str, String str2, String str3, int i2, boolean z, long j2, f fVar, List list, Function1 function1, SlotDateDisplayType slotDateDisplayType, String str4) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f82512a = str;
        this.b = str2;
        this.f82513c = str3;
        this.f82514d = i2;
        this.f82515e = z;
        this.f82516f = j2;
        this.f82517g = fVar;
        this.f82518h = list;
        this.f82519i = function1;
        this.f82520j = slotDateDisplayType;
        this.f82521k = str4;
    }

    public static a a(a aVar, List list, int i2) {
        String str = aVar.f82512a;
        String str2 = aVar.b;
        String str3 = aVar.f82513c;
        int i3 = aVar.f82514d;
        boolean z = aVar.f82515e;
        long j2 = aVar.f82516f;
        f fVar = aVar.f82517g;
        if ((i2 & 128) != 0) {
            list = aVar.f82518h;
        }
        List list2 = list;
        Function1 function1 = aVar.f82519i;
        SlotDateDisplayType slotDateDisplayType = aVar.f82520j;
        String str4 = aVar.f82521k;
        aVar.getClass();
        str.getClass();
        str2.getClass();
        list2.getClass();
        return new a(str, str2, str3, i3, z, j2, fVar, list2, function1, slotDateDisplayType, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82512a, aVar.f82512a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f82513c, aVar.f82513c) && this.f82514d == aVar.f82514d && this.f82515e == aVar.f82515e && this.f82516f == aVar.f82516f && this.f82517g.equals(aVar.f82517g) && Intrinsics.e(this.f82518h, aVar.f82518h) && this.f82519i.equals(aVar.f82519i) && this.f82520j == aVar.f82520j && Intrinsics.e(this.f82521k, aVar.f82521k);
    }

    public final int hashCode() {
        int iB = w.b(this.f82512a.hashCode() * 31, 31, this.b);
        String str = this.f82513c;
        int iB2 = androidx.activity.a.b(l.d((this.f82517g.hashCode() + l.c(w.c(l.b(this.f82514d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f82515e), 31, this.f82516f)) * 31, 31, this.f82518h), 31, this.f82519i);
        SlotDateDisplayType slotDateDisplayType = this.f82520j;
        int iHashCode = (iB2 + (slotDateDisplayType == null ? 0 : slotDateDisplayType.hashCode())) * 31;
        String str2 = this.f82521k;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BuyDealDateWidgetDataModel(day=", this.f82512a, ", date=", this.b, ", subtext=");
        androidx.compose.ui.unit.a.y(sbW, this.f82513c, ", availableInventoryCount=", this.f82514d, ", inventorySoldOut=");
        sbW.append(this.f82515e);
        sbW.append(", time=");
        sbW.append(this.f82516f);
        sbW.append(", datesStyle=");
        sbW.append(this.f82517g);
        sbW.append(", slotGroups=");
        sbW.append(this.f82518h);
        sbW.append(", fetchSlots=");
        sbW.append(this.f82519i);
        sbW.append(", slotDateDisplayType=");
        sbW.append(this.f82520j);
        return w.p(sbW, ", month=", this.f82521k, ")");
    }
}
