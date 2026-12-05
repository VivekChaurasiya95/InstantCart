package in.swiggy.android.commonsui.rv;

import android.view.View;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.store.CommonEventsDao_Impl;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32348a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32349c;

    public /* synthetic */ f(g gVar, int i2, com.moengage.pushamp.internal.e eVar) {
        this.f32349c = gVar;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object objPutIfAbsent;
        int i2 = this.f32348a;
        int i3 = this.b;
        Object obj2 = this.f32349c;
        switch (i2) {
            case 0:
                g gVar = (g) obj2;
                View view = (View) obj;
                if (view != null) {
                    ConcurrentHashMap concurrentHashMap = gVar.f32356h;
                    Integer numValueOf = Integer.valueOf(i3);
                    Object concurrentLinkedQueue = concurrentHashMap.get(numValueOf);
                    if (concurrentLinkedQueue == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (concurrentLinkedQueue = new ConcurrentLinkedQueue()))) != null) {
                        concurrentLinkedQueue = objPutIfAbsent;
                    }
                    ((ConcurrentLinkedQueue) concurrentLinkedQueue).offer(view);
                }
                int i4 = HomeActivity.r2;
                return Unit.f87273a;
            default:
                CustomEventType customEventType = (CustomEventType) obj2;
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT * FROM common_event WHERE is_in_memory=0  and event_type = ? LIMIT ?  ");
                try {
                    customEventType.getClass();
                    cVarU1.y(1, customEventType.name());
                    cVarU1.b(2, i3);
                    int iS = com.facebook.appevents.internal.e.s(cVarU1, "uid");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU1, "event_id");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU1, "uuid");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU1, "postable_data");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU1, "event_type");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU1, "screen_name");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU1, "object_name");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU1, "time_stamp");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU1, "is_orphan");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU1, "is_in_memory");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU1, "param_1");
                    int iS12 = com.facebook.appevents.internal.e.s(cVarU1, "param_2");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU1.s1()) {
                        int i5 = iS3;
                        int i6 = (int) cVarU1.getLong(iS);
                        String strR0 = cVarU1.isNull(iS2) ? null : cVarU1.R0(iS2);
                        String strR1 = cVarU1.isNull(i5) ? null : cVarU1.R0(i5);
                        String strR2 = cVarU1.isNull(iS4) ? null : cVarU1.R0(iS4);
                        String strR3 = cVarU1.isNull(iS5) ? null : cVarU1.R0(iS5);
                        int i7 = iS2;
                        arrayList.add(new CommonEventTable(i6, strR0, strR1, strR2, strR3 == null ? null : CustomEventType.valueOf(strR3), cVarU1.isNull(iS6) ? null : cVarU1.R0(iS6), cVarU1.isNull(iS7) ? null : cVarU1.R0(iS7), cVarU1.getLong(iS8), ((int) cVarU1.getLong(iS9)) != 0, ((int) cVarU1.getLong(iS10)) != 0, cVarU1.isNull(iS11) ? null : cVarU1.R0(iS11), cVarU1.isNull(iS12) ? null : cVarU1.R0(iS12)));
                        iS3 = i5;
                        iS2 = i7;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarU1.close();
                }
        }
    }

    public /* synthetic */ f(CommonEventsDao_Impl commonEventsDao_Impl, CustomEventType customEventType, int i2) {
        this.f32349c = customEventType;
        this.b = i2;
    }
}
