package in.swiggy.android.widget.instamart.item.kit.model;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.widget.cart.crouton.compose.p;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f74437a = "";
    public final String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74438c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f74439d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74440e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74441f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f74442g = new ObservableInt(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f74443h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f74437a.equals(aVar.f74437a) && this.b.equals(aVar.b) && this.f74438c == aVar.f74438c && this.f74439d.equals(aVar.f74439d) && this.f74440e == aVar.f74440e && this.f74441f == aVar.f74441f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f74441f) + l.b(this.f74440e, w.b(w.c(w.b(this.f74437a.hashCode() * 31, 31, this.b), 31, this.f74438c), 31, this.f74439d), 31);
    }

    public final String toString() {
        String str = this.f74437a;
        boolean z = this.f74438c;
        String str2 = this.f74439d;
        int i2 = this.f74440e;
        boolean z2 = this.f74441f;
        StringBuilder sbW = w.w("SiblingItemSharedDataModel(siblingTitle=", str, ", offerText=", this.b, ", isInStock=");
        androidx.compose.ui.unit.a.B(sbW, z, ", shortDescription=", str2, ", sectionMaxHeight=");
        sbW.append(i2);
        sbW.append(", inventoryTextPresent=");
        sbW.append(z2);
        sbW.append(")");
        return sbW.toString();
    }
}
