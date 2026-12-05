package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.camera.camera2.internal.t2;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static HashSet f15750g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Canvas f15751a;
    public q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y1 f15752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Stack f15753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Stack f15754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Stack f15755f;

    public a2(Canvas canvas) {
        this.f15751a = canvas;
    }

    public static void N(y1 y1Var, boolean z, a1 a1Var) {
        int i2;
        r0 r0Var = y1Var.f15862a;
        float fFloatValue = (z ? r0Var.f15809d : r0Var.f15811f).floatValue();
        if (a1Var instanceof u) {
            i2 = ((u) a1Var).f15833a;
        } else if (!(a1Var instanceof v)) {
            return;
        } else {
            i2 = y1Var.f15862a.n.f15833a;
        }
        int i3 = i(fFloatValue, i2);
        if (z) {
            y1Var.f15864d.setColor(i3);
        } else {
            y1Var.f15865e.setColor(i3);
        }
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, float f7, float f8, k0 k0Var) {
        if (f2 == f7 && f3 == f8) {
            return;
        }
        if (f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f5 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            k0Var.e(f7, f8);
            return;
        }
        float fAbs = Math.abs(f4);
        float fAbs2 = Math.abs(f5);
        double radians = Math.toRadians(((double) f6) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d2 = ((double) (f2 - f7)) / 2.0d;
        double d3 = ((double) (f3 - f8)) / 2.0d;
        double d4 = (dSin * d3) + (dCos * d2);
        double d5 = (dCos * d3) + ((-dSin) * d2);
        double d6 = fAbs * fAbs;
        double d7 = fAbs2 * fAbs2;
        double d8 = d4 * d4;
        double d9 = d5 * d5;
        double d10 = (d9 / d7) + (d8 / d6);
        if (d10 > 0.99999d) {
            double dSqrt = Math.sqrt(d10) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d6 = fAbs * fAbs;
            d7 = fAbs2 * fAbs2;
        }
        double d11 = z == z2 ? -1.0d : 1.0d;
        double d12 = d6 * d7;
        double d13 = d6 * d9;
        double d14 = d7 * d8;
        double d15 = ((d12 - d13) - d14) / (d13 + d14);
        if (d15 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d15 = 0.0d;
        }
        double dSqrt2 = Math.sqrt(d15) * d11;
        double d16 = fAbs;
        double d17 = fAbs2;
        double d18 = ((d16 * d5) / d17) * dSqrt2;
        double d19 = dSqrt2 * (-((d17 * d4) / d16));
        double d20 = ((dCos * d18) - (dSin * d19)) + (((double) (f2 + f7)) / 2.0d);
        double d21 = (dCos * d19) + (dSin * d18) + (((double) (f3 + f8)) / 2.0d);
        double d22 = (d4 - d18) / d16;
        double d23 = (d5 - d19) / d17;
        double d24 = ((-d4) - d18) / d16;
        double d25 = ((-d5) - d19) / d17;
        double d26 = (d23 * d23) + (d22 * d22);
        double dAcos = Math.acos(d22 / Math.sqrt(d26)) * (d23 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d);
        double dSqrt3 = Math.sqrt(((d25 * d25) + (d24 * d24)) * d26);
        double d27 = (d23 * d25) + (d22 * d24);
        double d28 = d27 / dSqrt3;
        double dAcos2 = ((d22 * d25) - (d23 * d24) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d) * (d28 < -1.0d ? 3.141592653589793d : d28 > 1.0d ? 0.0d : Math.acos(d28));
        if (!z2 && dAcos2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dAcos2 -= 6.283185307179586d;
        } else if (z2 && dAcos2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dAcos2 += 6.283185307179586d;
        }
        double d29 = dAcos2 % 6.283185307179586d;
        double d30 = dAcos % 6.283185307179586d;
        int iCeil = (int) Math.ceil((Math.abs(d29) * 2.0d) / 3.141592653589793d);
        double d31 = d29 / ((double) iCeil);
        double d32 = d31 / 2.0d;
        double dSin2 = (Math.sin(d32) * 1.3333333333333333d) / (Math.cos(d32) + 1.0d);
        int i2 = iCeil * 6;
        float[] fArr = new float[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < iCeil) {
            double d33 = d30;
            double d34 = (((double) i3) * d31) + d33;
            double dCos2 = Math.cos(d34);
            double dSin3 = Math.sin(d34);
            int i5 = i3;
            int i6 = i4;
            fArr[i6] = (float) (dCos2 - (dSin2 * dSin3));
            fArr[i4 + 1] = (float) ((dCos2 * dSin2) + dSin3);
            double d35 = d34 + d31;
            double dCos3 = Math.cos(d35);
            double dSin4 = Math.sin(d35);
            fArr[i6 + 2] = (float) ((dSin2 * dSin4) + dCos3);
            fArr[i6 + 3] = (float) (dSin4 - (dSin2 * dCos3));
            fArr[i6 + 4] = (float) dCos3;
            i4 = i6 + 6;
            fArr[i6 + 5] = (float) dSin4;
            i3 = i5 + 1;
            d30 = d33;
            iCeil = iCeil;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f6);
        matrix.postTranslate((float) d20, (float) d21);
        matrix.mapPoints(fArr);
        fArr[i2 - 2] = f7;
        fArr[i2 - 1] = f8;
        for (int i7 = 0; i7 < i2; i7 += 6) {
            k0Var.c(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3], fArr[i7 + 4], fArr[i7 + 5]);
        }
    }

    public static t2 c(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new t2(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r1 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Matrix e(t2 t2Var, t2 t2Var2, p pVar) {
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment;
        int i2;
        float f2;
        float f3;
        Matrix matrix = new Matrix();
        if (pVar != null && (preserveAspectRatio$Alignment = pVar.f15801a) != null) {
            float f4 = t2Var.f1233d / t2Var2.f1233d;
            float f5 = t2Var.f1234e / t2Var2.f1234e;
            float f6 = -t2Var2.b;
            float f7 = -t2Var2.f1232c;
            if (pVar.equals(p.f15799c)) {
                matrix.preTranslate(t2Var.b, t2Var.f1232c);
                matrix.preScale(f4, f5);
                matrix.preTranslate(f6, f7);
                return matrix;
            }
            float fMax = pVar.b == PreserveAspectRatio$Scale.slice ? Math.max(f4, f5) : Math.min(f4, f5);
            float f8 = t2Var.f1233d / fMax;
            float f9 = t2Var.f1234e / fMax;
            int[] iArr = r1.f15819a;
            switch (iArr[preserveAspectRatio$Alignment.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f3 = (t2Var2.f1233d - f8) / 2.0f;
                    break;
                case 4:
                case 5:
                case 6:
                    f3 = t2Var2.f1233d - f8;
                    break;
                default:
                    i2 = iArr[preserveAspectRatio$Alignment.ordinal()];
                    if (i2 == 2) {
                        f2 = (t2Var2.f1234e - f9) / 2.0f;
                        f7 -= f2;
                    } else {
                        if (i2 != 3) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    if (i2 != 7) {
                                    }
                                }
                            }
                            f2 = (t2Var2.f1234e - f9) / 2.0f;
                            f7 -= f2;
                        }
                        f2 = t2Var2.f1234e - f9;
                        f7 -= f2;
                    }
                    matrix.preTranslate(t2Var.b, t2Var.f1232c);
                    matrix.preScale(fMax, fMax);
                    matrix.preTranslate(f6, f7);
                    break;
            }
            f6 -= f3;
            i2 = iArr[preserveAspectRatio$Alignment.ordinal()];
            if (i2 == 2) {
                f2 = (t2Var2.f1234e - f9) / 2.0f;
                f7 -= f2;
            } else {
                if (i2 != 3) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 7) {
                            }
                        }
                    }
                    f2 = (t2Var2.f1234e - f9) / 2.0f;
                    f7 -= f2;
                }
                f2 = t2Var2.f1234e - f9;
                f7 -= f2;
            }
            matrix.preTranslate(t2Var.b, t2Var.f1232c);
            matrix.preScale(fMax, fMax);
            matrix.preTranslate(f6, f7);
        }
        return matrix;
    }

    public static Typeface h(String str, Integer num, SVG$Style$FontStyle sVG$Style$FontStyle) {
        int i2;
        boolean z = sVG$Style$FontStyle == SVG$Style$FontStyle.Italic;
        if (num.intValue() > 500) {
            i2 = z ? 3 : 1;
        } else {
            i2 = z ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i2);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "serif":
                return Typeface.create(Typeface.SERIF, i2);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            default:
                return null;
        }
    }

    public static int i(float f2, int i2) {
        int i3 = 255;
        int iRound = Math.round(((i2 >> 24) & 255) * f2);
        if (iRound < 0) {
            i3 = 0;
        } else if (iRound <= 255) {
            i3 = iRound;
        }
        return (i3 << 24) | (i2 & 16777215);
    }

    public static void o(String str, Object... objArr) {
        LogInstrumentation.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static void q(y yVar, String str) {
        x0 x0VarG = yVar.f15874a.g(str);
        if (x0VarG == null) {
            androidx.compose.ui.unit.a.v("Gradient reference '", str, "' not found", "SVGAndroidRenderer");
            return;
        }
        if (!(x0VarG instanceof y)) {
            o("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (x0VarG == yVar) {
            o("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        y yVar2 = (y) x0VarG;
        if (yVar.f15857i == null) {
            yVar.f15857i = yVar2.f15857i;
        }
        if (yVar.f15858j == null) {
            yVar.f15858j = yVar2.f15858j;
        }
        if (yVar.f15859k == null) {
            yVar.f15859k = yVar2.f15859k;
        }
        if (yVar.f15856h.isEmpty()) {
            yVar.f15856h = yVar2.f15856h;
        }
        try {
            if (yVar instanceof y0) {
                y0 y0Var = (y0) yVar;
                y0 y0Var2 = (y0) x0VarG;
                if (y0Var.f15861m == null) {
                    y0Var.f15861m = y0Var2.f15861m;
                }
                if (y0Var.n == null) {
                    y0Var.n = y0Var2.n;
                }
                if (y0Var.o == null) {
                    y0Var.o = y0Var2.o;
                }
                if (y0Var.p == null) {
                    y0Var.p = y0Var2.p;
                }
            } else {
                r((c1) yVar, (c1) x0VarG);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = yVar2.f15860l;
        if (str2 != null) {
            q(yVar, str2);
        }
    }

    public static void r(c1 c1Var, c1 c1Var2) {
        if (c1Var.f15759m == null) {
            c1Var.f15759m = c1Var2.f15759m;
        }
        if (c1Var.n == null) {
            c1Var.n = c1Var2.n;
        }
        if (c1Var.o == null) {
            c1Var.o = c1Var2.o;
        }
        if (c1Var.p == null) {
            c1Var.p = c1Var2.p;
        }
        if (c1Var.q == null) {
            c1Var.q = c1Var2.q;
        }
    }

    public static void s(l0 l0Var, String str) {
        x0 x0VarG = l0Var.f15874a.g(str);
        if (x0VarG == null) {
            androidx.compose.ui.unit.a.v("Pattern reference '", str, "' not found", "SVGAndroidRenderer");
            return;
        }
        if (!(x0VarG instanceof l0)) {
            o("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (x0VarG == l0Var) {
            o("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        l0 l0Var2 = (l0) x0VarG;
        if (l0Var.p == null) {
            l0Var.p = l0Var2.p;
        }
        if (l0Var.q == null) {
            l0Var.q = l0Var2.q;
        }
        if (l0Var.r == null) {
            l0Var.r = l0Var2.r;
        }
        if (l0Var.s == null) {
            l0Var.s = l0Var2.s;
        }
        if (l0Var.t == null) {
            l0Var.t = l0Var2.t;
        }
        if (l0Var.u == null) {
            l0Var.u = l0Var2.u;
        }
        if (l0Var.v == null) {
            l0Var.v = l0Var2.v;
        }
        if (l0Var.f15834i.isEmpty()) {
            l0Var.f15834i = l0Var2.f15834i;
        }
        if (l0Var.o == null) {
            l0Var.o = l0Var2.o;
        }
        if (l0Var.n == null) {
            l0Var.n = l0Var2.n;
        }
        String str2 = l0Var2.w;
        if (str2 != null) {
            s(l0Var, str2);
        }
    }

    public static boolean w(r0 r0Var, long j2) {
        return (r0Var.f15807a & j2) != 0;
    }

    public static Path z(m0 m0Var) {
        Path path = new Path();
        float[] fArr = m0Var.o;
        path.moveTo(fArr[0], fArr[1]);
        int i2 = 2;
        while (true) {
            float[] fArr2 = m0Var.o;
            if (i2 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i2], fArr2[i2 + 1]);
            i2 += 2;
        }
        if (m0Var instanceof n0) {
            path.close();
        }
        if (m0Var.f15844h == null) {
            m0Var.f15844h = c(path);
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    public final Path A(o0 o0Var) {
        float fD;
        float fE;
        float fMin;
        d0 d0Var;
        float fD2;
        d0 d0Var2;
        float fE2;
        float fD3;
        float fE3;
        float f2;
        float f3;
        Path path;
        d0 d0Var3 = o0Var.s;
        if (d0Var3 == null && o0Var.t == null) {
            fD = 0.0f;
        } else {
            d0 d0Var4 = o0Var.t;
            if (d0Var3 != null) {
                if (d0Var4 == null) {
                    fD = d0Var3.d(this);
                } else {
                    fD = d0Var3.d(this);
                    fE = o0Var.t.e(this);
                }
                fMin = Math.min(fD, o0Var.q.d(this) / 2.0f);
                float fMin2 = Math.min(fE, o0Var.r.e(this) / 2.0f);
                d0Var = o0Var.o;
                if (d0Var != null) {
                    fD2 = d0Var.d(this);
                } else {
                    fD2 = 0.0f;
                }
                d0Var2 = o0Var.p;
                if (d0Var2 != null) {
                    fE2 = d0Var2.e(this);
                } else {
                    fE2 = 0.0f;
                }
                fD3 = o0Var.q.d(this);
                fE3 = o0Var.r.e(this);
                if (o0Var.f15844h == null) {
                    o0Var.f15844h = new t2(fD2, fE2, fD3, fE3);
                }
                f2 = fD3 + fD2;
                f3 = fE2 + fE3;
                path = new Path();
                if (fMin != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fMin2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    path.moveTo(fD2, fE2);
                    path.lineTo(f2, fE2);
                    path.lineTo(f2, f3);
                    path.lineTo(fD2, f3);
                    path.lineTo(fD2, fE2);
                } else {
                    float f4 = fMin * 0.5522848f;
                    float f5 = 0.5522848f * fMin2;
                    float f6 = fE2 + fMin2;
                    path.moveTo(fD2, f6);
                    float f7 = f6 - f5;
                    float f8 = fD2 + fMin;
                    float f9 = f8 - f4;
                    path.cubicTo(fD2, f7, f9, fE2, f8, fE2);
                    float f10 = f2 - fMin;
                    path.lineTo(f10, fE2);
                    float f11 = f10 + f4;
                    path.cubicTo(f11, fE2, f2, f7, f2, f6);
                    float f12 = f3 - fMin2;
                    path.lineTo(f2, f12);
                    float f13 = f12 + f5;
                    path.cubicTo(f2, f13, f11, f3, f10, f3);
                    path.lineTo(f8, f3);
                    float f14 = fD2;
                    path.cubicTo(f9, f3, f14, f13, fD2, f12);
                    path.lineTo(f14, f6);
                }
                path.close();
                return path;
            }
            fD = d0Var4.e(this);
        }
        fE = fD;
        fMin = Math.min(fD, o0Var.q.d(this) / 2.0f);
        float fMin3 = Math.min(fE, o0Var.r.e(this) / 2.0f);
        d0Var = o0Var.o;
        if (d0Var != null) {
            fD2 = d0Var.d(this);
        } else {
            fD2 = 0.0f;
        }
        d0Var2 = o0Var.p;
        if (d0Var2 != null) {
            fE2 = d0Var2.e(this);
        } else {
            fE2 = 0.0f;
        }
        fD3 = o0Var.q.d(this);
        fE3 = o0Var.r.e(this);
        if (o0Var.f15844h == null) {
            o0Var.f15844h = new t2(fD2, fE2, fD3, fE3);
        }
        f2 = fD3 + fD2;
        f3 = fE2 + fE3;
        path = new Path();
        if (fMin != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            path.moveTo(fD2, fE2);
            path.lineTo(f2, fE2);
            path.lineTo(f2, f3);
            path.lineTo(fD2, f3);
            path.lineTo(fD2, fE2);
        } else {
            path.moveTo(fD2, fE2);
            path.lineTo(f2, fE2);
            path.lineTo(f2, f3);
            path.lineTo(fD2, f3);
            path.lineTo(fD2, fE2);
        }
        path.close();
        return path;
    }

    public final t2 B(d0 d0Var, d0 d0Var2, d0 d0Var3, d0 d0Var4) {
        float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fD = d0Var != null ? d0Var.d(this) : 0.0f;
        if (d0Var2 != null) {
            fE = d0Var2.e(this);
        }
        y1 y1Var = this.f15752c;
        t2 t2Var = y1Var.f15867g;
        if (t2Var == null) {
            t2Var = y1Var.f15866f;
        }
        return new t2(fD, fE, d0Var3 != null ? d0Var3.d(this) : t2Var.f1233d, d0Var4 != null ? d0Var4.e(this) : t2Var.f1234e);
    }

    public final Path C(w0 w0Var, boolean z) {
        Path pathZ;
        Path pathB;
        this.f15753d.push(this.f15752c);
        y1 y1Var = new y1(this.f15752c);
        this.f15752c = y1Var;
        T(y1Var, w0Var);
        if (!k() || !V()) {
            this.f15752c = (y1) this.f15753d.pop();
            return null;
        }
        if (w0Var instanceof o1) {
            if (!z) {
                o("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            o1 o1Var = (o1) w0Var;
            x0 x0VarG = w0Var.f15874a.g(o1Var.o);
            if (x0VarG == null) {
                o("Use reference '%s' not found", o1Var.o);
                this.f15752c = (y1) this.f15753d.pop();
                return null;
            }
            if (!(x0VarG instanceof w0)) {
                this.f15752c = (y1) this.f15753d.pop();
                return null;
            }
            pathZ = C((w0) x0VarG, false);
            if (pathZ != null) {
                if (o1Var.f15844h == null) {
                    o1Var.f15844h = c(pathZ);
                }
                Matrix matrix = o1Var.n;
                if (matrix != null) {
                    pathZ.transform(matrix);
                }
                if (this.f15752c.f15862a.E != null && (pathB = b(w0Var, w0Var.f15844h)) != null) {
                    pathZ.op(pathB, Path.Op.INTERSECT);
                }
                this.f15752c = (y1) this.f15753d.pop();
                return pathZ;
            }
            return null;
        }
        if (w0Var instanceof z) {
            z zVar = (z) w0Var;
            if (w0Var instanceof j0) {
                pathZ = (Path) new u1(((j0) w0Var).o).f15840c;
                if (w0Var.f15844h == null) {
                    w0Var.f15844h = c(pathZ);
                }
            } else if (w0Var instanceof o0) {
                pathZ = A((o0) w0Var);
            } else if (w0Var instanceof s) {
                pathZ = x((s) w0Var);
            } else if (w0Var instanceof x) {
                pathZ = y((x) w0Var);
            } else {
                pathZ = w0Var instanceof m0 ? z((m0) w0Var) : null;
            }
            if (pathZ != null) {
                if (zVar.f15844h == null) {
                    zVar.f15844h = c(pathZ);
                }
                Matrix matrix2 = zVar.n;
                if (matrix2 != null) {
                    pathZ.transform(matrix2);
                }
                SVG$Style$FillRule sVG$Style$FillRule = this.f15752c.f15862a.F;
                pathZ.setFillType((sVG$Style$FillRule == null || sVG$Style$FillRule != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
            }
            return null;
        }
        if (!(w0Var instanceof i1)) {
            o("Invalid %s element found in clipPath definition", w0Var.o());
            return null;
        }
        i1 i1Var = (i1) w0Var;
        ArrayList arrayList = i1Var.n;
        float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fD = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((d0) i1Var.n.get(0)).d(this);
        ArrayList arrayList2 = i1Var.o;
        float fE2 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((d0) i1Var.o.get(0)).e(this);
        ArrayList arrayList3 = i1Var.p;
        float fD2 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((d0) i1Var.p.get(0)).d(this);
        ArrayList arrayList4 = i1Var.q;
        if (arrayList4 != null && arrayList4.size() != 0) {
            fE = ((d0) i1Var.q.get(0)).e(this);
        }
        if (this.f15752c.f15862a.u != SVG$Style$TextAnchor.Start) {
            float fD3 = d(i1Var);
            if (this.f15752c.f15862a.u == SVG$Style$TextAnchor.Middle) {
                fD3 /= 2.0f;
            }
            fD -= fD3;
        }
        if (i1Var.f15844h == null) {
            x1 x1Var = new x1(this, fD, fE2);
            n(i1Var, x1Var);
            Object obj = x1Var.f15855e;
            RectF rectF = (RectF) obj;
            i1Var.f15844h = new t2(rectF.left, rectF.top, rectF.width(), ((RectF) obj).height());
        }
        Path path = new Path();
        n(i1Var, new x1(this, fD + fD2, fE2 + fE, path));
        Matrix matrix3 = i1Var.r;
        if (matrix3 != null) {
            path.transform(matrix3);
        }
        SVG$Style$FillRule sVG$Style$FillRule2 = this.f15752c.f15862a.F;
        path.setFillType((sVG$Style$FillRule2 == null || sVG$Style$FillRule2 != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
        pathZ = path;
        if (this.f15752c.f15862a.E != null) {
            pathZ.op(pathB, Path.Op.INTERSECT);
        }
        this.f15752c = (y1) this.f15753d.pop();
        return pathZ;
    }

    public final void D(t2 t2Var) {
        if (this.f15752c.f15862a.G != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            Canvas canvas = this.f15751a;
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2127f, 0.7151f, 0.0722f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO})));
            canvas.saveLayer(null, paint2, 31);
            g0 g0Var = (g0) this.b.g(this.f15752c.f15862a.G);
            L(g0Var, t2Var);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint3, 31);
            L(g0Var, t2Var);
            canvas.restore();
            canvas.restore();
        }
        O();
    }

    public final boolean E() {
        x0 x0VarG;
        int i2 = 0;
        if (this.f15752c.f15862a.f15818m.floatValue() >= 1.0f && this.f15752c.f15862a.G == null) {
            return false;
        }
        int iFloatValue = (int) (this.f15752c.f15862a.f15818m.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i2 = 255;
            if (iFloatValue <= 255) {
                i2 = iFloatValue;
            }
        }
        this.f15751a.saveLayerAlpha(null, i2, 31);
        this.f15753d.push(this.f15752c);
        y1 y1Var = new y1(this.f15752c);
        this.f15752c = y1Var;
        String str = y1Var.f15862a.G;
        if (str != null && ((x0VarG = this.b.g(str)) == null || !(x0VarG instanceof g0))) {
            o("Mask reference '%s' not found", this.f15752c.f15862a.G);
            this.f15752c.f15862a.G = null;
        }
        return true;
    }

    public final void F(s0 s0Var, t2 t2Var, t2 t2Var2, p pVar) {
        if (t2Var.f1233d == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || t2Var.f1234e == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        if (pVar == null && (pVar = s0Var.n) == null) {
            pVar = p.f15800d;
        }
        T(this.f15752c, s0Var);
        if (k()) {
            y1 y1Var = this.f15752c;
            y1Var.f15866f = t2Var;
            if (!y1Var.f15862a.v.booleanValue()) {
                t2 t2Var3 = this.f15752c.f15866f;
                M(t2Var3.b, t2Var3.f1232c, t2Var3.f1233d, t2Var3.f1234e);
            }
            f(s0Var, this.f15752c.f15866f);
            y1 y1Var2 = this.f15752c;
            Canvas canvas = this.f15751a;
            if (t2Var2 != null) {
                canvas.concat(e(y1Var2.f15866f, t2Var2, pVar));
                this.f15752c.f15867g = s0Var.o;
            } else {
                t2 t2Var4 = y1Var2.f15866f;
                canvas.translate(t2Var4.b, t2Var4.f1232c);
            }
            boolean zE = E();
            U();
            H(s0Var, true);
            if (zE) {
                D(s0Var.f15844h);
            }
            R(s0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(z0 z0Var) {
        d0 d0Var;
        String str;
        int iIndexOf;
        Set setA;
        d0 d0Var2;
        Boolean bool;
        if (z0Var instanceof h0) {
            return;
        }
        P();
        if ((z0Var instanceof x0) && (bool = ((x0) z0Var).f15848d) != null) {
            this.f15752c.f15868h = bool.booleanValue();
        }
        if (z0Var instanceof s0) {
            s0 s0Var = (s0) z0Var;
            F(s0Var, B(s0Var.p, s0Var.q, s0Var.r, s0Var.s), s0Var.o, s0Var.n);
        } else {
            boolean z = z0Var instanceof o1;
            Bitmap bitmapDecodeByteArray = null;
            float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (z) {
                o1 o1Var = (o1) z0Var;
                Canvas canvas = this.f15751a;
                d0 d0Var3 = o1Var.r;
                if ((d0Var3 == null || !d0Var3.g()) && ((d0Var2 = o1Var.s) == null || !d0Var2.g())) {
                    T(this.f15752c, o1Var);
                    if (k()) {
                        z0 z0VarG = o1Var.f15874a.g(o1Var.o);
                        if (z0VarG == null) {
                            o("Use reference '%s' not found", o1Var.o);
                        } else {
                            Matrix matrix = o1Var.n;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            d0 d0Var4 = o1Var.p;
                            float fD = d0Var4 != null ? d0Var4.d(this) : 0.0f;
                            d0 d0Var5 = o1Var.q;
                            canvas.translate(fD, d0Var5 != null ? d0Var5.e(this) : 0.0f);
                            f(o1Var, o1Var.f15844h);
                            boolean zE = E();
                            this.f15754e.push(o1Var);
                            this.f15755f.push(this.f15751a.getMatrix());
                            if (z0VarG instanceof s0) {
                                s0 s0Var2 = (s0) z0VarG;
                                t2 t2VarB = B(null, null, o1Var.r, o1Var.s);
                                P();
                                F(s0Var2, t2VarB, s0Var2.o, s0Var2.n);
                                O();
                            } else if (z0VarG instanceof f1) {
                                d0 d0Var6 = o1Var.r;
                                if (d0Var6 == null) {
                                    d0Var6 = new d0(100.0f, SVG$Unit.percent);
                                }
                                d0 d0Var7 = o1Var.s;
                                if (d0Var7 == null) {
                                    d0Var7 = new d0(100.0f, SVG$Unit.percent);
                                }
                                t2 t2VarB2 = B(null, null, d0Var6, d0Var7);
                                P();
                                f1 f1Var = (f1) z0VarG;
                                if (t2VarB2.f1233d != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && t2VarB2.f1234e != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    p pVar = f1Var.n;
                                    if (pVar == null) {
                                        pVar = p.f15800d;
                                    }
                                    T(this.f15752c, f1Var);
                                    y1 y1Var = this.f15752c;
                                    y1Var.f15866f = t2VarB2;
                                    if (!y1Var.f15862a.v.booleanValue()) {
                                        t2 t2Var = this.f15752c.f15866f;
                                        M(t2Var.b, t2Var.f1232c, t2Var.f1233d, t2Var.f1234e);
                                    }
                                    t2 t2Var2 = f1Var.o;
                                    y1 y1Var2 = this.f15752c;
                                    if (t2Var2 != null) {
                                        canvas.concat(e(y1Var2.f15866f, t2Var2, pVar));
                                        this.f15752c.f15867g = f1Var.o;
                                    } else {
                                        t2 t2Var3 = y1Var2.f15866f;
                                        canvas.translate(t2Var3.b, t2Var3.f1232c);
                                    }
                                    boolean zE2 = E();
                                    H(f1Var, true);
                                    if (zE2) {
                                        D(f1Var.f15844h);
                                    }
                                    R(f1Var);
                                }
                                O();
                            } else {
                                G(z0VarG);
                            }
                            this.f15754e.pop();
                            this.f15755f.pop();
                            if (zE) {
                                D(o1Var.f15844h);
                            }
                            R(o1Var);
                        }
                    }
                }
            } else if (z0Var instanceof e1) {
                e1 e1Var = (e1) z0Var;
                T(this.f15752c, e1Var);
                if (k()) {
                    Matrix matrix2 = e1Var.n;
                    if (matrix2 != null) {
                        this.f15751a.concat(matrix2);
                    }
                    f(e1Var, e1Var.f15844h);
                    boolean zE3 = E();
                    String language = Locale.getDefault().getLanguage();
                    for (z0 z0Var2 : e1Var.f15834i) {
                        if (z0Var2 instanceof t0) {
                            t0 t0Var = (t0) z0Var2;
                            if (t0Var.b() == null && ((setA = t0Var.a()) == null || (!setA.isEmpty() && setA.contains(language)))) {
                                Set setF = t0Var.f();
                                if (setF != null) {
                                    if (f15750g == null) {
                                        synchronized (a2.class) {
                                            HashSet hashSet = new HashSet();
                                            f15750g = hashSet;
                                            hashSet.add("Structure");
                                            f15750g.add("BasicStructure");
                                            f15750g.add("ConditionalProcessing");
                                            f15750g.add("Image");
                                            f15750g.add("Style");
                                            f15750g.add("ViewportAttribute");
                                            f15750g.add("Shape");
                                            f15750g.add("BasicText");
                                            f15750g.add("PaintAttribute");
                                            f15750g.add("BasicPaintAttribute");
                                            f15750g.add("OpacityAttribute");
                                            f15750g.add("BasicGraphicsAttribute");
                                            f15750g.add("Marker");
                                            f15750g.add("Gradient");
                                            f15750g.add("Pattern");
                                            f15750g.add("Clip");
                                            f15750g.add("BasicClip");
                                            f15750g.add("Mask");
                                            f15750g.add("View");
                                        }
                                    }
                                    if (setF.isEmpty() || !f15750g.containsAll(setF)) {
                                    }
                                }
                                Set setM = t0Var.m();
                                if (setM == null) {
                                    Set setN = t0Var.n();
                                    if (setN == null) {
                                        G(z0Var2);
                                        break;
                                    }
                                    setN.isEmpty();
                                } else {
                                    setM.isEmpty();
                                }
                            }
                        }
                    }
                    if (zE3) {
                        D(e1Var.f15844h);
                    }
                    R(e1Var);
                }
            } else if (z0Var instanceof a0) {
                a0 a0Var = (a0) z0Var;
                T(this.f15752c, a0Var);
                if (k()) {
                    Matrix matrix3 = a0Var.n;
                    if (matrix3 != null) {
                        this.f15751a.concat(matrix3);
                    }
                    f(a0Var, a0Var.f15844h);
                    boolean zE4 = E();
                    H(a0Var, true);
                    if (zE4) {
                        D(a0Var.f15844h);
                    }
                    R(a0Var);
                }
            } else if (z0Var instanceof c0) {
                c0 c0Var = (c0) z0Var;
                Canvas canvas2 = this.f15751a;
                d0 d0Var8 = c0Var.r;
                if (d0Var8 != null && !d0Var8.g() && (d0Var = c0Var.s) != null && !d0Var.g() && (str = c0Var.o) != null) {
                    p pVar2 = c0Var.n;
                    if (pVar2 == null) {
                        pVar2 = p.f15800d;
                    }
                    if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                        try {
                            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                            bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                        } catch (Exception e2) {
                            LogInstrumentation.e("SVGAndroidRenderer", "Could not decode bad Data URL", e2);
                        }
                    }
                    if (bitmapDecodeByteArray != null) {
                        t2 t2Var4 = new t2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                        T(this.f15752c, c0Var);
                        if (k() && V()) {
                            Matrix matrix4 = c0Var.t;
                            if (matrix4 != null) {
                                canvas2.concat(matrix4);
                            }
                            d0 d0Var9 = c0Var.p;
                            float fD2 = d0Var9 != null ? d0Var9.d(this) : 0.0f;
                            d0 d0Var10 = c0Var.q;
                            float fE2 = d0Var10 != null ? d0Var10.e(this) : 0.0f;
                            float fD3 = c0Var.r.d(this);
                            float fD4 = c0Var.s.d(this);
                            y1 y1Var3 = this.f15752c;
                            y1Var3.f15866f = new t2(fD2, fE2, fD3, fD4);
                            if (!y1Var3.f15862a.v.booleanValue()) {
                                t2 t2Var5 = this.f15752c.f15866f;
                                M(t2Var5.b, t2Var5.f1232c, t2Var5.f1233d, t2Var5.f1234e);
                            }
                            c0Var.f15844h = this.f15752c.f15866f;
                            R(c0Var);
                            f(c0Var, c0Var.f15844h);
                            boolean zE5 = E();
                            U();
                            canvas2.save();
                            canvas2.concat(e(this.f15752c.f15866f, t2Var4, pVar2));
                            canvas2.drawBitmap(bitmapDecodeByteArray, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Paint(this.f15752c.f15862a.M != SVG$Style$RenderQuality.optimizeSpeed ? 2 : 0));
                            canvas2.restore();
                            if (zE5) {
                                D(c0Var.f15844h);
                            }
                        }
                    }
                }
            } else if (z0Var instanceof j0) {
                j0 j0Var = (j0) z0Var;
                if (j0Var.o != null) {
                    T(this.f15752c, j0Var);
                    if (k() && V()) {
                        y1 y1Var4 = this.f15752c;
                        if (y1Var4.f15863c || y1Var4.b) {
                            Matrix matrix5 = j0Var.n;
                            if (matrix5 != null) {
                                this.f15751a.concat(matrix5);
                            }
                            Path path = (Path) new u1(j0Var.o).f15840c;
                            if (j0Var.f15844h == null) {
                                j0Var.f15844h = c(path);
                            }
                            R(j0Var);
                            g(j0Var);
                            f(j0Var, j0Var.f15844h);
                            boolean zE6 = E();
                            y1 y1Var5 = this.f15752c;
                            if (y1Var5.b) {
                                SVG$Style$FillRule sVG$Style$FillRule = y1Var5.f15862a.f15808c;
                                path.setFillType((sVG$Style$FillRule == null || sVG$Style$FillRule != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                l(j0Var, path);
                            }
                            if (this.f15752c.f15863c) {
                                m(path);
                            }
                            K(j0Var);
                            if (zE6) {
                                D(j0Var.f15844h);
                            }
                        }
                    }
                }
            } else if (z0Var instanceof o0) {
                o0 o0Var = (o0) z0Var;
                d0 d0Var11 = o0Var.q;
                if (d0Var11 != null && o0Var.r != null && !d0Var11.g() && !o0Var.r.g()) {
                    T(this.f15752c, o0Var);
                    if (k() && V()) {
                        Matrix matrix6 = o0Var.n;
                        if (matrix6 != null) {
                            this.f15751a.concat(matrix6);
                        }
                        Path pathA = A(o0Var);
                        R(o0Var);
                        g(o0Var);
                        f(o0Var, o0Var.f15844h);
                        boolean zE7 = E();
                        if (this.f15752c.b) {
                            l(o0Var, pathA);
                        }
                        if (this.f15752c.f15863c) {
                            m(pathA);
                        }
                        if (zE7) {
                            D(o0Var.f15844h);
                        }
                    }
                }
            } else if (z0Var instanceof s) {
                s sVar = (s) z0Var;
                d0 d0Var12 = sVar.q;
                if (d0Var12 != null && !d0Var12.g()) {
                    T(this.f15752c, sVar);
                    if (k() && V()) {
                        Matrix matrix7 = sVar.n;
                        if (matrix7 != null) {
                            this.f15751a.concat(matrix7);
                        }
                        Path pathX = x(sVar);
                        R(sVar);
                        g(sVar);
                        f(sVar, sVar.f15844h);
                        boolean zE8 = E();
                        if (this.f15752c.b) {
                            l(sVar, pathX);
                        }
                        if (this.f15752c.f15863c) {
                            m(pathX);
                        }
                        if (zE8) {
                            D(sVar.f15844h);
                        }
                    }
                }
            } else if (z0Var instanceof x) {
                x xVar = (x) z0Var;
                d0 d0Var13 = xVar.q;
                if (d0Var13 != null && xVar.r != null && !d0Var13.g() && !xVar.r.g()) {
                    T(this.f15752c, xVar);
                    if (k() && V()) {
                        Matrix matrix8 = xVar.n;
                        if (matrix8 != null) {
                            this.f15751a.concat(matrix8);
                        }
                        Path pathY = y(xVar);
                        R(xVar);
                        g(xVar);
                        f(xVar, xVar.f15844h);
                        boolean zE9 = E();
                        if (this.f15752c.b) {
                            l(xVar, pathY);
                        }
                        if (this.f15752c.f15863c) {
                            m(pathY);
                        }
                        if (zE9) {
                            D(xVar.f15844h);
                        }
                    }
                }
            } else if (z0Var instanceof e0) {
                e0 e0Var = (e0) z0Var;
                T(this.f15752c, e0Var);
                if (k() && V() && this.f15752c.f15863c) {
                    Matrix matrix9 = e0Var.n;
                    if (matrix9 != null) {
                        this.f15751a.concat(matrix9);
                    }
                    d0 d0Var14 = e0Var.o;
                    float fD5 = d0Var14 == null ? 0.0f : d0Var14.d(this);
                    d0 d0Var15 = e0Var.p;
                    float fE3 = d0Var15 == null ? 0.0f : d0Var15.e(this);
                    d0 d0Var16 = e0Var.q;
                    float fD6 = d0Var16 == null ? 0.0f : d0Var16.d(this);
                    d0 d0Var17 = e0Var.r;
                    if (d0Var17 != null) {
                        fE = d0Var17.e(this);
                    }
                    if (e0Var.f15844h == null) {
                        e0Var.f15844h = new t2(Math.min(fD5, fD6), Math.min(fE3, fE), Math.abs(fD6 - fD5), Math.abs(fE - fE3));
                    }
                    Path path2 = new Path();
                    path2.moveTo(fD5, fE3);
                    path2.lineTo(fD6, fE);
                    R(e0Var);
                    g(e0Var);
                    f(e0Var, e0Var.f15844h);
                    boolean zE10 = E();
                    m(path2);
                    K(e0Var);
                    if (zE10) {
                        D(e0Var.f15844h);
                    }
                }
            } else if (z0Var instanceof n0) {
                n0 n0Var = (n0) z0Var;
                T(this.f15752c, n0Var);
                if (k() && V()) {
                    y1 y1Var6 = this.f15752c;
                    if (y1Var6.f15863c || y1Var6.b) {
                        Matrix matrix10 = n0Var.n;
                        if (matrix10 != null) {
                            this.f15751a.concat(matrix10);
                        }
                        if (n0Var.o.length >= 2) {
                            Path pathZ = z(n0Var);
                            R(n0Var);
                            g(n0Var);
                            f(n0Var, n0Var.f15844h);
                            boolean zE11 = E();
                            if (this.f15752c.b) {
                                l(n0Var, pathZ);
                            }
                            if (this.f15752c.f15863c) {
                                m(pathZ);
                            }
                            K(n0Var);
                            if (zE11) {
                                D(n0Var.f15844h);
                            }
                        }
                    }
                }
            } else if (z0Var instanceof m0) {
                m0 m0Var = (m0) z0Var;
                T(this.f15752c, m0Var);
                if (k() && V()) {
                    y1 y1Var7 = this.f15752c;
                    if (y1Var7.f15863c || y1Var7.b) {
                        Matrix matrix11 = m0Var.n;
                        if (matrix11 != null) {
                            this.f15751a.concat(matrix11);
                        }
                        if (m0Var.o.length >= 2) {
                            Path pathZ2 = z(m0Var);
                            R(m0Var);
                            SVG$Style$FillRule sVG$Style$FillRule2 = this.f15752c.f15862a.f15808c;
                            pathZ2.setFillType((sVG$Style$FillRule2 == null || sVG$Style$FillRule2 != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            g(m0Var);
                            f(m0Var, m0Var.f15844h);
                            boolean zE12 = E();
                            if (this.f15752c.b) {
                                l(m0Var, pathZ2);
                            }
                            if (this.f15752c.f15863c) {
                                m(pathZ2);
                            }
                            K(m0Var);
                            if (zE12) {
                                D(m0Var.f15844h);
                            }
                        }
                    }
                }
            } else if (z0Var instanceof i1) {
                i1 i1Var = (i1) z0Var;
                T(this.f15752c, i1Var);
                if (k()) {
                    Matrix matrix12 = i1Var.r;
                    if (matrix12 != null) {
                        this.f15751a.concat(matrix12);
                    }
                    ArrayList arrayList = i1Var.n;
                    float fD7 = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((d0) i1Var.n.get(0)).d(this);
                    ArrayList arrayList2 = i1Var.o;
                    float fE4 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((d0) i1Var.o.get(0)).e(this);
                    ArrayList arrayList3 = i1Var.p;
                    float fD8 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((d0) i1Var.p.get(0)).d(this);
                    ArrayList arrayList4 = i1Var.q;
                    if (arrayList4 != null && arrayList4.size() != 0) {
                        fE = ((d0) i1Var.q.get(0)).e(this);
                    }
                    SVG$Style$TextAnchor sVG$Style$TextAnchorV = v();
                    if (sVG$Style$TextAnchorV != SVG$Style$TextAnchor.Start) {
                        float fD9 = d(i1Var);
                        if (sVG$Style$TextAnchorV == SVG$Style$TextAnchor.Middle) {
                            fD9 /= 2.0f;
                        }
                        fD7 -= fD9;
                    }
                    if (i1Var.f15844h == null) {
                        x1 x1Var = new x1(this, fD7, fE4);
                        n(i1Var, x1Var);
                        RectF rectF = (RectF) x1Var.f15855e;
                        i1Var.f15844h = new t2(rectF.left, rectF.top, rectF.width(), ((RectF) x1Var.f15855e).height());
                    }
                    R(i1Var);
                    g(i1Var);
                    f(i1Var, i1Var.f15844h);
                    boolean zE13 = E();
                    n(i1Var, new w1(this, fD7 + fD8, fE4 + fE));
                    if (zE13) {
                        D(i1Var.f15844h);
                    }
                }
            }
        }
        O();
    }

    public final void H(u0 u0Var, boolean z) {
        if (z) {
            this.f15754e.push(u0Var);
            this.f15755f.push(this.f15751a.getMatrix());
        }
        Iterator it = u0Var.f15834i.iterator();
        while (it.hasNext()) {
            G((z0) it.next());
        }
        if (z) {
            this.f15754e.pop();
            this.f15755f.pop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    public final void I(q1 q1Var, q qVar) {
        boolean z;
        boolean z2;
        com.airbnb.lottie.animation.content.c cVar = q1Var.b;
        this.b = q1Var;
        s0 s0Var = q1Var.f15804a;
        if (s0Var == null) {
            LogInstrumentation.w("SVGAndroidRenderer", "Nothing to render. Document is empty.");
            return;
        }
        t2 t2Var = s0Var.o;
        p pVar = s0Var.n;
        com.airbnb.lottie.animation.content.c cVar2 = qVar.f15802a;
        if (cVar2 == null) {
            z = false;
        } else {
            ArrayList arrayList = cVar2.b;
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            cVar.c(qVar.f15802a);
        }
        this.f15752c = new y1();
        this.f15753d = new Stack();
        S(this.f15752c, r0.a());
        y1 y1Var = this.f15752c;
        y1Var.f15866f = null;
        y1Var.f15868h = false;
        this.f15753d.push(new y1(y1Var));
        this.f15755f = new Stack();
        this.f15754e = new Stack();
        Boolean bool = s0Var.f15848d;
        if (bool != null) {
            this.f15752c.f15868h = bool.booleanValue();
        }
        P();
        t2 t2Var2 = new t2(qVar.b);
        d0 d0Var = s0Var.r;
        if (d0Var != null) {
            t2Var2.f1233d = d0Var.b(this, t2Var2.f1233d);
        }
        d0 d0Var2 = s0Var.s;
        if (d0Var2 != null) {
            t2Var2.f1234e = d0Var2.b(this, t2Var2.f1234e);
        }
        F(s0Var, t2Var2, t2Var, pVar);
        O();
        com.airbnb.lottie.animation.content.c cVar3 = qVar.f15802a;
        if (cVar3 != null) {
            ArrayList arrayList2 = cVar3.b;
            z2 = (arrayList2 != null ? arrayList2.size() : 0) > 0;
        }
        if (z2) {
            CSSParser$Source cSSParser$Source = CSSParser$Source.RenderOptions;
            ArrayList arrayList3 = cVar.b;
            if (arrayList3 == null) {
                return;
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (((j) it.next()).f15780c == cSSParser$Source) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
    
        if (r8 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(f0 f0Var, t1 t1Var) {
        float fFloatValue;
        float f2;
        float f3;
        float f4;
        P();
        Float f5 = f0Var.u;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f5 == null) {
            fFloatValue = 0.0f;
        } else if (Float.isNaN(f5.floatValue())) {
            float f7 = t1Var.f15829c;
            if (f7 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && t1Var.f15830d == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = (float) Math.toDegrees(Math.atan2(t1Var.f15830d, f7));
            }
        } else {
            fFloatValue = f0Var.u.floatValue();
        }
        float fC = f0Var.p ? 1.0f : this.f15752c.f15862a.f15812g.c();
        this.f15752c = t(f0Var);
        Matrix matrix = new Matrix();
        matrix.preTranslate(t1Var.f15828a, t1Var.b);
        matrix.preRotate(fFloatValue);
        matrix.preScale(fC, fC);
        d0 d0Var = f0Var.q;
        float fD = d0Var != null ? d0Var.d(this) : 0.0f;
        d0 d0Var2 = f0Var.r;
        float fE = d0Var2 != null ? d0Var2.e(this) : 0.0f;
        d0 d0Var3 = f0Var.s;
        float fD2 = d0Var3 != null ? d0Var3.d(this) : 3.0f;
        d0 d0Var4 = f0Var.t;
        float fE2 = d0Var4 != null ? d0Var4.e(this) : 3.0f;
        t2 t2Var = f0Var.o;
        Canvas canvas = this.f15751a;
        if (t2Var != null) {
            float fMax = fD2 / t2Var.f1233d;
            float f8 = fE2 / t2Var.f1234e;
            p pVar = f0Var.n;
            if (pVar == null) {
                pVar = p.f15800d;
            }
            boolean zEquals = pVar.equals(p.f15799c);
            PreserveAspectRatio$Alignment preserveAspectRatio$Alignment = pVar.f15801a;
            if (!zEquals) {
                fMax = pVar.b == PreserveAspectRatio$Scale.slice ? Math.max(fMax, f8) : Math.min(fMax, f8);
                f8 = fMax;
            }
            matrix.preTranslate((-fD) * fMax, (-fE) * f8);
            canvas.concat(matrix);
            t2 t2Var2 = f0Var.o;
            float f9 = t2Var2.f1233d * fMax;
            float f10 = t2Var2.f1234e * f8;
            int[] iArr = r1.f15819a;
            switch (iArr[preserveAspectRatio$Alignment.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f2 = (fD2 - f9) / 2.0f;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f2;
                    break;
                case 4:
                case 5:
                case 6:
                    f2 = fD2 - f9;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f2;
                    break;
                default:
                    f3 = 0.0f;
                    break;
            }
            int i2 = iArr[preserveAspectRatio$Alignment.ordinal()];
            if (i2 == 2) {
                f4 = (fE2 - f10) / 2.0f;
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f4;
            } else {
                if (i2 != 3) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 7) {
                            }
                        }
                    }
                    f4 = (fE2 - f10) / 2.0f;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f4;
                }
                f4 = fE2 - f10;
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f4;
            }
            if (!this.f15752c.f15862a.v.booleanValue()) {
                M(f3, f6, fD2, fE2);
            }
            matrix.reset();
            matrix.preScale(fMax, f8);
            canvas.concat(matrix);
        } else {
            matrix.preTranslate(-fD, -fE);
            canvas.concat(matrix);
            if (!this.f15752c.f15862a.v.booleanValue()) {
                M(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD2, fE2);
            }
        }
        boolean zE = E();
        H(f0Var, false);
        if (zE) {
            D(f0Var.f15844h);
        }
        O();
    }

    public final void K(z zVar) {
        f0 f0Var;
        f0 f0Var2;
        f0 f0Var3;
        int i2;
        float f2;
        float f3;
        float f4;
        ArrayList arrayList;
        int size;
        r0 r0Var = this.f15752c.f15862a;
        String str = r0Var.x;
        if (str == null && r0Var.y == null && r0Var.z == null) {
            return;
        }
        if (str == null) {
            f0Var = null;
        } else {
            x0 x0VarG = zVar.f15874a.g(str);
            if (x0VarG != null) {
                f0Var = (f0) x0VarG;
            } else {
                o("Marker reference '%s' not found", this.f15752c.f15862a.x);
                f0Var = null;
            }
        }
        String str2 = this.f15752c.f15862a.y;
        if (str2 == null) {
            f0Var2 = null;
        } else {
            x0 x0VarG2 = zVar.f15874a.g(str2);
            if (x0VarG2 != null) {
                f0Var2 = (f0) x0VarG2;
            } else {
                o("Marker reference '%s' not found", this.f15752c.f15862a.y);
                f0Var2 = null;
            }
        }
        String str3 = this.f15752c.f15862a.z;
        if (str3 == null) {
            f0Var3 = null;
        } else {
            x0 x0VarG3 = zVar.f15874a.g(str3);
            if (x0VarG3 != null) {
                f0Var3 = (f0) x0VarG3;
            } else {
                o("Marker reference '%s' not found", this.f15752c.f15862a.z);
                f0Var3 = null;
            }
        }
        boolean z = zVar instanceof j0;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            arrayList = new s1(this, ((j0) zVar).o).f15821a;
            f3 = 0.0f;
            i2 = 1;
        } else if (zVar instanceof e0) {
            e0 e0Var = (e0) zVar;
            d0 d0Var = e0Var.o;
            float fD = d0Var != null ? d0Var.d(this) : 0.0f;
            d0 d0Var2 = e0Var.p;
            float fE = d0Var2 != null ? d0Var2.e(this) : 0.0f;
            d0 d0Var3 = e0Var.q;
            float fD2 = d0Var3 != null ? d0Var3.d(this) : 0.0f;
            d0 d0Var4 = e0Var.r;
            float fE2 = d0Var4 != null ? d0Var4.e(this) : 0.0f;
            ArrayList arrayList2 = new ArrayList(2);
            float f6 = fD2 - fD;
            i2 = 1;
            float f7 = fE2 - fE;
            arrayList2.add(new t1(fD, fE, f6, f7));
            arrayList2.add(new t1(fD2, fE2, f6, f7));
            f3 = 0.0f;
            arrayList = arrayList2;
        } else {
            i2 = 1;
            m0 m0Var = (m0) zVar;
            int length = m0Var.o.length;
            if (length < 2) {
                arrayList = null;
                f3 = 0.0f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                float[] fArr = m0Var.o;
                t1 t1Var = new t1(fArr[0], fArr[1], in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                int i3 = 2;
                float f8 = 0.0f;
                float f9 = 0.0f;
                while (true) {
                    f2 = t1Var.b;
                    f3 = f5;
                    f4 = t1Var.f15828a;
                    if (i3 >= length) {
                        break;
                    }
                    float[] fArr2 = m0Var.o;
                    float f10 = fArr2[i3];
                    float f11 = fArr2[i3 + 1];
                    t1Var.a(f10, f11);
                    arrayList3.add(t1Var);
                    t1Var = new t1(f10, f11, f10 - f4, f11 - f2);
                    i3 += 2;
                    f9 = f11;
                    f8 = f10;
                    f5 = f3;
                }
                if (m0Var instanceof n0) {
                    float[] fArr3 = m0Var.o;
                    float f12 = fArr3[0];
                    if (f8 != f12) {
                        float f13 = fArr3[1];
                        if (f9 != f13) {
                            t1Var.a(f12, f13);
                            arrayList3.add(t1Var);
                            t1 t1Var2 = new t1(f12, f13, f12 - f4, f13 - f2);
                            t1Var2.b((t1) arrayList3.get(0));
                            arrayList3.add(t1Var2);
                            arrayList3.set(0, t1Var2);
                        }
                    }
                } else {
                    arrayList3.add(t1Var);
                }
                arrayList = arrayList3;
            }
        }
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        r0 r0Var2 = this.f15752c.f15862a;
        r0Var2.z = null;
        r0Var2.y = null;
        r0Var2.x = null;
        if (f0Var != null) {
            J(f0Var, (t1) arrayList.get(0));
        }
        if (f0Var2 != null && arrayList.size() > 2) {
            t1 t1Var3 = (t1) arrayList.get(0);
            t1 t1Var4 = (t1) arrayList.get(i2);
            int i4 = 1;
            while (i4 < size - 1) {
                i4++;
                t1 t1Var5 = (t1) arrayList.get(i4);
                if (t1Var4.f15831e) {
                    float f14 = t1Var4.f15829c;
                    float f15 = t1Var4.f15830d;
                    float f16 = t1Var4.f15828a;
                    float f17 = f16 - t1Var3.f15828a;
                    float f18 = t1Var4.b;
                    float f19 = ((f18 - t1Var3.b) * f15) + (f17 * f14);
                    if (f19 == f3) {
                        f19 = ((t1Var5.f15828a - f16) * f14) + ((t1Var5.b - f18) * f15);
                    }
                    if (f19 <= f3 && (f19 != f3 || (f14 <= f3 && f15 < f3))) {
                        t1Var4.f15829c = -f14;
                        t1Var4.f15830d = -f15;
                    }
                }
                J(f0Var2, t1Var4);
                t1Var3 = t1Var4;
                t1Var4 = t1Var5;
            }
        }
        if (f0Var3 != null) {
            J(f0Var3, (t1) arrayList.get(size - 1));
        }
    }

    public final void L(g0 g0Var, t2 t2Var) {
        float fD;
        float fE;
        Boolean bool = g0Var.n;
        if (bool == null || !bool.booleanValue()) {
            d0 d0Var = g0Var.p;
            float fB = d0Var != null ? d0Var.b(this, 1.0f) : 1.2f;
            d0 d0Var2 = g0Var.q;
            float fB2 = d0Var2 != null ? d0Var2.b(this, 1.0f) : 1.2f;
            fD = fB * t2Var.f1233d;
            fE = fB2 * t2Var.f1234e;
        } else {
            d0 d0Var3 = g0Var.p;
            fD = d0Var3 != null ? d0Var3.d(this) : t2Var.f1233d;
            d0 d0Var4 = g0Var.q;
            fE = d0Var4 != null ? d0Var4.e(this) : t2Var.f1234e;
        }
        if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fE == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        P();
        y1 y1VarT = t(g0Var);
        this.f15752c = y1VarT;
        y1VarT.f15862a.f15818m = Float.valueOf(1.0f);
        boolean zE = E();
        Canvas canvas = this.f15751a;
        canvas.save();
        Boolean bool2 = g0Var.o;
        if (bool2 != null && !bool2.booleanValue()) {
            canvas.translate(t2Var.b, t2Var.f1232c);
            canvas.scale(t2Var.f1233d, t2Var.f1234e);
        }
        H(g0Var, false);
        canvas.restore();
        if (zE) {
            D(t2Var);
        }
        O();
    }

    public final void M(float f2, float f3, float f4, float f5) {
        float fD = f4 + f2;
        float fE = f5 + f3;
        androidx.appcompat.view.f fVar = this.f15752c.f15862a.w;
        if (fVar != null) {
            f2 += ((d0) fVar.f371e).d(this);
            f3 += ((d0) this.f15752c.f15862a.w.b).e(this);
            fD -= ((d0) this.f15752c.f15862a.w.f369c).d(this);
            fE -= ((d0) this.f15752c.f15862a.w.f370d).e(this);
        }
        this.f15751a.clipRect(f2, f3, fD, fE);
    }

    public final void O() {
        this.f15751a.restore();
        this.f15752c = (y1) this.f15753d.pop();
    }

    public final void P() {
        this.f15751a.save();
        this.f15753d.push(this.f15752c);
        this.f15752c = new y1(this.f15752c);
    }

    public final String Q(String str, boolean z, boolean z2) {
        if (this.f15752c.f15868h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public final void R(w0 w0Var) {
        if (w0Var.b == null || w0Var.f15844h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f15755f.peek()).invert(matrix)) {
            t2 t2Var = w0Var.f15844h;
            float f2 = t2Var.b;
            float f3 = t2Var.f1232c;
            float fE = t2Var.e();
            t2 t2Var2 = w0Var.f15844h;
            float f4 = t2Var2.f1232c;
            float fE2 = t2Var2.e();
            float f5 = w0Var.f15844h.f();
            t2 t2Var3 = w0Var.f15844h;
            float[] fArr = {f2, f3, fE, f4, fE2, f5, t2Var3.b, t2Var3.f()};
            matrix.preConcat(this.f15751a.getMatrix());
            matrix.mapPoints(fArr);
            float f6 = fArr[0];
            float f7 = fArr[1];
            RectF rectF = new RectF(f6, f7, f6, f7);
            for (int i2 = 2; i2 <= 6; i2 += 2) {
                float f8 = fArr[i2];
                if (f8 < rectF.left) {
                    rectF.left = f8;
                }
                if (f8 > rectF.right) {
                    rectF.right = f8;
                }
                float f9 = fArr[i2 + 1];
                if (f9 < rectF.top) {
                    rectF.top = f9;
                }
                if (f9 > rectF.bottom) {
                    rectF.bottom = f9;
                }
            }
            w0 w0Var2 = (w0) this.f15754e.peek();
            t2 t2Var4 = w0Var2.f15844h;
            float f10 = rectF.left;
            float f11 = rectF.top;
            if (t2Var4 == null) {
                w0Var2.f15844h = new t2(f10, f11, rectF.right - f10, rectF.bottom - f11);
                return;
            }
            float f12 = rectF.right - f10;
            float f13 = rectF.bottom - f11;
            if (f10 < t2Var4.b) {
                t2Var4.b = f10;
            }
            if (f11 < t2Var4.f1232c) {
                t2Var4.f1232c = f11;
            }
            if (f10 + f12 > t2Var4.e()) {
                t2Var4.f1233d = (f10 + f12) - t2Var4.b;
            }
            if (f11 + f13 > t2Var4.f()) {
                t2Var4.f1234e = (f11 + f13) - t2Var4.f1232c;
            }
        }
    }

    public final void S(y1 y1Var, r0 r0Var) {
        if (w(r0Var, 4096L)) {
            y1Var.f15862a.n = r0Var.n;
        }
        if (w(r0Var, 2048L)) {
            y1Var.f15862a.f15818m = r0Var.f15818m;
        }
        boolean zW = w(r0Var, 1L);
        u uVar = u.f15832c;
        if (zW) {
            y1Var.f15862a.b = r0Var.b;
            a1 a1Var = r0Var.b;
            y1Var.b = (a1Var == null || a1Var == uVar) ? false : true;
        }
        if (w(r0Var, 4L)) {
            y1Var.f15862a.f15809d = r0Var.f15809d;
        }
        if (w(r0Var, 6149L)) {
            N(y1Var, true, y1Var.f15862a.b);
        }
        if (w(r0Var, 2L)) {
            y1Var.f15862a.f15808c = r0Var.f15808c;
        }
        if (w(r0Var, 8L)) {
            y1Var.f15862a.f15810e = r0Var.f15810e;
            a1 a1Var2 = r0Var.f15810e;
            y1Var.f15863c = (a1Var2 == null || a1Var2 == uVar) ? false : true;
        }
        if (w(r0Var, 16L)) {
            y1Var.f15862a.f15811f = r0Var.f15811f;
        }
        if (w(r0Var, 6168L)) {
            N(y1Var, false, y1Var.f15862a.f15810e);
        }
        if (w(r0Var, 34359738368L)) {
            y1Var.f15862a.L = r0Var.L;
        }
        if (w(r0Var, 32L)) {
            r0 r0Var2 = y1Var.f15862a;
            d0 d0Var = r0Var.f15812g;
            r0Var2.f15812g = d0Var;
            y1Var.f15865e.setStrokeWidth(d0Var.a(this));
        }
        if (w(r0Var, 64L)) {
            r0 r0Var3 = y1Var.f15862a;
            Paint paint = y1Var.f15865e;
            r0Var3.f15813h = r0Var.f15813h;
            int i2 = r1.b[r0Var.f15813h.ordinal()];
            if (i2 == 1) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (i2 == 2) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (i2 == 3) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (w(r0Var, 128L)) {
            r0 r0Var4 = y1Var.f15862a;
            Paint paint2 = y1Var.f15865e;
            r0Var4.f15814i = r0Var.f15814i;
            int i3 = r1.f15820c[r0Var.f15814i.ordinal()];
            if (i3 == 1) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (i3 == 2) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (i3 == 3) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (w(r0Var, 256L)) {
            y1Var.f15862a.f15815j = r0Var.f15815j;
            y1Var.f15865e.setStrokeMiter(r0Var.f15815j.floatValue());
        }
        if (w(r0Var, 512L)) {
            y1Var.f15862a.f15816k = r0Var.f15816k;
        }
        if (w(r0Var, FileUtils.ONE_KB)) {
            y1Var.f15862a.f15817l = r0Var.f15817l;
        }
        Typeface typefaceH = null;
        if (w(r0Var, 1536L)) {
            r0 r0Var5 = y1Var.f15862a;
            Paint paint3 = y1Var.f15865e;
            d0[] d0VarArr = r0Var5.f15816k;
            if (d0VarArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length = d0VarArr.length;
                int i4 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i4];
                float f2 = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    float fA = r0Var5.f15816k[i5 % length].a(this);
                    fArr[i5] = fA;
                    f2 += fA;
                }
                if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    paint3.setPathEffect(null);
                } else {
                    float fA2 = r0Var5.f15817l.a(this);
                    if (fA2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fA2 = (fA2 % f2) + f2;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fA2));
                }
            }
        }
        if (w(r0Var, 16384L)) {
            float textSize = this.f15752c.f15864d.getTextSize();
            y1Var.f15862a.p = r0Var.p;
            y1Var.f15864d.setTextSize(r0Var.p.b(this, textSize));
            y1Var.f15865e.setTextSize(r0Var.p.b(this, textSize));
        }
        if (w(r0Var, 8192L)) {
            y1Var.f15862a.o = r0Var.o;
        }
        if (w(r0Var, 32768L)) {
            if (r0Var.q.intValue() == -1 && y1Var.f15862a.q.intValue() > 100) {
                r0 r0Var6 = y1Var.f15862a;
                r0Var6.q = Integer.valueOf(r0Var6.q.intValue() - 100);
            } else if (r0Var.q.intValue() != 1 || y1Var.f15862a.q.intValue() >= 900) {
                y1Var.f15862a.q = r0Var.q;
            } else {
                r0 r0Var7 = y1Var.f15862a;
                r0Var7.q = Integer.valueOf(r0Var7.q.intValue() + 100);
            }
        }
        if (w(r0Var, 65536L)) {
            y1Var.f15862a.r = r0Var.r;
        }
        if (w(r0Var, 106496L)) {
            r0 r0Var8 = y1Var.f15862a;
            ArrayList arrayList = r0Var8.o;
            if (arrayList != null && this.b != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext() && (typefaceH = h((String) it.next(), r0Var8.q, r0Var8.r)) == null) {
                }
            }
            if (typefaceH == null) {
                typefaceH = h(ComposeSessionReplayConstants.CSS.SERIF, r0Var8.q, r0Var8.r);
            }
            y1Var.f15864d.setTypeface(typefaceH);
            y1Var.f15865e.setTypeface(typefaceH);
        }
        if (w(r0Var, 131072L)) {
            r0 r0Var9 = y1Var.f15862a;
            Paint paint4 = y1Var.f15865e;
            Paint paint5 = y1Var.f15864d;
            r0Var9.s = r0Var.s;
            SVG$Style$TextDecoration sVG$Style$TextDecoration = r0Var.s;
            SVG$Style$TextDecoration sVG$Style$TextDecoration2 = SVG$Style$TextDecoration.LineThrough;
            paint5.setStrikeThruText(sVG$Style$TextDecoration == sVG$Style$TextDecoration2);
            SVG$Style$TextDecoration sVG$Style$TextDecoration3 = r0Var.s;
            SVG$Style$TextDecoration sVG$Style$TextDecoration4 = SVG$Style$TextDecoration.Underline;
            paint5.setUnderlineText(sVG$Style$TextDecoration3 == sVG$Style$TextDecoration4);
            paint4.setStrikeThruText(r0Var.s == sVG$Style$TextDecoration2);
            paint4.setUnderlineText(r0Var.s == sVG$Style$TextDecoration4);
        }
        if (w(r0Var, 68719476736L)) {
            y1Var.f15862a.t = r0Var.t;
        }
        if (w(r0Var, 262144L)) {
            y1Var.f15862a.u = r0Var.u;
        }
        if (w(r0Var, 524288L)) {
            y1Var.f15862a.v = r0Var.v;
        }
        if (w(r0Var, 2097152L)) {
            y1Var.f15862a.x = r0Var.x;
        }
        if (w(r0Var, 4194304L)) {
            y1Var.f15862a.y = r0Var.y;
        }
        if (w(r0Var, 8388608L)) {
            y1Var.f15862a.z = r0Var.z;
        }
        if (w(r0Var, 16777216L)) {
            y1Var.f15862a.A = r0Var.A;
        }
        if (w(r0Var, 33554432L)) {
            y1Var.f15862a.B = r0Var.B;
        }
        if (w(r0Var, FileUtils.ONE_MB)) {
            y1Var.f15862a.w = r0Var.w;
        }
        if (w(r0Var, 268435456L)) {
            y1Var.f15862a.E = r0Var.E;
        }
        if (w(r0Var, 536870912L)) {
            y1Var.f15862a.F = r0Var.F;
        }
        if (w(r0Var, FileUtils.ONE_GB)) {
            y1Var.f15862a.G = r0Var.G;
        }
        if (w(r0Var, 67108864L)) {
            y1Var.f15862a.C = r0Var.C;
        }
        if (w(r0Var, 134217728L)) {
            y1Var.f15862a.D = r0Var.D;
        }
        if (w(r0Var, 8589934592L)) {
            y1Var.f15862a.J = r0Var.J;
        }
        if (w(r0Var, 17179869184L)) {
            y1Var.f15862a.K = r0Var.K;
        }
        if (w(r0Var, 137438953472L)) {
            y1Var.f15862a.M = r0Var.M;
        }
    }

    public final void T(y1 y1Var, x0 x0Var) {
        boolean z = x0Var.b == null;
        r0 r0Var = y1Var.f15862a;
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        r0Var.A = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        r0Var.v = bool;
        r0Var.w = null;
        r0Var.E = null;
        r0Var.f15818m = fValueOf;
        r0Var.C = u.b;
        r0Var.D = fValueOf;
        r0Var.G = null;
        r0Var.H = null;
        r0Var.I = fValueOf;
        r0Var.J = null;
        r0Var.K = fValueOf;
        r0Var.L = SVG$Style$VectorEffect.None;
        r0 r0Var2 = x0Var.f15849e;
        if (r0Var2 != null) {
            S(y1Var, r0Var2);
        }
        ArrayList arrayList = this.b.b.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (j jVar : this.b.b.b) {
                if (m.g(jVar.f15779a, x0Var)) {
                    S(y1Var, jVar.b);
                }
            }
        }
        r0 r0Var3 = x0Var.f15850f;
        if (r0Var3 != null) {
            S(y1Var, r0Var3);
        }
    }

    public final void U() {
        int i2;
        r0 r0Var = this.f15752c.f15862a;
        a1 a1Var = r0Var.J;
        if (a1Var instanceof u) {
            i2 = ((u) a1Var).f15833a;
        } else if (!(a1Var instanceof v)) {
            return;
        } else {
            i2 = r0Var.n.f15833a;
        }
        Float f2 = r0Var.K;
        if (f2 != null) {
            i2 = i(f2.floatValue(), i2);
        }
        this.f15751a.drawColor(i2);
    }

    public final boolean V() {
        Boolean bool = this.f15752c.f15862a.B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Path b(w0 w0Var, t2 t2Var) {
        Path pathC;
        x0 x0VarG = w0Var.f15874a.g(this.f15752c.f15862a.E);
        if (x0VarG == null) {
            o("ClipPath reference '%s' not found", this.f15752c.f15862a.E);
            return null;
        }
        t tVar = (t) x0VarG;
        this.f15753d.push(this.f15752c);
        this.f15752c = t(tVar);
        Boolean bool = tVar.o;
        boolean z = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z) {
            matrix.preTranslate(t2Var.b, t2Var.f1232c);
            matrix.preScale(t2Var.f1233d, t2Var.f1234e);
        }
        Matrix matrix2 = tVar.n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (z0 z0Var : tVar.f15834i) {
            if ((z0Var instanceof w0) && (pathC = C((w0) z0Var, true)) != null) {
                path.op(pathC, Path.Op.UNION);
            }
        }
        if (this.f15752c.f15862a.E != null) {
            if (tVar.f15844h == null) {
                tVar.f15844h = c(path);
            }
            Path pathB = b(tVar, tVar.f15844h);
            if (pathB != null) {
                path.op(pathB, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f15752c = (y1) this.f15753d.pop();
        return path;
    }

    public final float d(k1 k1Var) {
        z1 z1Var = new z1(this);
        n(k1Var, z1Var);
        return z1Var.f15875a;
    }

    public final void f(w0 w0Var, t2 t2Var) {
        Path pathB;
        if (this.f15752c.f15862a.E == null || (pathB = b(w0Var, t2Var)) == null) {
            return;
        }
        this.f15751a.clipPath(pathB);
    }

    public final void g(w0 w0Var) {
        a1 a1Var = this.f15752c.f15862a.b;
        if (a1Var instanceof i0) {
            j(true, w0Var.f15844h, (i0) a1Var);
        }
        a1 a1Var2 = this.f15752c.f15862a.f15810e;
        if (a1Var2 instanceof i0) {
            j(false, w0Var.f15844h, (i0) a1Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0096 A[PHI: r6 r13 r15 r28
  0x0096: PHI (r6v13 float) = (r6v9 float), (r6v19 float) binds: [B:67:0x00c4, B:50:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r13v15 float) = (r13v13 float), (r13v28 float) binds: [B:67:0x00c4, B:50:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r15v14 float) = (r15v12 float), (r15v28 float) binds: [B:67:0x00c4, B:50:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r28v3 float) = (r28v2 float), (r28v5 float) binds: [B:67:0x00c4, B:50:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z, t2 t2Var, i0 i0Var) {
        float f2;
        float fB;
        float f3;
        float f4;
        float fB2;
        float fB3;
        float fB4;
        float fB5;
        x0 x0VarG = this.b.g(i0Var.f15777a);
        int i2 = 0;
        int i3 = 0;
        if (x0VarG == null) {
            o("%s reference '%s' not found", z ? "Fill" : "Stroke", i0Var.f15777a);
            a1 a1Var = i0Var.b;
            y1 y1Var = this.f15752c;
            if (a1Var != null) {
                N(y1Var, z, a1Var);
                return;
            } else if (z) {
                y1Var.b = false;
                return;
            } else {
                y1Var.f15863c = false;
                return;
            }
        }
        boolean z2 = x0VarG instanceof y0;
        u uVar = u.b;
        if (z2) {
            y0 y0Var = (y0) x0VarG;
            String str = y0Var.f15860l;
            if (str != null) {
                q(y0Var, str);
            }
            Boolean bool = y0Var.f15857i;
            Object[] objArr = bool != null && bool.booleanValue();
            y1 y1Var2 = this.f15752c;
            Paint paint = z ? y1Var2.f15864d : y1Var2.f15865e;
            if (objArr == true) {
                t2 t2Var2 = y1Var2.f15867g;
                if (t2Var2 == null) {
                    t2Var2 = y1Var2.f15866f;
                }
                d0 d0Var = y0Var.f15861m;
                fB2 = d0Var != null ? d0Var.d(this) : 0.0f;
                d0 d0Var2 = y0Var.n;
                fB3 = d0Var2 != null ? d0Var2.e(this) : 0.0f;
                f4 = 256.0f;
                d0 d0Var3 = y0Var.o;
                fB4 = d0Var3 != null ? d0Var3.d(this) : t2Var2.f1233d;
                d0 d0Var4 = y0Var.p;
                if (d0Var4 != null) {
                    fB5 = d0Var4.e(this);
                } else {
                    fB5 = 0.0f;
                }
            } else {
                f4 = 256.0f;
                d0 d0Var5 = y0Var.f15861m;
                fB2 = d0Var5 != null ? d0Var5.b(this, 1.0f) : 0.0f;
                d0 d0Var6 = y0Var.n;
                fB3 = d0Var6 != null ? d0Var6.b(this, 1.0f) : 0.0f;
                d0 d0Var7 = y0Var.o;
                fB4 = d0Var7 != null ? d0Var7.b(this, 1.0f) : 1.0f;
                d0 d0Var8 = y0Var.p;
                if (d0Var8 != null) {
                    fB5 = d0Var8.b(this, 1.0f);
                } else {
                    fB5 = 0.0f;
                }
            }
            float f5 = fB4;
            float f6 = fB5;
            float f7 = fB2;
            float f8 = fB3;
            P();
            this.f15752c = t(y0Var);
            Matrix matrix = new Matrix();
            if (objArr == false) {
                matrix.preTranslate(t2Var.b, t2Var.f1232c);
                matrix.preScale(t2Var.f1233d, t2Var.f1234e);
            }
            Matrix matrix2 = y0Var.f15858j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = y0Var.f15856h.size();
            if (size == 0) {
                O();
                y1 y1Var3 = this.f15752c;
                if (z) {
                    y1Var3.b = false;
                    return;
                } else {
                    y1Var3.f15863c = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator it = y0Var.f15856h.iterator();
            int i4 = 0;
            float f9 = -1.0f;
            while (it.hasNext()) {
                q0 q0Var = (q0) ((z0) it.next());
                Float f10 = q0Var.f15803h;
                float fFloatValue = f10 != null ? f10.floatValue() : 0.0f;
                if (i4 == 0 || fFloatValue >= f9) {
                    fArr[i4] = fFloatValue;
                    f9 = fFloatValue;
                } else {
                    fArr[i4] = f9;
                }
                P();
                T(this.f15752c, q0Var);
                r0 r0Var = this.f15752c.f15862a;
                u uVar2 = (u) r0Var.C;
                if (uVar2 == null) {
                    uVar2 = uVar;
                }
                iArr[i4] = i(r0Var.D.floatValue(), uVar2.f15833a);
                i4++;
                O();
            }
            if ((f7 == f5 && f8 == f6) || size == 1) {
                O();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            SVG$GradientSpread sVG$GradientSpread = y0Var.f15859k;
            if (sVG$GradientSpread != null) {
                if (sVG$GradientSpread == SVG$GradientSpread.reflect) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (sVG$GradientSpread == SVG$GradientSpread.repeat) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Shader.TileMode tileMode2 = tileMode;
            O();
            LinearGradient linearGradient = new LinearGradient(f7, f8, f5, f6, iArr, fArr, tileMode2);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            int iFloatValue = (int) (this.f15752c.f15862a.f15809d.floatValue() * f4);
            if (iFloatValue >= 0) {
                i2 = iFloatValue > 255 ? 255 : iFloatValue;
            }
            paint.setAlpha(i2);
            return;
        }
        if (!(x0VarG instanceof c1)) {
            if (x0VarG instanceof p0) {
                p0 p0Var = (p0) x0VarG;
                r0 r0Var2 = p0Var.f15849e;
                if (z) {
                    if (w(r0Var2, 2147483648L)) {
                        y1 y1Var4 = this.f15752c;
                        r0 r0Var3 = y1Var4.f15862a;
                        a1 a1Var2 = p0Var.f15849e.H;
                        r0Var3.b = a1Var2;
                        y1Var4.b = a1Var2 != null;
                    }
                    if (w(p0Var.f15849e, 4294967296L)) {
                        this.f15752c.f15862a.f15809d = p0Var.f15849e.I;
                    }
                    if (w(p0Var.f15849e, 6442450944L)) {
                        y1 y1Var5 = this.f15752c;
                        N(y1Var5, z, y1Var5.f15862a.b);
                        return;
                    }
                    return;
                }
                if (w(r0Var2, 2147483648L)) {
                    y1 y1Var6 = this.f15752c;
                    r0 r0Var4 = y1Var6.f15862a;
                    a1 a1Var3 = p0Var.f15849e.H;
                    r0Var4.f15810e = a1Var3;
                    y1Var6.f15863c = a1Var3 != null;
                }
                if (w(p0Var.f15849e, 4294967296L)) {
                    this.f15752c.f15862a.f15811f = p0Var.f15849e.I;
                }
                if (w(p0Var.f15849e, 6442450944L)) {
                    y1 y1Var7 = this.f15752c;
                    N(y1Var7, z, y1Var7.f15862a.f15810e);
                    return;
                }
                return;
            }
            return;
        }
        c1 c1Var = (c1) x0VarG;
        String str2 = c1Var.f15860l;
        if (str2 != null) {
            q(c1Var, str2);
        }
        Boolean bool2 = c1Var.f15857i;
        Object[] objArr2 = bool2 != null && bool2.booleanValue();
        y1 y1Var8 = this.f15752c;
        Paint paint2 = z ? y1Var8.f15864d : y1Var8.f15865e;
        if (objArr2 == true) {
            d0 d0Var9 = new d0(50.0f, SVG$Unit.percent);
            d0 d0Var10 = c1Var.f15759m;
            float fD = d0Var10 != null ? d0Var10.d(this) : d0Var9.d(this);
            d0 d0Var11 = c1Var.n;
            float fE = d0Var11 != null ? d0Var11.e(this) : d0Var9.e(this);
            d0 d0Var12 = c1Var.o;
            fB = d0Var12 != null ? d0Var12.a(this) : d0Var9.a(this);
            f2 = fD;
            f3 = fE;
        } else {
            d0 d0Var13 = c1Var.f15759m;
            float fB6 = d0Var13 != null ? d0Var13.b(this, 1.0f) : 0.5f;
            d0 d0Var14 = c1Var.n;
            float fB7 = d0Var14 != null ? d0Var14.b(this, 1.0f) : 0.5f;
            d0 d0Var15 = c1Var.o;
            f2 = fB6;
            fB = d0Var15 != null ? d0Var15.b(this, 1.0f) : 0.5f;
            f3 = fB7;
        }
        P();
        this.f15752c = t(c1Var);
        Matrix matrix3 = new Matrix();
        if (objArr2 == false) {
            matrix3.preTranslate(t2Var.b, t2Var.f1232c);
            matrix3.preScale(t2Var.f1233d, t2Var.f1234e);
        }
        Matrix matrix4 = c1Var.f15858j;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size2 = c1Var.f15856h.size();
        if (size2 == 0) {
            O();
            y1 y1Var9 = this.f15752c;
            if (z) {
                y1Var9.b = false;
                return;
            } else {
                y1Var9.f15863c = false;
                return;
            }
        }
        int[] iArr2 = new int[size2];
        float[] fArr2 = new float[size2];
        Iterator it2 = c1Var.f15856h.iterator();
        int i5 = 0;
        float f11 = -1.0f;
        while (it2.hasNext()) {
            q0 q0Var2 = (q0) ((z0) it2.next());
            Float f12 = q0Var2.f15803h;
            float fFloatValue2 = f12 != null ? f12.floatValue() : 0.0f;
            if (i5 == 0 || fFloatValue2 >= f11) {
                fArr2[i5] = fFloatValue2;
                f11 = fFloatValue2;
            } else {
                fArr2[i5] = f11;
            }
            P();
            T(this.f15752c, q0Var2);
            r0 r0Var5 = this.f15752c.f15862a;
            u uVar3 = (u) r0Var5.C;
            if (uVar3 == null) {
                uVar3 = uVar;
            }
            iArr2[i5] = i(r0Var5.D.floatValue(), uVar3.f15833a);
            i5++;
            O();
        }
        if (fB == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || size2 == 1) {
            O();
            paint2.setColor(iArr2[size2 - 1]);
            return;
        }
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        SVG$GradientSpread sVG$GradientSpread2 = c1Var.f15859k;
        if (sVG$GradientSpread2 != null) {
            if (sVG$GradientSpread2 == SVG$GradientSpread.reflect) {
                tileMode3 = Shader.TileMode.MIRROR;
            } else if (sVG$GradientSpread2 == SVG$GradientSpread.repeat) {
                tileMode3 = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode4 = tileMode3;
        O();
        RadialGradient radialGradient = new RadialGradient(f2, f3, fB, iArr2, fArr2, tileMode4);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        int iFloatValue2 = (int) (this.f15752c.f15862a.f15809d.floatValue() * 256.0f);
        if (iFloatValue2 >= 0) {
            i3 = iFloatValue2 > 255 ? 255 : iFloatValue2;
        }
        paint2.setAlpha(i3);
    }

    public final boolean k() {
        Boolean bool = this.f15752c.f15862a.A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    public final void l(w0 w0Var, Path path) {
        float fE;
        float fD;
        float fE2;
        float fD2;
        boolean z;
        boolean z2;
        a1 a1Var = this.f15752c.f15862a.b;
        boolean z3 = a1Var instanceof i0;
        Canvas canvas = this.f15751a;
        if (z3) {
            x0 x0VarG = this.b.g(((i0) a1Var).f15777a);
            if (x0VarG instanceof l0) {
                l0 l0Var = (l0) x0VarG;
                Boolean bool = l0Var.p;
                boolean z4 = bool != null && bool.booleanValue();
                String str = l0Var.w;
                if (str != null) {
                    s(l0Var, str);
                }
                d0 d0Var = l0Var.s;
                if (z4) {
                    fD = d0Var != null ? d0Var.d(this) : 0.0f;
                    d0 d0Var2 = l0Var.t;
                    fE2 = d0Var2 != null ? d0Var2.e(this) : 0.0f;
                    d0 d0Var3 = l0Var.u;
                    fD2 = d0Var3 != null ? d0Var3.d(this) : 0.0f;
                    d0 d0Var4 = l0Var.v;
                    fE = d0Var4 != null ? d0Var4.e(this) : 0.0f;
                } else {
                    float fB = d0Var != null ? d0Var.b(this, 1.0f) : 0.0f;
                    d0 d0Var5 = l0Var.t;
                    float fB2 = d0Var5 != null ? d0Var5.b(this, 1.0f) : 0.0f;
                    d0 d0Var6 = l0Var.u;
                    float fB3 = d0Var6 != null ? d0Var6.b(this, 1.0f) : 0.0f;
                    d0 d0Var7 = l0Var.v;
                    float fB4 = d0Var7 != null ? d0Var7.b(this, 1.0f) : 0.0f;
                    t2 t2Var = w0Var.f15844h;
                    float f2 = t2Var.b;
                    float f3 = t2Var.f1233d;
                    float f4 = (fB * f3) + f2;
                    float f5 = t2Var.f1232c;
                    float f6 = t2Var.f1234e;
                    float f7 = fB3 * f3;
                    fE = fB4 * f6;
                    fD = f4;
                    fE2 = (fB2 * f6) + f5;
                    fD2 = f7;
                }
                if (fD2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fE == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return;
                }
                p pVar = l0Var.n;
                if (pVar == null) {
                    pVar = p.f15800d;
                }
                P();
                canvas.clipPath(path);
                y1 y1Var = new y1();
                S(y1Var, r0.a());
                y1Var.f15862a.v = Boolean.FALSE;
                u(l0Var, y1Var);
                this.f15752c = y1Var;
                t2 t2Var2 = w0Var.f15844h;
                Matrix matrix = l0Var.r;
                if (matrix != null) {
                    canvas.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (l0Var.r.invert(matrix2)) {
                        t2 t2Var3 = w0Var.f15844h;
                        float f8 = t2Var3.b;
                        float f9 = t2Var3.f1232c;
                        float fE3 = t2Var3.e();
                        z = true;
                        t2 t2Var4 = w0Var.f15844h;
                        z2 = false;
                        float f10 = t2Var4.f1232c;
                        float fE4 = t2Var4.e();
                        float f11 = w0Var.f15844h.f();
                        t2 t2Var5 = w0Var.f15844h;
                        float[] fArr = {f8, f9, fE3, f10, fE4, f11, t2Var5.b, t2Var5.f()};
                        matrix2.mapPoints(fArr);
                        float f12 = fArr[0];
                        float f13 = fArr[1];
                        RectF rectF = new RectF(f12, f13, f12, f13);
                        for (int i2 = 2; i2 <= 6; i2 += 2) {
                            float f14 = fArr[i2];
                            if (f14 < rectF.left) {
                                rectF.left = f14;
                            }
                            if (f14 > rectF.right) {
                                rectF.right = f14;
                            }
                            float f15 = fArr[i2 + 1];
                            if (f15 < rectF.top) {
                                rectF.top = f15;
                            }
                            if (f15 > rectF.bottom) {
                                rectF.bottom = f15;
                            }
                        }
                        float f16 = rectF.left;
                        float f17 = rectF.top;
                        t2Var2 = new t2(f16, f17, rectF.right - f16, rectF.bottom - f17);
                    } else {
                        z = true;
                        z2 = false;
                    }
                } else {
                    z = true;
                    z2 = false;
                }
                float fFloor = (((float) Math.floor((t2Var2.b - fD) / fD2)) * fD2) + fD;
                float fE5 = t2Var2.e();
                float f18 = t2Var2.f();
                t2 t2Var6 = new t2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD2, fE);
                boolean zE = E();
                for (float fFloor2 = (((float) Math.floor((t2Var2.f1232c - fE2) / fE)) * fE) + fE2; fFloor2 < f18; fFloor2 += fE) {
                    float f19 = fFloor;
                    while (f19 < fE5) {
                        t2Var6.b = f19;
                        t2Var6.f1232c = fFloor2;
                        P();
                        if (!this.f15752c.f15862a.v.booleanValue()) {
                            M(t2Var6.b, t2Var6.f1232c, t2Var6.f1233d, t2Var6.f1234e);
                        }
                        t2 t2Var7 = l0Var.o;
                        if (t2Var7 != null) {
                            canvas.concat(e(t2Var6, t2Var7, pVar));
                        } else {
                            Boolean bool2 = l0Var.q;
                            boolean z5 = (bool2 == null || bool2.booleanValue()) ? z : z2;
                            canvas.translate(f19, fFloor2);
                            if (!z5) {
                                t2 t2Var8 = w0Var.f15844h;
                                canvas.scale(t2Var8.f1233d, t2Var8.f1234e);
                            }
                        }
                        Iterator it = l0Var.f15834i.iterator();
                        while (it.hasNext()) {
                            G((z0) it.next());
                        }
                        O();
                        f19 += fD2;
                        f18 = f18;
                        fFloor = fFloor;
                    }
                }
                if (zE) {
                    D(l0Var.f15844h);
                }
                O();
                return;
            }
        }
        canvas.drawPath(path, this.f15752c.f15864d);
    }

    public final void m(Path path) {
        y1 y1Var = this.f15752c;
        SVG$Style$VectorEffect sVG$Style$VectorEffect = y1Var.f15862a.L;
        SVG$Style$VectorEffect sVG$Style$VectorEffect2 = SVG$Style$VectorEffect.NonScalingStroke;
        Canvas canvas = this.f15751a;
        if (sVG$Style$VectorEffect != sVG$Style$VectorEffect2) {
            canvas.drawPath(path, y1Var.f15865e);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = this.f15752c.f15865e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, this.f15752c.f15865e);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void n(k1 k1Var, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar) {
        float f2;
        float fE;
        float fD;
        SVG$Style$TextAnchor sVG$Style$TextAnchorV;
        if (k()) {
            Iterator it = k1Var.f15834i.iterator();
            boolean z = true;
            while (it.hasNext()) {
                z0 z0Var = (z0) it.next();
                if (z0Var instanceof n1) {
                    aVar.w(Q(((n1) z0Var).f15796c, z, !it.hasNext()));
                } else if (aVar.l((k1) z0Var)) {
                    boolean z2 = z0Var instanceof l1;
                    float fE2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (z2) {
                        P();
                        l1 l1Var = (l1) z0Var;
                        T(this.f15752c, l1Var);
                        if (k() && V()) {
                            x0 x0VarG = l1Var.f15874a.g(l1Var.n);
                            if (x0VarG == null) {
                                o("TextPath reference '%s' not found", l1Var.n);
                            } else {
                                j0 j0Var = (j0) x0VarG;
                                Path path = (Path) new u1(j0Var.o).f15840c;
                                Matrix matrix = j0Var.n;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                d0 d0Var = l1Var.o;
                                if (d0Var != null) {
                                    fE2 = d0Var.b(this, pathMeasure.getLength());
                                }
                                SVG$Style$TextAnchor sVG$Style$TextAnchorV2 = v();
                                if (sVG$Style$TextAnchorV2 != SVG$Style$TextAnchor.Start) {
                                    float fD2 = d(l1Var);
                                    if (sVG$Style$TextAnchorV2 == SVG$Style$TextAnchor.Middle) {
                                        fD2 /= 2.0f;
                                    }
                                    fE2 -= fD2;
                                }
                                g(l1Var.p);
                                boolean zE = E();
                                n(l1Var, new v1(this, path, fE2));
                                if (zE) {
                                    D(l1Var.f15844h);
                                }
                            }
                        }
                        O();
                    } else if (z0Var instanceof h1) {
                        P();
                        h1 h1Var = (h1) z0Var;
                        T(this.f15752c, h1Var);
                        if (k()) {
                            ArrayList arrayList = h1Var.n;
                            boolean z3 = arrayList != null && arrayList.size() > 0;
                            boolean z4 = aVar instanceof w1;
                            if (z4) {
                                float fD3 = !z3 ? ((w1) aVar).f15845a : ((d0) h1Var.n.get(0)).d(this);
                                ArrayList arrayList2 = h1Var.o;
                                fE = (arrayList2 == null || arrayList2.size() == 0) ? ((w1) aVar).b : ((d0) h1Var.o.get(0)).e(this);
                                ArrayList arrayList3 = h1Var.p;
                                fD = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((d0) h1Var.p.get(0)).d(this);
                                ArrayList arrayList4 = h1Var.q;
                                if (arrayList4 != null && arrayList4.size() != 0) {
                                    fE2 = ((d0) h1Var.q.get(0)).e(this);
                                }
                                float f3 = fD3;
                                f2 = fE2;
                                fE2 = f3;
                            } else {
                                f2 = 0.0f;
                                fE = 0.0f;
                                fD = 0.0f;
                            }
                            if (z3 && (sVG$Style$TextAnchorV = v()) != SVG$Style$TextAnchor.Start) {
                                float fD4 = d(h1Var);
                                if (sVG$Style$TextAnchorV == SVG$Style$TextAnchor.Middle) {
                                    fD4 /= 2.0f;
                                }
                                fE2 -= fD4;
                            }
                            g(h1Var.r);
                            if (z4) {
                                w1 w1Var = (w1) aVar;
                                w1Var.f15845a = fE2 + fD;
                                w1Var.b = fE + f2;
                            }
                            boolean zE2 = E();
                            n(h1Var, aVar);
                            if (zE2) {
                                D(h1Var.f15844h);
                            }
                        }
                        O();
                    } else if (z0Var instanceof g1) {
                        P();
                        g1 g1Var = (g1) z0Var;
                        T(this.f15752c, g1Var);
                        if (k()) {
                            g(g1Var.o);
                            x0 x0VarG2 = z0Var.f15874a.g(g1Var.n);
                            if (x0VarG2 == null || !(x0VarG2 instanceof k1)) {
                                o("Tref reference '%s' not found", g1Var.n);
                            } else {
                                StringBuilder sb = new StringBuilder();
                                p((k1) x0VarG2, sb);
                                if (sb.length() > 0) {
                                    aVar.w(sb.toString());
                                }
                            }
                        }
                        O();
                    }
                }
                z = false;
            }
        }
    }

    public final void p(k1 k1Var, StringBuilder sb) {
        Iterator it = k1Var.f15834i.iterator();
        boolean z = true;
        while (it.hasNext()) {
            z0 z0Var = (z0) it.next();
            if (z0Var instanceof k1) {
                p((k1) z0Var, sb);
            } else if (z0Var instanceof n1) {
                sb.append(Q(((n1) z0Var).f15796c, z, !it.hasNext()));
            }
            z = false;
        }
    }

    public final y1 t(x0 x0Var) {
        y1 y1Var = new y1();
        S(y1Var, r0.a());
        u(x0Var, y1Var);
        return y1Var;
    }

    public final void u(z0 z0Var, y1 y1Var) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (z0Var instanceof x0) {
                arrayList.add(0, (x0) z0Var);
            }
            Object obj = z0Var.b;
            if (obj == null) {
                break;
            } else {
                z0Var = (z0) obj;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            T(y1Var, (x0) it.next());
        }
        y1 y1Var2 = this.f15752c;
        y1Var.f15867g = y1Var2.f15867g;
        y1Var.f15866f = y1Var2.f15866f;
    }

    public final SVG$Style$TextAnchor v() {
        SVG$Style$TextAnchor sVG$Style$TextAnchor;
        r0 r0Var = this.f15752c.f15862a;
        if (r0Var.t == SVG$Style$TextDirection.LTR || (sVG$Style$TextAnchor = r0Var.u) == SVG$Style$TextAnchor.Middle) {
            return r0Var.u;
        }
        SVG$Style$TextAnchor sVG$Style$TextAnchor2 = SVG$Style$TextAnchor.Start;
        return sVG$Style$TextAnchor == sVG$Style$TextAnchor2 ? SVG$Style$TextAnchor.End : sVG$Style$TextAnchor2;
    }

    public final Path x(s sVar) {
        d0 d0Var = sVar.o;
        float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fD = d0Var != null ? d0Var.d(this) : 0.0f;
        d0 d0Var2 = sVar.p;
        if (d0Var2 != null) {
            fE = d0Var2.e(this);
        }
        float f2 = fE;
        float fA = sVar.q.a(this);
        float f3 = fD - fA;
        float f4 = f2 - fA;
        float f5 = fD + fA;
        float f6 = f2 + fA;
        if (sVar.f15844h == null) {
            float f7 = 2.0f * fA;
            sVar.f15844h = new t2(f3, f4, f7, f7);
        }
        float f8 = fA * 0.5522848f;
        Path path = new Path();
        path.moveTo(fD, f4);
        float f9 = fD + f8;
        float f10 = f2 - f8;
        path.cubicTo(f9, f4, f5, f10, f5, f2);
        float f11 = f2 + f8;
        path.cubicTo(f5, f11, f9, f6, fD, f6);
        float f12 = fD - f8;
        path.cubicTo(f12, f6, f3, f11, f3, f2);
        path.cubicTo(f3, f10, f12, f4, fD, f4);
        path.close();
        return path;
    }

    public final Path y(x xVar) {
        d0 d0Var = xVar.o;
        float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fD = d0Var != null ? d0Var.d(this) : 0.0f;
        d0 d0Var2 = xVar.p;
        if (d0Var2 != null) {
            fE = d0Var2.e(this);
        }
        float f2 = fE;
        float fD2 = xVar.q.d(this);
        float fE2 = xVar.r.e(this);
        float f3 = fD - fD2;
        float f4 = f2 - fE2;
        float f5 = fD + fD2;
        float f6 = f2 + fE2;
        if (xVar.f15844h == null) {
            xVar.f15844h = new t2(f3, f4, fD2 * 2.0f, 2.0f * fE2);
        }
        float f7 = fD2 * 0.5522848f;
        float f8 = fE2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fD, f4);
        float f9 = fD + f7;
        float f10 = f2 - f8;
        path.cubicTo(f9, f4, f5, f10, f5, f2);
        float f11 = f2 + f8;
        path.cubicTo(f5, f11, f9, f6, fD, f6);
        float f12 = fD - f7;
        path.cubicTo(f12, f6, f3, f11, f3, f2);
        path.cubicTo(f3, f10, f12, f4, fD, f4);
        path.close();
        return path;
    }
}
