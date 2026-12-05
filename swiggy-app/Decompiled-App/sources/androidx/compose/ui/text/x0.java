package androidx.compose.ui.text;

import android.graphics.RectF;
import android.text.Layout;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f8700a;
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8704f;

    public x0(w0 w0Var, x xVar, long j2) {
        this.f8700a = w0Var;
        this.b = xVar;
        this.f8701c = j2;
        ArrayList arrayList = xVar.f8699h;
        boolean zIsEmpty = arrayList.isEmpty();
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f8702d = zIsEmpty ? 0.0f : ((z) arrayList.get(0)).f8709a.f8303d.d(0);
        if (!arrayList.isEmpty()) {
            z zVar = (z) CollectionsKt.c0(arrayList);
            androidx.compose.ui.text.android.n nVar = zVar.f8709a.f8303d;
            fD = nVar.d(nVar.f8333g - 1) + zVar.f8713f;
        }
        this.f8703e = fD;
        this.f8704f = xVar.f8698g;
    }

    public final ResolvedTextDirection a(int i2) {
        x xVar = this.b;
        xVar.k(i2);
        int length = ((h) xVar.f8693a.f6552a).b.length();
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(i2 == length ? kotlin.collections.a0.i(arrayList) : com.facebook.appevents.f.k(i2, arrayList));
        return zVar.f8709a.f8303d.f8332f.isRtlCharAt(zVar.d(i2)) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr;
    }

    public final androidx.compose.ui.geometry.c b(int i2) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        x xVar = this.b;
        xVar.j(i2);
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.k(i2, arrayList));
        a aVar = zVar.f8709a;
        int iD = zVar.d(i2);
        CharSequence charSequence = aVar.f8304e;
        if (iD < 0 || iD >= charSequence.length()) {
            StringBuilder sbR = defpackage.w.r(iD, "offset(", ") is out of bounds [0,");
            sbR.append(charSequence.length());
            sbR.append(')');
            androidx.compose.ui.text.internal.a.a(sbR.toString());
        }
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        Layout layout = nVar.f8332f;
        int lineForOffset = layout.getLineForOffset(iD);
        float fG = nVar.g(lineForOffset);
        float fE = nVar.e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fH = nVar.i(iD, false);
                fH2 = nVar.i(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fH = nVar.h(iD, false);
                fH2 = nVar.h(iD + 1, true);
            } else {
                fI = nVar.i(iD, false);
                fI2 = nVar.i(iD + 1, true);
            }
            float f2 = fH;
            fI = fH2;
            fI2 = f2;
        } else {
            fI = nVar.h(iD, false);
            fI2 = nVar.h(iD + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        return zVar.a(new androidx.compose.ui.geometry.c(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final androidx.compose.ui.geometry.c c(int i2) {
        x xVar = this.b;
        xVar.k(i2);
        int length = ((h) xVar.f8693a.f6552a).b.length();
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(i2 == length ? kotlin.collections.a0.i(arrayList) : com.facebook.appevents.f.k(i2, arrayList));
        a aVar = zVar.f8709a;
        int iD = zVar.d(i2);
        CharSequence charSequence = aVar.f8304e;
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        if (iD < 0 || iD > charSequence.length()) {
            StringBuilder sbR = defpackage.w.r(iD, "offset(", ") is out of bounds [0,");
            sbR.append(charSequence.length());
            sbR.append(']');
            androidx.compose.ui.text.internal.a.a(sbR.toString());
        }
        float fH = nVar.h(iD, false);
        int lineForOffset = nVar.f8332f.getLineForOffset(iD);
        return zVar.a(new androidx.compose.ui.geometry.c(fH, nVar.g(lineForOffset), fH, nVar.e(lineForOffset)));
    }

    public final boolean d() {
        long j2 = this.f8701c;
        float f2 = (int) (j2 >> 32);
        x xVar = this.b;
        return f2 < xVar.f8695d || xVar.f8694c || ((float) ((int) (j2 & 4294967295L))) < xVar.f8696e;
    }

    public final float e(int i2) {
        x xVar = this.b;
        xVar.l(i2);
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.l(i2, arrayList));
        a aVar = zVar.f8709a;
        int i3 = i2 - zVar.f8711d;
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        return nVar.f8332f.getLineLeft(i3) + (i3 == nVar.f8333g + (-1) ? nVar.f8336j : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x0) {
            x0 x0Var = (x0) obj;
            if (Intrinsics.e(this.f8700a, x0Var.f8700a) && this.b == x0Var.b && androidx.compose.ui.unit.m.b(this.f8701c, x0Var.f8701c) && this.f8702d == x0Var.f8702d && this.f8703e == x0Var.f8703e && Intrinsics.e(this.f8704f, x0Var.f8704f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i2) {
        x xVar = this.b;
        xVar.l(i2);
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.l(i2, arrayList));
        a aVar = zVar.f8709a;
        int i3 = i2 - zVar.f8711d;
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        return nVar.f8332f.getLineRight(i3) + (i3 == nVar.f8333g + (-1) ? nVar.f8337k : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final int g(int i2) {
        x xVar = this.b;
        xVar.l(i2);
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.l(i2, arrayList));
        a aVar = zVar.f8709a;
        return aVar.f8303d.f8332f.getLineStart(i2 - zVar.f8711d) + zVar.b;
    }

    public final ResolvedTextDirection h(int i2) {
        x xVar = this.b;
        xVar.k(i2);
        int length = ((h) xVar.f8693a.f6552a).b.length();
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(i2 == length ? kotlin.collections.a0.i(arrayList) : com.facebook.appevents.f.k(i2, arrayList));
        a aVar = zVar.f8709a;
        int iD = zVar.d(i2);
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        return nVar.f8332f.getParagraphDirection(nVar.f8332f.getLineForOffset(iD)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    public final int hashCode() {
        return this.f8704f.hashCode() + androidx.appcompat.widget.a1.c(this.f8703e, androidx.appcompat.widget.a1.c(this.f8702d, androidx.camera.camera2.internal.l.c((this.b.hashCode() + (this.f8700a.hashCode() * 31)) * 31, 31, this.f8701c), 31), 31);
    }

    public final androidx.compose.ui.graphics.l i(int i2, int i3) {
        x xVar = this.b;
        h hVar = (h) xVar.f8693a.f6552a;
        if (i2 < 0 || i2 > i3 || i3 > hVar.b.length()) {
            StringBuilder sbU = defpackage.w.u("Start(", ") or End(", i2, i3, ") is out of range [0..");
            sbU.append(hVar.b.length());
            sbU.append("), or start > end!");
            androidx.compose.ui.text.internal.a.a(sbU.toString());
        }
        if (i2 == i3) {
            return androidx.compose.ui.graphics.p.a();
        }
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        com.facebook.appevents.f.n(xVar.f8699h, com.facebook.appevents.j.e(i2, i3), new w(lVarA, i2, i3, 0));
        return lVarA;
    }

    public final long j(int i2) {
        x xVar = this.b;
        xVar.k(i2);
        int length = ((h) xVar.f8693a.f6552a).b.length();
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(i2 == length ? kotlin.collections.a0.i(arrayList) : com.facebook.appevents.f.k(i2, arrayList));
        a aVar = zVar.f8709a;
        int iD = zVar.d(i2);
        androidx.activity.result.i iVarJ = aVar.f8303d.j();
        return zVar.b(com.facebook.appevents.j.e(in.swiggy.android.instamart_widgets.di.a.q(iVarJ, iD), in.swiggy.android.instamart_widgets.di.a.p(iVarJ, iD)), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f8700a + ", multiParagraph=" + this.b + ", size=" + ((Object) androidx.compose.ui.unit.m.c(this.f8701c)) + ", firstBaseline=" + this.f8702d + ", lastBaseline=" + this.f8703e + ", placeholderRects=" + this.f8704f + ')';
    }
}
