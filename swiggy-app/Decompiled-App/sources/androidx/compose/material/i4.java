package androidx.compose.material;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i4 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5656a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5662h;

    public /* synthetic */ i4(androidx.compose.ui.layout.t1 t1Var, androidx.compose.ui.layout.t1 t1Var2, androidx.compose.ui.layout.b1 b1Var, int i2, int i3, Integer num, Integer num2) {
        this.f5658d = t1Var;
        this.f5659e = t1Var2;
        this.f5660f = b1Var;
        this.b = i2;
        this.f5657c = i3;
        this.f5661g = num;
        this.f5662h = num2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5656a;
        Object obj2 = this.f5662h;
        Object obj3 = this.f5660f;
        Object obj4 = this.f5659e;
        Object obj5 = this.f5658d;
        switch (i2) {
            case 0:
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj5;
                androidx.compose.ui.layout.t1 t1Var2 = (androidx.compose.ui.layout.t1) obj4;
                androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj3;
                Integer num = (Integer) this.f5661g;
                Integer num2 = (Integer) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int i3 = this.f5657c;
                if (t1Var != null && t1Var2 != null) {
                    num.getClass();
                    int iIntValue = num.intValue();
                    num2.getClass();
                    int iIntValue2 = num2.intValue();
                    float f2 = j4.b;
                    int iS = b1Var.S(2.0f) + b1Var.S(iIntValue == iIntValue2 ? 14.0f : 6.0f);
                    int iB0 = (b1Var.B0(j4.f5691a) + t1Var2.b) - iIntValue;
                    int i4 = t1Var.f7711a;
                    int i5 = this.b;
                    int i6 = (i3 - iIntValue2) - iS;
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var, (i5 - i4) / 2, i6);
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var2, (i5 - t1Var2.f7711a) / 2, i6 - iB0);
                } else if (t1Var != null) {
                    float f3 = j4.b;
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, (i3 - t1Var.b) / 2);
                } else if (t1Var2 != null) {
                    float f4 = j4.b;
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var2, 0, (i3 - t1Var2.b) / 2);
                }
                break;
            default:
                ((in.swiggy.android.mxn_common.interfaces.a) obj).getClass();
                androidx.databinding.z binding = ((in.swiggy.android.mxn_common.interfaces.a) ((View) obj4)).getBinding();
                binding.getClass();
                int i7 = ((Ref$IntRef) obj3).f87427a;
                Object obj6 = this.f5661g;
                obj6.getClass();
                ((in.swiggy.android.mxn_common.bindingadapters.e) obj5).B(binding, i7, obj6, this.b, (in.swiggy.android.mxn_common.bindingadapters.d) obj2, this.f5657c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i4(in.swiggy.android.mxn_common.bindingadapters.e eVar, View view, Ref$IntRef ref$IntRef, Object obj, int i2, in.swiggy.android.mxn_common.bindingadapters.d dVar, int i3) {
        this.f5658d = eVar;
        this.f5659e = view;
        this.f5660f = ref$IntRef;
        this.f5661g = obj;
        this.b = i2;
        this.f5662h = dVar;
        this.f5657c = i3;
    }
}
