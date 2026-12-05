package in.swiggy.android.irctc.fragment;

import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.f;
import in.swiggy.koordinates.core.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1", f = "IrctcFragmentViewModel.kt", l = {156, 158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55275a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f55276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f55277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f55278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, d dVar2, e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.f55276c = dVar2;
        this.f55277d = eVar;
        this.f55278e = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1 irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1 = new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1(dVar, this.f55276c, this.f55277d, this.f55278e);
        irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1.b = obj;
        return irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        if (kotlinx.coroutines.n.D(r11, r2, r10) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f55275a;
        d dVar = this.f55276c;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = this.f55279f;
                l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        e eVar = this.f55277d;
        String strValueOf = String.valueOf(eVar.f85061a);
        String strValueOf2 = String.valueOf(eVar.b);
        this.b = null;
        this.f55279f = 0;
        this.f55275a = 1;
        in.swiggy.android.tejas.feature.landing.a aVarR4 = dVar.R4();
        Object eVar2 = dVar.Q3;
        if (eVar2 == null) {
            eVar2 = new in.swiggy.android.tejas.feature.restaurant.model.e(0);
        }
        obj = aVarR4.g(strValueOf, strValueOf2, eVar2, this);
        if (obj != coroutineSingletons) {
            i2 = 0;
        }
        return coroutineSingletons;
        f fVar = (f) obj;
        CoroutineContext coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
        IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1 irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1 = new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1(null, dVar, fVar, this.f55277d, this.f55278e);
        this.b = null;
        this.f55279f = i2;
        this.f55275a = 2;
    }
}
