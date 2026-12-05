package in.swiggy.android.widget.multisizemxn.item;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.bindingadapters.e0;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.ProgressBar;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.TimerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75916a;
    public final in.swiggy.android.listingkit.handlers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f75918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f75919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f75920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f75921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f75922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f75923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f75924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f75925k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f75926l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f75927m;
    public final LinkedHashSet n;

    public d(in.swiggy.android.listingkit.handlers.c cVar, String str, in.swiggy.android.mvvm.services.k kVar, List list, Function0 function0, Function1 function1, Function1 function2, int i2) {
        boolean z = (i2 & 1) == 0;
        kVar = (i2 & 8) != 0 ? null : kVar;
        function0 = (i2 & 32) != 0 ? null : function0;
        function1 = (i2 & 64) != 0 ? null : function1;
        function2 = (i2 & 128) != 0 ? null : function2;
        str.getClass();
        list.getClass();
        this.f75916a = z;
        this.b = cVar;
        this.f75917c = str;
        this.f75918d = kVar;
        this.f75919e = list;
        this.f75920f = function0;
        this.f75921g = function1;
        this.f75922h = function2;
        this.f75923i = new ObservableField(new LinkedHashMap());
        this.f75924j = new ObservableField(new LinkedHashMap());
        this.f75925k = new ObservableField(new LinkedHashMap());
        this.f75926l = new ObservableField(Boolean.FALSE);
        this.f75927m = new ArrayList();
        this.n = new LinkedHashSet();
    }

    public static Map b(List list, BusinessLine businessLine) {
        Object next;
        DynamicValue.Timer timer;
        TimerInfo timerInfo;
        Map mapQ;
        Object next2;
        TimerInfo timerInfo2;
        Map mapQ2;
        list.getClass();
        businessLine.getClass();
        if (c.f75915a[businessLine.ordinal()] == 1) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!(((DynamicInfoV2) next2).getDynamicValue() instanceof DynamicValue.Timer));
            DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) next2;
            DynamicValue dynamicValue = dynamicInfoV2 != null ? dynamicInfoV2.getDynamicValue() : null;
            timer = dynamicValue instanceof DynamicValue.Timer ? (DynamicValue.Timer) dynamicValue : null;
            return (timer == null || (timerInfo2 = timer.getTimerInfo()) == null || (mapQ2 = androidx.compose.ui.unit.a.q("timer_value", timerInfo2.getEndTime())) == null) ? p0.c() : mapQ2;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(((DynamicInfoV2) next).getDynamicValue() instanceof DynamicValue.Timer));
        DynamicInfoV2 dynamicInfoV3 = (DynamicInfoV2) next;
        DynamicValue dynamicValue2 = dynamicInfoV3 != null ? dynamicInfoV3.getDynamicValue() : null;
        timer = dynamicValue2 instanceof DynamicValue.Timer ? (DynamicValue.Timer) dynamicValue2 : null;
        return (timer == null || (timerInfo = timer.getTimerInfo()) == null || (mapQ = androidx.compose.ui.unit.a.q("timer_entity", timerInfo.getEndTime())) == null) ? p0.c() : mapQ;
    }

    public static String d(long j2) {
        long jMax = Math.max(0L, j2);
        return jMax < 10 ? androidx.camera.camera2.internal.l.k(jMax, "0") : String.valueOf(jMax);
    }

    public final void a() {
        ArrayList arrayList = this.f75927m;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.commons.timer.a) it.next()).a();
        }
        arrayList.clear();
    }

    public final void c() {
        d dVar;
        a();
        Boolean bool = Boolean.FALSE;
        ObservableField observableField = this.f75926l;
        observableField.f(bool);
        ObservableField observableField2 = this.f75925k;
        Map map = (Map) observableField2.b;
        if (map != null) {
            map.clear();
        }
        observableField2.b();
        this.n.clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DynamicInfoV2 dynamicInfoV2 : this.f75919e) {
            DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
            if (dynamicValue instanceof DynamicValue.Value) {
                this.e(dynamicInfoV2.getKey(), ((DynamicValue.Value) dynamicValue).getValue());
                dVar = this;
            } else if (dynamicValue instanceof DynamicValue.Timer) {
                String key = dynamicInfoV2.getKey();
                DynamicValue.Timer timer = (DynamicValue.Timer) dynamicValue;
                in.swiggy.android.commons.timer.a aVar = new in.swiggy.android.commons.timer.a();
                dVar = this;
                aVar.b(timer.getTimerInfo().getEndTime(), new in.swiggy.android.widget.grid.dish.first.compose.factory.j(dVar, key, aVar, timer, 3));
                dVar.f75927m.add(aVar);
            } else {
                dVar = this;
                if (dynamicValue instanceof DynamicValue.Progress) {
                    ProgressBar progressBar = ((DynamicValue.Progress) dynamicValue).getProgressBar();
                    float fraction = progressBar.getFraction();
                    Map linkedHashMap2 = (Map) observableField2.b;
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                    }
                    linkedHashMap2.put("PROGRESS_FRACTION", Float.valueOf(fraction));
                    observableField2.f(linkedHashMap2);
                    observableField2.b();
                    observableField.f(Boolean.TRUE);
                    dVar.e("progress_current", String.valueOf((int) progressBar.getCurrentCount()));
                    dVar.e("progress_total", String.valueOf((int) progressBar.getTotalCount()));
                } else if (!(dynamicValue instanceof DynamicValue.ImageInfo)) {
                    androidx.work.impl.model.p.j();
                    return;
                } else {
                    DynamicValue.ImageInfo imageInfo = (DynamicValue.ImageInfo) dynamicValue;
                    linkedHashMap.put(dynamicInfoV2.getKey(), new e0(imageInfo.getImageId(), imageInfo.getCornerRadius()));
                }
            }
            this = dVar;
        }
        ObservableField observableField3 = this.f75924j;
        observableField3.f(linkedHashMap);
        observableField3.b();
    }

    public final void e(String str, String str2) {
        ObservableField observableField = this.f75923i;
        Map linkedHashMap = (Map) observableField.b;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap.put(str, str2);
        observableField.f(linkedHashMap);
        observableField.b();
    }
}
