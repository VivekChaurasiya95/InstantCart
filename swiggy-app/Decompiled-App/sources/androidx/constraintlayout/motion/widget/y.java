package androidx.constraintlayout.motion.widget;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Comparable {
    public static final String[] r = {"position", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.e f9413a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9419h;
    public int b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9420i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9421j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9422k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9423l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f9424m = null;
    public LinkedHashMap n = new LinkedHashMap();
    public int o = 0;
    public double[] p = new double[18];
    public double[] q = new double[18];

    public static boolean b(float f2, float f3) {
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            return Float.isNaN(f2) != Float.isNaN(f3);
        }
        return Math.abs(f2 - f3) > 1.0E-6f;
    }

    public static void e(float f2, float f3, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f8 = (float) dArr[i2];
            double d2 = dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f4 = f8;
            } else if (i3 == 2) {
                f6 = f8;
            } else if (i3 == 3) {
                f5 = f8;
            } else if (i3 == 4) {
                f7 = f8;
            }
        }
        float f9 = f4 - ((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * f5) / 2.0f);
        float f10 = f6 - ((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * f7) / 2.0f);
        fArr[0] = (((f5 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fArr[1] = (((f7 * 1.0f) + f10) * f3) + ((1.0f - f3) * f10) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void a(androidx.constraintlayout.widget.l lVar) {
        int iOrdinal;
        this.f9413a = androidx.constraintlayout.core.motion.utils.e.d(lVar.f9490d.f9509d);
        androidx.constraintlayout.widget.n nVar = lVar.f9490d;
        this.f9421j = nVar.f9510e;
        this.f9422k = nVar.b;
        this.f9420i = nVar.f9513h;
        this.b = nVar.f9511f;
        this.f9423l = lVar.f9491e.C;
        for (String str : lVar.f9493g.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) lVar.f9493g.get(str);
            if (aVar != null && (iOrdinal = aVar.f9432c.ordinal()) != 4 && iOrdinal != 5 && iOrdinal != 7) {
                this.n.put(str, aVar);
            }
        }
    }

    public final void c(double d2, int[] iArr, double[] dArr, float[] fArr, int i2) {
        float f2 = this.f9416e;
        float fCos = this.f9417f;
        float f3 = this.f9418g;
        float f4 = this.f9419h;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f5 = (float) dArr[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f2 = f5;
            } else if (i4 == 2) {
                fCos = f5;
            } else if (i4 == 3) {
                f3 = f5;
            } else if (i4 == 4) {
                f4 = f5;
            }
        }
        p pVar = this.f9424m;
        if (pVar != null) {
            float[] fArr2 = new float[2];
            pVar.b(d2, fArr2, new float[2]);
            float f6 = fArr2[0];
            float f7 = fArr2[1];
            double d3 = f2;
            double d4 = fCos;
            double dSin = Math.sin(d4) * d3;
            fCos = (float) ((((double) f7) - (Math.cos(d4) * d3)) - ((double) (f4 / 2.0f)));
            f2 = (float) ((dSin + ((double) f6)) - ((double) (f3 / 2.0f)));
        }
        fArr[i2] = (f3 / 2.0f) + f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fArr[i2 + 1] = (f4 / 2.0f) + fCos + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f9415d, ((y) obj).f9415d);
    }

    public final void d(float f2, float f3, float f4, float f5) {
        this.f9416e = f2;
        this.f9417f = f3;
        this.f9418g = f4;
        this.f9419h = f5;
    }

    public final void f(p pVar, y yVar) {
        double d2 = (((this.f9418g / 2.0f) + this.f9416e) - yVar.f9416e) - (yVar.f9418g / 2.0f);
        double d3 = (((this.f9419h / 2.0f) + this.f9417f) - yVar.f9417f) - (yVar.f9419h / 2.0f);
        this.f9424m = pVar;
        this.f9416e = (float) Math.hypot(d3, d2);
        if (Float.isNaN(this.f9423l)) {
            this.f9417f = (float) (Math.atan2(d3, d2) + 1.5707963267948966d);
        } else {
            this.f9417f = (float) Math.toRadians(this.f9423l);
        }
    }
}
