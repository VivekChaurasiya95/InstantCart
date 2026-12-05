package in.swiggy.android.irctc.fragment;

import androidx.work.impl.model.p;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.koordinates.core.e;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1", f = "IrctcFragmentViewModel.kt", l = {71}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55280a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f55281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f55282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f55283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ApiSource f55284f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1(kotlin.coroutines.d dVar, d dVar2, f fVar, e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.f55281c = dVar2;
        this.f55282d = fVar;
        this.f55283e = eVar;
        this.f55284f = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1 irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1 = new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1(dVar, this.f55281c, this.f55282d, this.f55283e, this.f55284f);
        irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1.b = obj;
        return irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$$inlined$uiWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55280a;
        ApiSource apiSource = this.f55284f;
        d dVar = this.f55281c;
        if (i2 == 0) {
            l.b(obj);
            dVar.i4(dVar.p8, new HashMap());
            f fVar = this.f55282d;
            if (fVar instanceof h) {
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                CoroutineContext coroutineContextPlus = in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().getDefault());
                IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1 irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1 = new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1(null, dVar, lVar);
                this.b = null;
                this.f55280a = 1;
                obj = n.D(coroutineContextPlus, irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$0$0$$inlined$defaultWith$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (!(fVar instanceof g)) {
                    p.j();
                    return null;
                }
                dVar.x4(((g) fVar).a(), apiSource);
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) obj;
        dVar.P5(lVar2.i());
        dVar.t5(lVar2, this.f55283e, apiSource);
        if (!dVar.s8) {
            dVar.c4().k("IRCTC_FoodPage", null);
            dVar.s8 = true;
            String str = dVar.Y1;
            if (str.length() == 0) {
                str = "irctc_food_screen";
            }
            in.swiggy.android.analytics.gtm.c cVarT = dVar.b4().t(str, "irctc_food_screen_view", "-", 9999);
            cVarT.getClass();
            dVar.b4().p(cVarT);
        }
        return Unit.f87273a;
    }
}
