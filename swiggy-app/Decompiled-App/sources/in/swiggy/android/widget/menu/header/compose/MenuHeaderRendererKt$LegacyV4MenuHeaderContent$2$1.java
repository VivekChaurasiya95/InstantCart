package in.swiggy.android.widget.menu.header.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.header.compose.MenuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1", f = "MenuHeaderRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f75353a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f75354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f75355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, g1 g1Var, g1 g1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f75353a = m1Var;
        this.b = yVar;
        this.f75354c = g1Var;
        this.f75355d = g1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1(this.f75353a, this.b, this.f75354c, this.f75355d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.f75353a.J) {
            List list = h0.f75457a;
            s2 s2Var = (s2) this.f75354c;
            if (s2Var.i() > 0) {
                s2 s2Var2 = (s2) this.f75355d;
                if (s2Var2.i() > 0) {
                    this.b.f69998a.invoke(new in.swiggy.android.widget.menu.header.compose.kit.k(s2Var.i(), s2Var2.i()));
                }
            }
        }
        return Unit.f87273a;
    }
}
