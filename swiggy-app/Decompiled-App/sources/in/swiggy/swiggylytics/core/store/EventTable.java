package in.swiggy.swiggylytics.core.store;

import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class EventTable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85661a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f85662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f85663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f85664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f85665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f85666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f85667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f85668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f85669j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f85670k;

    public static EventTable a(Event event) {
        EventTable eventTable = new EventTable();
        eventTable.f85663d = "";
        try {
            eventTable.f85662c = event.l();
            eventTable.b = event.e();
            eventTable.f85663d = event.i();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        EventType eventType = event.f85621g;
        if (eventType == EventType.RealTime || eventType == EventType.NonConfig) {
            eventTable.f85667h = true;
        } else {
            eventTable.f85667h = false;
        }
        eventTable.f85669j = event.h();
        eventTable.f85668i = event.f85619e;
        return eventTable;
    }
}
