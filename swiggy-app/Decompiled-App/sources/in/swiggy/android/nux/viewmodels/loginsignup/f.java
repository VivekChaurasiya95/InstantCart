package in.swiggy.android.nux.viewmodels.loginsignup;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61063a;
    public final /* synthetic */ n b;

    public /* synthetic */ f(n nVar, int i2) {
        this.f61063a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f61063a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(nVar.f4().a(nVar.W ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonsui.ui.f.candy_blue08));
            case 1:
                return Integer.valueOf(nVar.f4().p());
            case 2:
                return nVar.f4().getString(in.swiggy.android.nux_kit.c.enter_otp);
            default:
                nVar.D4(nVar.R ? "Whatsapp" : "Sms-manual");
                return Unit.f87273a;
        }
    }
}
