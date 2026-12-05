package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.instamartcommons.imReels.model.ReelItemState;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55160a;
    public final /* synthetic */ ImReelsFragment b;

    public /* synthetic */ e(ImReelsFragment imReelsFragment, int i2) {
        this.f55160a = i2;
        this.b = imReelsFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        AnalyticsData analyticsDataA;
        JSONObject jSONObject;
        ArrayList arrayList;
        ImReelsViewModel$ReelAnalyticsEvent imReelsViewModel$ReelAnalyticsEvent;
        AnalyticsData analyticsDataA2;
        ArrayList arrayList2;
        int i2 = this.f55160a;
        ImReelsFragment imReelsFragment = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                f fVar = ImReelsFragment.b2;
                k kVar = (k) imReelsFragment.u1();
                in.swiggy.android.instamartcommons.imReels.model.a aVar = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(iIntValue, kVar.B);
                if (aVar != null && kVar.U3(aVar.f55177a, ImReelsViewModel$ReelAnalyticsEvent.VIDEO_END) && (analyticsDataA = aVar.f55179d.getData().a()) != null) {
                    Map<String, String> extraData = analyticsDataA.getExtraData();
                    LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                    linkedHashMap.put("bl", "IM");
                    Object obj3 = kVar.Y3().get();
                    obj3.getClass();
                    String strF = ((in.swiggy.android.instamart.repository.k) obj3).f(StoreType.PRIMARY);
                    linkedHashMap.put("storeId", strF != null ? strF : "-");
                    linkedHashMap.put("vposw", String.valueOf(iIntValue));
                    ImReelsFragmentBundle imReelsFragmentBundleV3 = kVar.V3();
                    if (imReelsFragmentBundleV3 != null && (arrayList = imReelsFragmentBundleV3.f55176a) != null) {
                        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
                        strC.getClass();
                    }
                    try {
                        String context = analyticsDataA.getContext();
                        jSONObject = context != null ? new JSONObject(context) : new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                    }
                    if (jLongValue > 0) {
                        jSONObject.put("total_duration", String.valueOf(jLongValue));
                    }
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) kVar.W3().get();
                    aVar2.a(aVar2.s(analyticsDataA.getScreenName(), "impression-banner-video-complete", analyticsDataA.getValue(), iIntValue + 1, JSONObjectInstrumentation.toString(jSONObject), linkedHashMap));
                }
                break;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                int iIntValue3 = ((Integer) obj2).intValue();
                f fVar2 = ImReelsFragment.b2;
                k kVar2 = (k) imReelsFragment.u1();
                in.swiggy.android.instamartcommons.imReels.model.a aVar3 = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(iIntValue2, kVar2.B);
                if (aVar3 != null) {
                    if (iIntValue3 == 25) {
                        imReelsViewModel$ReelAnalyticsEvent = ImReelsViewModel$ReelAnalyticsEvent.VIDEO_PARTIAL_25;
                    } else if (iIntValue3 != 50) {
                        imReelsViewModel$ReelAnalyticsEvent = iIntValue3 != 75 ? null : ImReelsViewModel$ReelAnalyticsEvent.VIDEO_PARTIAL_75;
                    } else {
                        imReelsViewModel$ReelAnalyticsEvent = ImReelsViewModel$ReelAnalyticsEvent.VIDEO_PARTIAL_50;
                    }
                    if (imReelsViewModel$ReelAnalyticsEvent != null && kVar2.U3(aVar3.f55177a, imReelsViewModel$ReelAnalyticsEvent) && (analyticsDataA2 = aVar3.f55179d.getData().a()) != null) {
                        Map<String, String> extraData2 = analyticsDataA2.getExtraData();
                        LinkedHashMap linkedHashMap2 = extraData2 != null ? new LinkedHashMap(extraData2) : new LinkedHashMap();
                        linkedHashMap2.put("bl", "IM");
                        Object obj4 = kVar2.Y3().get();
                        obj4.getClass();
                        String strF2 = ((in.swiggy.android.instamart.repository.k) obj4).f(StoreType.PRIMARY);
                        linkedHashMap2.put("storeId", strF2 != null ? strF2 : "-");
                        linkedHashMap2.put("vposw", String.valueOf(iIntValue2));
                        linkedHashMap2.put("precReel", String.valueOf(iIntValue3));
                        ImReelsFragmentBundle imReelsFragmentBundleV4 = kVar2.V3();
                        if (imReelsFragmentBundleV4 != null && (arrayList2 = imReelsFragmentBundleV4.f55176a) != null) {
                            String strC2 = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList2);
                            strC2.getClass();
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) kVar2.W3().get();
                        aVar4.a(aVar4.v(iIntValue2 + 1, analyticsDataA2.getScreenName(), "impression-banner-video-partial", analyticsDataA2.getValue(), linkedHashMap2));
                    }
                }
                break;
            default:
                int iIntValue4 = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                f fVar3 = ImReelsFragment.b2;
                if (iIntValue4 == imReelsFragment.C1().f55128h) {
                    in.swiggy.android.instamartcommons.imReels.model.a aVarY = imReelsFragment.C1().y(iIntValue4);
                    if (aVarY != null) {
                        ObservableField observableField = aVarY.f55180e;
                        if (zBooleanValue) {
                            observableField.f(ReelItemState.PLAYING);
                        } else {
                            observableField.f(ReelItemState.THUMBNAIL);
                        }
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
