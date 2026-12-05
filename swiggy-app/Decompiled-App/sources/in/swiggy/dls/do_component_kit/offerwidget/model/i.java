package in.swiggy.dls.do_component_kit.offerwidget.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f83001a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CornerRadius f83002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f83003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f83004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f83005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f83006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f83007h;

    public i(ArrayList arrayList, k kVar, CornerRadius cornerRadius, TextColor textColor, Function1 function1, Function1 function2, boolean z, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.b bVar, int i2) {
        z = (i2 & 64) != 0 ? false : z;
        bVar = (i2 & 128) != 0 ? null : bVar;
        textColor.getClass();
        this.f83001a = arrayList;
        this.b = kVar;
        this.f83002c = cornerRadius;
        this.f83003d = textColor;
        this.f83004e = function1;
        this.f83005f = function2;
        this.f83006g = z;
        this.f83007h = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f83001a.equals(iVar.f83001a) && Intrinsics.e(this.b, iVar.b) && this.f83002c.equals(iVar.f83002c) && this.f83003d == iVar.f83003d && this.f83004e.equals(iVar.f83004e) && Intrinsics.e(this.f83005f, iVar.f83005f) && this.f83006g == iVar.f83006g && Intrinsics.e(this.f83007h, iVar.f83007h);
    }

    public final int hashCode() {
        int iHashCode = this.f83001a.hashCode() * 31;
        k kVar = this.b;
        int iB = androidx.activity.a.b(x0.c(this.f83003d, (this.f83002c.hashCode() + ((iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31)) * 31, 31), 31, this.f83004e);
        Function1 function1 = this.f83005f;
        int iC = w.c((iB + (function1 == null ? 0 : function1.hashCode())) * 31, 31, this.f83006g);
        Function1 function2 = this.f83007h;
        return iC + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        return "OfferTabDataModel(tabs=" + this.f83001a + ", tabStyle=" + this.b + ", cornerRadius=" + this.f83002c + ", backgroundColor=" + this.f83003d + ", onTabSelected=" + this.f83004e + ", isTabSelected=" + this.f83005f + ", includeTopPaddingOffset=" + this.f83006g + ", onTabDisabled=" + this.f83007h + ")";
    }
}
