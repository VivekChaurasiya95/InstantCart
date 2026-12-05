package in.swiggy.grouporder.screens;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.grouporder.e;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84539a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f84540c;

    public /* synthetic */ b(e eVar, String str, int i2) {
        this.f84539a = 0;
        this.b = eVar;
        this.f84540c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f84539a;
        Object obj3 = this.f84540c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.a((e) obj4, (String) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 1:
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) obj3;
                com.moengage.core.internal.repository.e eVar2 = ((in.swiggy.koordinates.addressDefaulting.impl.b) obj4).f84778a;
                return Integer.valueOf(Double.compare(eVar2.c(((in.swiggy.koordinates.core.a) obj).b, eVar), eVar2.c(((in.swiggy.koordinates.core.a) obj2).b, eVar)));
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                ((Unit) obj).getClass();
                element.getClass();
                int i3 = ref$IntRef.f87427a;
                ref$IntRef.f87427a = i3 + 1;
                ((CoroutineContext[]) obj4)[i3] = element;
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f84539a = i2;
        this.b = obj;
        this.f84540c = obj2;
    }
}
