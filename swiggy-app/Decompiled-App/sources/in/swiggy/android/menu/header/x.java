package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56019a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ x(a0 a0Var, int i2) {
        this.f56019a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f56019a;
        a0 a0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    a0Var.e((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    Object objD = gVar.d();
                    objD.getClass();
                    in.swiggy.android.apputils.models.d dVar = (in.swiggy.android.apputils.models.d) objD;
                    a0Var.e(dVar);
                    if (Intrinsics.e(dVar.f30364a, a0Var.f55830l.mId) && (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                        a0Var.f55823e.m();
                    }
                }
                return Unit.f87273a;
            case 1:
                ((ObservableBoolean) obj).getClass();
                a0Var.e0.invoke();
                LambdaSubscriber lambdaSubscriber = a0Var.T;
                if (lambdaSubscriber != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber);
                }
                return Unit.f87273a;
            default:
                Boolean bool = (Boolean) obj;
                ObservableBoolean observableBoolean = a0Var.S;
                bool.getClass();
                observableBoolean.f(bool.booleanValue());
                return Unit.f87273a;
        }
    }
}
