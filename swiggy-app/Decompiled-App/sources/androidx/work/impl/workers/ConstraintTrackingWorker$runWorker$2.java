package androidx.work.impl.workers;

import androidx.work.impl.model.s;
import androidx.work.p;
import androidx.work.q;
import androidx.work.r;
import com.google.common.util.concurrent.j;
import defpackage.e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.workers.ConstraintTrackingWorker$runWorker$2", f = "ConstraintTrackingWorker.kt", l = {134}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {1, 8, 0})
final class ConstraintTrackingWorker$runWorker$2 extends SuspendLambda implements Function2<d0, d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f12797a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f12800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.constraints.j f12801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f12802g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker$runWorker$2(q qVar, androidx.work.impl.constraints.j jVar, s sVar, d dVar) {
        super(2, dVar);
        this.f12800e = qVar;
        this.f12801f = jVar;
        this.f12802g = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        ConstraintTrackingWorker$runWorker$2 constraintTrackingWorker$runWorker$2 = new ConstraintTrackingWorker$runWorker$2(this.f12800e, this.f12801f, this.f12802g, dVar);
        constraintTrackingWorker$runWorker$2.f12799d = obj;
        return constraintTrackingWorker$runWorker$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConstraintTrackingWorker$runWorker$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.g1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlinx.coroutines.g1] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CancellationException cancellationException;
        AtomicInteger atomicInteger;
        j jVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r1 = this.f12798c;
        q qVar = this.f12800e;
        boolean z = true;
        try {
            try {
                if (r1 == 0) {
                    l.b(obj);
                    d0 d0Var = (d0) this.f12799d;
                    AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                    j jVarStartWork = qVar.startWork();
                    jVarStartWork.getClass();
                    u1 u1VarW = n.w(d0Var, null, null, new ConstraintTrackingWorker$runWorker$2$constraintTrackingJob$1(this.f12801f, this.f12802g, atomicInteger2, jVarStartWork, null), 3);
                    try {
                        this.f12799d = atomicInteger2;
                        this.f12797a = jVarStartWork;
                        this.b = u1VarW;
                        this.f12798c = 1;
                        obj = androidx.concurrent.futures.n.a(jVarStartWork, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        atomicInteger = atomicInteger2;
                        jVar = jVarStartWork;
                        r1 = u1VarW;
                    } catch (CancellationException e2) {
                        cancellationException = e2;
                        atomicInteger = atomicInteger2;
                        jVar = jVarStartWork;
                        String str = b.f12820a;
                        r.e().b(str, "Delegated worker " + qVar.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z = false;
                        }
                        if (jVar.isCancelled()) {
                            throw cancellationException;
                        }
                        throw cancellationException;
                    }
                } else {
                    if (r1 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u1 u1Var = this.b;
                    jVar = this.f12797a;
                    atomicInteger = (AtomicInteger) this.f12799d;
                    try {
                        l.b(obj);
                        r1 = u1Var;
                    } catch (CancellationException e3) {
                        cancellationException = e3;
                        String str2 = b.f12820a;
                        r.e().b(str2, "Delegated worker " + qVar.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z = false;
                        }
                        if (jVar.isCancelled() || !z) {
                            throw cancellationException;
                        }
                        throw new ConstraintTrackingWorker.ConstraintUnsatisfiedException(atomicInteger.get());
                    }
                }
                p pVar = (p) obj;
                r1.e(null);
                return pVar;
            } catch (Throwable th) {
                String str3 = b.f12820a;
                r.e().b(str3, "Delegated worker " + qVar.getClass() + " threw exception in startWork.", th);
                throw th;
            }
        } catch (Throwable th2) {
            r1.e(null);
            throw th2;
        }
    }
}
