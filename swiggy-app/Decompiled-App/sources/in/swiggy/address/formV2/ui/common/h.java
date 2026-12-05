package in.swiggy.address.formV2.ui.common;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28228a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f28229c;

    public /* synthetic */ h(Function0 function0, Function0 function1, int i2) {
        this.f28228a = i2;
        this.b = function0;
        this.f28229c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28228a;
        Function0 function0 = this.f28229c;
        Function0 function1 = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b.f(function1, function0, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                b.e(function1, function0, mVar, j.t(1));
                break;
            case 2:
                num.getClass();
                b.f(function1, function0, mVar, j.t(1));
                break;
            case 3:
                num.getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.b(function1, function0, mVar, j.t(1));
                break;
            case 4:
                int iIntValue2 = num.intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    com.facebook.appevents.ml.g.f(function1, function0, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 5:
                num.getClass();
                com.facebook.appevents.ml.g.g(function1, function0, mVar, j.t(7));
                break;
            default:
                num.getClass();
                com.facebook.appevents.ml.g.f(function1, function0, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(Function0 function0, Function0 function1, int i2, int i3) {
        this.f28228a = i3;
        this.b = function0;
        this.f28229c = function1;
    }
}
