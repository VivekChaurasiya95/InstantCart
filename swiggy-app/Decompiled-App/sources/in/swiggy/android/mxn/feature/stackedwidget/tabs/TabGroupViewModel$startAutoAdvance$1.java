package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.stackedwidget.tabs.TabGroupViewModel$startAutoAdvance$1", f = "TabGroupViewModel.kt", l = {345}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TabGroupViewModel$startAutoAdvance$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59225a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f59226c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupViewModel$startAutoAdvance$1(long j2, r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f59226c = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TabGroupViewModel$startAutoAdvance$1(this.b, this.f59226c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TabGroupViewModel$startAutoAdvance$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f59225a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f59225a = 1;
            if (kotlinx.coroutines.n.l(this.b, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        r rVar = this.f59226c;
        ArrayList arrayList = rVar.P;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (((s) it.next()).E().isSelected()) {
                    break;
                }
                i4++;
            }
            if (i4 >= 0 && i4 != arrayList.size() - 1) {
                i3 = i4 + 1;
            }
            rVar.T3(((s) arrayList.get(i3)).E().getId());
        }
        return Unit.f87273a;
    }
}
