package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.CategoryListingSideNavKt$CategoryListingSideNav$1$1", f = "CategoryListingSideNav.kt", l = {76, 91}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CategoryListingSideNavKt$CategoryListingSideNav$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53537a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f53538c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryListingSideNavKt$CategoryListingSideNav$1$1(int i2, androidx.compose.foundation.lazy.d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f53538c = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CategoryListingSideNavKt$CategoryListingSideNav$1$1(this.b, this.f53538c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CategoryListingSideNavKt$CategoryListingSideNav$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x008b, code lost:
    
        if (r4.f(r1, 0, r9) == r0) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53537a;
        int i3 = this.b;
        androidx.compose.foundation.lazy.d0 d0Var = this.f53538c;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (i3 < 0) {
            return Unit.f87273a;
        }
        in.swiggy.address.v5.ui.map.g gVar = new in.swiggy.address.v5.ui.map.g(androidx.compose.runtime.t.y(new o(d0Var, 0)), 2);
        this.f53537a = 1;
        if (kotlinx.coroutines.flow.i.k(gVar, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
        List list = d0Var.i().f4270k;
        androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) CollectionsKt.firstOrNull(list);
        if (vVar == null) {
            return Unit.f87273a;
        }
        int i4 = vVar.f4273a;
        androidx.compose.foundation.lazy.v vVar2 = (androidx.compose.foundation.lazy.v) CollectionsKt.d0(list);
        if (vVar2 == null) {
            return Unit.f87273a;
        }
        int i5 = vVar2.f4273a;
        boolean z = i3 <= i4 + 1;
        boolean z2 = i3 >= i5 + (-1);
        if (!z && !z2) {
            return Unit.f87273a;
        }
        int i6 = (i5 + i4) / 2;
        int i7 = i6 >= i3 ? i4 - (i6 - i3) : i4 + (i3 - i6);
        if (i3 <= 2) {
            i7 = 0;
        }
        if (i7 >= 0 && i7 < d0Var.i().n) {
            this.f53537a = 2;
        }
        return Unit.f87273a;
    }
}
