package in.swiggy.android.compose.screen.host;

import android.content.Context;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1", f = "MenuBrandPages.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m8 f34105a;
    public final /* synthetic */ Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f34106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34107d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1(m8 m8Var, Set set, Context context, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34105a = m8Var;
        this.b = set;
        this.f34106c = context;
        this.f34107d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1(this.f34105a, this.b, this.f34106c, this.f34107d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        int i2 = 0;
        for (Object obj2 : this.f34105a.f35242a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            c8 c8Var = (c8) obj2;
            MenuBrandPageMediaType menuBrandPageMediaType = c8Var.b;
            String str = c8Var.f34738c;
            if (menuBrandPageMediaType == MenuBrandPageMediaType.Lottie && this.b.add(str)) {
                com.airbnb.lottie.n.k(this.f34106c, str).b(new in.swiggy.android.dls.addbutton.i(i2, this.f34107d));
            }
            i2 = i3;
        }
        return Unit.f87273a;
    }
}
