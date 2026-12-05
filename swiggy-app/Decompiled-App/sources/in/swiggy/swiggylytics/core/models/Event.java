package in.swiggy.swiggylytics.core.models;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.metadata.DbEntryReason;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import in.swiggy.swiggylytics.core.store.EventTable;
import in.swiggy.swiggylytics.core.utils.NetworkUtils;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("header")
    private Map<String, Object> f85616a;

    @SerializedName(LoggingConstants.THREE_DS_EVENT)
    private Map<String, Object> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("uuid")
    private String f85617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("eventId")
    private String f85618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient long f85619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Boolean f85620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient EventType f85621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient CustomEventType f85622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("isOrphan")
    private boolean f85623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("uid")
    private int f85624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Boolean f85625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient DbEntryReason f85626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient int f85627m;
    public transient int n;
    public transient int o;

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.models.Event$1, reason: invalid class name */
    class AnonymousClass1 extends TypeToken<Event> {
    }

    public Event(HashMap map, Map map2) {
        this.f85616a = new HashMap();
        new HashMap();
        this.f85617c = null;
        this.f85618d = null;
        this.f85624j = -1;
        this.f85625k = Boolean.FALSE;
        this.f85616a = map;
        this.b = map2;
        this.f85619e = System.currentTimeMillis();
        Map<String, Object> map3 = this.f85616a;
        Object obj = map3 != null ? map3.get("uuid") : null;
        this.f85617c = obj == null ? UUID.randomUUID().toString() : String.valueOf(obj);
    }

    public static Event a(CommonEventTable commonEventTable) {
        Gson gsonA = NetworkUtils.a();
        String str = commonEventTable.f85406d;
        Event event = (Event) (gsonA == null ? gsonA.fromJson(str, Event.class) : GsonInstrumentation.fromJson(gsonA, str, Event.class));
        event.f85619e = commonEventTable.f85410h;
        Boolean bool = Boolean.TRUE;
        event.f85620f = bool;
        event.f85625k = bool;
        event.f85622h = commonEventTable.f85407e;
        event.f85624j = commonEventTable.f85404a;
        event.f85618d = commonEventTable.b;
        return event;
    }

    public static Event b(EventTable eventTable, boolean z) {
        Gson gsonA = NetworkUtils.a();
        String str = eventTable.f85663d;
        Event event = (Event) (gsonA == null ? gsonA.fromJson(str, Event.class) : GsonInstrumentation.fromJson(gsonA, str, Event.class));
        event.f85619e = eventTable.f85668i;
        event.f85620f = Boolean.TRUE;
        if (z) {
            event.f85621g = EventType.NonConfig;
        } else if (eventTable.f85667h) {
            event.f85621g = EventType.RealTime;
        } else {
            event.f85621g = EventType.Batched;
        }
        event.f85625k = Boolean.FALSE;
        event.f85624j = eventTable.f85661a;
        event.f85618d = eventTable.b;
        return event;
    }

    public final String c() {
        Map<String, Object> map = this.f85616a;
        String strName = null;
        Object obj = map != null ? map.get("uuid") : null;
        Map<String, Object> map2 = this.f85616a;
        Object obj2 = map2 != null ? map2.get("eventId") : null;
        String strL = (obj == null || obj.toString().isEmpty()) ? l() : obj.toString();
        String string = (obj2 == null || obj2.toString().isEmpty()) ? null : obj2.toString();
        if (Boolean.TRUE.equals(this.f85625k) || this.f85622h != null) {
            strName = this.f85622h.name();
        } else {
            EventType eventType = this.f85621g;
            if (eventType != null) {
                strName = eventType.name();
            }
        }
        StringBuilder sb = new StringBuilder(strL);
        if (string != null) {
            sb.append("_");
            sb.append(string);
        }
        if (strName != null) {
            sb.append("_");
            sb.append(strName);
        }
        String string2 = sb.toString();
        this.f85618d = string2;
        return string2;
    }

    public final Map d() {
        return this.b;
    }

    public final String e() {
        String str = this.f85618d;
        return str == null ? c() : str;
    }

    public final String f() {
        return this.b.get("e") + "," + this.b.get("on");
    }

    public final Map g() {
        return this.f85616a;
    }

    public final boolean h() {
        return this.f85623i;
    }

    public final String i() {
        Gson gsonA = NetworkUtils.a();
        Type type = new AnonymousClass1().getType();
        return gsonA == null ? gsonA.toJson(this, type) : GsonInstrumentation.toJson(gsonA, this, type);
    }

    public final int j() {
        return this.f85624j;
    }

    public final String k() {
        return this.b.get("e") + "," + this.b.get("on") + "," + this.b.get("eno") + "," + this.f85619e;
    }

    public final String l() {
        if (this.f85617c == null) {
            Map<String, Object> map = this.f85616a;
            Object obj = map != null ? map.get("uuid") : null;
            this.f85617c = obj == null ? UUID.randomUUID().toString() : String.valueOf(obj);
        }
        return this.f85617c;
    }

    public final boolean m() {
        return this.f85624j != -1;
    }

    public final void n(Map map) {
        this.b = map;
    }

    public final void o(Map map) {
        this.f85616a = map;
    }

    public final void p(boolean z) {
        this.f85623i = z;
    }

    public final String toString() {
        Gson gsonA = NetworkUtils.a();
        return gsonA == null ? gsonA.toJson(this) : GsonInstrumentation.toJson(gsonA, this);
    }
}
