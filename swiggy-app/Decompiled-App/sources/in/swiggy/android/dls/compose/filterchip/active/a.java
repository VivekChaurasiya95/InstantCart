package in.swiggy.android.dls.compose.filterchip.active;

import androidx.compose.runtime.internal.f;
import defpackage.w;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44204a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.a f44205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f44206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.a f44207e;

    public a(String str, boolean z, in.swiggy.android.dls.filterchip.a aVar, f fVar, in.swiggy.android.dls.a aVar2) {
        str.getClass();
        this.f44204a = str;
        this.b = z;
        this.f44205c = aVar;
        this.f44206d = fVar;
        this.f44207e = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f44204a, aVar.f44204a) && this.b == aVar.b && this.f44205c.equals(aVar.f44205c) && Intrinsics.e(this.f44206d, aVar.f44206d) && this.f44207e.equals(aVar.f44207e);
    }

    public final int hashCode() {
        int iHashCode = (this.f44205c.f45020a.hashCode() + w.c(this.f44204a.hashCode() * 31, 31, this.b)) * 31;
        Function2 function2 = this.f44206d;
        return this.f44207e.hashCode() + ((iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("ActiveChipDataModel(label=", this.f44204a, ", isSelected=", this.b, ", rightIcon=");
        sbR.append(this.f44205c);
        sbR.append(", leftView=");
        sbR.append(this.f44206d);
        sbR.append(", componentAccessibilityInfo=");
        sbR.append(this.f44207e);
        sbR.append(")");
        return sbR.toString();
    }
}
