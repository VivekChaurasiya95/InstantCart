package androidx.compose.foundation.gestures;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f3427a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.unit.d f3428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j f3430e = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(2);

    public s0(j1 j1Var, Function2 function2, androidx.compose.ui.unit.d dVar) {
        this.f3427a = j1Var;
        this.b = function2;
        this.f3428c = dVar;
    }

    public static void a(androidx.compose.ui.input.pointer.j jVar) {
        List list = jVar.f7545a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((androidx.compose.ui.input.pointer.q) list.get(i2)).a();
        }
    }

    public final void b(androidx.compose.ui.unit.d dVar) {
        this.f3428c = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function2 function2, ContinuationImpl continuationImpl) {
        NonTouchScrollingLogic$userScroll$1 nonTouchScrollingLogic$userScroll$1;
        if (continuationImpl instanceof NonTouchScrollingLogic$userScroll$1) {
            nonTouchScrollingLogic$userScroll$1 = (NonTouchScrollingLogic$userScroll$1) continuationImpl;
            int i2 = nonTouchScrollingLogic$userScroll$1.f3185c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nonTouchScrollingLogic$userScroll$1.f3185c = i2 - Integer.MIN_VALUE;
            } else {
                nonTouchScrollingLogic$userScroll$1 = new NonTouchScrollingLogic$userScroll$1(this, continuationImpl);
            }
        } else {
            nonTouchScrollingLogic$userScroll$1 = new NonTouchScrollingLogic$userScroll$1(this, continuationImpl);
        }
        Object obj = nonTouchScrollingLogic$userScroll$1.f3184a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = nonTouchScrollingLogic$userScroll$1.f3185c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            this.f3429d = true;
            NonTouchScrollingLogic$userScroll$2 nonTouchScrollingLogic$userScroll$2 = new NonTouchScrollingLogic$userScroll$2(this, function2, null);
            nonTouchScrollingLogic$userScroll$1.f3185c = 1;
            if (kotlinx.coroutines.n.A(nonTouchScrollingLogic$userScroll$2, nonTouchScrollingLogic$userScroll$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f3429d = false;
        return Unit.f87273a;
    }
}
