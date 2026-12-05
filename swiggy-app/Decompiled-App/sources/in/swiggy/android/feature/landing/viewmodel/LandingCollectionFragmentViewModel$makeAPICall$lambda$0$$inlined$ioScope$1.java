package in.swiggy.android.feature.landing.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.landing.viewmodel.LandingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1", f = "LandingCollectionFragmentViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class LandingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49336a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f49337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f49338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f49339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1(kotlin.coroutines.d dVar, u uVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.f49337c = uVar;
        this.f49338d = eVar;
        this.f49339e = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LandingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 landingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 = new LandingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1(dVar, this.f49337c, this.f49338d, this.f49339e);
        landingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1.b = obj;
        return landingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49336a;
        u uVar = this.f49337c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f49336a = 1;
            obj = uVar.I4(this.f49338d, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        uVar.j3 = false;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1(null, uVar, (in.swiggy.android.tejas.f) obj, this.f49338d, this.f49339e), 2);
        return Unit.f87273a;
    }
}
