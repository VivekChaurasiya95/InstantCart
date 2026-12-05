package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49363a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ d(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f49363a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        int i3 = this.f49363a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i3) {
            case 0:
                f.A4((f) aVar, null, 3);
                break;
            default:
                n0 n0Var = (n0) aVar;
                ObservableBoolean observableBoolean = (ObservableBoolean) obj;
                observableBoolean.getClass();
                ObservableInt observableInt = n0Var.f49427m;
                ObservableBoolean observableBoolean2 = n0Var.f49425k;
                boolean z = observableBoolean.b;
                if (z && observableBoolean2.b) {
                    i2 = in.swiggy.android.commonapp.g.rounded_corners_selected_border_trial_plan_with_gradient_16dp;
                } else {
                    i2 = (!z || observableBoolean2.b) ? in.swiggy.android.commonapp.g.rounded_corners_with_grey_border_16dp : in.swiggy.android.commonapp.g.rounded_corners_with_orange_border_v2_16dp;
                }
                observableInt.f(i2);
                break;
        }
        return Unit.f87273a;
    }
}
