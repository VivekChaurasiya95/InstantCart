package in.swiggy.android.searchsuggestion;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64166a;
    public final /* synthetic */ g0 b;

    public /* synthetic */ c0(g0 g0Var, int i2) {
        this.f64166a = i2;
        this.b = g0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f64166a;
        g0 g0Var = this.b;
        switch (i2) {
            case 0:
                g0 g0Var2 = this.b;
                in.swiggy.android.commons.utils.a aVar = g0Var2.C;
                if (aVar != null) {
                    return com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a()) ? new in.swiggy.android.viewmodelfactoryutils.error.l("explore", SearchSuggestionsViewModel$errorViewModelFactory$2$1.b, new SearchSuggestionsViewModel$errorViewModelFactory$2$2(0, g0Var2, g0.class, "retryHandler", "retryHandler()V", 0)) : new in.swiggy.android.viewmodelfactoryutils.error.e("explore", SearchSuggestionsViewModel$errorViewModelFactory$2$3.b, new SearchSuggestionsViewModel$errorViewModelFactory$2$4(0, g0Var2, g0.class, "retryHandler", "retryHandler()V", 0));
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 1:
                return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(g0Var.q4()).f69592a);
            case 2:
                return Boolean.valueOf(com.facebook.appevents.j.O(g0Var.q4().getValue("auto_suggest_impression_batching"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && com.facebook.appevents.j.O(g0Var.q4().getValue("android_auto_suggest_impression_batching"), com.facebook.appevents.j.O("true", false)));
            case 3:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", null, new c0(g0Var, 4), new c0(g0Var, 5));
                dagger.b bVar = g0Var.c0;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 4:
                g0Var.x4();
                return Unit.f87273a;
            case 5:
                dagger.a aVar2 = g0Var.F;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "login", null, p0.e(new Pair("screen_name", "store-menu-search-suggestion-instamart")), 2);
                return Unit.f87273a;
            case 6:
                return g0Var.v;
            case 7:
                return g0Var.v;
            case 8:
                return g0Var.v;
            case 9:
                return g0Var.c2 ? new d(((Boolean) g0Var.Z.getF87262a()).booleanValue()) : new w();
            case 10:
                return g0Var.v;
            default:
                return g0Var.v;
        }
    }
}
