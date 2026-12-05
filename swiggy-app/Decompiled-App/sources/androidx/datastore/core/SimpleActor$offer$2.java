package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 8, 0})
final class SimpleActor$offer$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10285a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f10286c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleActor$offer$2(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f10286c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SimpleActor$offer$2(this.f10286c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SimpleActor$offer$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d A[PHI: r1 r7
  0x004d: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v3 kotlin.jvm.functions.Function2), (r1v5 kotlin.jvm.functions.Function2) binds: [B:13:0x004a, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x004d: PHI (r7v6 java.lang.Object) = (r7v13 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x004a, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r1.invoke(r7, r6) == r0) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0055 -> B:18:0x0058). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Function2 function2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        i iVar = this.f10286c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (((AtomicInteger) ((androidx.appcompat.app.v) iVar.f10304d).b).get() <= 0) {
                defpackage.e.f("Check failed.");
                return null;
            }
            kotlinx.coroutines.n.o((d0) iVar.f10302a);
            function2 = (Function2) iVar.b;
            kotlinx.coroutines.channels.b bVar = (kotlinx.coroutines.channels.b) iVar.f10303c;
            this.f10285a = function2;
            this.b = 1;
            obj = bVar.l(this);
            if (obj != coroutineSingletons) {
                this.f10285a = null;
                this.b = 2;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            function2 = (Function2) this.f10285a;
            kotlin.l.b(obj);
            this.f10285a = null;
            this.b = 2;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (((AtomicInteger) ((androidx.appcompat.app.v) iVar.f10304d).b).decrementAndGet() == 0) {
            return Unit.f87273a;
        }
        kotlinx.coroutines.n.o((d0) iVar.f10302a);
        function2 = (Function2) iVar.b;
        kotlinx.coroutines.channels.b bVar2 = (kotlinx.coroutines.channels.b) iVar.f10303c;
        this.f10285a = function2;
        this.b = 1;
        obj = bVar2.l(this);
        if (obj != coroutineSingletons) {
            this.f10285a = null;
            this.b = 2;
        }
        return coroutineSingletons;
    }
}
