package in.swiggy.swiggylytics.core.utils;

import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/NonConfigEventTransformer;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NonConfigEventTransformer {
    public static final Event a(Event event) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapD = event.d();
        mapD.getClass();
        linkedHashMap.putAll(mapD);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map mapG = event.g();
        mapG.getClass();
        linkedHashMap2.putAll(mapG);
        Event event2 = new Event(linkedHashMap2, linkedHashMap);
        event2.f85621g = EventType.NonConfig;
        event2.c();
        return event2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x0210  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221  */
    /* JADX WARN: Code duplicated, block: B:129:0x0232  */
    /* JADX WARN: Code duplicated, block: B:133:0x0243  */
    /* JADX WARN: Code duplicated, block: B:144:0x026c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0284 A[LOOP:1: B:143:0x026a->B:147:0x0284, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x012c  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a4  */
    public static final LinkedHashMap b(Map map) {
        int i2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object value;
        CharSequence charSequence;
        int length;
        int i3;
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Iterator it2 = it;
            switch (str.hashCode()) {
                case -1439978388:
                    obj = in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE;
                    if (str.equals(obj)) {
                        linkedHashMap.put(obj, entry.getValue());
                    }
                    break;
                case -1341039063:
                    obj2 = "object_position";
                    if (str.equals(obj2)) {
                        linkedHashMap.put(obj2, entry.getValue());
                    }
                    break;
                case -1309190777:
                    obj3 = "sequence_number";
                    if (str.equals(obj3)) {
                        linkedHashMap.put(obj3, entry.getValue());
                    }
                    break;
                case -1277378677:
                    obj4 = "object_name";
                    if (str.equals(obj4)) {
                        linkedHashMap.put(obj4, entry.getValue());
                    }
                    break;
                case -1108696409:
                    obj5 = "clickstream_event_name";
                    if (str.equals(obj5)) {
                        value = entry.getValue();
                        if ((value instanceof String) && (length = (charSequence = (CharSequence) value).length()) != 0) {
                            for (i3 = 0; i3 < length; i3++) {
                                if (!Character.isWhitespace(charSequence.charAt(i3))) {
                                    value = new Regex("-").replace(charSequence, "_");
                                }
                            }
                        }
                        linkedHashMap.put(obj5, value);
                    }
                    break;
                case -936645519:
                    if (str.equals("object_value")) {
                        linkedHashMap.put("object_value", entry.getValue());
                    }
                    break;
                case -896505829:
                    if (str.equals("source")) {
                        linkedHashMap.put("source", entry.getValue());
                    }
                    break;
                case -722568291:
                    if (str.equals(CTAData.TYPE_REFERRAL)) {
                        linkedHashMap.put(CTAData.TYPE_REFERRAL, entry.getValue());
                    }
                    break;
                case -147132913:
                    if (str.equals("user_id")) {
                        linkedHashMap.put("user_id", entry.getValue());
                    }
                    break;
                case -43264386:
                    if (str.equals("screen_name")) {
                        linkedHashMap.put("screen_name", entry.getValue());
                    }
                    break;
                case 101:
                    if (str.equals("e")) {
                        obj5 = "clickstream_event_name";
                        value = entry.getValue();
                        if (value instanceof String) {
                            while (i3 < length) {
                                if (!Character.isWhitespace(charSequence.charAt(i3))) {
                                    value = new Regex("-").replace(charSequence, "_");
                                }
                            }
                        }
                        linkedHashMap.put(obj5, value);
                    }
                    break;
                case 112:
                    if (str.equals("p")) {
                        linkedHashMap.put("platform", entry.getValue());
                    }
                    break;
                case 3125:
                    if (str.equals("av")) {
                        linkedHashMap.put("app_version_code", entry.getValue().toString());
                    }
                    break;
                case 3189:
                    if (str.equals("cx")) {
                        linkedHashMap.put(LogCategory.CONTEXT, entry.getValue());
                    }
                    break;
                case 3451:
                    if (str.equals("lg")) {
                        linkedHashMap.put(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, entry.getValue());
                    }
                    break;
                case 3464:
                    if (str.equals("lt")) {
                        obj = in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE;
                        linkedHashMap.put(obj, entry.getValue());
                    }
                    break;
                case 3551:
                    if (str.equals("on")) {
                        obj4 = "object_name";
                        linkedHashMap.put(obj4, entry.getValue());
                    }
                    break;
                case 3553:
                    if (str.equals("op")) {
                        obj2 = "object_position";
                        linkedHashMap.put(obj2, entry.getValue());
                    }
                    break;
                case 3559:
                    if (str.equals("ov")) {
                        linkedHashMap.put("object_value", entry.getValue());
                    }
                    break;
                case 3636:
                    if (str.equals("rf")) {
                        linkedHashMap.put(CTAData.TYPE_REFERRAL, entry.getValue());
                    }
                    break;
                case 3664:
                    if (str.equals("sc")) {
                        linkedHashMap.put("source", entry.getValue());
                    }
                    break;
                case 3675:
                    if (str.equals("sn")) {
                        linkedHashMap.put("screen_name", entry.getValue());
                    }
                    break;
                case 3711:
                    if (str.equals("ts")) {
                        linkedHashMap.put("client_timestamp", entry.getValue());
                    }
                    break;
                case 3727:
                    if (str.equals("ud")) {
                        linkedHashMap.put("device_id", entry.getValue());
                    }
                    break;
                case 3732:
                    if (str.equals("ui")) {
                        linkedHashMap.put("user_id", entry.getValue());
                    }
                    break;
                case 3742:
                    if (str.equals("us")) {
                        linkedHashMap.put("sid", entry.getValue());
                    }
                    break;
                case 100893:
                    if (str.equals("exp")) {
                        linkedHashMap.put("extra_params", entry.getValue());
                    }
                    break;
                case 113870:
                    if (str.equals("sid")) {
                        linkedHashMap.put("sid", entry.getValue());
                    }
                    break;
                case 114128:
                    if (str.equals("sqn")) {
                        obj3 = "sequence_number";
                        linkedHashMap.put(obj3, entry.getValue());
                    }
                    break;
                case 589850:
                    if (str.equals("application_name")) {
                        linkedHashMap.put("application_name", entry.getValue());
                    }
                    break;
                case 25209764:
                    if (str.equals("device_id")) {
                        linkedHashMap.put("device_id", entry.getValue());
                    }
                    break;
                case 50511102:
                    if (str.equals("category")) {
                        linkedHashMap.put("category", entry.getValue());
                    }
                    break;
                case 137365935:
                    if (str.equals(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)) {
                        linkedHashMap.put(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, entry.getValue());
                    }
                    break;
                case 311430650:
                    if (str.equals("userAgent")) {
                        linkedHashMap.put("user_agent", entry.getValue());
                    }
                    break;
                case 365411922:
                    if (str.equals("app_version_code")) {
                        linkedHashMap.put("app_version_code", entry.getValue().toString());
                    }
                    break;
                case 951530927:
                    if (str.equals(LogCategory.CONTEXT)) {
                        linkedHashMap.put(LogCategory.CONTEXT, entry.getValue());
                    }
                    break;
                case 1316466837:
                    if (str.equals("extra_params")) {
                        linkedHashMap.put("extra_params", entry.getValue());
                    }
                    break;
                case 1378031010:
                    if (str.equals("client_timestamp")) {
                        linkedHashMap.put("client_timestamp", entry.getValue());
                    }
                    break;
                case 1874684019:
                    if (str.equals("platform")) {
                        linkedHashMap.put("platform", entry.getValue());
                    }
                    break;
                case 1917799825:
                    if (str.equals("user_agent")) {
                        linkedHashMap.put("user_agent", entry.getValue());
                    }
                    break;
            }
            it = it2;
        }
        linkedHashMap.put("ip_address", "");
        linkedHashMap.put("tid", "");
        linkedHashMap.put(LoggingConstants.VERSION_KEY, "1");
        if (map.containsKey("bl") && Intrinsics.e(map.get("bl"), "IM")) {
            linkedHashMap.put("component", "Swiggylytics_IM");
        } else {
            linkedHashMap.put("component", "Swiggylytics");
        }
        Object obj6 = linkedHashMap.get(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE);
        obj6.getClass();
        double dDoubleValue = ((Double) obj6).doubleValue();
        Object obj7 = linkedHashMap.get(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE);
        obj7.getClass();
        double dDoubleValue2 = ((Double) obj7).doubleValue();
        int[] iArr = GeoHashUtils.f85712c;
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        while (true) {
            int i4 = 0;
            while (true) {
                if (sb.length() >= 7) {
                    linkedHashMap.put("geo_hash", sb.toString());
                    return linkedHashMap;
                }
                if (z) {
                    double d2 = (dArr2[0] + dArr2[1]) / 2.0d;
                    if (dDoubleValue2 > d2) {
                        i4 |= iArr[i2];
                        dArr2[0] = d2;
                    } else {
                        dArr2[1] = d2;
                    }
                } else {
                    double d3 = (dArr[0] + dArr[1]) / 2.0d;
                    if (dDoubleValue > d3) {
                        i4 |= iArr[i2];
                        dArr[0] = d3;
                    } else {
                        dArr[1] = d3;
                    }
                }
                z = !z;
                i2 = i2 < 4 ? i2 + 1 : 0;
            }
            sb.append(GeoHashUtils.f85711a[i4]);
        }
    }
}
