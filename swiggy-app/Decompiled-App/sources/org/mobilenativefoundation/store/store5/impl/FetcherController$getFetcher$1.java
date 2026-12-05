package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.q1;
import org.mobilenativefoundation.store.multicast5.j;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.FetcherController$getFetcher$1", f = "FetcherController.kt", l = {144, 146, 148, 148}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Network", "Lkotlinx/coroutines/flow/h;", "Lorg/mobilenativefoundation/store/store5/m;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 0, 0})
final class FetcherController$getFetcher$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90532a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f90533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f90534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f90535e;

    /* JADX INFO: renamed from: org.mobilenativefoundation.store.store5.impl.FetcherController$getFetcher$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.FetcherController$getFetcher$1$1", f = "FetcherController.kt", l = {149}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f90536a;
        public final /* synthetic */ a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f90537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ j f90538d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, Object obj, j jVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = aVar;
            this.f90537c = obj;
            this.f90538d = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f90537c, this.f90538d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f90536a;
            if (i2 == 0) {
                l.b(obj);
                e eVar = (e) this.b.b;
                this.f90536a = 1;
                if (eVar.b(this.f90537c, this.f90538d, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetcherController$getFetcher$1(a aVar, Object obj, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f90533c = aVar;
        this.f90534d = obj;
        this.f90535e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FetcherController$getFetcher$1 fetcherController$getFetcher$1 = new FetcherController$getFetcher$1(this.f90533c, this.f90534d, this.f90535e, dVar);
        fetcherController$getFetcher$1.b = obj;
        return fetcherController$getFetcher$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FetcherController$getFetcher$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (kotlinx.coroutines.n.D(r11, r2, r10) == r0) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.flow.h hVar;
        j jVar;
        j jVar2;
        q1 q1Var;
        AnonymousClass1 anonymousClass1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90532a;
        Object obj2 = this.f90534d;
        a aVar = this.f90533c;
        try {
            if (i2 == 0) {
                l.b(obj);
                hVar = (kotlinx.coroutines.flow.h) this.b;
                this.b = hVar;
                this.f90532a = 1;
                aVar.getClass();
                obj = n.e(b1.f87717a, null, null, new FetcherController$acquireFetcher$2(aVar, obj2, null), 3).w(this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    jVar2 = (j) this.b;
                    try {
                        l.b(obj);
                        q1 q1Var2 = q1.f88180a;
                        AnonymousClass1 anonymousClass2 = new AnonymousClass1(aVar, obj2, jVar2, null);
                        this.b = null;
                        this.f90532a = 3;
                    } catch (Throwable th) {
                        th = th;
                        jVar = jVar2;
                        q1Var = q1.f88180a;
                        anonymousClass1 = new AnonymousClass1(aVar, obj2, jVar, null);
                        this.b = th;
                        this.f90532a = 4;
                        if (n.D(q1Var, anonymousClass1, this) != coroutineSingletons) {
                            throw th;
                        }
                    }
                } else {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th2 = (Throwable) this.b;
                        l.b(obj);
                        throw th2;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            hVar = (kotlinx.coroutines.flow.h) this.b;
            l.b(obj);
            f0 f0VarA = jVar.a(this.f90535e);
            this.b = jVar;
            this.f90532a = 2;
            if (i.j(hVar, f0VarA, this) != coroutineSingletons) {
                jVar2 = jVar;
                q1 q1Var3 = q1.f88180a;
                AnonymousClass1 anonymousClass3 = new AnonymousClass1(aVar, obj2, jVar2, null);
                this.b = null;
                this.f90532a = 3;
            }
        } catch (Throwable th3) {
            th = th3;
            q1Var = q1.f88180a;
            anonymousClass1 = new AnonymousClass1(aVar, obj2, jVar, null);
            this.b = th;
            this.f90532a = 4;
            if (n.D(q1Var, anonymousClass1, this) != coroutineSingletons) {
                throw th;
            }
        }
        jVar = (j) obj;
        return coroutineSingletons;
    }
}
