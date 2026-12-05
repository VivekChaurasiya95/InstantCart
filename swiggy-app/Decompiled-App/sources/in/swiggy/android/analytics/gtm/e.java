package in.swiggy.android.analytics.gtm;

import android.os.Build;
import androidx.work.impl.model.z;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30028a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f30029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f30030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30031e;

    public e(in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, com.google.android.play.core.integrity.d dVar, in.swiggy.android.commons.utils.contextservice.c cVar, String str) {
        aVar.getClass();
        aVar2.getClass();
        cVar.getClass();
        this.f30028a = aVar;
        this.b = aVar2;
        this.f30029c = dVar;
        this.f30030d = cVar;
        this.f30031e = str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00d0  */
    @Override // in.swiggy.android.analytics.gtm.d
    public final Map a(c cVar) {
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("e", cVar.f30019e);
        linkedHashMap.put("sn", cVar.f30020f);
        linkedHashMap.put("on", cVar.f30021g);
        linkedHashMap.put("ov", cVar.f30022h);
        linkedHashMap.put("op", Long.valueOf(cVar.f30023i));
        linkedHashMap.put("cx", cVar.n);
        linkedHashMap.put("p", this.f30031e);
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.f30028a;
        linkedHashMap.put("av", Integer.valueOf(dVar.e()));
        linkedHashMap.put("sqn", Long.valueOf(cVar.f30024j));
        linkedHashMap.put("sc", cVar.f30025k);
        linkedHashMap.put("rf", cVar.f30026l);
        linkedHashMap.put("ts", Long.valueOf(cVar.f30027m));
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.b;
        if (fVar.G() != null) {
            String strG = fVar.G();
            strG.getClass();
            if (StringsKt.u0(strG).toString().length() > 0) {
                linkedHashMap.put("us", fVar.G());
            }
        }
        if (!fVar.T() || fVar.t() == null) {
            linkedHashMap.put("ui", "0");
        } else {
            String strT = fVar.t();
            strT.getClass();
            if (StringsKt.u0(strT).toString().length() > 0) {
                linkedHashMap.put("ui", fVar.t());
            } else {
                linkedHashMap.put("ui", "0");
            }
        }
        if (fVar.J() != null) {
            String strJ = fVar.J();
            strJ.getClass();
            if (StringsKt.u0(strJ).toString().length() > 0) {
                linkedHashMap.put("ud", fVar.J());
            }
        }
        com.google.android.play.core.integrity.d dVar2 = this.f30029c;
        linkedHashMap.put("lt", Double.valueOf(dVar2.d()));
        linkedHashMap.put("lg", Double.valueOf(dVar2.e()));
        if ("device-details".equals(cVar.f30019e)) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f30030d;
            bVar.u();
            linkedHashMap.put("dmf", Build.MANUFACTURER.toUpperCase());
            bVar.u();
            linkedHashMap.put("dml", z.s());
            bVar.u();
            linkedHashMap.put("drd", Boolean.valueOf(in.swiggy.android.feature.logout.a.I()));
            linkedHashMap.put("nwt", bVar.D());
            linkedHashMap.put("psv", bVar.F());
        } else {
            linkedHashMap.put("dmf", "-");
            linkedHashMap.put("dml", "-");
            linkedHashMap.put("drd", Boolean.FALSE);
            linkedHashMap.put("nwt", "-");
            linkedHashMap.put("nwc", "-");
            linkedHashMap.put("psv", "-");
        }
        linkedHashMap.put("itd", Boolean.valueOf(((in.swiggy.android.dependencyconfig.d) cVar.f30018d).f()));
        Map map = cVar.o;
        if (map == null || map.isEmpty()) {
            linkedHashMap.put("exp", "-");
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Map map2 = cVar.o;
            map2.getClass();
            linkedHashMap2.putAll(map2);
            if (cVar.o.containsKey("bl")) {
                linkedHashMap.put("bl", cVar.o.get("bl"));
                linkedHashMap2.remove("bl");
            }
            List list = cVar.p;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(linkedHashMap2);
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (com.google.android.play.core.appupdate.b.t0(StringsKt.u0((String) entry.getValue()).toString())) {
                    linkedHashMap3.put(entry.getKey(), "null");
                }
            }
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    defpackage.e.c();
                    return null;
                }
            }
            linkedHashMap.put("exp", JSONObjectInstrumentation.toString(new JSONObject(linkedHashMap3)));
        }
        linkedHashMap.put("application_name", com.google.android.gms.dynamite.f.Z(dVar.a()));
        String strA0 = com.google.android.gms.dynamite.f.a0(dVar.a());
        if (strA0 != null && !StringsKt.T(strA0)) {
            String strA1 = com.google.android.gms.dynamite.f.a0(dVar.a());
            if (strA1 == null) {
                strA1 = "";
            }
            linkedHashMap.put("category", strA1);
        }
        linkedHashMap.put("ice", Boolean.valueOf("device-details".equals(cVar.f30019e)));
        return linkedHashMap;
    }
}
