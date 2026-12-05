package androidx.compose.ui.graphics.colorspace;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f7030a;
    public static final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f7031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f7032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f7033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f7034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f7035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f7036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f7037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o f7038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f7039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o f7040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o f7041m;
    public static final o n;
    public static final o o;
    public static final o p;
    public static final o q;
    public static final o r;
    public static final j s;
    public static final j t;
    public static final o u;
    public static final o v;
    public static final o w;
    public static final k x;
    public static final b[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f7030a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        p pVar = new p(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        p pVar2 = new p(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        p pVar3 = new p(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f7031c = pVar3;
        p pVar4 = new p(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f7032d = pVar4;
        q qVar = i.f7051d;
        o oVar = new o("sRGB IEC61966-2.1", fArr, qVar, pVar, 0);
        f7033e = oVar;
        o oVar2 = new o("sRGB IEC61966-2.1 (Linear)", fArr, qVar, 1.0d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1);
        f7034f = oVar2;
        o oVar3 = new o("scRGB-nl IEC 61966-2-2:2003", fArr, qVar, null, new androidx.compose.ui.graphics.a(15), new androidx.compose.ui.graphics.a(16), -0.799f, 2.399f, pVar, 2);
        f7035g = oVar3;
        o oVar4 = new o("scRGB IEC 61966-2-2:2003", fArr, qVar, 1.0d, -0.5f, 7.499f, 3);
        f7036h = oVar4;
        o oVar5 = new o("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, qVar, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f7037i = oVar5;
        o oVar6 = new o("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, qVar, new p(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f7038j = oVar6;
        o oVar7 = new o("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new q(0.314f, 0.351f), 2.6d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 6);
        f7039k = oVar7;
        o oVar8 = new o("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, qVar, pVar, 7);
        f7040l = oVar8;
        double d2 = 0.2222222222222222d;
        double d3 = 0.081d;
        double d4 = 2.2222222222222223d;
        double d5 = 0.9099181073703367d;
        double d6 = 0.09008189262966333d;
        o oVar9 = new o("NTSC (1953)", fArr2, i.f7049a, new p(d4, d5, d6, d2, d3), 8);
        f7041m = oVar9;
        o oVar10 = new o("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, qVar, new p(d4, d5, d6, d2, d3), 9);
        n = oVar10;
        o oVar11 = new o("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, qVar, 2.2d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 10);
        o = oVar11;
        o oVar12 = new o("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, i.b, new p(1.8d, 1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0.0625d, 0.031248d), 11);
        p = oVar12;
        float[] fArr4 = {0.7347f, 0.2653f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0E-4f, -0.077f};
        q qVar2 = i.f7050c;
        o oVar13 = new o("SMPTE ST 2065-1:2012 ACES", fArr4, qVar2, 1.0d, -65504.0f, 65504.0f, 12);
        q = oVar13;
        o oVar14 = new o("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, qVar2, 1.0d, -65504.0f, 65504.0f, 13);
        r = oVar14;
        j jVar = new j(12884901889L, "Generic XYZ", 14, 1);
        s = jVar;
        j jVar2 = new j(12884901890L, "Generic L*a*b*", 15, 0);
        t = jVar2;
        o oVar15 = new o("None", fArr, qVar, pVar2, 16);
        u = oVar15;
        o oVar16 = new o("Hybrid Log Gamma encoding", fArr3, qVar, null, new androidx.compose.ui.graphics.a(17), new androidx.compose.ui.graphics.a(18), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, pVar3, 17);
        v = oVar16;
        o oVar17 = new o("Perceptual Quantizer encoding", fArr3, qVar, null, new androidx.compose.ui.graphics.a(19), new androidx.compose.ui.graphics.a(20), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, pVar4, 18);
        w = oVar17;
        k kVar = new k(19, "Oklab", 12884901890L);
        x = kVar;
        y = new b[]{oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9, oVar10, oVar11, oVar12, oVar13, oVar14, jVar, jVar2, oVar15, oVar16, oVar17, kVar};
    }

    public static double a(p pVar, double d2) {
        double d3 = d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = pVar.b;
        double d6 = pVar.f7072c;
        double d7 = pVar.f7073d;
        double d8 = pVar.f7074e;
        double d9 = pVar.f7075f;
        double d10 = d5 * d4;
        return (pVar.f7076g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(p pVar, double d2) {
        double d3 = d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d4 = 1.0d / pVar.b;
        double d5 = 1.0d / pVar.f7072c;
        double d6 = 1.0d / pVar.f7073d;
        double d7 = pVar.f7074e;
        double d8 = pVar.f7075f;
        double d9 = (d2 * d3) / (pVar.f7076g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(p pVar, double d2) {
        double d3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d4 = d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d5 = d2 * d4;
        double d6 = pVar.b;
        double d7 = pVar.f7073d;
        double dPow = (Math.pow(d5, d7) * pVar.f7072c) + d6;
        if (dPow >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d3 = dPow;
        }
        return Math.pow(d3 / ((Math.pow(d5, d7) * pVar.f7075f) + pVar.f7074e), pVar.f7076g) * d4;
    }

    public static double d(p pVar, double d2) {
        double d3 = d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -pVar.b;
        double d6 = pVar.f7074e;
        double d7 = 1.0d / pVar.f7076g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) / ((Math.pow(d4, d7) * (-pVar.f7075f)) + pVar.f7072c), 1.0d / pVar.f7073d) * d3;
    }
}
