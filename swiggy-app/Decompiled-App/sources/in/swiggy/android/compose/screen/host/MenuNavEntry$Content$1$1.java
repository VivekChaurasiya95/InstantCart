package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuNavEntry$Content$1$1", f = "MenuNavEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuNavEntry$Content$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb f34469a;
    public final /* synthetic */ MenuRoute b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuNavEntry$Content$1$1(pb pbVar, MenuRoute menuRoute, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34469a = pbVar;
        this.b = menuRoute;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuNavEntry$Content$1$1(this.f34469a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuNavEntry$Content$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        MenuRoute menuRoute = this.b;
        String str2 = menuRoute.c1;
        String str3 = menuRoute.f34496a;
        String str4 = menuRoute.f34504j;
        pb pbVar = this.f34469a;
        if (!Intrinsics.e(str2, pbVar.s3)) {
            if (!StringsKt.T(str4 == null ? "" : str4) && (((str = menuRoute.f34500f) == null || str.length() == 0) && (str3 == null || StringsKt.T(str3) || str3.equals(pbVar.b.f35390c)))) {
                pbVar.s3 = str2;
                if (str4 == null) {
                    str4 = "";
                }
                String strI = kotlin.text.b0.I(50, str4);
                pbVar.R3();
                kotlinx.coroutines.flow.q0 q0Var = pbVar.i2;
                q0Var.l(null, vf.a((vf) q0Var.getValue(), true, strI, null, false, true, of.f35350a, 12));
                pbVar.S3();
                pbVar.q3 = s0.F();
                pbVar.r3 = MenuSearchInputSource.Typed;
                pbVar.W2 = false;
                pbVar.s4(false);
            }
        }
        return Unit.f87273a;
    }
}
