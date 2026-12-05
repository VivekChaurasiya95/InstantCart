package in.swiggy.android.dagger;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class a9 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39328a;
    public final /* synthetic */ ConsumerSingleObserver b;

    public /* synthetic */ a9(ConsumerSingleObserver consumerSingleObserver, int i2) {
        this.f39328a = i2;
        this.b = consumerSingleObserver;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f39328a;
        ConsumerSingleObserver consumerSingleObserver = this.b;
        switch (i2) {
            case 0:
                DisposableHelper.dispose(consumerSingleObserver);
                break;
            case 1:
                DisposableHelper.dispose(consumerSingleObserver);
                break;
            case 2:
                DisposableHelper.dispose(consumerSingleObserver);
                break;
            case 3:
                DisposableHelper.dispose(consumerSingleObserver);
                break;
            case 4:
                DisposableHelper.dispose(consumerSingleObserver);
                break;
            default:
                DisposableHelper.dispose(consumerSingleObserver);
                break;
        }
        return Unit.f87273a;
    }
}
