package in.swiggy.android.instamartcommons.imReels.fragment;

import android.content.SharedPreferences;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.config.l;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55157a;
    public final /* synthetic */ ImReelsFragment b;

    public /* synthetic */ b(ImReelsFragment imReelsFragment, int i2) {
        this.f55157a = i2;
        this.b = imReelsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnalyticsData analyticsDataA;
        ArrayList arrayList;
        Object objB;
        int i2 = this.f55157a;
        boolean z = false;
        z = false;
        ImReelsFragment imReelsFragment = this.b;
        switch (i2) {
            case 0:
                f fVar = ImReelsFragment.b2;
                k kVar = (k) imReelsFragment.u1();
                in.swiggy.android.instamartcommons.imReels.model.a aVar = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(0, kVar.B);
                if (aVar != null && kVar.U3(aVar.f55177a, ImReelsViewModel$ReelAnalyticsEvent.SNEAK_PEEK) && (analyticsDataA = aVar.f55179d.getData().a()) != null) {
                    Map<String, String> extraData = analyticsDataA.getExtraData();
                    LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                    linkedHashMap.put("bl", "IM");
                    Object obj = kVar.Y3().get();
                    obj.getClass();
                    String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
                    if (strF == null) {
                        strF = "-";
                    }
                    linkedHashMap.put("storeId", strF);
                    linkedHashMap.put("vposw", String.valueOf(0));
                    ImReelsFragmentBundle imReelsFragmentBundleV3 = kVar.V3();
                    if (imReelsFragmentBundleV3 != null && (arrayList = imReelsFragmentBundleV3.f55176a) != null) {
                        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
                        strC.getClass();
                    }
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) kVar.W3().get();
                    aVar2.a(aVar2.v(1, analyticsDataA.getScreenName(), "impression-sneakpeek", analyticsDataA.getValue(), linkedHashMap));
                }
                return Unit.f87273a;
            case 1:
                dagger.a aVar3 = imReelsFragment.A0;
                if (aVar3 == null) {
                    Intrinsics.l("imReelWidgetViewModelFactory");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                in.swiggy.android.instamartcommons.imReels.factory.a aVar4 = (in.swiggy.android.instamartcommons.imReels.factory.a) obj2;
                dagger.a aVar5 = ((k) imReelsFragment.u1()).f55171i;
                if (aVar5 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                int iE = ((in.swiggy.android.mvvm.services.k) aVar5.get()).e();
                dagger.a aVar6 = imReelsFragment.g1;
                if (aVar6 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj3 = aVar6.get();
                obj3.getClass();
                in.swiggy.android.instamartcommons.imReels.adapter.c cVar = new in.swiggy.android.instamartcommons.imReels.adapter.c(aVar4, iE, (in.swiggy.android.commonsui.utils.dls.j) obj3, new b(imReelsFragment, 3));
                cVar.f55132l = new b(imReelsFragment, 4);
                return cVar;
            case 2:
                f fVar2 = ImReelsFragment.b2;
                ((y) ((k) imReelsFragment.u1()).X3().get()).o(new in.swiggy.android.imCart.operations.d(false));
                return Unit.f87273a;
            case 3:
                ImReelsFragmentBundle imReelsFragmentBundle = (ImReelsFragmentBundle) imReelsFragment.c0.getValue(imReelsFragment, ImReelsFragment.c2[0]);
                if (imReelsFragmentBundle != null) {
                    return imReelsFragmentBundle.f55176a;
                }
                return null;
            case 4:
                f fVar3 = ImReelsFragment.b2;
                ((k) imReelsFragment.u1()).Z3();
                return Unit.f87273a;
            case 5:
                f fVar4 = ImReelsFragment.b2;
                LifecycleOwner viewLifecycleOwner = imReelsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner);
            case 6:
                f fVar5 = ImReelsFragment.b2;
                if (imReelsFragment.getView() != null && imReelsFragment.getViewLifecycleOwner().getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                f fVar6 = ImReelsFragment.b2;
                return Integer.valueOf(((k) imReelsFragment.u1()).B.size());
            case 8:
                f fVar7 = ImReelsFragment.b2;
                return Integer.valueOf(imReelsFragment.getView() == null ? -1 : ((in.swiggy.android.instamartcommons.databinding.d) imReelsFragment.t1()).H.getCurrentItem());
            case 9:
                f fVar8 = ImReelsFragment.b2;
                dagger.a aVar7 = imReelsFragment.x1;
                if (aVar7 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Object obj4 = aVar7.get();
                obj4.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj4;
                IFeatureFlags iFeatureFlags = ((k) imReelsFragment.u1()).p;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                r rVar = t.f32023a;
                String value = iFeatureFlags.getValue("im_reel_sneak_peek_config");
                if (value != null && !StringsKt.T(value)) {
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(value, l.Companion.serializer());
                    } catch (Throwable th) {
                        w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                        objB = null;
                    }
                    break;
                } else {
                    objB = null;
                }
                l lVarG = (l) objB;
                if (lVarG == null) {
                    lVarG = com.google.common.util.concurrent.c.G();
                }
                l lVar = lVarG;
                b bVar = new b(imReelsFragment, 5);
                b bVar2 = new b(imReelsFragment, 6);
                b bVar3 = new b(imReelsFragment, 7);
                b bVar4 = new b(imReelsFragment, 8);
                dagger.a aVar8 = imReelsFragment.C1;
                if (aVar8 == null) {
                    Intrinsics.l("sneakPeekAppSessionStore");
                    throw null;
                }
                Object obj5 = aVar8.get();
                obj5.getClass();
                return new in.swiggy.android.instamartcommons.imReels.sneakpeek.b(sharedPreferences, lVar, bVar, bVar2, bVar3, bVar4, (in.swiggy.android.instamart.repository.c) obj5, new b(imReelsFragment, z ? 1 : 0));
            default:
                f fVar9 = ImReelsFragment.b2;
                return ((in.swiggy.android.instamartcommons.databinding.d) imReelsFragment.t1()).H;
        }
    }
}
