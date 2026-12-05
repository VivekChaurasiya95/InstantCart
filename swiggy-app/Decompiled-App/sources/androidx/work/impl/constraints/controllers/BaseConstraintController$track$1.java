package androidx.work.impl.constraints.controllers;

import androidx.work.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.channels.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/channels/n;", "Landroidx/work/impl/constraints/c;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
final class BaseConstraintController$track$1 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12532a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f12533c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseConstraintController$track$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f12533c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BaseConstraintController$track$1 baseConstraintController$track$1 = new BaseConstraintController$track$1(this.f12533c, dVar);
        baseConstraintController$track$1.b = obj;
        return baseConstraintController$track$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseConstraintController$track$1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12532a;
        if (i2 == 0) {
            l.b(obj);
            n nVar = (n) this.b;
            b bVar = this.f12533c;
            final a aVar = new a(bVar, nVar);
            androidx.work.impl.constraints.trackers.e eVar = bVar.f12536a;
            eVar.getClass();
            synchronized (eVar.f12559c) {
                try {
                    if (eVar.f12560d.add(aVar)) {
                        if (eVar.f12560d.size() == 1) {
                            eVar.f12561e = eVar.a();
                            r.e().a(androidx.work.impl.constraints.trackers.f.f12562a, eVar.getClass().getSimpleName() + ": initial state = " + eVar.f12561e);
                            eVar.c();
                        }
                        aVar.a(eVar.f12561e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            final b bVar2 = this.f12533c;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.constraints.controllers.BaseConstraintController$track$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    androidx.work.impl.constraints.trackers.e eVar2 = bVar2.f12536a;
                    a aVar2 = aVar;
                    eVar2.getClass();
                    synchronized (eVar2.f12559c) {
                        if (eVar2.f12560d.remove(aVar2) && eVar2.f12560d.isEmpty()) {
                            eVar2.d();
                        }
                    }
                    return Unit.f87273a;
                }
            };
            this.f12532a = 1;
            if (kotlinx.coroutines.channels.l.b(nVar, function0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
