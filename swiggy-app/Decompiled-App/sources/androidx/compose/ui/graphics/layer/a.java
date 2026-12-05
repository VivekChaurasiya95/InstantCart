package androidx.compose.ui.graphics.layer;

import android.location.Location;
import androidx.appcompat.app.w;
import androidx.camera.camera2.internal.u1;
import androidx.compose.ui.input.pointer.q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.node.b0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.r;
import androidx.compose.ui.platform.u;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.p;
import com.moengage.core.model.data.UserAttributeLevel;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.network.interceptors.v;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.z;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7128a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7131e;

    public a(int i2) {
        switch (i2) {
            case 3:
                this.b = new androidx.work.impl.l(1);
                this.f7128a = true;
                this.f7129c = new ArrayList();
                this.f7130d = new ArrayList();
                this.f7131e = UserAttributeLevel.PROJECT;
                break;
            default:
                this.b = new LinkedHashMap();
                this.f7129c = new LinkedHashMap();
                this.f7130d = new LinkedHashMap();
                this.f7128a = true;
                this.f7131e = UserAttributeLevel.PROJECT;
                break;
        }
    }

    public void a(Object obj, String str) {
        str.getClass();
        if (obj != null) {
            try {
                if (StringsKt.T(str)) {
                    return;
                }
                ((LinkedHashMap) this.b).put(str, obj);
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, 2), 4);
            }
        }
    }

    public z b() {
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f7130d;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f7129c;
        int i2 = 3;
        a aVar = new a(3);
        ArrayList arrayList = (ArrayList) aVar.f7129c;
        Iterator it = ((LinkedHashMap) this.b).entrySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            try {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new androidx.compose.animation.core.d(this, str, value), 7);
                value.getClass();
                if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Double) && !(value instanceof Float) && !(value instanceof Boolean) && !(value instanceof Date) && !(value instanceof com.moengage.core.model.d) && !(value instanceof JSONArray) && !(value instanceof JSONObject) && !(value instanceof Location)) {
                    com.moengage.firebase.a.q(1, null, null, new androidx.navigation.internal.i(str, 5, this), 6);
                    v.H(new UnsupportedOperationException("Passed datatype for " + str + " isn't supported as a property"));
                } else if (value instanceof com.moengage.core.model.d) {
                    linkedHashMap2.put(str, value);
                } else if (value instanceof Location) {
                    linkedHashMap2.put(str, new com.moengage.core.model.d(((Location) value).getLatitude(), ((Location) value).getLongitude()));
                } else if (value instanceof Date) {
                    linkedHashMap.put(str, value);
                } else if (value instanceof JSONArray) {
                    aVar.e(androidx.core.os.d.a((JSONArray) value), str);
                } else if (value instanceof JSONObject) {
                    aVar.e(androidx.core.os.d.b((JSONObject) value), str);
                } else {
                    aVar.e(value, str);
                }
            } catch (Throwable th) {
                Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, i2), 4);
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str2 = (String) entry2.getKey();
            Date date = (Date) entry2.getValue();
            str2.getClass();
            date.getClass();
            try {
                aVar.d(date.getTime(), str2);
            } catch (Throwable th2) {
                Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th2, null, new p(aVar, 16), 4);
            }
        }
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            String str3 = (String) entry3.getKey();
            com.moengage.core.model.d dVar = (com.moengage.core.model.d) entry3.getValue();
            str3.getClass();
            dVar.getClass();
            try {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                String string = StringsKt.u0(str3).toString();
                StringBuilder sb = new StringBuilder();
                sb.append(dVar.f24612a);
                sb.append(',');
                sb.append(dVar.b);
                String string2 = sb.toString();
                string.getClass();
                d0 d0VarC = kotlinx.serialization.json.m.c(string2);
                d0VarC.getClass();
                arrayList.add(new z(linkedHashMap3));
            } catch (Throwable th3) {
                Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th3, null, new p(aVar, 17), 4);
            }
        }
        if (!this.f7128a) {
            aVar.f7128a = false;
        }
        UserAttributeLevel userAttributeLevel = (UserAttributeLevel) this.f7131e;
        userAttributeLevel.getClass();
        aVar.f7131e = userAttributeLevel;
        ArrayList arrayList2 = (ArrayList) aVar.f7130d;
        z zVarB = ((androidx.work.impl.l) aVar.b).b();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(p0.c());
        if (!arrayList.isEmpty()) {
            kotlinx.serialization.json.d dVar2 = new kotlinx.serialization.json.d(arrayList);
            if (!StringsKt.T(FirebaseAnalytics.Param.LOCATION)) {
                linkedHashMap4.put(FirebaseAnalytics.Param.LOCATION, dVar2);
            }
        }
        if (!arrayList2.isEmpty()) {
            kotlinx.serialization.json.d dVar3 = new kotlinx.serialization.json.d(arrayList2);
            if (!StringsKt.T("timestamp")) {
                linkedHashMap4.put("timestamp", dVar3);
            }
        }
        z zVar = new z(linkedHashMap4);
        androidx.work.impl.l lVar = new androidx.work.impl.l(1);
        if (zVarB.f88705a.isEmpty()) {
            z2 = true;
        } else {
            lVar.d("EVENT_ATTRS", zVarB.toString());
            z2 = false;
        }
        if (linkedHashMap4.isEmpty()) {
            z = z2;
        } else {
            lVar.d("EVENT_ATTRS_CUST", zVar.toString());
        }
        if (z) {
            lVar.d("EVENT_ATTRS", new z(new LinkedHashMap(p0.c())).toString());
        }
        lVar.d("EVENT_G_TIME", String.valueOf(System.currentTimeMillis()));
        lVar.d("EVENT_L_TIME", com.moengage.analytics.internal.events.d.c());
        if (!aVar.f7128a) {
            lVar.a("N_I_E", com.facebook.appevents.c.F0(1));
        }
        if (((UserAttributeLevel) aVar.f7131e) == UserAttributeLevel.PORTFOLIO) {
            lVar.a("IS_PORTFOLIO", com.facebook.appevents.c.F0(Boolean.TRUE));
        }
        return lVar.b();
    }

    public int c(n nVar, u uVar, boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) this.f7129c;
        r rVar = (r) this.f7131e;
        if (this.f7128a) {
            return in.swiggy.android.menupage.fragment.g.b(false, false, false);
        }
        boolean z4 = true;
        try {
            this.f7128a = true;
            u1 u1VarT = ((w) this.f7130d).t(nVar, uVar);
            int iH = u1VarT.i().h();
            while (true) {
                if (i2 >= iH) {
                    z2 = true;
                    break;
                }
                q qVar = (q) u1VarT.i().i(i2);
                i2 = (qVar.f() || qVar.i()) ? 0 : i2 + 1;
                z2 = false;
                break;
            }
            int iH2 = u1VarT.i().h();
            for (int i3 = 0; i3 < iH2; i3++) {
                q qVar2 = (q) u1VarT.i().i(i3);
                if (z2 || y.b(qVar2)) {
                    f0 f0Var = (f0) this.b;
                    long jE = qVar2.e();
                    r rVar2 = (r) this.f7131e;
                    int iJ = qVar2.j();
                    b0 b0Var = f0.S;
                    f0Var.A(jE, rVar2, iJ, true);
                    if (!rVar.f7871a.h()) {
                        cVar.a(qVar2.d(), rVar, y.b(qVar2));
                        rVar.clear();
                    }
                }
            }
            boolean zB = cVar.b(u1VarT, z);
            if (u1VarT.t()) {
                z3 = false;
                break;
            }
            int iH3 = u1VarT.i().h();
            int i4 = 0;
            while (true) {
                if (i4 >= iH3) {
                    z3 = false;
                    break;
                }
                q qVar3 = (q) u1VarT.i().i(i4);
                if (y.m(qVar3) && qVar3.l()) {
                    z3 = true;
                    break;
                }
                i4++;
            }
            int iH4 = u1VarT.i().h();
            int i5 = 0;
            while (true) {
                if (i5 >= iH4) {
                    z4 = false;
                    break;
                }
                if (((q) u1VarT.i().i(i5)).l()) {
                    break;
                }
                i5++;
            }
            return in.swiggy.android.menupage.fragment.g.b(zB, z3, z4);
        } finally {
            this.f7128a = false;
        }
    }

    public void d(long j2, String str) {
        try {
            ArrayList arrayList = (ArrayList) this.f7130d;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = StringsKt.u0(str).toString();
            Long lValueOf = Long.valueOf(j2);
            string.getClass();
            d0 d0VarB = kotlinx.serialization.json.m.b(lValueOf);
            d0VarB.getClass();
            arrayList.add(new z(linkedHashMap));
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new p(this, 18), 4);
        }
    }

    public void e(Object obj, String str) {
        str.getClass();
        try {
            if (str.equals("moe_non_interactive") && (obj instanceof Integer) && obj.equals(1)) {
                this.f7128a = false;
                return;
            }
            androidx.work.impl.l lVar = (androidx.work.impl.l) this.b;
            String string = StringsKt.u0(str).toString();
            kotlinx.serialization.json.l lVarF0 = com.facebook.appevents.c.F0(obj);
            lVar.getClass();
            string.getClass();
            lVarF0.getClass();
            lVar.a(string, lVarF0);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.campaignscore.a(this, 13), 4);
        }
    }
}
