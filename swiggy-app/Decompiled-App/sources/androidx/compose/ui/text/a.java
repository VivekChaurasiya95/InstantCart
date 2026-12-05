package androidx.compose.ui.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.runtime.w2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.platform.d f8301a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.android.n f8303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f8304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f8305f;

    /* JADX WARN: Code duplicated, block: B:140:0x020c  */
    /* JADX WARN: Code duplicated, block: B:193:0x033f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0356  */
    /* JADX WARN: Code duplicated, block: B:197:0x0369  */
    /* JADX WARN: Code duplicated, block: B:198:0x0375  */
    /* JADX WARN: Code duplicated, block: B:199:0x0388  */
    /* JADX WARN: Code duplicated, block: B:200:0x0391  */
    /* JADX WARN: Code duplicated, block: B:201:0x0396  */
    /* JADX WARN: Code duplicated, block: B:212:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100  */
    /* JADX WARN: Multi-variable type inference failed */
    public a(androidx.compose.ui.text.platform.d dVar, int i2, int i3, long j2) throws Throwable {
        int i4;
        Throwable th;
        int i5;
        int i6;
        TextUtils.TruncateAt truncateAt;
        TextUtils.TruncateAt truncateAt2;
        int i7;
        a aVar;
        int i8;
        int i9;
        Object[] objArr;
        List list;
        Object cVar;
        float fI;
        int iC;
        float fH;
        int iC2;
        androidx.compose.ui.text.android.n nVar;
        float fD;
        int iB;
        float fG;
        float fB;
        float fD2;
        int i10;
        this.f8301a = dVar;
        this.b = i2;
        this.f8302c = j2;
        if (androidx.compose.ui.unit.b.j(j2) != 0 || androidx.compose.ui.unit.b.k(j2) != 0) {
            androidx.compose.ui.text.internal.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i2 < 1) {
            androidx.compose.ui.text.internal.a.a("maxLines should be greater than 0");
        }
        b1 b1Var = dVar.b;
        CharSequence charSequence = dVar.f8575h;
        int i11 = 0;
        if (i3 == 2) {
            i4 = 1;
            th = null;
            if (!androidx.compose.ui.unit.o.a(b1Var.f8379a.f8639h, com.google.android.gms.dynamite.f.o0(0)) && !androidx.compose.ui.unit.o.a(b1Var.f8379a.f8639h, androidx.compose.ui.unit.o.f8739c) && (i10 = b1Var.b.f8384a) != 0 && i10 != 5 && i10 != 4 && charSequence.length() != 0) {
                Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
                spannableString = spannableString == null ? new SpannableString(charSequence) : spannableString;
                if (!com.facebook.internal.x.d0(spannableString, androidx.compose.ui.text.android.style.b.class)) {
                    spannableString.setSpan(new androidx.compose.ui.text.android.style.b(i11), spannableString.length() - 1, spannableString.length() - 1, 33);
                }
                charSequence = spannableString;
            }
        } else {
            i4 = 1;
            th = null;
        }
        CharSequence charSequence2 = charSequence;
        this.f8304e = charSequence2;
        c0 c0Var = b1Var.b;
        s0 s0Var = b1Var.f8379a;
        int i12 = c0Var.f8384a;
        int i13 = i12 == i4 ? 3 : i12 == 2 ? 4 : i12 == 3 ? 2 : (i12 != 5 && i12 == 6) ? 1 : 0;
        boolean z = i12 == 4;
        int i14 = c0Var.f8390h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i15 = c0Var.f8389g;
        int i16 = i15 & 255;
        if (i16 == 1) {
            i5 = 0;
        } else if (i16 == 2) {
            i5 = 1;
        } else if (i16 == 3) {
            i5 = 2;
        } else {
            i5 = 0;
        }
        int i17 = (i15 >> 8) & 255;
        if (i17 == 1) {
            i6 = 0;
        } else if (i17 == 2) {
            i6 = 1;
        } else if (i17 == 3) {
            i6 = 2;
        } else if (i17 == 4) {
            i6 = 3;
        } else {
            i6 = 0;
        }
        int i18 = (i15 >> 16) & 255;
        int i19 = (i18 != 1 && i18 == 2) ? 1 : 0;
        if (i3 == 2) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            if (i3 == 5) {
                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
            } else if (i3 == 4) {
                truncateAt2 = TextUtils.TruncateAt.START;
            } else {
                truncateAt = th;
            }
            truncateAt = truncateAt2;
        }
        androidx.compose.ui.text.android.n nVarA = a(i13, z, truncateAt, i2, i14, i5, i6, i19, charSequence2);
        Layout layout = nVarA.f8332f;
        int i20 = i13;
        if (Build.VERSION.SDK_INT >= 35 || dVar.f8574g.getLetterSpacing() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || (!(i3 == 4 || i3 == 5) || layout.getEllipsisCount(0) <= 0)) {
            i7 = 2;
            aVar = this;
            i8 = i2;
            i9 = i20;
        } else {
            int ellipsisStart = layout.getEllipsisStart(0);
            i7 = 2;
            CharSequence[] charSequenceArr = {charSequence2.subSequence(0, ellipsisStart), "…", charSequence2.subSequence(layout.getEllipsisCount(0) + ellipsisStart, charSequence2.length())};
            a aVar2 = this;
            i8 = i2;
            i9 = i20;
            nVarA = aVar2.a(i9, z, truncateAt, i8, i14, i5, i6, i19, TextUtils.concat(charSequenceArr));
            aVar = aVar2;
        }
        int i21 = nVarA.f8333g;
        if (i3 != i7 || nVarA.a() <= androidx.compose.ui.unit.b.h(j2) || i8 <= 1) {
            aVar.f8303d = nVarA;
        } else {
            int iH = androidx.compose.ui.unit.b.h(j2);
            int i22 = 0;
            while (true) {
                if (i22 >= i21) {
                    i22 = i21;
                    break;
                } else if (nVarA.e(i22) > iH) {
                    break;
                } else {
                    i22++;
                }
            }
            if (i22 >= 0 && i22 != aVar.b) {
                nVarA = aVar.a(i9, z, truncateAt, i22 < 1 ? 1 : i22, i14, i5, i6, i19, aVar.f8304e);
            }
            aVar.f8303d = nVarA;
        }
        aVar.f8301a.f8574g.c(s0Var.f8633a.c(), (((long) Float.floatToRawIntBits(aVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(aVar.d())) << 32), s0Var.f8633a.a());
        Layout layout2 = aVar.f8303d.f8332f;
        if (layout2.getText() instanceof Spanned) {
            CharSequence text = layout2.getText();
            text.getClass();
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), androidx.compose.ui.text.platform.style.d.class) != spanned.length()) {
                CharSequence text2 = layout2.getText();
                text2.getClass();
                objArr = (androidx.compose.ui.text.platform.style.d[]) ((Spanned) text2).getSpans(0, layout2.getText().length(), androidx.compose.ui.text.platform.style.d.class);
            } else {
                objArr = th;
            }
        } else {
            objArr = th;
        }
        if (objArr != 0) {
            for (androidx.compose.ui.text.platform.style.d dVar2 : objArr) {
                ((w2) dVar2.f8612c).setValue(new androidx.compose.ui.geometry.e((((long) Float.floatToRawIntBits(aVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(aVar.d())) << 32)));
            }
        }
        CharSequence charSequence3 = aVar.f8304e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), androidx.compose.ui.text.android.style.h.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                androidx.compose.ui.text.android.style.h hVar = (androidx.compose.ui.text.android.style.h) obj;
                int spanStart = spanned2.getSpanStart(hVar);
                int spanEnd = spanned2.getSpanEnd(hVar);
                int lineForOffset = aVar.f8303d.f8332f.getLineForOffset(spanStart);
                boolean z2 = lineForOffset >= aVar.b;
                boolean z3 = aVar.f8303d.f8332f.getEllipsisCount(lineForOffset) > 0 && spanEnd > aVar.f8303d.f8332f.getEllipsisStart(lineForOffset) + aVar.f8303d.f8332f.getLineStart(lineForOffset);
                boolean z4 = spanEnd > aVar.f8303d.f(lineForOffset);
                if (z3 || z4 || z2) {
                    cVar = th;
                } else {
                    boolean z5 = aVar.f8303d.f8332f.getParagraphDirection(lineForOffset) == 1;
                    boolean zIsRtlCharAt = aVar.f8303d.f8332f.isRtlCharAt(spanStart);
                    if (!z5 || zIsRtlCharAt) {
                        if (z5 && zIsRtlCharAt) {
                            fH = aVar.f8303d.i(spanStart, false);
                            iC2 = hVar.c();
                        } else {
                            androidx.compose.ui.text.android.n nVar2 = aVar.f8303d;
                            if (zIsRtlCharAt) {
                                fH = nVar2.h(spanStart, false);
                                iC2 = hVar.c();
                            } else {
                                fI = nVar2.i(spanStart, false);
                                iC = hVar.c();
                            }
                        }
                        fI = fH - iC2;
                        nVar = aVar.f8303d;
                        switch (hVar.f8367g) {
                            case 0:
                                fD = nVar.d(lineForOffset);
                                iB = hVar.b();
                                fG = fD - iB;
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            case 1:
                                fG = nVar.g(lineForOffset);
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            case 2:
                                fD = nVar.e(lineForOffset);
                                iB = hVar.b();
                                fG = fD - iB;
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            case 3:
                                fG = ((nVar.e(lineForOffset) + nVar.g(lineForOffset)) - hVar.b()) / 2.0f;
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            case 4:
                                fB = hVar.a().ascent;
                                fD2 = nVar.d(lineForOffset);
                                fG = fD2 + fB;
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            case 5:
                                fD = nVar.d(lineForOffset) + hVar.a().descent;
                                iB = hVar.b();
                                fG = fD - iB;
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            case 6:
                                Paint.FontMetricsInt fontMetricsIntA = hVar.a();
                                fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - hVar.b()) / 2;
                                fD2 = nVar.d(lineForOffset);
                                fG = fD2 + fB;
                                cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                                break;
                            default:
                                defpackage.e.f("unexpected verticalAlignment");
                                throw th;
                        }
                    } else {
                        fI = aVar.f8303d.h(spanStart, false);
                        iC = hVar.c();
                    }
                    fH = iC + fI;
                    nVar = aVar.f8303d;
                    switch (hVar.f8367g) {
                        case 0:
                            fD = nVar.d(lineForOffset);
                            iB = hVar.b();
                            fG = fD - iB;
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        case 1:
                            fG = nVar.g(lineForOffset);
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        case 2:
                            fD = nVar.e(lineForOffset);
                            iB = hVar.b();
                            fG = fD - iB;
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        case 3:
                            fG = ((nVar.e(lineForOffset) + nVar.g(lineForOffset)) - hVar.b()) / 2.0f;
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        case 4:
                            fB = hVar.a().ascent;
                            fD2 = nVar.d(lineForOffset);
                            fG = fD2 + fB;
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        case 5:
                            fD = nVar.d(lineForOffset) + hVar.a().descent;
                            iB = hVar.b();
                            fG = fD - iB;
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        case 6:
                            Paint.FontMetricsInt fontMetricsIntA2 = hVar.a();
                            fB = ((fontMetricsIntA2.ascent + fontMetricsIntA2.descent) - hVar.b()) / 2;
                            fD2 = nVar.d(lineForOffset);
                            fG = fD2 + fB;
                            cVar = new androidx.compose.ui.geometry.c(fI, fG, fH, hVar.b() + fG);
                            break;
                        default:
                            defpackage.e.f("unexpected verticalAlignment");
                            throw th;
                    }
                }
                arrayList.add(cVar);
            }
            list = arrayList;
        } else {
            list = EmptyList.f87280a;
        }
        aVar.f8305f = list;
    }

    public final androidx.compose.ui.text.android.n a(int i2, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, int i6, int i7, int i8, CharSequence charSequence) {
        f0 f0Var;
        float fD = d();
        androidx.compose.ui.text.platform.d dVar = this.f8301a;
        androidx.compose.ui.text.platform.f fVar = dVar.f8574g;
        int i9 = dVar.f8579l;
        androidx.compose.ui.text.android.g gVar = dVar.f8576i;
        b1 b1Var = dVar.b;
        androidx.compose.ui.text.platform.a aVar = androidx.compose.ui.text.platform.b.f8567a;
        h0 h0Var = b1Var.f8380c;
        return new androidx.compose.ui.text.android.n(charSequence, fD, fVar, i2, truncateAt, i9, (h0Var == null || (f0Var = h0Var.b) == null) ? false : f0Var.f8404a, i4, i6, i7, i8, i5, i3, gVar);
    }

    public final float b() {
        return this.f8303d.a();
    }

    public final long c(androidx.compose.ui.geometry.c cVar, int i2, androidx.compose.runtime.f fVar) {
        int[] iArrX;
        RectF rectFC0 = com.facebook.appevents.c.C0(cVar);
        int i3 = (!s.a(i2, 0) && s.a(i2, 1)) ? 1 : 0;
        androidx.compose.animation.core.g0 g0Var = new androidx.compose.animation.core.g0(fVar, 12);
        int i4 = Build.VERSION.SDK_INT;
        androidx.compose.ui.text.android.n nVar = this.f8303d;
        if (i4 >= 34) {
            nVar.getClass();
            iArrX = androidx.camera.camera2.internal.compat.params.a.b(nVar, rectFC0, i3, g0Var);
        } else {
            iArrX = in.swiggy.android.foodcartcommons.services.c.x(nVar, nVar.f8332f, nVar.c(), rectFC0, i3, g0Var);
        }
        return iArrX == null ? a1.b : com.facebook.appevents.j.e(iArrX[0], iArrX[1]);
    }

    public final float d() {
        return androidx.compose.ui.unit.b.i(this.f8302c);
    }

    public final void e(androidx.compose.ui.graphics.y yVar) {
        Canvas canvasA = androidx.compose.ui.graphics.d.a(yVar);
        androidx.compose.ui.text.android.n nVar = this.f8303d;
        if (nVar.f8330d) {
            canvasA.save();
            canvasA.clipRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, d(), b());
        }
        int i2 = nVar.f8334h;
        if (canvasA.getClipBounds(nVar.p)) {
            if (i2 != 0) {
                canvasA.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2);
            }
            ThreadLocal threadLocal = androidx.compose.ui.text.android.o.f8340a;
            Object mVar = threadLocal.get();
            if (mVar == null) {
                mVar = new androidx.compose.ui.text.android.m();
                threadLocal.set(mVar);
            }
            androidx.compose.ui.text.android.m mVar2 = (androidx.compose.ui.text.android.m) mVar;
            mVar2.f8327a = canvasA;
            try {
                nVar.f8332f.draw(mVar2);
                mVar2.f8327a = null;
                if (i2 != 0) {
                    canvasA.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (-1.0f) * i2);
                }
            } catch (Throwable th) {
                mVar2.f8327a = null;
                throw th;
            }
        }
        if (nVar.f8330d) {
            canvasA.restore();
        }
    }

    public final void f(androidx.compose.ui.graphics.y yVar, long j2, androidx.compose.ui.graphics.y0 y0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.drawscope.e eVar) {
        androidx.compose.ui.text.platform.f fVar = this.f8301a.f8574g;
        int i2 = fVar.f8583c;
        fVar.d(j2);
        fVar.f(y0Var);
        fVar.g(kVar);
        fVar.e(eVar);
        fVar.b(3);
        e(yVar);
        fVar.b(i2);
    }

    public final void g(androidx.compose.ui.graphics.y yVar, androidx.compose.ui.graphics.w wVar, float f2, androidx.compose.ui.graphics.y0 y0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.drawscope.e eVar) {
        androidx.compose.ui.text.platform.f fVar = this.f8301a.f8574g;
        int i2 = fVar.f8583c;
        float fD = d();
        fVar.c(wVar, (((long) Float.floatToRawIntBits(b())) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32), f2);
        fVar.f(y0Var);
        fVar.g(kVar);
        fVar.e(eVar);
        fVar.b(3);
        e(yVar);
        fVar.b(i2);
    }
}
