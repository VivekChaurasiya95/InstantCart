package in.swiggy.android.dish.dishviewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43517a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ a(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f43517a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f43517a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                ((d) aVar).W3();
                break;
            case 1:
                u uVar = (u) aVar;
                uVar.W3();
                in.swiggy.android.listingkit.handlers.a aVar2 = uVar.f43689g.f43703i;
                if (aVar2 != null) {
                    aVar2.Q0(uVar.f43686d);
                }
                break;
            default:
                ((i0) aVar).k();
                break;
        }
        return Unit.f87273a;
    }
}
