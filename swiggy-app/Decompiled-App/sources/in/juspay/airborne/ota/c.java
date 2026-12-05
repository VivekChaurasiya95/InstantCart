package in.juspay.airborne.ota;

import com.facebook.appevents.codeless.i;
import com.facebook.appevents.j;
import com.google.gson.JsonObject;
import in.juspay.airborne.services.TempWriter;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.sendClevertapEvent.SendClevertapEventRequestPayload;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.g0;
import kotlin.collections.u0;
import kotlin.jvm.internal.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27518a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27521e;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f27518a = i2;
        this.b = obj;
        this.f27519c = obj2;
        this.f27520d = obj3;
        this.f27521e = obj4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27518a) {
            case 0:
                return UpdateTask.downloadLazyPackageUpdate$lambda$21$lambda$20((ReleaseConfig.Split) this.b, (UpdateTask) this.f27519c, (TempWriter) this.f27520d, (kotlin.jvm.functions.c) this.f27521e);
            case 1:
                in.swiggy.android.dagger.appanalytics.a aVar = (in.swiggy.android.dagger.appanalytics.a) this.b;
                List list = (List) this.f27519c;
                String str = (String) this.f27520d;
                String str2 = (String) this.f27521e;
                ArrayList arrayList = (ArrayList) aVar.f39336f.get("source_attribution");
                u0 u0VarG = arrayList != null ? g0.G(CollectionsKt.x0(i.y(aVar, "menu"), arrayList)) : null;
                in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c("menu", "-", "-", 9999, aVar.b, aVar.f39334d, aVar.f39335e, aVar.n);
                in.swiggy.android.analytics.gtm.f fVar = new in.swiggy.android.analytics.gtm.f(aVar.n, aVar.b, aVar.f39333c, "menu", aVar.f39341k);
                cVar.f30019e = i.s("menu");
                fVar.d(m.t().c(u0VarG));
                JsonObject jsonObject = new JsonObject();
                int i2 = 0;
                while (i2 < list.size()) {
                    StringBuilder sb = new StringBuilder("extra_");
                    int i3 = i2 + 1;
                    sb.append(i3);
                    jsonObject.addProperty(sb.toString(), (String) list.get(i2));
                    i2 = i3;
                }
                fVar.c(m.r().c(u0VarG), jsonObject.toString(), str, str2);
                String value = aVar.p.f41464d.getValue("send_attribution_event_via_swiggylytics");
                if (value == null) {
                    value = "true";
                }
                if (j.O(value, false)) {
                    aVar.w(cVar);
                    in.swiggy.android.analytics.gtm.h hVar = aVar.f39332a;
                    if (hVar.f30047f) {
                        synchronized ("h") {
                            try {
                                Map mapB = fVar.b(cVar);
                                if (!mapB.isEmpty()) {
                                    Long lValueOf = Long.valueOf(cVar.f30024j);
                                    HashMap map = new HashMap(hVar.f30046e);
                                    map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                                    map.put("uuid", UUID.randomUUID().toString());
                                    map.put("eventId", lValueOf);
                                    Event event = new Event(map, mapB);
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
                i.p("menu", arrayList);
                return Boolean.TRUE;
            default:
                String str3 = (String) this.b;
                z zVar = (z) this.f27519c;
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i) this.f27520d;
                SendClevertapEventRequestPayload sendClevertapEventRequestPayload = (SendClevertapEventRequestPayload) this.f27521e;
                if (str3 != null && zVar != null) {
                    try {
                        String string = sendClevertapEventRequestPayload.b.toString();
                        iVar.getClass();
                        iVar.f65764k.k(sendClevertapEventRequestPayload.f65816a, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.K(string));
                    } catch (Exception e2) {
                        w.l("MoengageClient", e2);
                    }
                    break;
                }
                return Unit.f87273a;
        }
    }
}
