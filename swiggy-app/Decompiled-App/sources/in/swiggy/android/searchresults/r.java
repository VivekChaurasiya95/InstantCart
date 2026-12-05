package in.swiggy.android.searchresults;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64095a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i2) {
        this.f64095a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f64095a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj2;
                in.swiggy.android.interfaces.c cVar = (in.swiggy.android.interfaces.c) obj;
                if (cVar != null) {
                    ((in.swiggy.android.interfaces.c) aVar).O(cVar);
                }
                break;
            case 1:
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj2;
                in.swiggy.android.interfaces.c cVar2 = (in.swiggy.android.interfaces.c) obj;
                if (cVar2 != null) {
                    ((in.swiggy.android.interfaces.c) aVar2).O(cVar2);
                }
                break;
            default:
                in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) obj2;
                in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) obj;
                rVar.getClass();
                for (in.swiggy.android.mvvm.base.a aVar3 : rVar.f63519j) {
                    in.swiggy.android.imCart.listeners.b bVar = aVar3 instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) aVar3 : null;
                    if (bVar != null) {
                        bVar.n1(iVar);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
