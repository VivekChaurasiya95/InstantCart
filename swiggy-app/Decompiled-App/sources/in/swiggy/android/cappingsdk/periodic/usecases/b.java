package in.swiggy.android.cappingsdk.periodic.usecases;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.periodic.data.repo.a f31035a;

    public b(in.swiggy.android.cappingsdk.periodic.data.repo.a aVar) {
        aVar.getClass();
        this.f31035a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        PeriodicWidgetGetCountUsecase$invoke$1 periodicWidgetGetCountUsecase$invoke$1;
        if (continuationImpl instanceof PeriodicWidgetGetCountUsecase$invoke$1) {
            periodicWidgetGetCountUsecase$invoke$1 = (PeriodicWidgetGetCountUsecase$invoke$1) continuationImpl;
            int i2 = periodicWidgetGetCountUsecase$invoke$1.f31020c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                periodicWidgetGetCountUsecase$invoke$1.f31020c = i2 - Integer.MIN_VALUE;
            } else {
                periodicWidgetGetCountUsecase$invoke$1 = new PeriodicWidgetGetCountUsecase$invoke$1(this, continuationImpl);
            }
        } else {
            periodicWidgetGetCountUsecase$invoke$1 = new PeriodicWidgetGetCountUsecase$invoke$1(this, continuationImpl);
        }
        Object objB = periodicWidgetGetCountUsecase$invoke$1.f31019a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = periodicWidgetGetCountUsecase$invoke$1.f31020c;
        if (i3 == 0) {
            l.b(objB);
            periodicWidgetGetCountUsecase$invoke$1.f31020c = 1;
            objB = in.swiggy.android.cappingsdk.periodic.data.repo.a.b(this.f31035a, str, periodicWidgetGetCountUsecase$invoke$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objB);
        }
        in.swiggy.android.cappingsdk.periodic.data.models.a aVar = (in.swiggy.android.cappingsdk.periodic.data.models.a) objB;
        return new Integer(aVar != null ? aVar.getCurrentCount() : 0);
    }
}
