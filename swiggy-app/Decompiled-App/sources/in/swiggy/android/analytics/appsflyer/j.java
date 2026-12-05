package in.swiggy.android.analytics.appsflyer;

import android.content.SharedPreferences;
import com.appsflyer.AppsFlyerLib;
import com.google.gson.JsonObject;
import in.swiggy.android.commons.utils.w;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventStorage;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.g0;
import kotlin.collections.u0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29968a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29970d;

    public /* synthetic */ j(in.swiggy.android.dagger.appanalytics.a aVar, ArrayList arrayList, String str) {
        this.f29969c = aVar;
        this.f29970d = arrayList;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        HashMap map = null;
        switch (this.f29968a) {
            case 0:
                String str = (String) this.b;
                l lVar = (l) this.f29970d;
                String str2 = (String) this.f29969c;
                if (str != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        HashMap map2 = new HashMap();
                        try {
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String string = itKeys.next().toString();
                                map2.put(string, jSONObject.opt(string));
                            }
                            map = map2;
                        } catch (Exception e2) {
                            e = e2;
                            map = map2;
                            w.l("AppsFlyerJsInterface", e);
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
                AppsFlyerLib.getInstance().logEvent(lVar.f29972a, str2, map, new k(0));
                return Unit.f87273a;
            case 1:
                in.swiggy.android.dagger.appanalytics.a aVar = (in.swiggy.android.dagger.appanalytics.a) this.f29969c;
                ArrayList arrayList = (ArrayList) this.f29970d;
                String str3 = (String) this.b;
                ArrayList arrayList2 = (ArrayList) aVar.f39336f.get("source_attribution");
                u0 u0VarG = arrayList2 != null ? g0.G(CollectionsKt.x0(com.facebook.appevents.codeless.i.y(aVar, "checkout"), arrayList2)) : null;
                in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c("checkout", "-", "-", 9999, aVar.b, aVar.f39334d, aVar.f39335e, aVar.n);
                in.swiggy.android.analytics.gtm.f fVar = new in.swiggy.android.analytics.gtm.f(aVar.n, aVar.b, aVar.f39333c, "checkout", aVar.f39341k);
                cVar.f30019e = com.facebook.appevents.codeless.i.s("checkout");
                fVar.d(kotlin.jvm.internal.m.t().c(u0VarG));
                JsonObject jsonObject = new JsonObject();
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    StringBuilder sb = new StringBuilder("extra_");
                    int i3 = i2 + 1;
                    sb.append(i3);
                    jsonObject.addProperty(sb.toString(), (String) arrayList.get(i2));
                    i2 = i3;
                }
                fVar.c(kotlin.jvm.internal.m.r().c(u0VarG), jsonObject.toString(), str3, null);
                String value = aVar.p.f41464d.getValue("send_attribution_event_via_swiggylytics");
                if (value == null) {
                    value = "true";
                }
                if (com.facebook.appevents.j.O(value, false)) {
                    aVar.w(cVar);
                    in.swiggy.android.analytics.gtm.h hVar = aVar.f39332a;
                    if (hVar.f30047f) {
                        synchronized ("h") {
                            try {
                                Map mapB = fVar.b(cVar);
                                if (!mapB.isEmpty()) {
                                    Long lValueOf = Long.valueOf(cVar.f30024j);
                                    HashMap map3 = new HashMap(hVar.f30045d);
                                    map3.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                                    map3.put("uuid", UUID.randomUUID().toString());
                                    map3.put("eventId", lValueOf);
                                    Event event = new Event(map3, mapB);
                                    event.f85621g = EventType.Batched;
                                    hVar.f30043a.h(event);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    break;
                }
                com.facebook.appevents.codeless.i.p("checkout", arrayList2);
                return Boolean.TRUE;
            case 2:
                in.swiggy.android.repositories.saveablecontexts.c cVar2 = (in.swiggy.android.repositories.saveablecontexts.c) this.f29969c;
                String str4 = (String) this.b;
                Object obj = this.f29970d;
                SharedPreferences sharedPreferences = cVar2.f62831d;
                sharedPreferences.getClass();
                com.facebook.appevents.internal.e.P(sharedPreferences, str4, in.swiggy.android.tejas.commons.utils.a.a().c(obj));
                return Unit.f87273a;
            default:
                CommonEventStorage commonEventStorage = (CommonEventStorage) this.b;
                ArrayList arrayList3 = (ArrayList) this.f29969c;
                ArrayList arrayList4 = (ArrayList) this.f29970d;
                commonEventStorage.f85403a.x().j((CommonEventTable[]) arrayList3.toArray(new CommonEventTable[0]));
                DbEventMetadataTracker.f85577a.getClass();
                DbEventMetadataTracker.Companion.b.c(CommonEventStorage.f85402c, arrayList4);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j(in.swiggy.android.repositories.saveablecontexts.c cVar, String str, Object obj) {
        this.f29969c = cVar;
        this.b = str;
        this.f29970d = obj;
    }

    public /* synthetic */ j(CommonEventStorage commonEventStorage, ArrayList arrayList, ArrayList arrayList2) {
        this.b = commonEventStorage;
        this.f29969c = arrayList;
        this.f29970d = arrayList2;
    }

    public /* synthetic */ j(String str, l lVar, String str2) {
        this.b = str;
        this.f29970d = lVar;
        this.f29969c = str2;
    }
}
