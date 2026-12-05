package in.swiggy.android.dodineoutwidgets.models.bigtile;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f46615a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CornerRadius f46616c;

    public a(ArrayList arrayList, String str, CornerRadius cornerRadius) {
        str.getClass();
        this.f46615a = arrayList;
        this.b = str;
        this.f46616c = cornerRadius;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f46615a.equals(aVar.f46615a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f46616c, aVar.f46616c);
    }

    public final int hashCode() {
        int iB = w.b(this.f46615a.hashCode() * 31, 31, this.b);
        CornerRadius cornerRadius = this.f46616c;
        return iB + (cornerRadius == null ? 0 : cornerRadius.hashCode());
    }

    public final String toString() {
        return "DealStrip(offers=" + this.f46615a + ", backgroundColorToken=" + this.b + ", cornerRadius=" + this.f46616c + ")";
    }
}
