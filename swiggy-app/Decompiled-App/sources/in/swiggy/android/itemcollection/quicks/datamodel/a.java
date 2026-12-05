package in.swiggy.android.itemcollection.quicks.datamodel;

import android.graphics.drawable.Drawable;
import defpackage.w;
import in.swiggy.android.discovery.usecases.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f55336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f55337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f55338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f55339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f55340i;

    public a(String str, String str2, String str3, String str4, Drawable drawable, d dVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f55335d = str;
        this.f55336e = str2;
        this.f55337f = str3;
        this.f55338g = str4;
        this.f55339h = drawable;
        this.f55340i = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f55335d, aVar.f55335d) && Intrinsics.e(this.f55336e, aVar.f55336e) && Intrinsics.e(this.f55337f, aVar.f55337f) && Intrinsics.e(this.f55338g, aVar.f55338g) && Intrinsics.e(this.f55339h, aVar.f55339h) && Intrinsics.e(this.f55340i, aVar.f55340i);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.f55335d.hashCode() * 31, 31, this.f55336e), 31, this.f55337f), 31, this.f55338g);
        Drawable drawable = this.f55339h;
        int iHashCode = (iB + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Function0 function0 = this.f55340i;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("QuicksEmptyStateViewModel(title=", this.f55335d, ", subtitle=", this.f55336e, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f55337f, ", imageUrl=", this.f55338g, ", placeHolderImage=");
        sbW.append(this.f55339h);
        sbW.append(", onCtaClick=");
        sbW.append(this.f55340i);
        sbW.append(")");
        return sbW.toString();
    }

    public a() {
        this("", "", "", "", null, null);
    }
}
