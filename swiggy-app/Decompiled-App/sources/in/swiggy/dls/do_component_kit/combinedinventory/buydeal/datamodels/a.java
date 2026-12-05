package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82495a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f82498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CombinedInventoryDisplayType f82499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f82500g;

    public a(String str, TextColor textColor, int i2, int i3, e eVar, CombinedInventoryDisplayType combinedInventoryDisplayType) {
        str.getClass();
        textColor.getClass();
        combinedInventoryDisplayType.getClass();
        this.f82495a = str;
        this.b = textColor;
        this.f82496c = i2;
        this.f82497d = i3;
        this.f82498e = eVar;
        this.f82499f = combinedInventoryDisplayType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82495a, aVar.f82495a) && this.b == aVar.b && this.f82496c == aVar.f82496c && this.f82497d == aVar.f82497d && this.f82498e.equals(aVar.f82498e) && this.f82499f == aVar.f82499f;
    }

    public final int hashCode() {
        return this.f82499f.hashCode() + ((this.f82498e.hashCode() + w.c(l.b(this.f82497d, l.b(this.f82496c, x0.c(this.b, this.f82495a.hashCode() * 31, 31), 31), 31), 31, false)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("DealGuestCountDataModel(title=", this.f82495a, ", textColour=", this.b, ", minQuantity=");
        l.B(this.f82496c, this.f82497d, ", maxQuantity=", ", isGuestCounterVariant=false, popUpDialog=", sbS);
        sbS.append(this.f82498e);
        sbS.append(", displayType=");
        sbS.append(this.f82499f);
        sbS.append(")");
        return sbS.toString();
    }
}
