package androidx.compose.animation.core;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2493a = 1;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f2494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2497f;

    public /* synthetic */ c1(in.swiggy.android.widget.primary.filters.compose.kit.l lVar, Function1 function1, Function0 function0, float f2, Function1 function2) {
        this.f2495d = lVar;
        this.b = function1;
        this.f2496e = function0;
        this.f2494c = f2;
        this.f2497f = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f2493a;
        Object obj2 = this.f2497f;
        Object obj3 = this.f2496e;
        Object obj4 = this.f2495d;
        switch (i2) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                Object obj5 = ((Ref$ObjectRef) obj4).f87429a;
                obj5.getClass();
                r.h((h) obj5, jLongValue, this.f2494c, (f) obj3, (j) obj2, this.b);
                break;
            default:
                in.swiggy.android.widget.primary.filters.compose.kit.l lVar = (in.swiggy.android.widget.primary.filters.compose.kit.l) obj4;
                Function0 function0 = (Function0) obj3;
                Function1 function1 = (Function1) obj2;
                androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                lVar2.getClass();
                in.swiggy.android.widget.primary.filters.compose.kit.e eVar = lVar.f76395i;
                Function1 function2 = this.b;
                float f2 = this.f2494c;
                if (eVar != null) {
                    androidx.compose.foundation.lazy.l.m(lVar2, eVar.f76372a, new androidx.compose.runtime.internal.f(new com.swiggy.android.dw.renderer.compose.view.l(eVar, function2, function0, f2, 3), true, -1557133001), 2);
                }
                List list = lVar.f76394h;
                lVar2.n(list.size(), new androidx.compose.runtime.s0(27, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(5), list), new in.swiggy.address.ui.editaddressV2.j(list, 21), new androidx.compose.runtime.internal.f(new in.swiggy.address.searchLocation.ui.m(list, function2, function1, f2, lVar), true, 802480018));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c1(Ref$ObjectRef ref$ObjectRef, float f2, f fVar, j jVar, Function1 function1) {
        this.f2495d = ref$ObjectRef;
        this.f2494c = f2;
        this.f2496e = fVar;
        this.f2497f = jVar;
        this.b = function1;
    }
}
