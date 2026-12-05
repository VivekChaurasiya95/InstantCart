package in.swiggy.android.widget.restaurant.license.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77325a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f77327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77331h;

    public b(int i2, String str, String str2, String str3, String str4, List list, boolean z, boolean z2) {
        str.getClass();
        list.getClass();
        this.f77325a = i2;
        this.b = z;
        this.f77326c = str;
        this.f77327d = list;
        this.f77328e = z2;
        this.f77329f = str2;
        this.f77330g = str3;
        this.f77331h = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f77325a == bVar.f77325a && this.b == bVar.b && Intrinsics.e(this.f77326c, bVar.f77326c) && Intrinsics.e(this.f77327d, bVar.f77327d) && this.f77328e == bVar.f77328e && this.f77329f.equals(bVar.f77329f) && this.f77330g.equals(bVar.f77330g) && this.f77331h.equals(bVar.f77331h);
    }

    public final int hashCode() {
        return this.f77331h.hashCode() + w.b(w.b(w.c(l.d(w.b(w.c(l.b(this.f77325a, Boolean.hashCode(true) * 31, 31), 31, this.b), 31, this.f77326c), 31, this.f77327d), 31, this.f77328e), 31, this.f77329f), 31, this.f77330g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantLicenseUiData(showFooter=true, backgroundColor=");
        sb.append(this.f77325a);
        sb.append(", showDisclaimer=");
        sb.append(this.b);
        sb.append(", disclaimerTitle=");
        androidx.activity.a.A(sb, this.f77326c, ", disclaimerTexts=", this.f77327d, ", showReportIssue=");
        androidx.compose.ui.unit.a.B(sb, this.f77328e, ", reportIssueText=", this.f77329f, ", licenseImageUrl=");
        return l.w(sb, this.f77330g, ", licenseText=", this.f77331h, ")");
    }
}
