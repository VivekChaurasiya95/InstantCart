package in.swiggy.android.widget.menu.horizontal.carousel.compose;

import androidx.compose.runtime.u2;
import androidx.work.impl.model.p;
import in.swiggy.android.widget.compose.kit.m0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.horizontal.carousel.compose.MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1", f = "MenuHorizontalCarouselRenderer.kt", l = {82, 83}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f75670a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f75671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c f75672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f75674f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1(m0 m0Var, in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar, androidx.compose.foundation.lazy.d0 d0Var, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f75671c = m0Var;
        this.f75672d = cVar;
        this.f75673e = d0Var;
        this.f75674f = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1(this.f75671c, this.f75672d, this.f75673e, this.f75674f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHorizontalCarouselRendererKt$MenuHorizontalCarousel$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        if (r8.f(r7, 0, r11) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0092, code lost:
    
        if (r8.k(r7, 0, r11) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        m0 m0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        u2 u2Var = this.f75674f;
        if (i2 == 0) {
            l.b(obj);
            m0 m0Var2 = this.f75671c;
            if (m0Var2 == null) {
                return Unit.f87273a;
            }
            String str = m0Var2.b;
            in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar = this.f75672d;
            if (!Intrinsics.e(str, cVar.f75693c) || m0Var2.f69933a == u2Var.i()) {
                return Unit.f87273a;
            }
            Iterator it = cVar.f75696f.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (((in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.b) it.next()).f75687a.equals(m0Var2.f69934c)) {
                    break;
                }
                i3++;
            }
            if (i3 < 0) {
                return Unit.f87273a;
            }
            int i4 = c.f75677a[m0Var2.f69935d.ordinal()];
            androidx.compose.foundation.lazy.d0 d0Var = this.f75673e;
            if (i4 == 1) {
                this.f75670a = m0Var2;
                this.b = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
            } else {
                if (i4 != 2) {
                    p.j();
                    return null;
                }
                this.f75670a = m0Var2;
                this.b = 2;
                androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.d0.y;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m0Var = this.f75670a;
            l.b(obj);
        }
        u2Var.j(m0Var.f69933a);
        return Unit.f87273a;
    }
}
