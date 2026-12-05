package androidx.work.impl.workers;

import androidx.work.impl.constraints.j;
import androidx.work.impl.model.s;
import androidx.work.r;
import defpackage.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12820a = r.g("ConstraintTrkngWrkr");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(j jVar, s sVar, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1 constraintTrackingWorkerKt$awaitConstraintsNotMet$1;
        if (continuationImpl instanceof ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1) {
            constraintTrackingWorkerKt$awaitConstraintsNotMet$1 = (ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1) continuationImpl;
            int i2 = constraintTrackingWorkerKt$awaitConstraintsNotMet$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$1.b = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1(continuationImpl);
            }
        } else {
            constraintTrackingWorkerKt$awaitConstraintsNotMet$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1(continuationImpl);
        }
        Object objK = constraintTrackingWorkerKt$awaitConstraintsNotMet$1.f12817a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = constraintTrackingWorkerKt$awaitConstraintsNotMet$1.b;
        if (i3 == 0) {
            l.b(objK);
            a aVar = new a(new q(jVar.b(sVar), new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$2(sVar, null), 3), 0);
            constraintTrackingWorkerKt$awaitConstraintsNotMet$1.b = 1;
            objK = i.k(aVar, constraintTrackingWorkerKt$awaitConstraintsNotMet$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objK);
        }
        return new Integer(((androidx.work.impl.constraints.b) objK).f12531a);
    }
}
