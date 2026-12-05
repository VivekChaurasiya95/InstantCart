package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.w0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.compose.ui.node.f0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", f = "LazyStaggeredGridState.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/v0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v0;)V"}, k = 3, mv = {2, 1, 0})
final class LazyStaggeredGridState$scrollToItem$2 extends SuspendLambda implements Function2<v0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f4142a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridState$scrollToItem$2(w wVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f4142a = wVar;
        this.b = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LazyStaggeredGridState$scrollToItem$2(this.f4142a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyStaggeredGridState$scrollToItem$2) create((v0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        s sVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.f4142a;
        t tVar = wVar.f4245c;
        g1 g1Var = (g1) tVar.f4236e;
        g1 g1Var2 = (g1) tVar.f4237f;
        int i3 = ((s2) g1Var).i();
        int i4 = this.b;
        boolean z = (i3 == i4 && ((s2) g1Var2).i() == 0) ? false : true;
        if (z) {
            k0 k0Var = wVar.t;
            k0Var.e();
            k0Var.b = null;
            k0Var.f4012c = -1;
        }
        q qVar = (q) ((w2) wVar.f4246d).getValue();
        q qVar2 = r.f4220a;
        List list = qVar.f4219m;
        if (list.isEmpty()) {
            sVar = null;
        } else {
            int i5 = ((s) CollectionsKt.U(list)).f4221a;
            if (i4 > ((s) CollectionsKt.c0(list)).f4221a || i5 > i4) {
                sVar = null;
            } else {
                List list2 = qVar.f4219m;
                int size = list2.size();
                a0.n(list2.size(), size);
                int i6 = size - 1;
                int i7 = 0;
                while (true) {
                    if (i7 > i6) {
                        i2 = -(i7 + 1);
                        break;
                    }
                    i2 = (i7 + i6) >>> 1;
                    int i8 = ((s) list2.get(i2)).f4221a - i4;
                    if (i8 >= 0) {
                        if (i8 <= 0) {
                            break;
                        }
                        i6 = i2 - 1;
                    } else {
                        i7 = i2 + 1;
                    }
                }
                sVar = (s) CollectionsKt.W(i2, list);
            }
        }
        if (sVar == null || !z) {
            int[] iArr = (int[]) ((LazyStaggeredGridState$scrollPosition$1) ((Function2) tVar.b)).invoke(Integer.valueOf(i4), Integer.valueOf(((int[]) tVar.f4234c).length));
            int length = iArr.length;
            int[] iArr2 = new int[length];
            for (int i9 = 0; i9 < length; i9++) {
                iArr2[i9] = 0;
            }
            tVar.f4234c = iArr;
            ((s2) ((g1) tVar.f4236e)).j(t.b(iArr));
            tVar.f4235d = iArr2;
            ((s2) g1Var2).j(t.c(iArr, iArr2));
            ((w0) tVar.f4239h).b(i4);
            tVar.f4238g = null;
        } else {
            Orientation orientation = qVar.u;
            int[] iArr3 = qVar.b;
            Orientation orientation2 = Orientation.Vertical;
            long j2 = sVar.t;
            int i10 = (int) (orientation == orientation2 ? 4294967295L & j2 : j2 >> 32);
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            for (int i11 = 0; i11 < length2; i11++) {
                iArr4[i11] = iArr3[i11] + i10;
            }
            tVar.f4235d = iArr4;
            ((s2) g1Var2).j(t.c((int[]) tVar.f4234c, iArr4));
        }
        f0 f0Var = wVar.f4250h;
        if (f0Var != null) {
            f0Var.k();
        }
        return Unit.f87273a;
    }
}
