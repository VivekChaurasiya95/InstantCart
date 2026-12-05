package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import androidx.appcompat.widget.a1;
import com.moengage.pushbase.internal.r;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81294a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f81296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f81297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f81298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f81299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f81300h;

    public b(in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, String str, TextColor textColor, float f2, boolean z, Function1 function1, r rVar) {
        str.getClass();
        textColor.getClass();
        this.f81294a = eVar;
        this.b = eVar2;
        this.f81295c = str;
        this.f81296d = textColor;
        this.f81297e = f2;
        this.f81298f = z;
        this.f81299g = function1;
        this.f81300h = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f81294a, bVar.f81294a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f81295c, bVar.f81295c) && this.f81296d == bVar.f81296d && Float.compare(this.f81297e, bVar.f81297e) == 0 && this.f81298f == bVar.f81298f && Intrinsics.e(this.f81299g, bVar.f81299g) && this.f81300h == bVar.f81300h;
        }
        return false;
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f81294a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.b;
        int iC = w.c(a1.c(this.f81297e, x0.c(this.f81296d, w.b((iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31, 31, this.f81295c), 31), 31), 31, this.f81298f);
        Function1 function1 = this.f81299g;
        return this.f81300h.hashCode() + ((iC + (function1 != null ? function1.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChestOfDrawerItemConfig(startImageData=");
        sb.append(this.f81294a);
        sb.append(", endImageData=");
        sb.append(this.b);
        sb.append(", text=");
        o6.y(sb, this.f81295c, ", textColor=", this.f81296d, ", weight=");
        com.appsflyer.internal.k.z(sb, this.f81297e, ", isDisabled=", this.f81298f, ", onClick=");
        sb.append(this.f81299g);
        sb.append(", onViewAvailable=");
        sb.append(this.f81300h);
        sb.append(")");
        return sb.toString();
    }
}
