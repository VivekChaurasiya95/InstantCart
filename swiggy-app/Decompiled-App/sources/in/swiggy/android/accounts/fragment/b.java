package in.swiggy.android.accounts.fragment;

import in.swiggy.android.accounts.utils.e;
import in.swiggy.android.accounts.viewmodel.i0;
import in.swiggy.android.accounts.viewmodel.l0;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29583a;
    public final /* synthetic */ i0 b;

    public /* synthetic */ b(i0 i0Var, int i2) {
        this.f29583a = i2;
        this.b = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29583a;
        i0 i0Var = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = AccountFragment.U1;
                l0 l0Var = i0Var.X;
                if (l0Var != null) {
                    l0Var.h4(zBooleanValue);
                }
                return Unit.f87273a;
            case 1:
                h.a aVar = (h.a) obj;
                int i4 = AccountFragment.U1;
                aVar.getClass();
                return e.a(aVar, i0Var.X);
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                i0Var.R.invoke(EdmRatingType.delivery, num);
                return Unit.f87273a;
            case 3:
                Integer num2 = (Integer) obj;
                num2.getClass();
                i0Var.R.invoke(EdmRatingType.restaurant, num2);
                return Unit.f87273a;
            case 4:
                Integer num3 = (Integer) obj;
                num3.getClass();
                i0Var.R.invoke(EdmRatingType.restaurant, num3);
                return Unit.f87273a;
            default:
                Integer num4 = (Integer) obj;
                num4.getClass();
                i0Var.R.invoke(EdmRatingType.delivery, num4);
                return Unit.f87273a;
        }
    }
}
