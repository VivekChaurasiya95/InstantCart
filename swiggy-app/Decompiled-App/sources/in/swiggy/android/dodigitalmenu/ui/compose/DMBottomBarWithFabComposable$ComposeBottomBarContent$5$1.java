package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.compose.DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1", f = "DMBottomBarWithFabComposable.kt", l = {142, 145, 157, 160}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46124a;
    public final /* synthetic */ in.swiggy.android.dodigitalmenu.model.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f46125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f46126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f46127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f46128f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1(in.swiggy.android.dodigitalmenu.model.l lVar, androidx.compose.animation.core.b bVar, float f2, Function0 function0, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f46125c = bVar;
        this.f46126d = f2;
        this.f46127e = function0;
        this.f46128f = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1(this.b, this.f46125c, this.f46126d, this.f46127e, this.f46128f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        if (androidx.compose.animation.core.b.c(r13.f46125c, r7, r8, null, null, r11, 12) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (r8.f(r13, r13) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
    
        if (r8.f(r13, r13) == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46124a;
        h1 h1Var = this.f46128f;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.dodigitalmenu.model.l lVar = this.b;
            boolean z = lVar instanceof in.swiggy.android.dodigitalmenu.model.i;
            androidx.compose.animation.core.b bVar = this.f46125c;
            if (z) {
                g gVar = g.f46166a;
                h1Var.setValue(Boolean.FALSE);
                Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f46124a = 1;
                if (bVar.f(f2, this) != coroutineSingletons) {
                    if (this.f46126d >= 1.0f) {
                        Float f3 = new Float(1.0f);
                        w1 w1VarI = androidx.compose.animation.core.c.i(800, 0, a0.b, 2);
                        this.f46124a = 2;
                        dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 = this;
                    }
                }
            } else if (lVar instanceof in.swiggy.android.dodigitalmenu.model.j) {
                g gVar2 = g.f46166a;
                h1Var.setValue(Boolean.FALSE);
                Float f4 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f46124a = 3;
            } else {
                lVar.getClass();
                boolean z2 = lVar instanceof in.swiggy.android.dodigitalmenu.model.k;
                g gVar3 = g.f46166a;
                h1Var.setValue(Boolean.valueOf(z2));
                Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f46124a = 4;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            if (this.f46126d >= 1.0f) {
                Float f6 = new Float(1.0f);
                w1 w1VarI2 = androidx.compose.animation.core.c.i(800, 0, a0.b, 2);
                this.f46124a = 2;
                dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 = this;
            }
        } else if (i2 == 2) {
            kotlin.l.b(obj);
            dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 = this;
            g gVar4 = g.f46166a;
            h1Var.setValue(Boolean.TRUE);
            dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1.f46127e.invoke();
        } else {
            if (i2 != 3 && i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
