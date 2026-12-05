package in.swiggy.android.mxn.utils;

import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Float f60092a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Float f60093c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Float f60095e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Float f60097g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static in.swiggy.android.commons.utils.contextservice.c f60099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static k f60100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f60101k;
    public static final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f60094d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f60096f = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f60098h = new ArrayList();

    public static float a(int i2, int i3) {
        k kVar = f60100j;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        float fQ = kVar.q() - i3;
        in.swiggy.android.commons.utils.contextservice.c cVar = f60099i;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        float fD = fQ - (in.swiggy.android.utils.k.d(60.0f, cVar) * i2);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = f60099i;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        float fD2 = fD - in.swiggy.android.utils.k.d(32.0f, cVar2);
        int i4 = i2 - 1;
        float f2 = i4 * 2;
        in.swiggy.android.commons.utils.contextservice.c cVar3 = f60099i;
        if (cVar3 != null) {
            return ((in.swiggy.android.utils.k.d(6.0f, cVar3) * f2) + fD2) / i4;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public static float b(float f2, int i2, int i3) {
        in.swiggy.android.commons.utils.contextservice.c cVar = f60099i;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        float fD = ((f2 + in.swiggy.android.utils.k.d(60.0f, cVar)) * i2) + i3;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = f60099i;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        float fD2 = in.swiggy.android.utils.k.d(21.0f, cVar2) + fD;
        float f3 = i2 * 2;
        in.swiggy.android.commons.utils.contextservice.c cVar3 = f60099i;
        if (cVar3 != null) {
            return fD2 - (in.swiggy.android.utils.k.d(6.0f, cVar3) * f3);
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public static boolean c() {
        return f60101k;
    }

    public static void d(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        ArrayList arrayList = f60098h;
        ArrayList arrayList2 = f60096f;
        ArrayList arrayList3 = f60094d;
        ArrayList arrayList4 = b;
        try {
            if (f60101k) {
                return;
            }
            f60099i = cVar;
            f60100j = kVar;
            f60092a = Float.valueOf(a(4, 0));
            f60093c = Float.valueOf(a(5, 0));
            f60095e = Float.valueOf(a(2, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_72dp) * 2));
            f60097g = Float.valueOf(a(3, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp) * 2));
            if (f60092a != null) {
                for (int i2 = 0; i2 < 4; i2++) {
                    Float f2 = f60092a;
                    f2.getClass();
                    arrayList4.add(Float.valueOf(b(f2.floatValue(), i2, 0)));
                }
            }
            if (f60093c != null) {
                for (int i3 = 0; i3 < 5; i3++) {
                    Float f3 = f60093c;
                    f3.getClass();
                    arrayList3.add(Float.valueOf(b(f3.floatValue(), i3, 0)));
                }
            }
            Float f4 = f60095e;
            if (f4 != null) {
                float fFloatValue = f4.floatValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    arrayList2.add(Float.valueOf(b(fFloatValue, i4, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_72dp))));
                }
            }
            Float f5 = f60097g;
            if (f5 != null) {
                float fFloatValue2 = f5.floatValue();
                for (int i5 = 0; i5 < 3; i5++) {
                    arrayList.add(Float.valueOf(b(fFloatValue2, i5, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp))));
                }
            }
            f60101k = true;
        } catch (Exception unused) {
            if (f60101k) {
                return;
            }
            f60101k = false;
            f60093c = null;
            f60092a = null;
            f60097g = null;
            f60095e = null;
            arrayList4.clear();
            arrayList3.clear();
            arrayList2.clear();
            arrayList.clear();
        }
    }
}
