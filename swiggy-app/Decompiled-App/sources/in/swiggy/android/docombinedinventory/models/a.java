package in.swiggy.android.docombinedinventory.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45713a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f45718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f45719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.a f45720i;

    public a(boolean z, String str, String str2, String str3, String str4, String str5, boolean z2, String str6, in.swiggy.android.tejas.feature.restaurant.model.a aVar) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str6);
        this.f45713a = z;
        this.b = str;
        this.f45714c = str2;
        this.f45715d = str3;
        this.f45716e = str4;
        this.f45717f = str5;
        this.f45718g = z2;
        this.f45719h = str6;
        this.f45720i = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45713a == aVar.f45713a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f45714c, aVar.f45714c) && Intrinsics.e(this.f45715d, aVar.f45715d) && Intrinsics.e(this.f45716e, aVar.f45716e) && this.f45717f.equals(aVar.f45717f) && this.f45718g == aVar.f45718g && Intrinsics.e(this.f45719h, aVar.f45719h) && Intrinsics.e(this.f45720i, aVar.f45720i);
    }

    public final int hashCode() {
        int iB = w.b(w.c(w.b(w.b(w.b(w.b(w.b(Boolean.hashCode(this.f45713a) * 31, 31, this.b), 31, this.f45714c), 31, this.f45715d), 31, this.f45716e), 31, this.f45717f), 31, this.f45718g), 31, this.f45719h);
        in.swiggy.android.tejas.feature.restaurant.model.a aVar = this.f45720i;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("VoucherCartCroutonData(isVisible=", ", itemCount=", this.b, this.f45713a, ", totalSavings=");
        androidx.compose.ui.unit.a.z(sbH, this.f45714c, ", itemText=", this.f45715d, ", checkoutText=");
        androidx.compose.ui.unit.a.z(sbH, this.f45716e, ", subtextText=", this.f45717f, ", topMessageVisible=");
        androidx.compose.ui.unit.a.B(sbH, this.f45718g, ", topMessageText=", this.f45719h, ", actionCTA=");
        sbH.append(this.f45720i);
        sbH.append(")");
        return sbH.toString();
    }
}
