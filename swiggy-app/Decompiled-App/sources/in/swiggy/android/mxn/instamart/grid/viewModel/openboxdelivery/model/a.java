package in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model;

import defpackage.w;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.StylizedText;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StylizedText f59863a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Analytics f59865d;

    public a(String str, String str2, StylizedText stylizedText, Analytics analytics) {
        str.getClass();
        this.f59863a = stylizedText;
        this.b = str;
        this.f59864c = str2;
        this.f59865d = analytics;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59863a.equals(aVar.f59863a) && Intrinsics.e(this.b, aVar.b) && this.f59864c.equals(aVar.f59864c) && this.f59865d.equals(aVar.f59865d);
    }

    public final int hashCode() {
        return this.f59865d.hashCode() + w.b(w.b(this.f59863a.hashCode() * 31, 31, this.b), 31, this.f59864c);
    }

    public final String toString() {
        return "OpenBoxDeliveryModel(text=" + this.f59863a + ", endImageId=" + this.b + ", bgColorId=" + this.f59864c + ", analytics=" + this.f59865d + ")";
    }
}
