package in.swiggy.android.widget.menu.reorder.compose;

import androidx.compose.runtime.u2;
import in.swiggy.android.widget.compose.kit.m0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.reorder.compose.MenuReorderRendererKt$MenuReorder$9$1", f = "MenuReorderRenderer.kt", l = {144, 145}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuReorderRendererKt$MenuReorder$9$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f75701a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f75702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f75703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f75705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuReorderRendererKt$MenuReorder$9$1(m0 m0Var, a0 a0Var, androidx.compose.foundation.lazy.d0 d0Var, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f75702c = m0Var;
        this.f75703d = a0Var;
        this.f75704e = d0Var;
        this.f75705f = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuReorderRendererKt$MenuReorder$9$1(this.f75702c, this.f75703d, this.f75704e, this.f75705f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuReorderRendererKt$MenuReorder$9$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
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
        u2 u2Var = this.f75705f;
        if (i2 == 0) {
            kotlin.l.b(obj);
            m0 m0Var2 = this.f75702c;
            if (m0Var2 == null) {
                return Unit.f87273a;
            }
            String str = m0Var2.b;
            a0 a0Var = this.f75703d;
            if (!Intrinsics.e(str, a0Var.f75713c) || m0Var2.f69933a == u2Var.i()) {
                return Unit.f87273a;
            }
            Iterator it = a0Var.f75716f.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (((j) it.next()).f75775a.equals(m0Var2.f69934c)) {
                    break;
                }
                i3++;
            }
            if (i3 < 0) {
                return Unit.f87273a;
            }
            int i4 = u.f75828a[m0Var2.f69935d.ordinal()];
            androidx.compose.foundation.lazy.d0 d0Var = this.f75704e;
            if (i4 == 1) {
                this.f75701a = m0Var2;
                this.b = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
            } else {
                if (i4 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                this.f75701a = m0Var2;
                this.b = 2;
                androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.d0.y;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m0Var = this.f75701a;
            kotlin.l.b(obj);
        }
        u2Var.j(m0Var.f69933a);
        return Unit.f87273a;
    }
}
