package in.swiggy.android.eventMigration;

import com.facebook.appevents.j;
import defpackage.e;
import in.swiggy.swiggylytics.core.impl.ConstraintManager;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f47600a;

    public a(b bVar) {
        this.f47600a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, d dVar) {
        EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1 eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1;
        if (dVar instanceof EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1) {
            eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1 = (EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1) dVar;
            int i2 = eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.f47599d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.f47599d = i2 - Integer.MIN_VALUE;
            } else {
                eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1 = new EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1(this, dVar);
            }
        } else {
            eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1 = new EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1(this, dVar);
        }
        Object obj = eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.f47599d;
        if (i3 == 0) {
            l.b(obj);
            if (z) {
                long jU = j.U(Long.parseLong("5000"), this.f47600a.f47601a.getValue("android_launch_delay_non_config"));
                eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.f47597a = z;
                eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.f47599d = 1;
                if (n.l(jU, eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = eventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1.f47597a;
            l.b(obj);
        }
        ConstraintManager constraintManager = ConstraintManager.f85459j;
        if (constraintManager != null) {
            constraintManager.f85468i = z;
        }
        SwiggylyticsCore swiggylyticsCore = SwiggylyticsCore.s;
        if (swiggylyticsCore != null) {
            swiggylyticsCore.o = z;
            if (z) {
                swiggylyticsCore.y();
            }
        }
        return Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.h
    public final /* bridge */ /* synthetic */ Object emit(Object obj, d dVar) {
        return b(((Boolean) obj).booleanValue(), dVar);
    }
}
