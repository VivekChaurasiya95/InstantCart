package in.swiggy.android.instamart_widgets_kit.multivariant;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f55035a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f55038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f55040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f55041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f55042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f55043j;

    public c() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f55035a = false;
        this.b = false;
        this.f55036c = false;
        this.f55037d = false;
        this.f55038e = false;
        this.f55039f = 0;
        this.f55040g = 0;
        this.f55041h = 0;
        this.f55042i = 0;
        this.f55043j = emptyList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f55035a == cVar.f55035a && this.b == cVar.b && this.f55036c == cVar.f55036c && this.f55037d == cVar.f55037d && this.f55038e == cVar.f55038e && this.f55039f == cVar.f55039f && this.f55040g == cVar.f55040g && this.f55041h == cVar.f55041h && this.f55042i == cVar.f55042i && this.f55043j.equals(cVar.f55043j);
    }

    public final int hashCode() {
        return this.f55043j.hashCode() + l.b(this.f55042i, l.b(this.f55041h, l.b(this.f55040g, l.b(this.f55039f, w.c(w.c(w.c(w.c(Boolean.hashCode(this.f55035a) * 31, 31, this.b), 31, this.f55036c), 31, this.f55037d), 31, this.f55038e), 31), 31), 31), 31);
    }

    public final String toString() {
        boolean z = this.f55035a;
        boolean z2 = this.b;
        boolean z3 = this.f55036c;
        boolean z4 = this.f55037d;
        boolean z5 = this.f55038e;
        int i2 = this.f55039f;
        int i3 = this.f55040g;
        int i4 = this.f55041h;
        int i5 = this.f55042i;
        List list = this.f55043j;
        StringBuilder sbQ = x0.q("MultiVariantSiblingItemSharedDataModel(maxsaverVisible=", ", passPriceVisible=", ", offerVisible=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", ppuVisible=", z4, ", isSubtextVisible=");
        h.C(sbQ, z5, ", maxQuantityLength=", i2, ", maxPriceLength=");
        l.B(i3, i4, ", maxOfferLength=", ", maxLength=", sbQ);
        sbQ.append(i5);
        sbQ.append(", listOfTitles=");
        sbQ.append(list);
        sbQ.append(")");
        return sbQ.toString();
    }
}
