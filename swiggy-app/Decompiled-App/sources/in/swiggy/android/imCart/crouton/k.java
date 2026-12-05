package in.swiggy.android.imCart.crouton;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52138a;
    public final in.swiggy.android.dls.imageloading.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.addbutton.g f52143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f52144h;

    public k(String str, in.swiggy.android.dls.imageloading.h hVar, String str2, String str3, boolean z, boolean z2, in.swiggy.android.dls.addbutton.g gVar, float f2) {
        hVar.getClass();
        this.f52138a = str;
        this.b = hVar;
        this.f52139c = str2;
        this.f52140d = str3;
        this.f52141e = z;
        this.f52142f = z2;
        this.f52143g = gVar;
        this.f52144h = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f52138a.equals(kVar.f52138a) && Intrinsics.e(this.b, kVar.b) && this.f52139c.equals(kVar.f52139c) && this.f52140d.equals(kVar.f52140d) && this.f52141e == kVar.f52141e && this.f52142f == kVar.f52142f && this.f52143g.equals(kVar.f52143g) && Float.compare(this.f52144h, kVar.f52144h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f52144h) + ((this.f52143g.hashCode() + w.c(w.c(w.b(w.b((this.b.hashCode() + (this.f52138a.hashCode() * 31)) * 31, 31, this.f52139c), 31, this.f52140d), 31, this.f52141e), 31, this.f52142f)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstamartListItemDataModel(assetId=");
        sb.append(this.f52138a);
        sb.append(", imageUrlBuilder=");
        sb.append(this.b);
        sb.append(", itemName=");
        androidx.compose.ui.unit.a.z(sb, this.f52139c, ", itemQuantityDescription=", this.f52140d, ", mrpVisible=");
        com.airbnb.lottie.compose.a.A(sb, this.f52141e, ", soldOut=", this.f52142f, ", addButtonDataModel=");
        sb.append(this.f52143g);
        sb.append(", itemAlpha=");
        sb.append(this.f52144h);
        sb.append(")");
        return sb.toString();
    }
}
