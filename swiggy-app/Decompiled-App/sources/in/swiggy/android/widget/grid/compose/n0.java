package in.swiggy.android.widget.grid.compose;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71674a = 1;
    public final /* synthetic */ i1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f71675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f71676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f71678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.k0 f71679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f71680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f71681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f71682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f71683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f71684l;

    public /* synthetic */ n0(i1 i1Var, List list, n1 n1Var, float f2, o1 o1Var, androidx.compose.foundation.lazy.d0 d0Var, int i2, boolean z, j1 j1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, int i3) {
        this.b = i1Var;
        this.f71675c = list;
        this.f71681i = n1Var;
        this.f71676d = f2;
        this.f71682j = o1Var;
        this.f71683k = d0Var;
        this.f71677e = i2;
        this.f71678f = z;
        this.f71684l = j1Var;
        this.f71679g = k0Var;
        this.f71680h = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71674a;
        Object obj3 = this.f71684l;
        Object obj4 = this.f71683k;
        Object obj5 = this.f71682j;
        Object obj6 = this.f71681i;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                f.b(this.b, this.f71675c, this.f71678f, this.f71677e, (LinkedHashMap) obj6, (Float) obj5, (Float) obj4, this.f71676d, this.f71679g, this.f71680h, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                f.d(this.b, this.f71675c, (n1) obj6, this.f71676d, (o1) obj5, (androidx.compose.foundation.lazy.d0) obj4, this.f71677e, this.f71678f, (j1) obj3, this.f71679g, this.f71680h, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n0(i1 i1Var, List list, boolean z, int i2, LinkedHashMap linkedHashMap, Float f2, Float f3, float f4, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.ui.q qVar, int i3) {
        this.b = i1Var;
        this.f71675c = list;
        this.f71678f = z;
        this.f71677e = i2;
        this.f71681i = linkedHashMap;
        this.f71682j = f2;
        this.f71683k = f3;
        this.f71676d = f4;
        this.f71679g = k0Var;
        this.f71680h = function0;
        this.f71684l = qVar;
    }
}
