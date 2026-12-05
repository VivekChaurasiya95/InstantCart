package in.swiggy.android.widget.discovery.card.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70435a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f70436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f70441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f70442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f70443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f70444k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70445l;

    public l(String str, String str2, List list, String str3, float f2, float f3, String str4, float f4, TextStyleV2 textStyleV2, m mVar, String str5, boolean z) {
        str2.getClass();
        str4.getClass();
        textStyleV2.getClass();
        this.f70435a = str;
        this.b = str2;
        this.f70436c = list;
        this.f70437d = str3;
        this.f70438e = f2;
        this.f70439f = f3;
        this.f70440g = str4;
        this.f70441h = f4;
        this.f70442i = textStyleV2;
        this.f70443j = mVar;
        this.f70444k = str5;
        this.f70445l = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f70435a.equals(lVar.f70435a) && Intrinsics.e(this.b, lVar.b) && this.f70436c.equals(lVar.f70436c) && Intrinsics.e(this.f70437d, lVar.f70437d) && Float.compare(this.f70438e, lVar.f70438e) == 0 && Float.compare(this.f70439f, lVar.f70439f) == 0 && Intrinsics.e(this.f70440g, lVar.f70440g) && Float.compare(this.f70441h, lVar.f70441h) == 0 && this.f70442i == lVar.f70442i && this.f70443j.equals(lVar.f70443j) && this.f70444k.equals(lVar.f70444k) && this.f70445l == lVar.f70445l;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(w.b(this.f70435a.hashCode() * 31, 31, this.b), 31, this.f70436c);
        String str = this.f70437d;
        return Boolean.hashCode(this.f70445l) + w.b((this.f70443j.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f70442i, a1.c(this.f70441h, w.b(a1.c(this.f70439f, a1.c(this.f70438e, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.f70440g), 31), 31)) * 31, 31, this.f70444k);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryCollectionUiModel(id=", this.f70435a, ", collectionId=", this.b, ", videos=");
        androidx.activity.a.B(sbW, this.f70436c, ", logoUrl=", this.f70437d, ", logoWidthDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f70438e, ", logoHeightDp=", this.f70439f, ", title=");
        sbW.append(this.f70440g);
        sbW.append(", titleHorizontalPaddingDp=");
        sbW.append(this.f70441h);
        sbW.append(", titleTextStyle=");
        sbW.append(this.f70442i);
        sbW.append(", cornerRadius=");
        sbW.append(this.f70443j);
        sbW.append(", accessibilityLabel=");
        return x0.n(sbW, this.f70444k, ", showCollectionOverlay=", this.f70445l, ")");
    }
}
