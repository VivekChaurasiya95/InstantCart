package in.swiggy.android.cappingsdk.periodic.usecases;

import androidx.compose.foundation.lazy.b0;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.periodic.data.repo.a f31038a;

    public e(in.swiggy.android.cappingsdk.periodic.data.repo.a aVar) {
        aVar.getClass();
        this.f31038a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        if (r9.a(r6, r10, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(in.swiggy.android.cappingsdk.periodic.data.models.d dVar, ContinuationImpl continuationImpl) {
        PeriodicWidgetUpdateCountUsecase$invoke$1 periodicWidgetUpdateCountUsecase$invoke$1;
        int i2;
        in.swiggy.android.cappingsdk.periodic.data.models.d dVar2;
        if (continuationImpl instanceof PeriodicWidgetUpdateCountUsecase$invoke$1) {
            periodicWidgetUpdateCountUsecase$invoke$1 = (PeriodicWidgetUpdateCountUsecase$invoke$1) continuationImpl;
            int i3 = periodicWidgetUpdateCountUsecase$invoke$1.f31033f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                periodicWidgetUpdateCountUsecase$invoke$1.f31033f = i3 - Integer.MIN_VALUE;
            } else {
                periodicWidgetUpdateCountUsecase$invoke$1 = new PeriodicWidgetUpdateCountUsecase$invoke$1(this, continuationImpl);
            }
        } else {
            periodicWidgetUpdateCountUsecase$invoke$1 = new PeriodicWidgetUpdateCountUsecase$invoke$1(this, continuationImpl);
        }
        Object objB = periodicWidgetUpdateCountUsecase$invoke$1.f31031d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = periodicWidgetUpdateCountUsecase$invoke$1.f31033f;
        in.swiggy.android.cappingsdk.periodic.data.repo.a aVar = this.f31038a;
        if (i4 == 0) {
            l.b(objB);
            String str = dVar.f30977a;
            periodicWidgetUpdateCountUsecase$invoke$1.f31029a = dVar;
            periodicWidgetUpdateCountUsecase$invoke$1.b = dVar;
            i2 = 0;
            periodicWidgetUpdateCountUsecase$invoke$1.f31030c = 0;
            periodicWidgetUpdateCountUsecase$invoke$1.f31033f = 1;
            objB = in.swiggy.android.cappingsdk.periodic.data.repo.a.b(aVar, str, periodicWidgetUpdateCountUsecase$invoke$1);
            if (objB != coroutineSingletons) {
                dVar2 = dVar;
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            int i5 = periodicWidgetUpdateCountUsecase$invoke$1.f31030c;
            in.swiggy.android.cappingsdk.periodic.data.models.d dVar3 = periodicWidgetUpdateCountUsecase$invoke$1.b;
            dVar2 = periodicWidgetUpdateCountUsecase$invoke$1.f31029a;
            l.b(objB);
            i2 = i5;
            dVar = dVar3;
        } else {
            if (i4 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objB);
        }
        return Unit.f87273a;
        in.swiggy.android.cappingsdk.periodic.data.models.a aVar2 = (in.swiggy.android.cappingsdk.periodic.data.models.a) objB;
        if (aVar2 == null || !Intrinsics.e(aVar2.getJid(), dVar.f30978c)) {
            b0 b0Var = new b0(dVar2, aVar2 != null ? 1 + aVar2.getCurrentCount() : 1, 6);
            periodicWidgetUpdateCountUsecase$invoke$1.f31029a = null;
            periodicWidgetUpdateCountUsecase$invoke$1.b = null;
            periodicWidgetUpdateCountUsecase$invoke$1.f31030c = i2;
            periodicWidgetUpdateCountUsecase$invoke$1.f31033f = 2;
        }
        return Unit.f87273a;
    }
}
