package in.swiggy.android.compose.screen.host.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35283a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f35289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f35290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f35291j;

    public b(String str, String str2, String str3, List list, String str4, String str5, boolean z, Integer num, Function0 function0, Function0 function1) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f35283a = str;
        this.b = str2;
        this.f35284c = str3;
        this.f35285d = list;
        this.f35286e = str4;
        this.f35287f = str5;
        this.f35288g = z;
        this.f35289h = num;
        this.f35290i = function0;
        this.f35291j = function1;
    }

    public static b a(b bVar, String str, String str2, String str3, String str4, boolean z, Integer num, int i2) {
        String str5 = bVar.f35283a;
        if ((i2 & 2) != 0) {
            str = bVar.b;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = bVar.f35284c;
        }
        String str7 = str2;
        List list = bVar.f35285d;
        if ((i2 & 16) != 0) {
            str3 = bVar.f35286e;
        }
        String str8 = str3;
        String str9 = (i2 & 32) != 0 ? bVar.f35287f : str4;
        boolean z2 = (i2 & 64) != 0 ? bVar.f35288g : z;
        Integer num2 = (i2 & 128) != 0 ? bVar.f35289h : num;
        Function0 function0 = bVar.f35290i;
        Function0 function1 = bVar.f35291j;
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        return new b(str5, str6, str7, list, str8, str9, z2, num2, function0, function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f35283a, bVar.f35283a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f35284c, bVar.f35284c) && this.f35285d.equals(bVar.f35285d) && Intrinsics.e(this.f35286e, bVar.f35286e) && Intrinsics.e(this.f35287f, bVar.f35287f) && this.f35288g == bVar.f35288g && Intrinsics.e(this.f35289h, bVar.f35289h) && this.f35290i.equals(bVar.f35290i) && this.f35291j.equals(bVar.f35291j);
    }

    public final int hashCode() {
        int iC = w.c(w.b(w.b(l.d(w.b(w.b(this.f35283a.hashCode() * 31, 31, this.b), 31, this.f35284c), 31, this.f35285d), 31, this.f35286e), 31, this.f35287f), 31, this.f35288g);
        Integer num = this.f35289h;
        return this.f35291j.hashCode() + androidx.activity.a.e(this.f35290i, (iC + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PlanSelectorState(planTitle=", this.f35283a, ", offerText=", this.b, ", offerTextColor=");
        androidx.activity.a.A(sbW, this.f35284c, ", plans=", this.f35285d, ", buttonText=");
        androidx.compose.ui.unit.a.z(sbW, this.f35286e, ", buttonSubtitleText=", this.f35287f, ", expanded=");
        sbW.append(this.f35288g);
        sbW.append(", selectedPlanIndex=");
        sbW.append(this.f35289h);
        sbW.append(", onButtonClick=");
        sbW.append(this.f35290i);
        sbW.append(", onOutsidePress=");
        sbW.append(this.f35291j);
        sbW.append(")");
        return sbW.toString();
    }
}
