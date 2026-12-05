package in.swiggy.android.widget.lottie.compose;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.TimerInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74783a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f74783a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        TimerInfo timerInfo;
        int i2 = this.f74783a;
        String str2 = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                Iterator<T> it = mVar.f74789a.getData().getDynamicInfoV2().iterator();
                while (it.hasNext()) {
                    DynamicValue dynamicValue = ((DynamicInfoV2) it.next()).getDynamicValue();
                    DynamicValue.Timer timer = dynamicValue instanceof DynamicValue.Timer ? (DynamicValue.Timer) dynamicValue : null;
                    String endTime = (timer == null || (timerInfo = timer.getTimerInfo()) == null) ? null : timerInfo.getEndTime();
                    if (endTime != null) {
                        str2 = endTime;
                        if (str2 == null) {
                            return p0.c();
                        }
                        if (mVar.o == BusinessLine.Instamart) {
                            str = "timer_value";
                        } else {
                            str = "timer_entity";
                        }
                        return androidx.compose.ui.unit.a.q(str, str2);
                    }
                }
                if (str2 == null) {
                    return p0.c();
                }
                if (mVar.o == BusinessLine.Instamart) {
                    str = "timer_value";
                } else {
                    str = "timer_entity";
                }
                return androidx.compose.ui.unit.a.q(str, str2);
            case 1:
                m mVar2 = (m) obj;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                Map map = mVar2.f74800m;
                String str3 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                String str4 = mVar2.f74795h;
                AnalyticsData analyticsData = mVar2.w;
                Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                aVar.getClass();
                LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str3, str4, extraData);
                linkedHashMapE.putAll(map);
                if (!StringsKt.T(str4)) {
                    linkedHashMapE.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str4);
                }
                return linkedHashMapE;
            default:
                return Float.valueOf(((Number) ((com.airbnb.lottie.compose.f) obj).getValue()).floatValue());
        }
    }
}
