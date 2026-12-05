package com.moengage.analytics.internal.events;

import com.moengage.core.internal.utils.g;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.w;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f23853a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};

    public static final z a(z zVar) {
        String strA;
        kotlinx.serialization.json.d dVarI;
        String strA2;
        zVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            boolean zContainsKey = zVar.containsKey("EVENT_ATTRS");
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Long.TYPE;
            if (zContainsKey) {
                if (!zVar.containsKey("EVENT_ATTRS")) {
                    throw new IllegalArgumentException("Key 'EVENT_ATTRS' is missing in JsonObject.");
                }
                l lVar = (l) zVar.get("EVENT_ATTRS");
                if (lVar == null || (lVar instanceof w)) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                f fVarA = q.a(String.class);
                if (fVarA.equals(q.a(cls))) {
                    strA2 = (String) Integer.valueOf(m.g(m.k(lVar)));
                } else if (fVarA.equals(q.a(cls5))) {
                    strA2 = (String) Long.valueOf(m.l(m.k(lVar)));
                } else if (fVarA.equals(q.a(cls4))) {
                    strA2 = (String) Double.valueOf(Double.parseDouble(m.k(lVar).a()));
                } else if (fVarA.equals(q.a(cls3))) {
                    strA2 = (String) Float.valueOf(Float.parseFloat(m.k(lVar).a()));
                } else if (fVarA.equals(q.a(cls2))) {
                    strA2 = (String) Boolean.valueOf(m.e(m.k(lVar)));
                } else if (fVarA.equals(q.a(String.class))) {
                    strA2 = m.k(lVar).a();
                    if (strA2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (fVarA.equals(q.a(z.class))) {
                    strA2 = (String) m.j(lVar);
                } else {
                    if (!fVarA.equals(q.a(kotlinx.serialization.json.d.class))) {
                        throw new UnsupportedOperationException("Unsupported type requested: " + q.a(String.class));
                    }
                    strA2 = (String) m.i(lVar);
                }
                r rVar = g.f24609a;
                rVar.getClass();
                linkedHashMap.putAll((Map) rVar.b(strA2, new r0(z1.f88597a, l.Companion.serializer())));
            }
            if (zVar.containsKey("EVENT_ATTRS_CUST")) {
                if (!zVar.containsKey("EVENT_ATTRS_CUST")) {
                    throw new IllegalArgumentException("Key 'EVENT_ATTRS_CUST' is missing in JsonObject.");
                }
                l lVar2 = (l) zVar.get("EVENT_ATTRS_CUST");
                if (lVar2 == null || (lVar2 instanceof w)) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                f fVarA2 = q.a(String.class);
                if (fVarA2.equals(q.a(cls))) {
                    strA = (String) Integer.valueOf(m.g(m.k(lVar2)));
                } else if (fVarA2.equals(q.a(cls5))) {
                    strA = (String) Long.valueOf(m.l(m.k(lVar2)));
                } else if (fVarA2.equals(q.a(cls4))) {
                    strA = (String) Double.valueOf(Double.parseDouble(m.k(lVar2).a()));
                } else if (fVarA2.equals(q.a(cls3))) {
                    strA = (String) Float.valueOf(Float.parseFloat(m.k(lVar2).a()));
                } else if (fVarA2.equals(q.a(cls2))) {
                    strA = (String) Boolean.valueOf(m.e(m.k(lVar2)));
                } else if (fVarA2.equals(q.a(String.class))) {
                    strA = m.k(lVar2).a();
                    if (strA == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (fVarA2.equals(q.a(r7))) {
                    strA = (String) m.j(lVar2);
                } else {
                    if (!fVarA2.equals(q.a(kotlinx.serialization.json.d.class))) {
                        throw new UnsupportedOperationException("Unsupported type requested: " + q.a(String.class));
                    }
                    strA = (String) m.i(lVar2);
                }
                r rVar2 = g.f24609a;
                rVar2.getClass();
                z zVar2 = (z) rVar2.b(strA, z.Companion.serializer());
                if (zVar2.containsKey("timestamp")) {
                    if (!zVar2.containsKey("timestamp")) {
                        throw new IllegalArgumentException("Key 'timestamp' is missing in JsonObject.");
                    }
                    l lVar3 = (l) zVar2.get("timestamp");
                    if (lVar3 == null || (lVar3 instanceof w)) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                    }
                    f fVarA3 = q.a(kotlinx.serialization.json.d.class);
                    if (fVarA3.equals(q.a(cls))) {
                        dVarI = (kotlinx.serialization.json.d) Integer.valueOf(m.g(m.k(lVar3)));
                    } else if (fVarA3.equals(q.a(cls5))) {
                        dVarI = (kotlinx.serialization.json.d) Long.valueOf(m.l(m.k(lVar3)));
                    } else if (fVarA3.equals(q.a(cls4))) {
                        dVarI = (kotlinx.serialization.json.d) Double.valueOf(Double.parseDouble(m.k(lVar3).a()));
                    } else if (fVarA3.equals(q.a(cls3))) {
                        dVarI = (kotlinx.serialization.json.d) Float.valueOf(Float.parseFloat(m.k(lVar3).a()));
                    } else if (fVarA3.equals(q.a(cls2))) {
                        dVarI = (kotlinx.serialization.json.d) Boolean.valueOf(m.e(m.k(lVar3)));
                    } else if (fVarA3.equals(q.a(String.class))) {
                        Object objA = m.k(lVar3).a();
                        if (objA == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                        }
                        dVarI = (kotlinx.serialization.json.d) objA;
                    } else if (fVarA3.equals(q.a(z.class))) {
                        dVarI = (kotlinx.serialization.json.d) m.j(lVar3);
                    } else {
                        if (!fVarA3.equals(q.a(kotlinx.serialization.json.d.class))) {
                            throw new UnsupportedOperationException("Unsupported type requested: " + q.a(kotlinx.serialization.json.d.class));
                        }
                        dVarI = m.i(lVar3);
                    }
                    List list = dVarI.f88608a;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        for (Map.Entry entry : m.j((l) list.get(i2)).f88705a.entrySet()) {
                            String str = (String) entry.getKey();
                            l lVar4 = (l) entry.getValue();
                            Date date = new Date();
                            date.setTime(m.l(m.k(lVar4)));
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
                            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
                            linkedHashMap.put(str, m.c(simpleDateFormat.format(date)));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.analytics.internal.d(14), 4);
        }
        return new z(linkedHashMap);
    }

    public static final z b(String str, z zVar) {
        str.getClass();
        zVar.getClass();
        try {
            if (zVar.containsKey("EVENT_G_TIME") && zVar.containsKey("EVENT_L_TIME")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(new LinkedHashMap(zVar));
                l lVarF0 = com.facebook.appevents.c.F0(str);
                if (!StringsKt.T("EVENT_ACTION")) {
                    linkedHashMap.put("EVENT_ACTION", lVarF0);
                }
                return new z(linkedHashMap);
            }
            com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
            in.swiggy.android.feature.logout.a.S(fVar, "EVENT_ACTION", str);
            in.swiggy.android.feature.logout.a.S(fVar, "EVENT_ATTRS", zVar.toString());
            in.swiggy.android.feature.logout.a.S(fVar, "EVENT_G_TIME", String.valueOf(System.currentTimeMillis()));
            in.swiggy.android.feature.logout.a.S(fVar, "EVENT_L_TIME", c());
            return fVar.b();
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.analytics.internal.d(13), 4);
            return new z(p0.c());
        }
    }

    public static final String c() {
        Calendar calendar = Calendar.getInstance();
        StringBuilder sb = new StringBuilder();
        sb.append(calendar.get(5));
        sb.append(':');
        sb.append(f23853a[calendar.get(2)]);
        sb.append(':');
        sb.append(calendar.get(1));
        sb.append(':');
        sb.append(calendar.get(11));
        sb.append(':');
        sb.append(calendar.get(12));
        sb.append(':');
        sb.append(calendar.get(13));
        return sb.toString();
    }
}
