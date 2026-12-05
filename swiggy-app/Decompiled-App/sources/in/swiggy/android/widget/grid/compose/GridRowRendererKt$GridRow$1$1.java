package in.swiggy.android.widget.grid.compose;

import androidx.compose.runtime.u2;
import androidx.compose.runtime.y2;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.compose.GridRowRendererKt$GridRow$1$1", f = "GridRowRenderer.kt", l = {136, 137}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridRowRendererKt$GridRow$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.m0 f71447a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.m0 f71448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f71449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f71450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f71451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f71452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f71453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2 f71454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y2 f71455j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridRowRendererKt$GridRow$1$1(in.swiggy.android.widget.compose.kit.m0 m0Var, i1 i1Var, List list, boolean z, int i2, androidx.compose.foundation.lazy.d0 d0Var, u2 u2Var, y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f71448c = m0Var;
        this.f71449d = i1Var;
        this.f71450e = list;
        this.f71451f = z;
        this.f71452g = i2;
        this.f71453h = d0Var;
        this.f71454i = u2Var;
        this.f71455j = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridRowRendererKt$GridRow$1$1(this.f71448c, this.f71449d, this.f71450e, this.f71451f, this.f71452g, this.f71453h, this.f71454i, this.f71455j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridRowRendererKt$GridRow$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c6, code lost:
    
        if (r8.f(r7, 0, r11) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c9, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d9, code lost:
    
        if (r8.k(r7, 0, r11) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.compose.kit.m0 m0Var;
        c2 c2Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        u2 u2Var = this.f71454i;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.widget.compose.kit.m0 m0Var2 = this.f71448c;
            if (m0Var2 == null) {
                return Unit.f87273a;
            }
            if (!Intrinsics.e(m0Var2.b, this.f71449d.f71619c) || m0Var2.f69933a == u2Var.i()) {
                return Unit.f87273a;
            }
            Iterator it = this.f71450e.iterator();
            int iB = 0;
            loop0: while (true) {
                if (!it.hasNext()) {
                    iB = -1;
                    break;
                }
                List<l> list = (List) it.next();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (l lVar : list) {
                        if (Intrinsics.e((lVar == null || (c2Var = lVar.b) == null) ? null : c2Var.k(), m0Var2.f69934c)) {
                            break loop0;
                        }
                    }
                }
                iB++;
            }
            if (iB < 0) {
                return Unit.f87273a;
            }
            if (this.f71451f) {
                y2 y2Var = this.f71455j;
                iB += h1.b(y2Var) - h1.c(((Number) y2Var.getValue()).intValue(), this.f71452g);
            }
            int i3 = g1.f71605a[m0Var2.f69935d.ordinal()];
            androidx.compose.foundation.lazy.d0 d0Var = this.f71453h;
            if (i3 == 1) {
                this.f71447a = m0Var2;
                this.b = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
            } else {
                if (i3 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                this.f71447a = m0Var2;
                this.b = 2;
                androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.d0.y;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m0Var = this.f71447a;
            kotlin.l.b(obj);
        }
        u2Var.j(m0Var.f69933a);
        return Unit.f87273a;
    }
}
