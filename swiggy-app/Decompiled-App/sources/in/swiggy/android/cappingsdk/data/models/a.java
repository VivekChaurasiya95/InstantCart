package in.swiggy.android.cappingsdk.data.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30886a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30889e;

    public a(String str, String str2, String str3, boolean z, String str4) {
        androidx.compose.ui.unit.a.u(str, str3, str4);
        this.f30886a = str;
        this.b = str2;
        this.f30887c = str3;
        this.f30888d = str4;
        this.f30889e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f30886a, aVar.f30886a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f30887c, aVar.f30887c) && Intrinsics.e(this.f30888d, aVar.f30888d) && this.f30889e == aVar.f30889e;
    }

    public final int hashCode() {
        int iHashCode = this.f30886a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f30889e) + w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f30887c), 31, this.f30888d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CappedWidgetDetails(widgetId=", this.f30886a, ", jid=", this.b, ", type=");
        androidx.compose.ui.unit.a.z(sbW, this.f30887c, ", cappingMode=", this.f30888d, ", isRealtime=");
        return w.q(sbW, this.f30889e, ")");
    }
}
