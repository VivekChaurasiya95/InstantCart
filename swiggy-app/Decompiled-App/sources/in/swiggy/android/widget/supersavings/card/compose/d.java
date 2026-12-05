package in.swiggy.android.widget.supersavings.card.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78785a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f78792i;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, b bVar) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.f78785a = str;
        this.b = str2;
        this.f78786c = str3;
        this.f78787d = str4;
        this.f78788e = str5;
        this.f78789f = str6;
        this.f78790g = str7;
        this.f78791h = str8;
        this.f78792i = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f78785a, dVar.f78785a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f78786c, dVar.f78786c) && Intrinsics.e(this.f78787d, dVar.f78787d) && Intrinsics.e(this.f78788e, dVar.f78788e) && Intrinsics.e(this.f78789f, dVar.f78789f) && Intrinsics.e(this.f78790g, dVar.f78790g) && Intrinsics.e(this.f78791h, dVar.f78791h) && Intrinsics.e(this.f78792i, dVar.f78792i);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(w.b(w.b(w.b(this.f78785a.hashCode() * 31, 31, this.b), 31, this.f78786c), 31, this.f78787d), 31, this.f78788e), 31, this.f78789f), 31, this.f78790g);
        String str = this.f78791h;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.f78792i;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SuperSavingsCardData(title=", this.f78785a, ", subtitle=", this.b, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f78786c, ", titleColor=", this.f78787d, ", subtitleColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f78788e, ", savingsHighlightText=", this.f78789f, ", savingsHighlightTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f78790g, ", ctaText=", this.f78791h, ", savingsBreakUp=");
        sbW.append(this.f78792i);
        sbW.append(")");
        return sbW.toString();
    }
}
