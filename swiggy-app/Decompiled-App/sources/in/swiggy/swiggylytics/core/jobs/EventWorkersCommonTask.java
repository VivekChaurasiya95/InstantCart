package in.swiggy.swiggylytics.core.jobs;

import android.content.Context;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventStorage;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase;
import in.swiggy.swiggylytics.core.impl.EventStorage;
import in.swiggy.swiggylytics.core.impl.NonConfigEventStorage;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsNewRelicProvider;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/jobs/EventWorkersCommonTask;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventWorkersCommonTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f85571a = new ConcurrentHashMap();

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 2861. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static androidx.work.p a(android.content.Context r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.swiggylytics.core.jobs.EventWorkersCommonTask.a(android.content.Context, java.lang.String):androidx.work.p");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(String str, String str2, Exception exc, Context context) {
        try {
            SwiggylyticsNewRelicProvider swiggylyticsNewRelicProvider = context instanceof SwiggylyticsNewRelicProvider ? (SwiggylyticsNewRelicProvider) context : null;
            ISwiggylyticsNewRelicUtil iSwiggylyticsNewRelicUtilG = swiggylyticsNewRelicProvider != null ? swiggylyticsNewRelicProvider.g() : null;
            LinkedHashMap linkedHashMapI = p0.i(new Pair("swiggylytics_db_event_worker_tag", str), new Pair("swiggylytics_db_event_worker_start_timestamp", Long.valueOf(System.currentTimeMillis())), new Pair("swiggylytics_db_event_worker_failure_reason", str2));
            if (exc != null) {
                String message = exc.getMessage();
                if (message == null) {
                    message = exc.toString();
                }
                linkedHashMapI.put("swiggylytics_db_event_worker_error_message", message);
            }
            if (iSwiggylyticsNewRelicUtilG != null) {
                iSwiggylyticsNewRelicUtilG.a("swiggylytics_worker_failed", linkedHashMapI);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Context context, String str) {
        try {
            SwiggylyticsNewRelicProvider swiggylyticsNewRelicProvider = context instanceof SwiggylyticsNewRelicProvider ? (SwiggylyticsNewRelicProvider) context : null;
            ISwiggylyticsNewRelicUtil iSwiggylyticsNewRelicUtilG = swiggylyticsNewRelicProvider != null ? swiggylyticsNewRelicProvider.g() : null;
            EventStorage eventStorageB = EventStorage.b(context);
            NonConfigEventStorage nonConfigEventStorageB = NonConfigEventStorage.b(context);
            CommonEventStorage commonEventStorage = new CommonEventStorage(CommonEventsDatabase.Companion.a(context), CustomEventType.HighPriority);
            eventStorageB.getClass();
            int iK = EventStorage.f85499c.x().k();
            nonConfigEventStorageB.getClass();
            int iK2 = NonConfigEventStorage.f85501c.x().k();
            int iL = commonEventStorage.l();
            int iD = EventStorage.f85499c.x().d();
            int iD2 = NonConfigEventStorage.f85501c.x().d();
            int iD3 = commonEventStorage.d();
            int iF = EventStorage.f85499c.x().f();
            int iF2 = NonConfigEventStorage.f85501c.x().f();
            int iJ = commonEventStorage.j();
            f85571a.put(str, p0.g(new Pair("swiggylytics_db_event_storage_count", Integer.valueOf(iK)), new Pair("swiggylytics_db_non_config_event_storage_count_v2", Integer.valueOf(iK2)), new Pair("swiggylytics_db_common_event_storage_count", Integer.valueOf(iL))));
            LinkedHashMap linkedHashMapI = p0.i(new Pair("swiggylytics_db_event_worker_tag", str), new Pair("swiggylytics_db_event_worker_start_timestamp", Long.valueOf(System.currentTimeMillis())), new Pair("swiggylytics_db_event_storage_count", Integer.valueOf(iK)), new Pair("swiggylytics_db_non_config_event_storage_count_v2", Integer.valueOf(iK2)), new Pair("swiggylytics_db_common_event_storage_count", Integer.valueOf(iL)), new Pair("swiggylytics_db_event_storage_in_memory_count", Integer.valueOf(iD)), new Pair("swiggylytics_db_non_config_event_storage_in_memory_count", Integer.valueOf(iD2)), new Pair("swiggylytics_db_common_event_storage_in_memory_count", Integer.valueOf(iD3)), new Pair("swiggylytics_db_duplicate_event_storage_count", Integer.valueOf(iF)), new Pair("swiggylytics_db_duplicate_non_config_event_storage_count", Integer.valueOf(iF2)), new Pair("swiggylytics_db_duplicate_common_event_storage_count", Integer.valueOf(iJ)));
            if (iSwiggylyticsNewRelicUtilG != null) {
                iSwiggylyticsNewRelicUtilG.b("swiggylytics_worker_started", linkedHashMapI);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Context context, String str, String str2) {
        context.getClass();
        str2.getClass();
        try {
            SwiggylyticsNewRelicProvider swiggylyticsNewRelicProvider = context instanceof SwiggylyticsNewRelicProvider ? (SwiggylyticsNewRelicProvider) context : null;
            ISwiggylyticsNewRelicUtil iSwiggylyticsNewRelicUtilG = swiggylyticsNewRelicProvider != null ? swiggylyticsNewRelicProvider.g() : null;
            EventStorage eventStorageB = EventStorage.b(context);
            NonConfigEventStorage nonConfigEventStorageB = NonConfigEventStorage.b(context);
            CommonEventStorage commonEventStorage = new CommonEventStorage(CommonEventsDatabase.Companion.a(context), CustomEventType.HighPriority);
            eventStorageB.getClass();
            int iK = EventStorage.f85499c.x().k();
            nonConfigEventStorageB.getClass();
            int iK2 = NonConfigEventStorage.f85501c.x().k();
            int iL = commonEventStorage.l();
            LinkedHashMap linkedHashMapI = p0.i(new Pair("swiggylytics_db_event_worker_tag", str), new Pair("swiggylytics_db_event_worker_stop_timestamp", Long.valueOf(System.currentTimeMillis())), new Pair("swiggylytics_db_event_storage_count", Integer.valueOf(iK)), new Pair("swiggylytics_db_non_config_event_storage_count_v2", Integer.valueOf(iK2)), new Pair("swiggylytics_db_common_event_storage_count", Integer.valueOf(iL)), new Pair("swiggylytics_db_event_storage_in_memory_count", Integer.valueOf(EventStorage.f85499c.x().d())), new Pair("swiggylytics_db_non_config_event_storage_in_memory_count", Integer.valueOf(NonConfigEventStorage.f85501c.x().d())), new Pair("swiggylytics_db_common_event_storage_in_memory_count", Integer.valueOf(commonEventStorage.d())), new Pair("swiggylytics_db_duplicate_event_storage_count", Integer.valueOf(EventStorage.f85499c.x().f())), new Pair("swiggylytics_db_duplicate_non_config_event_storage_count", Integer.valueOf(NonConfigEventStorage.f85501c.x().f())), new Pair("swiggylytics_db_duplicate_common_event_storage_count", Integer.valueOf(commonEventStorage.j())), new Pair("swiggylytics_worker_status", str2));
            ConcurrentHashMap concurrentHashMap = f85571a;
            Map map = (Map) concurrentHashMap.get(str);
            if (map != null) {
                Integer num = (Integer) map.get("swiggylytics_db_event_storage_count");
                linkedHashMapI.put("swiggylytics_db_event_storage_count_diff", Integer.valueOf(iK - (num != null ? num.intValue() : 0)));
                Integer num2 = (Integer) map.get("swiggylytics_db_non_config_event_storage_count_v2");
                linkedHashMapI.put("swiggylytics_db_non_config_event_storage_count_diff", Integer.valueOf(iK2 - (num2 != null ? num2.intValue() : 0)));
                Integer num3 = (Integer) map.get("swiggylytics_db_common_event_storage_count");
                linkedHashMapI.put("swiggylytics_db_common_event_storage_count_diff", Integer.valueOf(iL - (num3 != null ? num3.intValue() : 0)));
                concurrentHashMap.remove(str);
            }
            if (iSwiggylyticsNewRelicUtilG != null) {
                iSwiggylyticsNewRelicUtilG.b("swiggylytics_worker_stopped", linkedHashMapI);
            }
        } catch (Exception unused) {
        }
    }
}
