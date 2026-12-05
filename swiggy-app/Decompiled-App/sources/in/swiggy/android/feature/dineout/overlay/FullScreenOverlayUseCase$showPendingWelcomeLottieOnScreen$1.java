package in.swiggy.android.feature.dineout.overlay;

import defpackage.e;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.overlay.FullScreenOverlayUseCase$showPendingWelcomeLottieOnScreen$1", f = "FullScreenOverlayUseCase.kt", l = {326}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FullScreenOverlayUseCase$showPendingWelcomeLottieOnScreen$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48556a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f48557c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenOverlayUseCase$showPendingWelcomeLottieOnScreen$1(c cVar, a aVar, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f48557c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FullScreenOverlayUseCase$showPendingWelcomeLottieOnScreen$1(this.b, this.f48557c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FullScreenOverlayUseCase$showPendingWelcomeLottieOnScreen$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48556a;
        if (i2 == 0) {
            l.b(obj);
            c cVar = this.b;
            a aVar = this.f48557c;
            this.f48556a = 1;
            in.swiggy.android.cappingsdk.b bVar = cVar.b;
            FrequencyCapping frequencyCapping = aVar.f48565d;
            boolean z = aVar.f48566e || (frequencyCapping != null && frequencyCapping.getCappingEnabled());
            if (bVar.b() && z && frequencyCapping != null) {
                String str = aVar.b;
                FrequencyCapping frequencyCappingCopy$default = FrequencyCapping.copy$default(frequencyCapping, true, null, 2, null);
                str.getClass();
                obj = (bVar.b() && frequencyCappingCopy$default != null && frequencyCappingCopy$default.getCappingEnabled()) ? ((in.swiggy.android.cappingsdk.core.b) bVar.b.get()).c(frequencyCappingCopy$default.getCappingMode(), str, ((f) bVar.f30838a).A(), this) : Boolean.TRUE;
            } else {
                obj = Boolean.TRUE;
            }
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
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c cVar2 = this.b;
        if (!zBooleanValue) {
            boolean zE = Intrinsics.e(cVar2.o, this.f48557c);
            c cVar3 = this.b;
            if (zE) {
                cVar3.o = null;
                cVar3.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped;
                n.c();
            } else if (cVar3.o != null) {
                cVar3.l();
            }
            return Unit.f87273a;
        }
        if (((Boolean) cVar2.f48577i.f87960a.getValue()).booleanValue()) {
            return Unit.f87273a;
        }
        c cVar4 = this.b;
        a aVar2 = cVar4.o;
        if (aVar2 == null) {
            return Unit.f87273a;
        }
        cVar4.o = null;
        cVar4.r = false;
        cVar4.y = false;
        cVar4.x = aVar2;
        cVar4.f48578j.f(aVar2.f48563a);
        q0 q0Var = this.b.f48576h;
        Boolean bool = Boolean.TRUE;
        q0Var.getClass();
        q0Var.l(null, bool);
        this.b.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.OnScreen;
        boolean z2 = n.f42264a;
        n.f42268f = true;
        n.f42267e = true;
        c cVar5 = this.b;
        FrequencyCapping frequencyCapping2 = aVar2.f48565d;
        if (frequencyCapping2 != null && (aVar2.f48566e || frequencyCapping2.getCappingEnabled())) {
            in.swiggy.android.cappingsdk.b bVar2 = cVar5.b;
            CappingMode cappingMode = CappingMode.VIEW;
            String str2 = aVar2.b;
            String str3 = aVar2.f48564c;
            String cappingMode2 = frequencyCapping2.getCappingMode();
            if (cappingMode2.length() == 0) {
                cappingMode2 = "VIEW";
            }
            bVar2.c(cappingMode, new in.swiggy.android.cappingsdk.a(str2, str3, frequencyCapping2.copy(true, cappingMode2), true));
        }
        return Unit.f87273a;
    }
}
