package in.swiggy.android.suggesterpage.viewmodel;

import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mvvm.services.g;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64691a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f64691a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f64691a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                dagger.a aVar = dVar.v;
                if (aVar != null) {
                    Object obj2 = aVar.get();
                    g gVar = obj2 instanceof g ? (g) obj2 : null;
                    if (gVar != null) {
                        gVar.D(b0Var);
                    }
                }
                return Unit.f87273a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                dagger.a aVar2 = dVar.o;
                if (!zBooleanValue) {
                    if (aVar2 != null) {
                        return ((k) aVar2.get()).f(StoreType.SECONDARY);
                    }
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                if (aVar2 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                Object obj3 = aVar2.get();
                obj3.getClass();
                return ((k) obj3).f(StoreType.PRIMARY);
        }
    }
}
