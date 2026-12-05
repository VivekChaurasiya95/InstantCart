package in.swiggy.android.tejas.feature.launch;

import com.facebook.appevents.j;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackItem;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.feature.launch.model.network.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.f;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    public static FeedbackLaunchItem a(e eVar) {
        Long orderJobId;
        eVar.getClass();
        in.swiggy.android.tejas.feature.launch.model.network.c lastCompletedOrder = eVar.getLastCompletedOrder();
        if (lastCompletedOrder == null || (orderJobId = lastCompletedOrder.getOrderJobId()) == null) {
            return null;
        }
        long jLongValue = orderJobId.longValue();
        final ArrayList arrayList = new ArrayList();
        List<in.swiggy.android.tejas.feature.launch.model.network.b> feedbackItems = lastCompletedOrder.getFeedbackItems();
        if (feedbackItems != null) {
            for (in.swiggy.android.tejas.feature.launch.model.network.b bVar : feedbackItems) {
                Integer typeId = bVar.getTypeId();
                String type = bVar.getType();
                String title = bVar.getTitle();
                String actionTitle = bVar.getActionTitle();
                Map dispositionTitles = bVar.getDispositionTitles();
                List dispositions = bVar.getDispositions();
                f fVar = new f() { // from class: in.swiggy.android.tejas.feature.launch.a
                    @Override // kotlin.jvm.functions.f
                    public final Object z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                        int iIntValue = ((Integer) obj).intValue();
                        String str = (String) obj2;
                        String str2 = (String) obj3;
                        String str3 = (String) obj4;
                        Map map = (Map) obj5;
                        List<in.swiggy.android.tejas.feature.launch.model.network.a> list = (List) obj6;
                        str.getClass();
                        str2.getClass();
                        str3.getClass();
                        map.getClass();
                        HashMap map2 = new HashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            Integer intOrNull = StringsKt.toIntOrNull((String) entry.getKey());
                            if (intOrNull != null) {
                                map2.put(Integer.valueOf(intOrNull.intValue()), entry.getValue());
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (in.swiggy.android.tejas.feature.launch.model.network.a aVar : list) {
                            j.M(aVar.getId(), aVar.getValue(), aVar.getPossibleRatings(), new in.swiggy.android.dogallery.ui.gallery.tab.a(arrayList2, 11));
                        }
                        return Boolean.valueOf(arrayList.add(new FeedbackItem(iIntValue, str, str2, str3, map2, arrayList2)));
                    }
                };
                if (typeId != null && type != null && title != null && actionTitle != null && dispositionTitles != null && dispositions != null) {
                    fVar.z(typeId, type, title, actionTitle, dispositionTitles, dispositions);
                }
            }
        }
        return new FeedbackLaunchItem(jLongValue, lastCompletedOrder.getFeedbackTitle(), lastCompletedOrder.getFeedbackSubtitle(), arrayList);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((e) obj);
    }
}
