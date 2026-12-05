package in.swiggy.android.feature.landing.viewmodel;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49360a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ b0(d0 d0Var, int i2) {
        this.f49360a = i2;
        this.b = d0Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [in.swiggy.android.feature.landing.viewmodel.c0] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49360a;
        final d0 d0Var = this.b;
        switch (i2) {
            case 0:
                io.reactivex.disposables.a aVar = d0Var.v;
                aVar.getClass();
                return new in.swiggy.android.menu.componentviewmodel.pop.c(aVar, new kotlin.jvm.functions.i() { // from class: in.swiggy.android.feature.landing.viewmodel.c0
                    @Override // kotlin.jvm.functions.i
                    public final Object d(SpannableString spannableString, Integer num, Integer num2, Float f2, Boolean bool, Object obj, Boolean bool2, Object obj2, Integer num3) {
                        int iIntValue = num.intValue();
                        ((Boolean) obj2).getClass();
                        String string = spannableString.toString();
                        if (string == null) {
                            string = "";
                        }
                        boolean zT = StringsKt.T(string);
                        d0 d0Var2 = d0Var;
                        ObservableBoolean observableBoolean = d0Var2.H;
                        if (zT) {
                            observableBoolean.f(false);
                        } else {
                            observableBoolean.f(true);
                            d0Var2.F.f(string);
                        }
                        d0Var2.G.f(iIntValue);
                        return Unit.f87273a;
                    }
                }, new b0(d0Var, 1), new in.swiggy.android.analytics.newrelic.h(19), new b0(d0Var, 2));
            case 1:
                d0Var.F.f("");
                d0Var.H.f(false);
                return Unit.f87273a;
            default:
                d0Var.E.invoke();
                return Unit.f87273a;
        }
    }
}
