package in.swiggy.android.analytics.gtm;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30040a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30041c;

    public g(in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, com.google.android.play.core.integrity.d dVar, String str) {
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        this.f30040a = aVar;
        this.b = aVar2;
        this.f30041c = str;
    }

    @Override // in.swiggy.android.analytics.gtm.d
    public final Map a(c cVar) {
        cVar.getClass();
        return p0.c();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a0  */
    public final Map b(c cVar) {
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("object_name", cVar.f30021g);
        linkedHashMap.put("object_value", cVar.f30022h);
        linkedHashMap.put("platform", this.f30041c);
        in.swiggy.android.commons.utils.a aVar = this.f30040a;
        linkedHashMap.put("app_version_code", String.valueOf(((in.swiggy.android.dependencyconfig.d) aVar).e()));
        linkedHashMap.put("client_timestamp", String.valueOf(cVar.f30027m));
        in.swiggy.android.repositories.interfaces.a aVar2 = this.b;
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar2).G() != null) {
            String strG = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).G();
            strG.getClass();
            if (StringsKt.u0(strG).toString().length() > 0) {
                linkedHashMap.put("sid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).G());
            }
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar2).T() || ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t() == null) {
            linkedHashMap.put("user_id", "0");
        } else {
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t();
            strT.getClass();
            if (StringsKt.u0(strT).toString().length() > 0) {
                linkedHashMap.put("user_id", ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t());
            } else {
                linkedHashMap.put("user_id", "0");
            }
        }
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar2).J() != null) {
            String strJ = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).J();
            strJ.getClass();
            if (StringsKt.u0(strJ).toString().length() > 0) {
                linkedHashMap.put("device_id", ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).J());
            }
        }
        linkedHashMap.put("utm_source", cVar.q);
        linkedHashMap.put("utm_medium", cVar.r);
        linkedHashMap.put("utm_content", cVar.s);
        linkedHashMap.put("utm_campaign", cVar.t);
        linkedHashMap.put("landing_loc", cVar.u);
        linkedHashMap.put("application_name", com.google.android.gms.dynamite.f.Z(((in.swiggy.android.dependencyconfig.d) aVar).a()));
        String strA0 = com.google.android.gms.dynamite.f.a0(((in.swiggy.android.dependencyconfig.d) aVar).a());
        if (strA0 != null && !StringsKt.T(strA0)) {
            String strA1 = com.google.android.gms.dynamite.f.a0(((in.swiggy.android.dependencyconfig.d) aVar).a());
            if (strA1 == null) {
                strA1 = "";
            }
            linkedHashMap.put("category", strA1);
        }
        return linkedHashMap;
    }
}
