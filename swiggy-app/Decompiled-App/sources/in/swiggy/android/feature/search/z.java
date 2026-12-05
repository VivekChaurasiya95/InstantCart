package in.swiggy.android.feature.search;

import in.swiggy.android.searchcommons.SearchBarSource;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50516a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50517c;

    public /* synthetic */ z(io.reactivex.disposables.a aVar, e0 e0Var) {
        this.f50516a = 2;
        this.f50517c = aVar;
        this.b = e0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50516a;
        Object obj = this.f50517c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                e0 e0Var = (e0) obj2;
                return new in.swiggy.android.searchcommons.tabs.n(new SearchItemsActionManager$searchTabViewModel$2$1(2, e0Var, e0.class, "onNavigationTabItemClick", "onNavigationTabItemClick(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;)V", 0), (io.reactivex.disposables.a) obj, e0Var.f50236d, (in.swiggy.android.searchkit.tabs.a) e0Var.f2.getF87262a(), new y(e0Var, 25));
            case 1:
                e0 e0Var2 = (e0) obj2;
                return new in.swiggy.android.searchpagecommons.o(e0Var2.M2, e0Var2.f50234a, (io.reactivex.disposables.a) obj, e0Var2.f50236d, SearchBarSource.SEARCH, e0Var2.L2, e0Var2.K2, e0Var2.f50244l, e0Var2.f50243k, e0Var2.q, e0Var2.o, e0Var2.a0(), ((in.swiggy.android.dependencyconfig.d) e0Var2.B).a(), new SearchItemsActionManager$searchQueryViewModel$2$1(0, e0Var2, e0.class, "onFocused", "onFocused()V", 0), null, new y(e0Var2, 21));
            case 2:
                e0 e0Var3 = (e0) obj2;
                return new in.swiggy.android.feature.search.instamart.f((io.reactivex.disposables.a) obj, e0Var3.f50234a, (in.swiggy.android.feature.search.instamart.g) e0Var3.V2.getF87262a(), new y(e0Var3, 14));
            default:
                v vVar = (v) obj2;
                Object obj3 = vVar.H.get();
                obj3.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                Object obj4 = vVar.I.get();
                obj4.getClass();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj4;
                Object obj5 = ((dagger.a) obj).get();
                obj5.getClass();
                dagger.a aVar = vVar.K;
                Object obj6 = vVar.J.get();
                obj6.getClass();
                return new in.swiggy.android.searchlanding.g(cVar, kVar, (in.swiggy.android.overlays.preSearchOverlay.a) obj5, aVar, (in.swiggy.android.analytics.interfaces.a) obj6);
        }
    }

    public /* synthetic */ z(int i2, Object obj, Object obj2) {
        this.f50516a = i2;
        this.b = obj;
        this.f50517c = obj2;
    }
}
