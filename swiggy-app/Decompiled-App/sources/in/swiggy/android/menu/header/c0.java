package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55846a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ c0(d0 d0Var, int i2) {
        this.f55846a = i2;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f55846a;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                ((ObservableBoolean) obj).getClass();
                d0Var.W1.invoke();
                LambdaSubscriber lambdaSubscriber = d0Var.O;
                if (lambdaSubscriber != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber);
                }
                return Unit.f87273a;
            case 1:
                Boolean bool = (Boolean) obj;
                ObservableBoolean observableBoolean = d0Var.Q;
                bool.getClass();
                observableBoolean.f(bool.booleanValue());
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    d0Var.b4((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    Object objD = gVar.d();
                    objD.getClass();
                    in.swiggy.android.apputils.models.d dVar = (in.swiggy.android.apputils.models.d) objD;
                    d0Var.b4(dVar);
                    if (Intrinsics.e(dVar.f30364a, d0Var.w.mId) && (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                        d0Var.f55854i.m();
                    }
                }
                return Unit.f87273a;
        }
    }
}
