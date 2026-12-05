package in.swiggy.android.dodigitalmenu.lda;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45912a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45916f;

    public a(int i2, String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f45912a = i2;
        this.b = str;
        this.f45913c = str2;
        this.f45914d = str3;
        this.f45915e = str4;
        this.f45916f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45912a == aVar.f45912a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f45913c, aVar.f45913c) && Intrinsics.e(this.f45914d, aVar.f45914d) && Intrinsics.e(this.f45915e, aVar.f45915e) && Intrinsics.e(this.f45916f, aVar.f45916f);
    }

    public final int hashCode() {
        return this.f45916f.hashCode() + w.b(w.b(w.b(w.b(Integer.hashCode(this.f45912a) * 31, 31, this.b), 31, this.f45913c), 31, this.f45914d), 31, this.f45915e);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f45912a, "LegalDrinkingAgeConsentContent(legalDrinkingAge=", ", titleText=", this.b, ", subtitleText=");
        androidx.compose.ui.unit.a.z(sbN, this.f45913c, ", consentText=", this.f45914d, ", primaryButtonText=");
        return l.w(sbN, this.f45915e, ", secondaryButtonText=", this.f45916f, ")");
    }
}
