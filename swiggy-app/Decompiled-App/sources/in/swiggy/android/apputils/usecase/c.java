package in.swiggy.android.apputils.usecase;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30413a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f30415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30418g;

    public c(String str, String str2, boolean z, List list, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        this.f30413a = str;
        this.b = str2;
        this.f30414c = z;
        this.f30415d = list;
        this.f30416e = str3;
        this.f30417f = str4;
        this.f30418g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f30413a, cVar.f30413a) && Intrinsics.e(this.b, cVar.b) && this.f30414c == cVar.f30414c && Intrinsics.e(this.f30415d, cVar.f30415d) && Intrinsics.e(this.f30416e, cVar.f30416e) && Intrinsics.e(this.f30417f, cVar.f30417f) && this.f30418g.equals(cVar.f30418g);
    }

    public final int hashCode() {
        int iB = w.b(l.d(w.c(w.b(this.f30413a.hashCode() * 31, 31, this.b), 31, this.f30414c), 31, this.f30415d), 31, this.f30416e);
        String str = this.f30417f;
        return this.f30418g.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OfferVisibilityMismatchAlertParams(restaurantId=", this.f30413a, ", restaurantName=", this.b, ", isPromoted=");
        com.airbnb.lottie.compose.a.z(sbW, this.f30414c, ", mismatchedOffers=", this.f30415d, ", screenName=");
        androidx.compose.ui.unit.a.z(sbW, this.f30416e, ", widgetId=", this.f30417f, ", classTag=");
        return l.v(sbW, this.f30418g, ")");
    }
}
