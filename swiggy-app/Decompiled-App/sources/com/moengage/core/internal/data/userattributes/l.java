package com.moengage.core.internal.data.userattributes;

import android.content.Context;
import androidx.compose.ui.node.c1;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.model.DataTypes;
import com.moengage.core.internal.model.t;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24070a;

    public l(t tVar) {
        tVar.getClass();
        this.f24070a = tVar;
    }

    public final boolean a(com.moengage.core.internal.model.d dVar) {
        dVar.getClass();
        Object obj = dVar.b;
        String str = dVar.f24217a;
        if (com.google.android.gms.dynamite.f.d0(obj) != DataTypes.STRING) {
            return false;
        }
        String str2 = (String) com.moengage.core.internal.data.a.a().get(str);
        if (str2 != null) {
            str = str2;
        }
        return this.f24070a.b().f24495c.o.contains(str);
    }

    public final void b(Context context, com.moengage.core.internal.model.d dVar, Function0 function0) {
        context.getClass();
        dVar.getClass();
        t tVar = this.f24070a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, dVar, 0), 7);
        Map mapA = com.moengage.core.internal.data.a.a();
        String str = dVar.f24217a;
        String str2 = (String) mapA.get(str);
        if (str2 != null) {
            str = str2;
        }
        if (com.google.android.gms.dynamite.f.x0(dVar) && !Intrinsics.e(str, "uid")) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new i(this, dVar, 1), 6);
            return;
        }
        Map mapB = o0.b(new Pair(str, dVar.b.toString()));
        mapB.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new j(this, mapB, 1), 7);
            c1 c1Var = com.moengage.core.internal.h.f(context, tVar).b;
            Map mapU = c1Var.U();
            com.moengage.core.internal.logger.g.a(tVar.a(), 4, null, new j(mapU, 2), new j(this, mapU, 0), 2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapB.entrySet()) {
                if (!StringsKt.T((CharSequence) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (!StringsKt.T((CharSequence) entry2.getValue())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (linkedHashMap2.isEmpty()) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 25), 7);
                function0.invoke();
                return;
            }
            if (mapU == null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 26), 7);
                r.c(context, tVar);
                c1Var.g0(linkedHashMap2);
                String str3 = (String) linkedHashMap2.get("uid");
                if (str3 != null) {
                    c1Var.f0(str3);
                }
                function0.invoke();
                com.moengage.core.internal.notifier.c.k(tVar, linkedHashMap2);
                r.d(context, tVar, ReportSyncTriggerPoint.USER_IDENTIFIER_SET_OR_UPDATE, true);
                return;
            }
            if (!linkedHashMap2.isEmpty()) {
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    if (!Intrinsics.e(mapU.get(entry3.getKey()), entry3.getValue())) {
                        if (mapU.equals(linkedHashMap2)) {
                            return;
                        }
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 28), 7);
                        r.c(context, tVar);
                        com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a;
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        aVar.getClass();
                        z1 z1Var = z1.f88597a;
                        cVar.putString("core_previous_user_identifiers", aVar.d(new r0(z1Var, z1Var), mapU));
                        MapBuilder mapBuilder = new MapBuilder();
                        mapBuilder.putAll(mapU);
                        mapBuilder.putAll(linkedHashMap2);
                        MapBuilder mapBuilderB = mapBuilder.b();
                        com.moengage.core.internal.logger.g.a(tVar.a(), 4, null, new k(mapBuilderB), new k(this, mapBuilderB, 1), 2);
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new k(this, mapBuilderB, 2), 7);
                        c1Var.g0(mapBuilderB);
                        String str4 = (String) linkedHashMap2.get("uid");
                        if (str4 != null) {
                            c1Var.f0(str4);
                        }
                        function0.invoke();
                        com.moengage.core.internal.notifier.c.l(tVar, mapBuilderB, mapU);
                        r.d(context, tVar, ReportSyncTriggerPoint.USER_IDENTIFIER_SET_OR_UPDATE, true);
                        return;
                    }
                }
            }
            function0.invoke();
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 27), 7);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.data.reports.h(this, 29), 4);
        }
    }
}
