package in.swiggy.android.overlay.handler;

import com.google.android.gms.dynamite.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.overlay.data.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCase$dispatchOverlayIntentWithDelay$1", f = "OverlayUseCase.kt", l = {140, 147}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OverlayUseCase$dispatchOverlayIntentWithDelay$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61270a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f61271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f61272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCase$dispatchOverlayIntentWithDelay$1(g gVar, b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61271c = gVar;
        this.f61272d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        OverlayUseCase$dispatchOverlayIntentWithDelay$1 overlayUseCase$dispatchOverlayIntentWithDelay$1 = new OverlayUseCase$dispatchOverlayIntentWithDelay$1(this.f61271c, this.f61272d, dVar);
        overlayUseCase$dispatchOverlayIntentWithDelay$1.b = obj;
        return overlayUseCase$dispatchOverlayIntentWithDelay$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlayUseCase$dispatchOverlayIntentWithDelay$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
    
        if (r9.n(r0, r8) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61270a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                String str = b.f61314k;
                String name = Thread.currentThread().getName();
                StringBuilder sb = new StringBuilder("dispatched-");
                sb.append(name);
                sb.append("-");
                g gVar = this.f61271c;
                sb.append(gVar);
                w.e(str, sb.toString());
                b bVar = this.f61272d;
                f.A0(bVar.d(), "dispatched", gVar, System.currentTimeMillis());
                kotlinx.coroutines.channels.b bVar2 = bVar.d().f61327a;
                this.b = null;
                this.f61270a = 2;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        if (n.u(d0Var)) {
            this.b = null;
            this.f61270a = 1;
            if (n.l(600L, this) != coroutineSingletons) {
                String str2 = b.f61314k;
                String name2 = Thread.currentThread().getName();
                StringBuilder sb2 = new StringBuilder("dispatched-");
                sb2.append(name2);
                sb2.append("-");
                g gVar2 = this.f61271c;
                sb2.append(gVar2);
                w.e(str2, sb2.toString());
                b bVar3 = this.f61272d;
                f.A0(bVar3.d(), "dispatched", gVar2, System.currentTimeMillis());
                kotlinx.coroutines.channels.b bVar4 = bVar3.d().f61327a;
                this.b = null;
                this.f61270a = 2;
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
