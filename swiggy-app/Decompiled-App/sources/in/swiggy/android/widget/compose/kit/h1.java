package in.swiggy.android.widget.compose.kit;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69901a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f69902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f69903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f69904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w1 f69905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f69906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f69907h;

    public h1(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2, w1 w1Var, Function0 function0, Function0 function1, int i2) {
        str2 = (i2 & 2) != 0 ? null : str2;
        map = (i2 & 4) != 0 ? new HashMap() : map;
        arrayList = (i2 & 8) != 0 ? null : arrayList;
        map2 = (i2 & 16) != 0 ? null : map2;
        w1Var = (i2 & 32) != 0 ? null : w1Var;
        function0 = (i2 & 64) != 0 ? null : function0;
        function1 = (i2 & 128) != 0 ? new defpackage.h(23) : function1;
        str.getClass();
        function1.getClass();
        this.f69901a = str;
        this.b = str2;
        this.f69902c = map;
        this.f69903d = arrayList;
        this.f69904e = map2;
        this.f69905f = w1Var;
        this.f69906g = function0;
        this.f69907h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.e(this.f69901a, h1Var.f69901a) && Intrinsics.e(this.b, h1Var.b) && Intrinsics.e(this.f69902c, h1Var.f69902c) && Intrinsics.e(this.f69903d, h1Var.f69903d) && Intrinsics.e(this.f69904e, h1Var.f69904e) && Intrinsics.e(this.f69905f, h1Var.f69905f) && Intrinsics.e(this.f69906g, h1Var.f69906g) && Intrinsics.e(this.f69907h, h1Var.f69907h);
    }

    public final int hashCode() {
        int iHashCode = this.f69901a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        HashMap map = this.f69902c;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        ArrayList arrayList = this.f69903d;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        HashMap map2 = this.f69904e;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        w1 w1Var = this.f69905f;
        int iHashCode6 = (iHashCode5 + (w1Var == null ? 0 : w1Var.hashCode())) * 31;
        Function0 function0 = this.f69906g;
        return this.f69907h.hashCode() + ((iHashCode6 + (function0 != null ? function0.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DelegateClick(type=", this.f69901a, ", link=", this.b, ", meta=");
        sbW.append(this.f69902c);
        sbW.append(", parentData=");
        sbW.append(this.f69903d);
        sbW.append(", parentWidgetData=");
        sbW.append(this.f69904e);
        sbW.append(", similarRestaurantsTrigger=");
        sbW.append(this.f69905f);
        sbW.append(", onClickHandled=");
        sbW.append(this.f69906g);
        sbW.append(", isActive=");
        sbW.append(this.f69907h);
        sbW.append(")");
        return sbW.toString();
    }
}
