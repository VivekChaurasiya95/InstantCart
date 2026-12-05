package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56930a;
    public final /* synthetic */ v b;

    public /* synthetic */ t(v vVar, int i2) {
        this.f56930a = i2;
        this.b = vVar;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f56930a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.repositories.interfaces.b bVar = vVar.f56938j;
                if (bVar == null) {
                    Intrinsics.l("xExperimentContext");
                    throw null;
                }
                if (com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("menu_pre_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                    in.swiggy.android.commons.utils.a aVar = vVar.r;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a()) ? false : true;
                }
                return Boolean.valueOf(z);
            case 1:
                in.swiggy.android.repositories.interfaces.b bVar2 = vVar.f56938j;
                if (bVar2 != null) {
                    return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("cross_sell_on_menu_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                }
                Intrinsics.l("xExperimentContext");
                throw null;
            case 2:
                ObservableArrayList observableArrayList = vVar.z;
                IFeatureFlags iFeatureFlagsU3 = vVar.U3();
                in.swiggy.android.repositories.interfaces.b bVar3 = vVar.f56938j;
                if (bVar3 != null) {
                    return new in.swiggy.android.listingkit.f((List) observableArrayList, bVar3, iFeatureFlagsU3, Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) vVar.T3()).b.d()), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) vVar.T3()).b.c()), (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 448);
                }
                Intrinsics.l("xExperimentContext");
                throw null;
            case 3:
                return ((in.swiggy.android.listingkit.f) vVar.O.getF87262a()).f();
            case 4:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, APIConstants.AUTH_OUTSIDE_PAYU), vVar.U3().getValue("search_menu_min_query_length")));
            case 5:
                vVar.y.f("");
                vVar.W.clear();
                vVar.F.f(false);
                if (((Boolean) vVar.M.getF87262a()).booleanValue()) {
                    vVar.d4();
                }
                return Unit.f87273a;
            case 6:
                vVar.y.f("");
                vVar.F.f(false);
                vVar.I.f(false);
                vVar.f56932d.invoke();
                vVar.W.clear();
                return Unit.f87273a;
            default:
                return Boolean.valueOf(com.facebook.appevents.j.O(vVar.U3().getValue("android_enable_menuex_client_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && com.facebook.appevents.j.O(vVar.U3().getValue("menuex_client_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
        }
    }
}
