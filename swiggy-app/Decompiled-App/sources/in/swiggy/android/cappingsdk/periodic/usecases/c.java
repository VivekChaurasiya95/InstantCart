package in.swiggy.android.cappingsdk.periodic.usecases;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.periodic.data.repo.a f31036a;

    public c(in.swiggy.android.cappingsdk.periodic.data.repo.a aVar) {
        aVar.getClass();
        this.f31036a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
    
        if (r9.a(r4, r11, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(in.swiggy.android.cappingsdk.periodic.data.models.d dVar, ContinuationImpl continuationImpl) {
        PeriodicWidgetResetCountUsecase$invoke$1 periodicWidgetResetCountUsecase$invoke$1;
        int i2;
        in.swiggy.android.cappingsdk.periodic.data.models.d dVar2;
        if (continuationImpl instanceof PeriodicWidgetResetCountUsecase$invoke$1) {
            periodicWidgetResetCountUsecase$invoke$1 = (PeriodicWidgetResetCountUsecase$invoke$1) continuationImpl;
            int i3 = periodicWidgetResetCountUsecase$invoke$1.f31025f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                periodicWidgetResetCountUsecase$invoke$1.f31025f = i3 - Integer.MIN_VALUE;
            } else {
                periodicWidgetResetCountUsecase$invoke$1 = new PeriodicWidgetResetCountUsecase$invoke$1(this, continuationImpl);
            }
        } else {
            periodicWidgetResetCountUsecase$invoke$1 = new PeriodicWidgetResetCountUsecase$invoke$1(this, continuationImpl);
        }
        Object objB = periodicWidgetResetCountUsecase$invoke$1.f31023d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = periodicWidgetResetCountUsecase$invoke$1.f31025f;
        in.swiggy.android.cappingsdk.periodic.data.repo.a aVar = this.f31036a;
        if (i4 == 0) {
            l.b(objB);
            String str = dVar.f30977a;
            periodicWidgetResetCountUsecase$invoke$1.f31021a = dVar;
            periodicWidgetResetCountUsecase$invoke$1.b = dVar;
            i2 = 0;
            periodicWidgetResetCountUsecase$invoke$1.f31022c = 0;
            periodicWidgetResetCountUsecase$invoke$1.f31025f = 1;
            objB = in.swiggy.android.cappingsdk.periodic.data.repo.a.b(aVar, str, periodicWidgetResetCountUsecase$invoke$1);
            if (objB != coroutineSingletons) {
                dVar2 = dVar;
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            int i5 = periodicWidgetResetCountUsecase$invoke$1.f31022c;
            in.swiggy.android.cappingsdk.periodic.data.models.d dVar3 = periodicWidgetResetCountUsecase$invoke$1.b;
            dVar2 = periodicWidgetResetCountUsecase$invoke$1.f31021a;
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
        return Boolean.TRUE;
        in.swiggy.android.cappingsdk.periodic.data.models.a aVar2 = (in.swiggy.android.cappingsdk.periodic.data.models.a) objB;
        if (aVar2 == null || Intrinsics.e(aVar2.getEntityId(), dVar.b) || Intrinsics.e(aVar2.getJid(), dVar.f30978c)) {
            return Boolean.FALSE;
        }
        coil3.disk.a aVar3 = new coil3.disk.a(dVar, 21);
        periodicWidgetResetCountUsecase$invoke$1.f31021a = null;
        periodicWidgetResetCountUsecase$invoke$1.b = null;
        periodicWidgetResetCountUsecase$invoke$1.f31022c = i2;
        periodicWidgetResetCountUsecase$invoke$1.f31025f = 2;
    }
}
