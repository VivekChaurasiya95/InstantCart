package in.swiggy.android.restaurantlistingpage.repeatitems;

import in.swiggy.android.dish.dishviewmodels.t;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62866a;
    public final /* synthetic */ g b;

    public /* synthetic */ c(g gVar, int i2) {
        this.f62866a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62866a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                return new t(gVar, 5);
            case 1:
                Lazy lazy = gVar.Y;
                Integer num = (Integer) gVar.F.b;
                if (num != null && num.intValue() == 0) {
                    ((t) lazy.getF87262a()).a();
                } else {
                    ((t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            default:
                ((t) gVar.Y.getF87262a()).b();
                return Unit.f87273a;
        }
    }
}
