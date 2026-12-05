package in.swiggy.android.dash.tracking;

import in.swiggy.android.dash.tracking.map.MapViewModel;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41268a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dash.timeline.c f41269c;

    public /* synthetic */ d(in.swiggy.android.dash.timeline.c cVar, String str, int i2) {
        this.f41268a = i2;
        this.f41269c = cVar;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41268a;
        ConsumerSingleObserver consumerSingleObserver = null;
        String str = this.b;
        in.swiggy.android.dash.timeline.c cVar = this.f41269c;
        int i3 = 0;
        switch (i2) {
            case 0:
                f fVar = (f) cVar;
                ConsumerSingleObserver consumerSingleObserver2 = fVar.G;
                if (consumerSingleObserver2 != null && !consumerSingleObserver2.isDisposed()) {
                    consumerSingleObserver = consumerSingleObserver2;
                }
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(fVar.D.b(str).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                ConsumerSingleObserver consumerSingleObserver3 = new ConsumerSingleObserver(new e(new ExpandedMapViewModel$getTrackData$3(1, fVar.C, MapViewModel.class, "processDynamicData", "processDynamicData(Lin/swiggy/android/tejas/feature/tracking/model/consumable/TrackData;)V", 0), i3), new e(new in.swiggy.android.dagger.generated.c(7), 7));
                dVar.c(consumerSingleObserver3);
                fVar.G = consumerSingleObserver3;
                break;
            default:
                n nVar = (n) cVar;
                ConsumerSingleObserver consumerSingleObserver4 = nVar.f0;
                if (consumerSingleObserver4 != null && !consumerSingleObserver4.isDisposed()) {
                    consumerSingleObserver = consumerSingleObserver4;
                }
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                io.reactivex.internal.operators.single.d dVar2 = new io.reactivex.internal.operators.single.d(nVar.S.b(str).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                ConsumerSingleObserver consumerSingleObserver5 = new ConsumerSingleObserver(new e(new j(nVar, 11), 11), new e(new in.swiggy.android.dagger.generated.c(11), 12));
                dVar2.c(consumerSingleObserver5);
                nVar.f0 = consumerSingleObserver5;
                break;
        }
        return Unit.f87273a;
    }
}
