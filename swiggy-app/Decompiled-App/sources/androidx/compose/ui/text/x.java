package androidx.compose.ui.text;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.internal.b f8693a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f8699h;

    public x(androidx.compose.runtime.internal.b bVar, long j2, int i2, int i3) {
        int i4;
        boolean z;
        int i5;
        int iH;
        int i6;
        this.f8693a = bVar;
        this.b = i2;
        if (androidx.compose.ui.unit.b.k(j2) != 0 || androidx.compose.ui.unit.b.j(j2) != 0) {
            androidx.compose.ui.text.internal.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) bVar.f6555e;
        int size = arrayList2.size();
        float f2 = 0.0f;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= size) {
                i4 = 0;
                z = false;
                break;
            }
            a0 a0Var = (a0) arrayList2.get(i7);
            androidx.compose.ui.text.platform.d dVar = a0Var.f8306a;
            int i9 = androidx.compose.ui.unit.b.i(j2);
            if (androidx.compose.ui.unit.b.d(j2)) {
                i5 = i7;
                iH = androidx.compose.ui.unit.b.h(j2) - ((int) Math.ceil(f2));
                if (iH < 0) {
                    iH = 0;
                }
            } else {
                i5 = i7;
                iH = androidx.compose.ui.unit.b.h(j2);
            }
            i4 = 0;
            a aVar = new a(dVar, this.b - i8, i3, androidx.compose.ui.unit.c.b(0, i9, 0, iH, 5));
            float fB = aVar.b() + f2;
            androidx.compose.ui.text.android.n nVar = aVar.f8303d;
            int i10 = i8 + nVar.f8333g;
            arrayList.add(new z(aVar, a0Var.b, a0Var.f8307c, i8, i10, f2, fB));
            if (!nVar.f8330d) {
                if (i10 == this.b) {
                    i6 = i5;
                    if (i6 != kotlin.collections.a0.i((ArrayList) this.f8693a.f6555e)) {
                    }
                } else {
                    i6 = i5;
                }
                i7 = i6 + 1;
                i8 = i10;
                f2 = fB;
            }
            z = true;
            i8 = i10;
            f2 = fB;
            break;
        }
        this.f8696e = f2;
        this.f8697f = i8;
        this.f8694c = z;
        this.f8699h = arrayList;
        this.f8695d = androidx.compose.ui.unit.b.i(j2);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i11 = i4; i11 < size2; i11++) {
            z zVar = (z) arrayList.get(i11);
            List list = zVar.f8709a.f8305f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i12 = i4; i12 < size3; i12++) {
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) list.get(i12);
                arrayList4.add(cVar != null ? zVar.a(cVar) : null);
            }
            kotlin.collections.f0.u(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.f8693a.b).size()) {
            int size4 = ((List) this.f8693a.b).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i13 = i4; i13 < size4; i13++) {
                arrayList5.add(null);
            }
            arrayList3 = CollectionsKt.j0(arrayList5, arrayList3);
        }
        this.f8698g = arrayList3;
    }

    public final void a(long j2, float[] fArr) {
        j(a1.f(j2));
        k(a1.e(j2));
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = 0;
        com.facebook.appevents.f.n(this.f8699h, j2, new androidx.compose.foundation.z(j2, fArr, ref$IntRef, new Ref$FloatRef(), 2));
    }

    public final float b(int i2) {
        l(i2);
        ArrayList arrayList = this.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.l(i2, arrayList));
        a aVar = zVar.f8709a;
        return aVar.f8303d.e(i2 - zVar.f8711d) + zVar.f8713f;
    }

    public final int c(int i2, boolean z) {
        int iF;
        l(i2);
        ArrayList arrayList = this.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.l(i2, arrayList));
        a aVar = zVar.f8709a;
        int i3 = i2 - zVar.f8711d;
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        if (z) {
            Layout layout = nVar.f8332f;
            ThreadLocal threadLocal = androidx.compose.ui.text.android.o.f8340a;
            if (layout.getEllipsisCount(i3) <= 0 || nVar.b != TextUtils.TruncateAt.END) {
                androidx.compose.runtime.internal.b bVarC = nVar.c();
                Layout layout2 = (Layout) bVarC.f6552a;
                iF = bVarC.n(layout2.getLineEnd(i3), layout2.getLineStart(i3));
            } else {
                iF = layout.getEllipsisStart(i3) + layout.getLineStart(i3);
            }
        } else {
            iF = nVar.f(i3);
        }
        return iF + zVar.b;
    }

    public final int d(int i2) {
        int iK;
        int length = ((h) this.f8693a.f6552a).b.length();
        ArrayList arrayList = this.f8699h;
        if (i2 >= length) {
            iK = kotlin.collections.a0.i(arrayList);
        } else {
            iK = i2 < 0 ? 0 : com.facebook.appevents.f.k(i2, arrayList);
        }
        z zVar = (z) arrayList.get(iK);
        return zVar.f8709a.f8303d.f8332f.getLineForOffset(zVar.d(i2)) + zVar.f8711d;
    }

    public final int e(float f2) {
        ArrayList arrayList = this.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.m(arrayList, f2));
        int i2 = zVar.f8710c - zVar.b;
        int i3 = zVar.f8711d;
        if (i2 == 0) {
            return i3;
        }
        a aVar = zVar.f8709a;
        float f3 = f2 - zVar.f8713f;
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        return nVar.f8332f.getLineForVertical(((int) f3) - nVar.f8334h) + i3;
    }

    public final float f(int i2) {
        l(i2);
        ArrayList arrayList = this.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.l(i2, arrayList));
        a aVar = zVar.f8709a;
        return aVar.f8303d.g(i2 - zVar.f8711d) + zVar.f8713f;
    }

    public final int g(long j2) {
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        ArrayList arrayList = this.f8699h;
        z zVar = (z) arrayList.get(com.facebook.appevents.f.m(arrayList, fIntBitsToFloat));
        int i3 = zVar.f8710c;
        int i4 = zVar.b;
        if (i3 - i4 == 0) {
            return i4;
        }
        a aVar = zVar.f8709a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i2) - zVar.f8713f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        int lineForVertical = nVar.f8332f.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits))) - nVar.f8334h);
        return nVar.f8332f.getOffsetForHorizontal(lineForVertical, (nVar.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) + i4;
    }

    public final long h(androidx.compose.ui.geometry.c cVar, int i2, androidx.compose.runtime.f fVar) {
        long jB;
        long j2;
        float f2 = cVar.b;
        ArrayList arrayList = this.f8699h;
        int iM = com.facebook.appevents.f.m(arrayList, f2);
        float f3 = ((z) arrayList.get(iM)).f8714g;
        float f4 = cVar.f6995d;
        if (f3 >= f4 || iM == kotlin.collections.a0.i(arrayList)) {
            z zVar = (z) arrayList.get(iM);
            return zVar.b(zVar.f8709a.c(zVar.c(cVar), i2, fVar), true);
        }
        int iM2 = com.facebook.appevents.f.m(arrayList, f4);
        long jB2 = a1.b;
        while (true) {
            jB = a1.b;
            if (!a1.b(jB2, jB) || iM > iM2) {
                break;
            }
            z zVar2 = (z) arrayList.get(iM);
            jB2 = zVar2.b(zVar2.f8709a.c(zVar2.c(cVar), i2, fVar), true);
            iM++;
        }
        if (a1.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j2 = a1.b;
            if (!a1.b(jB, j2) || iM > iM2) {
                break;
            }
            z zVar3 = (z) arrayList.get(iM2);
            jB = zVar3.b(zVar3.f8709a.c(zVar3.c(cVar), i2, fVar), true);
            iM2--;
        }
        return a1.b(jB, j2) ? jB2 : com.facebook.appevents.j.e((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void i(androidx.compose.ui.graphics.y yVar, long j2, androidx.compose.ui.graphics.y0 y0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.drawscope.e eVar) {
        yVar.save();
        ArrayList arrayList = this.f8699h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            z zVar = (z) arrayList.get(i2);
            zVar.f8709a.f(yVar, j2, y0Var, kVar, eVar);
            yVar.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, zVar.f8709a.b());
        }
        yVar.a();
    }

    public final void j(int i2) {
        h hVar = (h) this.f8693a.f6552a;
        if (i2 < 0 || i2 >= hVar.b.length()) {
            StringBuilder sbR = defpackage.w.r(i2, "offset(", ") is out of bounds [0, ");
            sbR.append(hVar.b.length());
            sbR.append(')');
            androidx.compose.ui.text.internal.a.a(sbR.toString());
        }
    }

    public final void k(int i2) {
        h hVar = (h) this.f8693a.f6552a;
        if (i2 < 0 || i2 > hVar.b.length()) {
            StringBuilder sbR = defpackage.w.r(i2, "offset(", ") is out of bounds [0, ");
            sbR.append(hVar.b.length());
            sbR.append(']');
            androidx.compose.ui.text.internal.a.a(sbR.toString());
        }
    }

    public final void l(int i2) {
        boolean z = false;
        int i3 = this.f8697f;
        if (i2 >= 0 && i2 < i3) {
            z = true;
        }
        if (z) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("lineIndex(" + i2 + ") is out of bounds [0, " + i3 + ')');
    }
}
