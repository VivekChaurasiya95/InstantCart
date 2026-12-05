package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38429a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38430c;

    public /* synthetic */ i0(h1 h1Var, Function1 function1) {
        this.f38429a = 3;
        this.f38430c = function1;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38429a;
        h1 h1Var = this.b;
        Function1 function1 = this.f38430c;
        switch (i2) {
            case 0:
                h1Var.setValue(in.swiggy.android.composer.feature.referral.data.d.f38179a);
                function1.invoke(h1Var);
                break;
            case 1:
                Boolean bool = Boolean.FALSE;
                h1Var.setValue(bool);
                function1.invoke(bool);
                break;
            case 2:
                h1Var.setValue(Boolean.FALSE);
                function1.invoke(Boolean.TRUE);
                break;
            default:
                Boolean bool2 = Boolean.TRUE;
                h1Var.setValue(bool2);
                function1.invoke(bool2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i0(h1 h1Var, Function1 function1, int i2) {
        this.f38429a = i2;
        this.b = h1Var;
        this.f38430c = function1;
    }
}
