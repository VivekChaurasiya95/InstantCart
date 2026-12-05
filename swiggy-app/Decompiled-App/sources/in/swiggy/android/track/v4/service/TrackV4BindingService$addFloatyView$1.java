package in.swiggy.android.track.v4.service;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackV4BindingService$addFloatyView$1", f = "TrackV4BindingService.kt", l = {1287, 1047}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackV4BindingService$addFloatyView$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f67112a;
    public d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f67113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.viewmodels.p f67114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f67116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f67117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f67118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67119i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackV4BindingService$addFloatyView$1(d0 d0Var, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar, in.swiggy.android.track.v4.viewmodels.p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67117g = d0Var;
        this.f67118h = bVar;
        this.f67119i = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackV4BindingService$addFloatyView$1(this.f67117g, this.f67118h, this.f67119i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackV4BindingService$addFloatyView$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a A[Catch: all -> 0x001b, TryCatch #2 {all -> 0x001b, blocks: (B:7:0x0015, B:26:0x0082, B:28:0x008a, B:30:0x008e, B:31:0x00a8, B:33:0x00af, B:34:0x00b2), top: B:52:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008e A[Catch: all -> 0x001b, TryCatch #2 {all -> 0x001b, blocks: (B:7:0x0015, B:26:0x0082, B:28:0x008a, B:30:0x008e, B:31:0x00a8, B:33:0x00af, B:34:0x00b2), top: B:52:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00af A[Catch: all -> 0x001b, TryCatch #2 {all -> 0x001b, blocks: (B:7:0x0015, B:26:0x0082, B:28:0x008a, B:30:0x008e, B:31:0x00a8, B:33:0x00af, B:34:0x00b2), top: B:52:0x0015 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        d0 d0Var;
        kotlinx.coroutines.sync.a aVar;
        int i2;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar;
        in.swiggy.android.track.v4.viewmodels.p pVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th2;
        d0 d0Var2;
        in.swiggy.android.track.v4.viewmodels.p pVar2;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar2;
        in.swiggy.android.mxn.feature.floatingwidget.d dVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f67116f;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                d0Var = this.f67117g;
                aVar = d0Var.J;
                this.f67112a = aVar;
                this.b = d0Var;
                in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar3 = this.f67118h;
                this.f67113c = bVar3;
                in.swiggy.android.track.v4.viewmodels.p pVar3 = this.f67119i;
                this.f67114d = pVar3;
                i2 = 0;
                this.f67115e = 0;
                this.f67116f = 1;
                if (aVar.a(this) != coroutineSingletons) {
                    bVar = bVar3;
                    pVar = pVar3;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                in.swiggy.android.track.v4.viewmodels.p pVar4 = this.f67114d;
                bVar2 = this.f67113c;
                d0Var2 = this.b;
                aVar2 = this.f67112a;
                try {
                    kotlin.l.b(obj);
                    pVar2 = pVar4;
                    if (((Boolean) obj).booleanValue()) {
                        if (d0Var2.C == null) {
                            androidx.compose.runtime.internal.b bVar4 = d0Var2.d().C;
                            bVar4.getClass();
                            d0Var2.C = new in.swiggy.android.mxn.feature.floatingwidget.d(bVar4, pVar2, ViewModelKt.getViewModelScope(pVar2), bVar2.e(), d0Var2.z);
                        }
                        pVar2.E4();
                        dVar = d0Var2.C;
                        if (dVar != null) {
                            dVar.a(bVar2);
                        }
                        d0Var2.K = true;
                    }
                    aVar = aVar2;
                    aVar.e(null);
                    return Unit.f87273a;
                } catch (Throwable th3) {
                    th = th3;
                    aVar2.e(null);
                    throw th;
                }
            }
            int i4 = this.f67115e;
            pVar = this.f67114d;
            bVar = this.f67113c;
            d0 d0Var3 = this.b;
            kotlinx.coroutines.sync.a aVar3 = this.f67112a;
            kotlin.l.b(obj);
            d0Var = d0Var3;
            i2 = i4;
            aVar = aVar3;
            if (!d0Var.K) {
                try {
                    in.swiggy.android.mxn.feature.floatingwidget.capping.a aVar4 = (in.swiggy.android.mxn.feature.floatingwidget.capping.a) d0Var.F.getF87262a();
                    this.f67112a = aVar;
                    this.b = d0Var;
                    this.f67113c = bVar;
                    this.f67114d = pVar;
                    this.f67115e = i2;
                    this.f67116f = 2;
                    try {
                        Object objA = aVar4.b.a(k.a.D(bVar), this);
                        if (objA != coroutineSingletons) {
                            d0Var2 = d0Var;
                            pVar2 = pVar;
                            obj = objA;
                            aVar2 = aVar;
                            bVar2 = bVar;
                            if (((Boolean) obj).booleanValue()) {
                                if (d0Var2.C == null) {
                                    androidx.compose.runtime.internal.b bVar5 = d0Var2.d().C;
                                    bVar5.getClass();
                                    d0Var2.C = new in.swiggy.android.mxn.feature.floatingwidget.d(bVar5, pVar2, ViewModelKt.getViewModelScope(pVar2), bVar2.e(), d0Var2.z);
                                }
                                pVar2.E4();
                                dVar = d0Var2.C;
                                if (dVar != null) {
                                    dVar.a(bVar2);
                                }
                                d0Var2.K = true;
                            }
                            aVar = aVar2;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th4) {
                        th2 = th4;
                        th = th2;
                        aVar2 = aVar;
                        aVar2.e(null);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            aVar.e(null);
            return Unit.f87273a;
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
