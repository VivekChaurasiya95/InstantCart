package in.swiggy.android.widget.im.cross.sell.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73517a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f73522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f73523h;

    public c(String str, float f2, boolean z, boolean z2, String str2, String str3, ArrayList arrayList, e0 e0Var) {
        this.f73517a = str;
        this.b = f2;
        this.f73518c = z;
        this.f73519d = z2;
        this.f73520e = str2;
        this.f73521f = str3;
        this.f73522g = arrayList;
        this.f73523h = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f73517a.equals(cVar.f73517a) && Float.compare(this.b, cVar.b) == 0 && this.f73518c == cVar.f73518c && this.f73519d == cVar.f73519d && this.f73520e.equals(cVar.f73520e) && Intrinsics.e(this.f73521f, cVar.f73521f) && this.f73522g.equals(cVar.f73522g) && this.f73523h == cVar.f73523h;
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(w.c(w.c(a1.c(this.b, this.f73517a.hashCode() * 31, 31), 31, this.f73518c), 31, this.f73519d), 31, this.f73520e);
        String str = this.f73521f;
        return this.f73523h.hashCode() + androidx.activity.a.c(this.f73522g, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("IMCrossSellHeaderUiData(title=", this.f73517a, ", pointerBias=", this.b, ", showPointer=");
        com.airbnb.lottie.compose.a.A(sbJ, this.f73518c, ", showBottomLine=", this.f73519d, ", categoriesText=");
        androidx.compose.ui.unit.a.z(sbJ, this.f73520e, ", moreText=", this.f73521f, ", images=");
        sbJ.append(this.f73522g);
        sbJ.append(", expanded=");
        sbJ.append(this.f73523h);
        sbJ.append(")");
        return sbJ.toString();
    }
}
