package in.swiggy.android.composer.feature.bundlevalueoffercomms.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37817a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37819d;

    public a(int i2, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.f37817a = i2;
        this.b = str;
        this.f37818c = str2;
        this.f37819d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37817a == aVar.f37817a && Intrinsics.e(this.b, aVar.b) && this.f37818c.equals(aVar.f37818c) && Intrinsics.e(this.f37819d, aVar.f37819d);
    }

    public final int hashCode() {
        return this.f37819d.hashCode() + w.b(w.b(Integer.hashCode(this.f37817a) * 31, 31, this.b), 31, this.f37818c);
    }

    public final String toString() {
        return l.w(androidx.compose.ui.unit.a.n(this.f37817a, "OfferPopupUiState(defaultIconResource=", ", iconUrl=", this.b, ", title="), this.f37818c, ", ctaText=", this.f37819d, ")");
    }
}
