package in.swiggy.android.overlay.handler;

import com.google.android.gms.dynamite.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.overlay.data.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCase$dispatchOverlayIntent$1", f = "OverlayUseCase.kt", l = {132}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OverlayUseCase$dispatchOverlayIntent$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61267a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f61268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f61269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCase$dispatchOverlayIntent$1(h hVar, b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61268c = hVar;
        this.f61269d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        OverlayUseCase$dispatchOverlayIntent$1 overlayUseCase$dispatchOverlayIntent$1 = new OverlayUseCase$dispatchOverlayIntent$1(this.f61268c, this.f61269d, dVar);
        overlayUseCase$dispatchOverlayIntent$1.b = obj;
        return overlayUseCase$dispatchOverlayIntent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlayUseCase$dispatchOverlayIntent$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61267a;
        if (i2 == 0) {
            l.b(obj);
            if (n.u(d0Var)) {
                String str = b.f61314k;
                String name = Thread.currentThread().getName();
                StringBuilder sb = new StringBuilder("dispatched-");
                sb.append(name);
                sb.append("-");
                h hVar = this.f61268c;
                sb.append(hVar);
                w.e(str, sb.toString());
                b bVar = this.f61269d;
                f.A0(bVar.d(), "dispatched", hVar, System.currentTimeMillis());
                kotlinx.coroutines.channels.b bVar2 = bVar.d().f61327a;
                this.b = null;
                this.f61267a = 1;
                if (bVar2.n(hVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
