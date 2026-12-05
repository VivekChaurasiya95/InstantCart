package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableBoolean;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42516a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ c(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f42516a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f42516a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) aVar;
                ((ObservableBoolean) obj).getClass();
                in.swiggy.android.listingkit.handlers.c cVar = fVar.f42525h;
                if (cVar != null) {
                    cVar.a1();
                }
                LambdaSubscriber lambdaSubscriber = fVar.r;
                if (lambdaSubscriber != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber);
                }
                fVar.q.dispose();
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                ObservableBoolean observableBoolean = ((f) aVar).p;
                bool.getClass();
                observableBoolean.f(bool.booleanValue());
                break;
            default:
                s sVar = (s) aVar;
                if (((Boolean) obj).booleanValue()) {
                    sVar.l4();
                }
                break;
        }
        return Unit.f87273a;
    }
}
