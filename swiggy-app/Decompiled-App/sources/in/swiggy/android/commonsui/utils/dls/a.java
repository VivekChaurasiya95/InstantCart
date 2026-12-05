package in.swiggy.android.commonsui.utils.dls;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements in.swiggy.android.dls.imageloading.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f32565a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.core.internal.utils.f f32566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f32568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f32569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f32572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BusinessLine f32573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f32574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f32576m;

    public a(in.swiggy.android.commons.utils.contextservice.c cVar, com.moengage.core.internal.utils.f fVar, boolean z, Integer num, Integer num2, boolean z2, boolean z3, boolean z4, BusinessLine businessLine, boolean z5, boolean z6, boolean z7) {
        cVar.getClass();
        businessLine.getClass();
        this.f32565a = new LinkedHashMap();
        this.b = cVar;
        this.f32566c = fVar;
        this.f32567d = z;
        this.f32568e = num;
        this.f32569f = num2;
        this.f32570g = z2;
        this.f32571h = z3;
        this.f32572i = z4;
        this.f32573j = businessLine;
        this.f32574k = z5;
        this.f32575l = z6;
        this.f32576m = z7;
    }

    public static String e(int i2, int i3, String str) {
        return in.swiggy.android.commons.utils.imageutil.g.f31991c + str + i2 + i3;
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String a(String str, int i2, int i3, Map map) {
        str.getClass();
        String str2 = (String) this.f32565a.get(e(i2, i3, str));
        return str2 == null ? c(str, i2, i3, map) : str2;
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String b(int i2, int i3, String str) {
        str.getClass();
        String str2 = (String) this.f32565a.get(e(i2, i3, str));
        return str2 == null ? c(str, i2, i3, null) : str2;
    }

    public final String c(String str, int i2, int i3, Map map) {
        String strD;
        Integer num;
        str.getClass();
        Integer num2 = this.f32568e;
        if (num2 == null || (num = this.f32569f) == null) {
            strD = null;
        } else {
            int iIntValue = num2.intValue();
            int iIntValue2 = num.intValue();
            if (iIntValue2 <= 0 || iIntValue <= 0) {
                strD = d(str, i2, i3, map);
            } else {
                Pair pairF = f(iIntValue, iIntValue2);
                strD = d(str, ((Number) pairF.b).intValue(), ((Number) pairF.f87263a).intValue(), map);
            }
        }
        if (strD == null) {
            Pair pairF2 = f(i3, i2);
            strD = d(str, ((Number) pairF2.b).intValue(), ((Number) pairF2.f87263a).intValue(), map);
        }
        this.f32565a.put(e(i2, i3, str), strD);
        return strD;
    }

    public final String d(String str, int i2, int i3, Map map) {
        Pair pair;
        str.getClass();
        if (this.f32572i) {
            in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.f32566c.f24608a;
            if (i2 <= 0 || i3 <= 0) {
                pair = new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
            } else {
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                float fN = bVar.N(i2);
                float fN2 = bVar.N(i3);
                float f2 = fN2 / fN;
                float f3 = 50.0f;
                if (fN2 >= 50.0f) {
                    if (fN2 < 150.0f) {
                        f3 = 100.0f;
                    } else {
                        f3 = 300.0f;
                        if (fN2 >= 300.0f) {
                            f3 = 400.0f;
                            if (fN2 >= 400.0f) {
                                f3 = 500.0f;
                                if (fN2 >= 500.0f) {
                                    f3 = 600.0f;
                                    if (fN2 >= 600.0f) {
                                        f3 = 700.0f;
                                    }
                                }
                            }
                        }
                    }
                }
                float fT = bVar.t();
                float f4 = 1.0f;
                if (fT > 1.0f) {
                    f4 = 1.5f;
                    if (fT > 1.5f) {
                        f4 = 2.0f;
                        if (fT > 2.0f) {
                            f4 = 2.5f;
                        }
                    }
                }
                float f5 = f3 * f4;
                pair = new Pair(Integer.valueOf((int) (f5 / f2)), Integer.valueOf((int) f5));
            }
            i2 = ((Number) pair.f87263a).intValue();
            i3 = ((Number) pair.b).intValue();
        }
        int i4 = i2;
        int i5 = i3;
        boolean z = this.f32571h;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.b;
        boolean z2 = this.f32567d;
        if (z) {
            return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).C(i5, i4, this.f32573j, str, map, z2, this.f32570g);
        }
        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(i4, i5, str, z2, this.f32570g, this.f32573j, map, this.f32575l, this.f32576m);
    }

    public final Pair f(int i2, int i3) {
        if (this.f32574k) {
            ((in.swiggy.android.commons.utils.contextservice.b) this.b).getClass();
            if (in.swiggy.android.commons.utils.imageutil.g.o) {
                return new Pair(Integer.valueOf((int) (i2 * 1.4f)), Integer.valueOf((int) (i3 * 1.4f)));
            }
        }
        return new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public /* synthetic */ a(in.swiggy.android.commons.utils.contextservice.c cVar, com.moengage.core.internal.utils.f fVar, boolean z, Integer num, Integer num2, boolean z2, boolean z3) {
        this(cVar, fVar, z, num, num2, z2, z3, false, ((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), false, false, false);
    }
}
