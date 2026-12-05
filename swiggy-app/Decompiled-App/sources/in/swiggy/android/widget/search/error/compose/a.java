package in.swiggy.android.widget.search.error.compose;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f78115a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f78117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f78118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78119f;

    public a(int i2, String str, String str2, int i3, b bVar, String str3, int i4) {
        bVar = (i4 & 16) != 0 ? null : bVar;
        str3 = (i4 & 32) != 0 ? null : str3;
        str.getClass();
        str2.getClass();
        this.f78115a = i2;
        this.b = str;
        this.f78116c = str2;
        this.f78117d = i3;
        this.f78118e = bVar;
        this.f78119f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f78115a == aVar.f78115a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f78116c, aVar.f78116c) && this.f78117d == aVar.f78117d && Intrinsics.e(this.f78118e, aVar.f78118e) && Intrinsics.e(this.f78119f, aVar.f78119f);
    }

    public final int hashCode() {
        int iB = l.b(this.f78117d, w.b(w.b(Integer.hashCode(this.f78115a) * 31, 31, this.b), 31, this.f78116c), 31);
        b bVar = this.f78118e;
        int iHashCode = (iB + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str = this.f78119f;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f78115a, "SearchErrorPresentation(illustrationResId=", ", title=", this.b, ", description=");
        androidx.compose.ui.unit.a.y(sbN, this.f78116c, ", lowerBackgroundColor=", this.f78117d, ", primaryCta=");
        sbN.append(this.f78118e);
        sbN.append(", emptySearchMessage=");
        sbN.append(this.f78119f);
        sbN.append(")");
        return sbN.toString();
    }
}
