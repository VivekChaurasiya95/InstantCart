package in.swiggy.koordinates.compass.impl;

import android.location.Location;
import com.google.android.gms.tasks.Task;
import defpackage.e;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2", f = "AndroidGoogleGpsProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AndroidGoogleGpsProvider$getCurrentGpsLocation$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f84950a;
    public final /* synthetic */ Task b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Task f84951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f84952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.b f84953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f84954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f84955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Task f84956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f84957i;

    /* JADX INFO: renamed from: in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2$1", f = "AndroidGoogleGpsProvider.kt", l = {163}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84958a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Task f84959c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Task task, d dVar) {
            super(2, dVar);
            this.f84959c = task;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f84959c, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f84958a;
            try {
                if (i2 == 0) {
                    l.b(obj);
                    Task task = this.f84959c;
                    k kVar = Result.b;
                    this.b = null;
                    this.f84958a = 1;
                    obj = s.b(task, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                k kVar2 = Result.b;
            } catch (Throwable th) {
                k kVar3 = Result.b;
                new Result.Failure(th);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2$2", f = "AndroidGoogleGpsProvider.kt", l = {166, 169}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f84960a;
        public in.swiggy.koordinates.compass.core.dataModels.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f84961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f84962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f84963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f84964f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f84965g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Task f84966h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ b f84967i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.b f84968j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ long f84969k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ a f84970l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Task task, b bVar, in.swiggy.koordinates.compass.core.dataModels.b bVar2, long j2, a aVar, d dVar) {
            super(2, dVar);
            this.f84966h = task;
            this.f84967i = bVar;
            this.f84968j = bVar2;
            this.f84969k = j2;
            this.f84970l = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f84966h, this.f84967i, this.f84968j, this.f84969k, this.f84970l, dVar);
            anonymousClass2.f84965g = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
        
            if (in.swiggy.koordinates.compass.impl.b.c(r5, (in.swiggy.koordinates.compass.core.dataModels.f) r12, r3, r11) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b bVar;
            in.swiggy.koordinates.compass.core.dataModels.b bVar2;
            long j2;
            a aVar;
            int i2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.f84964f;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        i2 = this.f84963e;
                        j2 = this.f84962d;
                        aVar = this.f84961c;
                        bVar2 = this.b;
                        bVar = this.f84960a;
                        l.b(obj);
                    } else {
                        if (i3 != 2) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l.b(obj);
                    }
                    k kVar = Result.b;
                    return Unit.f87273a;
                }
                l.b(obj);
                Task task = this.f84966h;
                bVar = this.f84967i;
                bVar2 = this.f84968j;
                j2 = this.f84969k;
                a aVar2 = this.f84970l;
                k kVar2 = Result.b;
                this.f84965g = null;
                this.f84960a = bVar;
                this.b = bVar2;
                this.f84961c = aVar2;
                this.f84962d = j2;
                this.f84963e = 0;
                this.f84964f = 1;
                obj = s.b(task, this);
                if (obj != coroutineSingletons) {
                    aVar = aVar2;
                    i2 = 0;
                }
                return coroutineSingletons;
                long j3 = j2;
                b bVar3 = bVar;
                i iVarB = b.b(bVar3, (Location) obj, 0, bVar2, j3);
                if (iVarB instanceof f) {
                    this.f84965g = null;
                    this.f84960a = null;
                    this.b = null;
                    this.f84961c = null;
                    this.f84963e = i2;
                    this.f84964f = 2;
                } else if (b.a(bVar3, bVar3.b, iVarB) < 0) {
                    bVar3.b = iVarB;
                }
                k kVar3 = Result.b;
            } catch (Throwable th) {
                k kVar4 = Result.b;
                new Result.Failure(th);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$2$3", f = "AndroidGoogleGpsProvider.kt", l = {177, 186}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f84971a;
        public in.swiggy.koordinates.compass.core.dataModels.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f84972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f84973d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f84974e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f84975f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f84976g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Task f84977h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ b f84978i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f84979j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.b f84980k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ long f84981l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ a f84982m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Task task, b bVar, int i2, in.swiggy.koordinates.compass.core.dataModels.b bVar2, long j2, a aVar, d dVar) {
            super(2, dVar);
            this.f84977h = task;
            this.f84978i = bVar;
            this.f84979j = i2;
            this.f84980k = bVar2;
            this.f84981l = j2;
            this.f84982m = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.f84977h, this.f84978i, this.f84979j, this.f84980k, this.f84981l, this.f84982m, dVar);
            anonymousClass3.f84976g = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
        
            if (in.swiggy.koordinates.compass.impl.b.c(r5, (in.swiggy.koordinates.compass.core.dataModels.f) r12, r3, r11) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b bVar;
            int i2;
            in.swiggy.koordinates.compass.core.dataModels.b bVar2;
            long j2;
            a aVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.f84975f;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        j2 = this.f84974e;
                        i2 = this.f84973d;
                        aVar = this.f84972c;
                        bVar2 = this.b;
                        bVar = this.f84971a;
                        l.b(obj);
                    } else {
                        if (i3 != 2) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l.b(obj);
                    }
                    k kVar = Result.b;
                    return Unit.f87273a;
                }
                l.b(obj);
                Task task = this.f84977h;
                bVar = this.f84978i;
                i2 = this.f84979j;
                bVar2 = this.f84980k;
                j2 = this.f84981l;
                a aVar2 = this.f84982m;
                k kVar2 = Result.b;
                this.f84976g = null;
                this.f84971a = bVar;
                this.b = bVar2;
                this.f84972c = aVar2;
                this.f84973d = i2;
                this.f84974e = j2;
                this.f84975f = 1;
                obj = s.b(task, this);
                if (obj != coroutineSingletons) {
                    aVar = aVar2;
                }
                return coroutineSingletons;
                long j3 = j2;
                b bVar3 = bVar;
                i iVarB = b.b(bVar3, (Location) obj, i2, bVar2, j3);
                if (iVarB instanceof f) {
                    this.f84976g = null;
                    this.f84971a = null;
                    this.b = null;
                    this.f84972c = null;
                    this.f84973d = 0;
                    this.f84975f = 2;
                } else if (b.a(bVar3, bVar3.b, iVarB) < 0) {
                    bVar3.b = iVarB;
                }
                k kVar3 = Result.b;
            } catch (Throwable th) {
                k kVar4 = Result.b;
                new Result.Failure(th);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGoogleGpsProvider$getCurrentGpsLocation$2(Task task, Task task2, b bVar, in.swiggy.koordinates.compass.core.dataModels.b bVar2, long j2, a aVar, Task task3, int i2, d dVar) {
        super(2, dVar);
        this.b = task;
        this.f84951c = task2;
        this.f84952d = bVar;
        this.f84953e = bVar2;
        this.f84954f = j2;
        this.f84955g = aVar;
        this.f84956h = task3;
        this.f84957i = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        AndroidGoogleGpsProvider$getCurrentGpsLocation$2 androidGoogleGpsProvider$getCurrentGpsLocation$2 = new AndroidGoogleGpsProvider$getCurrentGpsLocation$2(this.b, this.f84951c, this.f84952d, this.f84953e, this.f84954f, this.f84955g, this.f84956h, this.f84957i, dVar);
        androidGoogleGpsProvider$getCurrentGpsLocation$2.f84950a = obj;
        return androidGoogleGpsProvider$getCurrentGpsLocation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidGoogleGpsProvider$getCurrentGpsLocation$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f84950a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        n.w(d0Var, null, null, new AnonymousClass1(this.b, null), 3);
        a aVar = this.f84955g;
        Task task = this.f84951c;
        b bVar = this.f84952d;
        n.w(d0Var, null, null, new AnonymousClass2(task, bVar, this.f84953e, this.f84954f, aVar, null), 3);
        n.w(d0Var, null, null, new AnonymousClass3(this.f84956h, bVar, this.f84957i, this.f84953e, this.f84954f, this.f84955g, null), 3);
        return Unit.f87273a;
    }
}
