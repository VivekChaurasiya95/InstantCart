package in.swiggy.android.widget.stacked.widget.compose;

import androidx.compose.runtime.u2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stacked.widget.compose.StackedWidgetContentKt$StackedTabLazyRow$2$1", f = "StackedWidgetContent.kt", l = {843, 844}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StackedWidgetContentKt$StackedTabLazyRow$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f78332a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f78333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f78334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f78335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f78336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f78337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetContentKt$StackedTabLazyRow$2$1(m0 m0Var, String str, ArrayList arrayList, androidx.compose.foundation.lazy.d0 d0Var, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f78333c = m0Var;
        this.f78334d = str;
        this.f78335e = arrayList;
        this.f78336f = d0Var;
        this.f78337g = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedWidgetContentKt$StackedTabLazyRow$2$1(this.f78333c, this.f78334d, this.f78335e, this.f78336f, this.f78337g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedWidgetContentKt$StackedTabLazyRow$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
    
        if (r8.f(r7, 0, r11) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
    
        if (r8.k(r7, 0, r11) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bf, code lost:
    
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
        u2 u2Var = this.f78337g;
        if (i2 == 0) {
            kotlin.l.b(obj);
            m0 m0Var2 = this.f78333c;
            if (m0Var2 == null) {
                return Unit.f87273a;
            }
            if (Intrinsics.e(m0Var2.b, this.f78334d)) {
                long j2 = m0Var2.f69933a;
                int i3 = v.f78558c;
                if (j2 != u2Var.i()) {
                    Iterator it = this.f78335e.iterator();
                    int i4 = 0;
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        List list = (List) it.next();
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.e(((c2) ((h0) it2.next()).f69889a.getValue()).k(), m0Var2.f69934c)) {
                                    break loop0;
                                }
                            }
                        }
                        i4++;
                    }
                    if (i4 < 0) {
                        return Unit.f87273a;
                    }
                    int i5 = s.f78546a[m0Var2.f69935d.ordinal()];
                    androidx.compose.foundation.lazy.d0 d0Var = this.f78336f;
                    if (i5 == 1) {
                        this.f78332a = m0Var2;
                        this.b = 1;
                        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
                    } else {
                        if (i5 != 2) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        this.f78332a = m0Var2;
                        this.b = 2;
                        androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.d0.y;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1 && i2 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        m0Var = this.f78332a;
        kotlin.l.b(obj);
        long j3 = m0Var.f69933a;
        int i6 = v.f78558c;
        u2Var.j(j3);
        return Unit.f87273a;
    }
}
