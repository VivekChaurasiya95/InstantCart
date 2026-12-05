package in.swiggy.android.analytics.gtm;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30032a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f30033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f30037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f30038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f30039i;

    public f(in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, com.google.android.play.core.integrity.d dVar, String str, String str2) {
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        this.f30032a = aVar;
        this.b = aVar2;
        this.f30033c = dVar;
        this.f30034d = str;
        this.f30035e = str2;
        this.f30036f = "-";
        this.f30037g = "-";
        this.f30038h = "-";
        this.f30039i = "-";
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    @Override // in.swiggy.android.analytics.gtm.d
    public final Map a(c cVar) {
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("rp", this.f30034d);
        String str = this.f30035e;
        if (str == null) {
            str = "an";
        }
        linkedHashMap.put("p", str);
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
        com.google.android.play.core.integrity.d dVar = this.f30033c;
        linkedHashMap.put("lt", Double.valueOf(dVar.d()));
        linkedHashMap.put("lg", Double.valueOf(dVar.e()));
        linkedHashMap.put("itd", Boolean.valueOf(((in.swiggy.android.dependencyconfig.d) cVar.f30018d).f()));
        linkedHashMap.put("ice", Boolean.TRUE);
        linkedHashMap.put("steps", this.f30036f);
        linkedHashMap.put("ex", this.f30037g);
        in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) this.f30032a;
        linkedHashMap.put("av", String.valueOf(dVar2.e()));
        linkedHashMap.put("rid", this.f30038h);
        linkedHashMap.put("time_stamp", this.f30039i);
        linkedHashMap.put("application_name", com.google.android.gms.dynamite.f.Z(dVar2.a()));
        String strA0 = com.google.android.gms.dynamite.f.a0(dVar2.a());
        if (strA0 != null && !StringsKt.T(strA0)) {
            String strA1 = com.google.android.gms.dynamite.f.a0(dVar2.a());
            if (strA1 == null) {
                strA1 = "";
            }
            linkedHashMap.put("category", strA1);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0057  */
    public final Map b(c cVar) {
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.f30032a;
        linkedHashMap.put("av", String.valueOf(dVar.e()));
        com.google.android.play.core.integrity.d dVar2 = this.f30033c;
        linkedHashMap.put("lg", String.valueOf(dVar2.e()));
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.b;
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
        String str = this.f30035e;
        if (str == null) {
            str = "an";
        }
        linkedHashMap.put("p", str);
        linkedHashMap.put("lt", String.valueOf(dVar2.d()));
        linkedHashMap.put("steps", this.f30036f);
        linkedHashMap.put("itd", String.valueOf(((in.swiggy.android.dependencyconfig.d) cVar.f30018d).f()));
        if (fVar.J() != null) {
            String strJ = fVar.J();
            strJ.getClass();
            if (StringsKt.u0(strJ).toString().length() > 0) {
                linkedHashMap.put("ud", fVar.J());
            }
        }
        linkedHashMap.put("rp", this.f30034d);
        linkedHashMap.put("ts", String.valueOf(cVar.f30027m));
        if (fVar.G() != null) {
            String strG = fVar.G();
            strG.getClass();
            if (StringsKt.u0(strG).toString().length() > 0) {
                linkedHashMap.put("us", fVar.G());
            }
        }
        linkedHashMap.put("rid", this.f30038h);
        linkedHashMap.put("ex", this.f30037g);
        linkedHashMap.put("app_version", "Swiggylytics");
        linkedHashMap.put("application_name", com.google.android.gms.dynamite.f.Z(dVar.a()));
        String strA0 = com.google.android.gms.dynamite.f.a0(dVar.a());
        if (strA0 != null && !StringsKt.T(strA0)) {
            String strA1 = com.google.android.gms.dynamite.f.a0(dVar.a());
            if (strA1 == null) {
                strA1 = "";
            }
            linkedHashMap.put("category", strA1);
        }
        return linkedHashMap;
    }

    public final void c(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.f30036f = str;
        this.f30037g = str2;
        if (str3 == null) {
            str3 = "-";
        }
        this.f30038h = str3;
        if (str4 == null) {
            str4 = "-";
        }
        this.f30039i = str4;
    }

    public final void d(String str) {
        str.getClass();
        this.f30036f = str;
    }
}
