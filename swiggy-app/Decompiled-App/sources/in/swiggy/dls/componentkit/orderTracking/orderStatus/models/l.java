package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.track.v4.viewmodels.widgetvm.b0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81330a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f81332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f81333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f81334f;

    public l(in.swiggy.android.dls.imageloading.e eVar, String str, String str2, b0 b0Var, TextColor textColor, Function2 function2) {
        textColor.getClass();
        this.f81330a = eVar;
        this.b = str;
        this.f81331c = str2;
        this.f81332d = b0Var;
        this.f81333e = textColor;
        this.f81334f = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (Intrinsics.e(this.f81330a, lVar.f81330a) && this.b.equals(lVar.b) && Intrinsics.e(this.f81331c, lVar.f81331c) && this.f81332d == lVar.f81332d && this.f81333e == lVar.f81333e && this.f81334f.equals(lVar.f81334f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f81330a;
        int iB = w.b((eVar == null ? 0 : eVar.hashCode()) * 31, 31, this.b);
        String str = this.f81331c;
        return this.f81334f.hashCode() + x0.c(this.f81333e, (this.f81332d.hashCode() + ((iB + (str != null ? str.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PrimaryBottomCTAConfig(iconImageData=" + this.f81330a + ", header=" + this.b + ", subtitle=" + this.f81331c + ", onClick=" + this.f81332d + ", titleColor=" + this.f81333e + ", onViewAvailable=" + this.f81334f + ")";
    }
}
