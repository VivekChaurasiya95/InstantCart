package in.swiggy.android.mxn.feature.stackedwidget.lazyload;

import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f59192a;
    public final String b;

    public a(Tab tab, String str) {
        str.getClass();
        this.f59192a = tab;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59192a.equals(aVar.f59192a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f59192a.hashCode() * 31);
    }

    public final String toString() {
        return "SWTabSelection(tab=" + this.f59192a + ", screenName=" + this.b + ")";
    }
}
