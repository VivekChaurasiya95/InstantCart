package in.swiggy.android.cappingsdk.periodic.usecases;

import in.swiggy.android.commons.utils.w;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.periodic.data.repo.a f31037a;

    public d(in.swiggy.android.cappingsdk.periodic.data.repo.a aVar) {
        aVar.getClass();
        this.f31037a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.android.cappingsdk.periodic.data.models.d dVar, ContinuationImpl continuationImpl) {
        PeriodicWidgetShowUsecase$invoke$1 periodicWidgetShowUsecase$invoke$1;
        if (continuationImpl instanceof PeriodicWidgetShowUsecase$invoke$1) {
            periodicWidgetShowUsecase$invoke$1 = (PeriodicWidgetShowUsecase$invoke$1) continuationImpl;
            int i2 = periodicWidgetShowUsecase$invoke$1.f31028d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                periodicWidgetShowUsecase$invoke$1.f31028d = i2 - Integer.MIN_VALUE;
            } else {
                periodicWidgetShowUsecase$invoke$1 = new PeriodicWidgetShowUsecase$invoke$1(this, continuationImpl);
            }
        } else {
            periodicWidgetShowUsecase$invoke$1 = new PeriodicWidgetShowUsecase$invoke$1(this, continuationImpl);
        }
        Object objB = periodicWidgetShowUsecase$invoke$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = periodicWidgetShowUsecase$invoke$1.f31028d;
        if (i3 == 0) {
            l.b(objB);
            String str = dVar.f30977a;
            periodicWidgetShowUsecase$invoke$1.f31026a = dVar;
            periodicWidgetShowUsecase$invoke$1.f31028d = 1;
            objB = in.swiggy.android.cappingsdk.periodic.data.repo.a.b(this.f31037a, str, periodicWidgetShowUsecase$invoke$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dVar = periodicWidgetShowUsecase$invoke$1.f31026a;
            l.b(objB);
        }
        in.swiggy.android.cappingsdk.periodic.data.models.a aVar = (in.swiggy.android.cappingsdk.periodic.data.models.a) objB;
        if (aVar == null) {
            return Boolean.TRUE;
        }
        boolean zE = Intrinsics.e(aVar.getJid(), dVar.f30978c);
        if (aVar.getIsSoftDismissed() && zE) {
            return Boolean.FALSE;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String jid = aVar.getJid();
            String str2 = dVar.f30978c;
            int i4 = dVar.f30980e;
            boolean zE2 = Intrinsics.e(jid, str2);
            boolean z = jCurrentTimeMillis - aVar.getLastUpdatedTime() > TimeUnit.DAYS.toMillis((long) dVar.f30981f);
            boolean z2 = i4 > 0 && (aVar.getCurrentCount() - i4) % i4 == 0;
            if (!zE2 && !z && z2) {
                return Boolean.FALSE;
            }
        } catch (Exception e2) {
            w.l("PeriodicWidgetShowUsecase", e2);
        }
        return Boolean.TRUE;
    }
}
