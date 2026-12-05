package in.swiggy.android.irctc.header;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.viewmodels.n;
import in.swiggy.android.mvvm.services.k;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55290a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ a(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f55290a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strT;
        int i2 = this.f55290a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) aVar;
                IFeatureFlags iFeatureFlags = bVar.f55299j;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                if (j.O(iFeatureFlags.getValue("android_dynamic_placeholder_enable"), j.O("true", true))) {
                    SharedPreferences sharedPreferences = in.swiggy.android.feature.logout.a.f49546d;
                    strT = j.T(sharedPreferences != null ? sharedPreferences.getString("search_bar_placeholder_food_v2", "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}") : null, "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}");
                } else {
                    SharedPreferences sharedPreferences2 = in.swiggy.android.feature.logout.a.f49546d;
                    strT = j.T(sharedPreferences2 != null ? sharedPreferences2.getString("search_bar_placeholder_food", "Search for dishes & restaurants") : null, "Search for dishes & restaurants");
                }
                MediatorLiveData mediatorLiveData = bVar.f55301l;
                if (mediatorLiveData == null) {
                    Intrinsics.l("discoveryEventHandler");
                    throw null;
                }
                ObservableField observableField = bVar.n;
                IrctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$1 irctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$1 = new IrctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$1(0, bVar, b.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard()V", 0);
                String strC = bVar.c();
                in.swiggy.android.commons.utils.contextservice.c cVar = bVar.f55293d;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                Map map = (Map) bVar.r.getValue();
                IrctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$2 irctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$2 = new IrctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$2(0, bVar, b.class, "collapseAppBarLayout", "collapseAppBarLayout()V", 0);
                in.swiggy.android.discovery.usecases.e eVar = bVar.f55296g;
                if (eVar != null) {
                    return new n(mediatorLiveData, observableField, strT, irctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$1, strC, cVar, map, false, null, irctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$2, eVar, null, null, null, null, false, false, 129408);
                }
                Intrinsics.l("autoTransitionToSearchUsecase");
                throw null;
            case 1:
                k kVar = ((b) aVar).f55292c;
                if (kVar != null) {
                    return kVar.f(com.bumptech.glide.d.Q());
                }
                Intrinsics.l("resourcesService");
                throw null;
            default:
                k kVar2 = ((d) aVar).f55317d;
                if (kVar2 != null) {
                    return kVar2.f(com.bumptech.glide.d.Q());
                }
                Intrinsics.l("resourcesService");
                throw null;
        }
    }
}
