package in.swiggy.android.composer.feature.referral.ui.pop;

import androidx.compose.runtime.i0;
import in.swiggy.android.composer.feature.referral.data.c1;
import in.swiggy.android.dodigitalmenu.ui.compose.DMArrowDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38559a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f38560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f38561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f38564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f38565h;

    public /* synthetic */ t(androidx.compose.ui.q qVar, androidx.compose.ui.q qVar2, boolean z, float f2, DMArrowDirection dMArrowDirection, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.internal.f fVar2, int i2) {
        this.b = qVar;
        this.f38562e = qVar2;
        this.f38560c = z;
        this.f38561d = f2;
        this.f38563f = dMArrowDirection;
        this.f38564g = fVar;
        this.f38565h = fVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38559a;
        Object obj3 = this.b;
        kotlin.f fVar = this.f38565h;
        Object obj4 = this.f38563f;
        kotlin.f fVar2 = this.f38564g;
        Object obj5 = this.f38562e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                m.s((c1) obj5, this.f38561d, (Function0) obj4, this.f38560c, (Function0) fVar2, (Function0) fVar, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.compose.l.b((androidx.compose.ui.q) obj3, (androidx.compose.ui.q) obj5, this.f38560c, this.f38561d, (DMArrowDirection) obj4, (androidx.compose.runtime.internal.f) fVar2, (androidx.compose.runtime.internal.f) fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1769479));
                break;
            default:
                in.swiggy.android.widget.primary.filters.compose.kit.l lVar = (in.swiggy.android.widget.primary.filters.compose.kit.l) obj5;
                Function1 function1 = (Function1) fVar2;
                Function0 function0 = (Function0) obj4;
                Function1 function2 = (Function1) fVar;
                Function1 function3 = (Function1) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.primary.filters.compose.l.i(lVar, function1, function0, function2, function3, this.f38561d, this.f38560c, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ t(c1 c1Var, float f2, Function0 function0, boolean z, Function0 function1, Function0 function2, androidx.compose.ui.q qVar, int i2) {
        this.f38562e = c1Var;
        this.f38561d = f2;
        this.f38563f = function0;
        this.f38560c = z;
        this.f38564g = function1;
        this.f38565h = function2;
        this.b = qVar;
    }

    public /* synthetic */ t(in.swiggy.android.widget.primary.filters.compose.kit.l lVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, float f2, boolean z) {
        this.f38562e = lVar;
        this.f38564g = function1;
        this.f38563f = function0;
        this.f38565h = function2;
        this.b = function3;
        this.f38561d = f2;
        this.f38560c = z;
    }
}
