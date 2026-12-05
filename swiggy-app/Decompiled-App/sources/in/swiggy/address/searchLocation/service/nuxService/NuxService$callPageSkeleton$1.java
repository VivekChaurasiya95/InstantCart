package in.swiggy.address.searchLocation.service.nuxService;

import defpackage.e;
import in.swiggy.address.searchLocation.service.nuxService.state.b;
import in.swiggy.android.discovery.pageskeleton.request.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.searchLocation.service.nuxService.NuxService$callPageSkeleton$1", f = "NuxService.kt", l = {178}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/discovery/pageskeleton/request/i;", "it", "", "<anonymous>", "(Lin/swiggy/android/discovery/pageskeleton/request/i;)V"}, k = 3, mv = {2, 2, 0})
final class NuxService$callPageSkeleton$1 extends SuspendLambda implements Function2<i, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28530a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: in.swiggy.address.searchLocation.service.nuxService.NuxService$callPageSkeleton$1$1, reason: invalid class name */
    @c(c = "in.swiggy.address.searchLocation.service.nuxService.NuxService$callPageSkeleton$1$1", f = "NuxService.kt", l = {179}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28531a;
        public final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f28531a;
            if (i2 == 0) {
                l.b(obj);
                j0 j0Var = this.b.f28544j;
                this.f28531a = 1;
                if (j0Var.emit(b.f28549a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NuxService$callPageSkeleton$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NuxService$callPageSkeleton$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NuxService$callPageSkeleton$1) create((i) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28530a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = this.b;
            ((in.swiggy.android.mvvm.viewmodels.location.v3.a) aVar.f28536a.get()).f58134g.a(true);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
            this.f28530a = 1;
            if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
