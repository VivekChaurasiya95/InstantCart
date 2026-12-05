package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9362c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9361a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public int b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f9363d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9364e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9365f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9366g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9367h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9368i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9369j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9370k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9371l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9372m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public float n = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public float o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public float p = Float.NaN;
    public float q = Float.NaN;

    public static boolean b(float f2, float f3) {
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            return Float.isNaN(f2) != Float.isNaN(f3);
        }
        return Math.abs(f2 - f3) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(int i2, HashMap map) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.l lVar = (androidx.constraintlayout.motion.utils.l) map.get(str);
            if (lVar != null) {
                str.getClass();
                byte b = -1;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            b = 0;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            b = 1;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b = 7;
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            b = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            b = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            b = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b = 11;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b = 12;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b = 13;
                        }
                        break;
                }
                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                switch (b) {
                    case 0:
                        if (!Float.isNaN(this.f9367h)) {
                            f2 = this.f9367h;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 1:
                        if (!Float.isNaN(this.f9361a)) {
                            f2 = this.f9361a;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 2:
                        if (!Float.isNaN(this.f9372m)) {
                            f2 = this.f9372m;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 3:
                        if (!Float.isNaN(this.n)) {
                            f2 = this.n;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 4:
                        if (!Float.isNaN(this.o)) {
                            f2 = this.o;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 5:
                        if (!Float.isNaN(this.q)) {
                            f2 = this.q;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 6:
                        lVar.b(Float.isNaN(this.f9368i) ? 1.0f : this.f9368i, i2);
                        break;
                    case 7:
                        lVar.b(Float.isNaN(this.f9369j) ? 1.0f : this.f9369j, i2);
                        break;
                    case 8:
                        if (!Float.isNaN(this.f9370k)) {
                            f2 = this.f9370k;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 9:
                        if (!Float.isNaN(this.f9371l)) {
                            f2 = this.f9371l;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 10:
                        if (!Float.isNaN(this.f9366g)) {
                            f2 = this.f9366g;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 11:
                        if (!Float.isNaN(this.f9365f)) {
                            f2 = this.f9365f;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 12:
                        if (!Float.isNaN(this.p)) {
                            f2 = this.p;
                        }
                        lVar.b(f2, i2);
                        break;
                    case 13:
                        lVar.b(Float.isNaN(this.f9364e) ? 1.0f : this.f9364e, i2);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            LinkedHashMap linkedHashMap = this.f9363d;
                            if (linkedHashMap.containsKey(str2)) {
                                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) linkedHashMap.get(str2);
                                if (lVar instanceof androidx.constraintlayout.motion.utils.i) {
                                    ((androidx.constraintlayout.motion.utils.i) lVar).f9213f.append(i2, aVar);
                                } else {
                                    Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i2 + ", value" + aVar.a() + lVar);
                                }
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                        }
                        break;
                }
            }
        }
    }

    public final void c(Rect rect, androidx.constraintlayout.widget.q qVar, int i2, int i3) {
        rect.width();
        rect.height();
        androidx.constraintlayout.widget.l lVarN = qVar.n(i3);
        androidx.constraintlayout.widget.o oVar = lVarN.f9489c;
        androidx.constraintlayout.widget.n nVar = lVarN.f9490d;
        int i4 = oVar.f9520c;
        this.b = i4;
        int i5 = oVar.b;
        this.f9362c = i5;
        this.f9364e = (i5 == 0 || i4 != 0) ? oVar.f9521d : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.constraintlayout.widget.p pVar = lVarN.f9492f;
        boolean z = pVar.f9534m;
        this.f9365f = pVar.n;
        this.f9366g = pVar.b;
        this.f9367h = pVar.f9524c;
        this.f9361a = pVar.f9525d;
        this.f9368i = pVar.f9526e;
        this.f9369j = pVar.f9527f;
        this.f9370k = pVar.f9528g;
        this.f9371l = pVar.f9529h;
        this.f9372m = pVar.f9531j;
        this.n = pVar.f9532k;
        this.o = pVar.f9533l;
        androidx.constraintlayout.core.motion.utils.e.d(nVar.f9509d);
        this.p = nVar.f9513h;
        this.q = lVarN.f9489c.f9522e;
        for (String str : lVarN.f9493g.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) lVarN.f9493g.get(str);
            int iOrdinal = aVar.f9432c.ordinal();
            if (iOrdinal != 4 && iOrdinal != 5 && iOrdinal != 7) {
                this.f9363d.put(str, aVar);
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return;
                    }
                }
            }
            float f2 = this.f9366g + 90.0f;
            this.f9366g = f2;
            if (f2 > 180.0f) {
                this.f9366g = f2 - 360.0f;
                return;
            }
            return;
        }
        this.f9366g -= 90.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((n) obj).getClass();
        return Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
