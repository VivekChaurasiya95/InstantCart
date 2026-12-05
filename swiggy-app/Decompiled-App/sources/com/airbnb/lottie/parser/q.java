package com.airbnb.lottie.parser;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.collection.a1;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {
    public static a1 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f14508a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14509c = in.swiggy.android.widget.compact.item.compose.factory.j.m("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14510d = in.swiggy.android.widget.compact.item.compose.factory.j.m(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = com.airbnb.lottie.utils.h.b(pointF.x, -1.0f, 1.0f);
        pointF.y = com.airbnb.lottie.utils.h.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.airbnb.lottie.utils.h.b(pointF2.x, -1.0f, 1.0f);
        float fB = com.airbnb.lottie.utils.h.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f2 = pointF.x;
        float f3 = pointF.y;
        float f4 = pointF2.x;
        Matrix matrix = com.airbnb.lottie.utils.k.f14569a;
        int i2 = f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (int) (527.0f * f2) : 17;
        if (f3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = (int) (i2 * 31 * f3);
        }
        if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = (int) (i2 * 31 * f4);
        }
        if (fB != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = (int) (i2 * 31 * fB);
        }
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        synchronized (q.class) {
            if (b == null) {
                b = new a1(0);
            }
            weakReference = (WeakReference) b.b(i2);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e2) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e2.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), pointF2.y) : new LinearInterpolator();
        }
        AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
        try {
            WeakReference weakReference2 = new WeakReference(pathInterpolator);
            synchronized (q.class) {
                b.d(i2, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return pathInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0227  */
    public static com.airbnb.lottie.value.a b(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.j jVar, float f2, g0 g0Var, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        com.airbnb.lottie.value.a aVar2;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar2;
        LinearInterpolator linearInterpolator;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar3;
        PointF pointF;
        float f3;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar4 = f14509c;
        LinearInterpolator linearInterpolator2 = f14508a;
        if (!z || !z2) {
            in.swiggy.android.widget.compact.item.compose.factory.j jVar5 = jVar4;
            if (!z) {
                return new com.airbnb.lottie.value.a(g0Var.a(aVar, f2));
            }
            aVar.d();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            boolean z3 = false;
            Object objA = null;
            float fU = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Object objA2 = null;
            while (aVar.r()) {
                jVar5 = jVar5;
                switch (aVar.I(jVar5)) {
                    case 0:
                        fU = (float) aVar.u();
                        continue;
                    case 1:
                        objA = g0Var.a(aVar, f2);
                        break;
                    case 2:
                        objA2 = g0Var.a(aVar, f2);
                        break;
                    case 3:
                        pointFB4 = p.b(aVar, 1.0f);
                        break;
                    case 4:
                        pointFB = p.b(aVar, 1.0f);
                        break;
                    case 5:
                        z3 = aVar.v() == 1;
                        break;
                    case 6:
                        pointFB2 = p.b(aVar, f2);
                        break;
                    case 7:
                        pointFB3 = p.b(aVar, f2);
                        break;
                    default:
                        aVar.P();
                        break;
                }
            }
            aVar.k();
            if (!z3) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objA2;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objA2;
                }
                com.airbnb.lottie.value.a aVar3 = new com.airbnb.lottie.value.a(jVar, objA, obj, interpolatorA, fU, (Float) null);
                aVar3.o = pointFB2;
                aVar3.p = pointFB3;
                return aVar3;
            }
            obj = objA;
            interpolatorA = linearInterpolator2;
            com.airbnb.lottie.value.a aVar4 = new com.airbnb.lottie.value.a(jVar, objA, obj, interpolatorA, fU, (Float) null);
            aVar4.o = pointFB2;
            aVar4.p = pointFB3;
            return aVar4;
        }
        aVar.d();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objA3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fU2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Object objA4 = null;
        while (aVar.r()) {
            int I = aVar.I(jVar4);
            in.swiggy.android.widget.compact.item.compose.factory.j jVar6 = f14510d;
            switch (I) {
                case 0:
                    jVar2 = jVar4;
                    linearInterpolator = linearInterpolator2;
                    fU2 = (float) aVar.u();
                    break;
                case 1:
                    objA3 = g0Var.a(aVar, f2);
                    continue;
                case 2:
                    objA4 = g0Var.a(aVar, f2);
                    continue;
                case 3:
                    in.swiggy.android.widget.compact.item.compose.factory.j jVar7 = jVar4;
                    PointF pointF6 = pointFB5;
                    LinearInterpolator linearInterpolator3 = linearInterpolator2;
                    boolean z5 = z4;
                    Object obj3 = objA3;
                    if (aVar.G() == JsonReader$Token.BEGIN_OBJECT) {
                        aVar.d();
                        float fU3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fU4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fU5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fU6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        while (aVar.r()) {
                            int I2 = aVar.I(jVar6);
                            if (I2 == 0) {
                                JsonReader$Token jsonReader$TokenG = aVar.G();
                                JsonReader$Token jsonReader$Token = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenG == jsonReader$Token) {
                                    fU5 = (float) aVar.u();
                                    fU3 = fU5;
                                } else {
                                    aVar.a();
                                    fU3 = (float) aVar.u();
                                    fU5 = aVar.G() == jsonReader$Token ? (float) aVar.u() : fU3;
                                    aVar.e();
                                }
                            } else if (I2 != 1) {
                                aVar.P();
                            } else {
                                JsonReader$Token jsonReader$TokenG2 = aVar.G();
                                JsonReader$Token jsonReader$Token2 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenG2 == jsonReader$Token2) {
                                    fU6 = (float) aVar.u();
                                    fU4 = fU6;
                                } else {
                                    aVar.a();
                                    fU4 = (float) aVar.u();
                                    fU6 = aVar.G() == jsonReader$Token2 ? (float) aVar.u() : fU4;
                                    aVar.e();
                                }
                            }
                        }
                        pointF3 = new PointF(fU3, fU4);
                        pointF4 = new PointF(fU5, fU6);
                        aVar.k();
                    } else {
                        pointFB7 = p.b(aVar, f2);
                    }
                    z4 = z5;
                    objA3 = obj3;
                    linearInterpolator2 = linearInterpolator3;
                    jVar4 = jVar7;
                    pointFB5 = pointF6;
                    continue;
                case 4:
                    linearInterpolator = linearInterpolator2;
                    boolean z6 = z4;
                    if (aVar.G() == JsonReader$Token.BEGIN_OBJECT) {
                        aVar.d();
                        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fU7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fU8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        while (aVar.r()) {
                            objA3 = objA3;
                            int I3 = aVar.I(jVar6);
                            if (I3 != 0) {
                                jVar3 = jVar4;
                                if (I3 != 1) {
                                    aVar.P();
                                    objA3 = objA3;
                                    jVar4 = jVar3;
                                } else {
                                    JsonReader$Token jsonReader$TokenG3 = aVar.G();
                                    JsonReader$Token jsonReader$Token3 = JsonReader$Token.NUMBER;
                                    if (jsonReader$TokenG3 == jsonReader$Token3) {
                                        pointF = pointFB5;
                                        fU8 = (float) aVar.u();
                                        pointFB6 = pointFB6;
                                        f5 = fU8;
                                    } else {
                                        pointF = pointFB5;
                                        PointF pointF7 = pointFB6;
                                        aVar.a();
                                        float fU9 = (float) aVar.u();
                                        if (aVar.G() == jsonReader$Token3) {
                                            f5 = fU9;
                                            fU8 = (float) aVar.u();
                                        } else {
                                            f5 = fU9;
                                            fU8 = f5;
                                        }
                                        aVar.e();
                                        pointFB6 = pointF7;
                                    }
                                }
                            } else {
                                jVar3 = jVar4;
                                pointF = pointFB5;
                                PointF pointF8 = pointFB6;
                                JsonReader$Token jsonReader$TokenG4 = aVar.G();
                                JsonReader$Token jsonReader$Token4 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenG4 == jsonReader$Token4) {
                                    fU7 = (float) aVar.u();
                                    pointFB6 = pointF8;
                                    f4 = fU7;
                                } else {
                                    aVar.a();
                                    pointFB6 = pointF8;
                                    float fU10 = (float) aVar.u();
                                    if (aVar.G() == jsonReader$Token4) {
                                        f3 = fU10;
                                        fU7 = (float) aVar.u();
                                    } else {
                                        f3 = fU10;
                                        fU7 = f3;
                                    }
                                    aVar.e();
                                    f4 = f3;
                                }
                            }
                            jVar4 = jVar3;
                            pointFB5 = pointF;
                        }
                        jVar2 = jVar4;
                        PointF pointF9 = new PointF(f4, f5);
                        pointF2 = new PointF(fU7, fU8);
                        aVar.k();
                        z4 = z6;
                        pointF5 = pointF9;
                    } else {
                        pointFB8 = p.b(aVar, f2);
                        z4 = z6;
                        linearInterpolator2 = linearInterpolator;
                    }
                    break;
                case 5:
                    if (aVar.v() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                        continue;
                    }
                    break;
                case 6:
                    pointFB5 = p.b(aVar, f2);
                    continue;
                case 7:
                    pointFB6 = p.b(aVar, f2);
                    continue;
                default:
                    aVar.P();
                    continue;
            }
            linearInterpolator2 = linearInterpolator;
            jVar4 = jVar2;
        }
        PointF pointF10 = pointFB5;
        Interpolator interpolatorA4 = linearInterpolator2;
        boolean z7 = z4;
        Object obj4 = objA3;
        aVar.k();
        if (z7) {
            obj2 = obj4;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 != null && pointF4 != null && pointF5 != null && pointF2 != null) {
                    interpolatorA2 = a(pointF3, pointF5);
                    interpolatorA3 = a(pointF4, pointF2);
                    obj2 = objA4;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    aVar2 = new com.airbnb.lottie.value.a(jVar, obj4, obj2, interpolatorA4, fU2, (Float) null);
                } else {
                    aVar2 = new com.airbnb.lottie.value.a(jVar, obj4, obj2, interpolatorA2, interpolatorA3, fU2);
                }
                aVar2.o = pointF10;
                aVar2.p = pointFB6;
                return aVar2;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objA4;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            aVar2 = new com.airbnb.lottie.value.a(jVar, obj4, obj2, interpolatorA4, fU2, (Float) null);
        } else {
            aVar2 = new com.airbnb.lottie.value.a(jVar, obj4, obj2, interpolatorA4, fU2, (Float) null);
        }
        aVar2.o = pointF10;
        aVar2.p = pointFB6;
        return aVar2;
    }
}
