package com.moengage.core.internal.data.userattributes;

import android.content.Context;
import android.location.Location;
import androidx.compose.ui.node.c1;
import com.moengage.core.exceptions.ConfigurationMismatchError;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.model.AttributeType;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.action.Action;
import com.moengage.core.internal.notifier.state.UserState;
import com.moengage.core.model.data.UserAttributeLevel;
import defpackage.w;
import in.swiggy.android.network.interceptors.v;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24066a;
    public final l b;

    public h(t tVar, l lVar) {
        tVar.getClass();
        lVar.getClass();
        this.f24066a = tVar;
        this.b = lVar;
    }

    public final com.moengage.core.internal.model.i a(com.moengage.core.internal.model.d dVar) {
        dVar.getClass();
        t tVar = this.f24066a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, dVar, 1), 7);
        AttributeType attributeType = dVar.f24218c;
        String str = dVar.f24217a;
        UserAttributeLevel userAttributeLevel = dVar.f24219d;
        Object obj = dVar.b;
        if (g.f24065a[attributeType.ordinal()] != 1) {
            androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
            aVar.a(obj, str);
            userAttributeLevel.getClass();
            aVar.f7131e = userAttributeLevel;
            return new com.moengage.core.internal.model.i("EVENT_ACTION_USER_ATTRIBUTE", aVar.b());
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 22), 7);
        if (obj instanceof Date) {
            androidx.compose.ui.graphics.layer.a aVar2 = new androidx.compose.ui.graphics.layer.a(2);
            aVar2.a(obj, str);
            userAttributeLevel.getClass();
            aVar2.f7131e = userAttributeLevel;
            return new com.moengage.core.internal.model.i("EVENT_ACTION_USER_ATTRIBUTE", aVar2.b());
        }
        if (!(obj instanceof Long)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new com.moengage.core.internal.data.reports.h(this, 23), 6);
            com.google.gson.internal.c.t("Not a valid date type");
            return null;
        }
        androidx.compose.ui.graphics.layer.a aVar3 = new androidx.compose.ui.graphics.layer.a(2);
        long jLongValue = ((Number) obj).longValue();
        str.getClass();
        if (!StringsKt.T(str)) {
            ((LinkedHashMap) aVar3.f7130d).put(str, new Date(jLongValue));
        }
        userAttributeLevel.getClass();
        aVar3.f7131e = userAttributeLevel;
        return new com.moengage.core.internal.model.i("EVENT_ACTION_USER_ATTRIBUTE", aVar3.b());
    }

    public final boolean b(Context context, com.moengage.core.internal.model.d dVar) {
        context.getClass();
        dVar.getClass();
        boolean zX0 = com.google.android.gms.dynamite.f.x0(dVar);
        String str = dVar.f24217a;
        t tVar = this.f24066a;
        if (zX0 && StringsKt.T(tVar.b.e().f23959a)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 25), 6);
            v.H(new ConfigurationMismatchError("Project Configuration is missing while tracking the attribute at the portfolio level"));
            return false;
        }
        if (com.google.android.gms.dynamite.f.x0(dVar) && Intrinsics.e(str, "USER_ATTRIBUTE_UNIQUE_ID")) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 26), 6);
            v.H(new ConfigurationMismatchError("Unique id can't be tracked at portfolio level"));
            return false;
        }
        if (StringsKt.T(str)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 27), 6);
            return false;
        }
        if (!com.google.android.gms.dynamite.f.w0(context, tVar)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 29), 6);
            return false;
        }
        Object obj = dVar.b;
        obj.getClass();
        if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Boolean) || (obj instanceof Date) || (obj instanceof com.moengage.core.model.d) || (obj instanceof Location) || com.google.android.gms.dynamite.f.u0(obj) || (obj instanceof JSONArray) || (obj instanceof JSONObject)) {
            return true;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new a(this, dVar, 2), 6);
        v.H(new UnsupportedOperationException(w.D("Passed datatype for user attribute with name ", str, " isn't supported")));
        return false;
    }

    public final void c(final Context context, com.moengage.core.internal.model.d dVar, final com.moengage.core.internal.model.i iVar, final com.moengage.core.internal.model.database.entity.a aVar, final com.moengage.core.internal.model.database.entity.a aVar2) {
        final h hVar = this;
        l lVar = hVar.b;
        t tVar = hVar.f24066a;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(hVar, 18), 7);
            String strV = com.moengage.core.internal.h.f(context, tVar).b.V();
            final String str = aVar.b;
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.i(1, hVar, strV, str), 7);
            boolean zE = Intrinsics.e(aVar.b, strV);
            final boolean z = !zE;
            if (strV != null && !zE) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(hVar, 19), 7);
                com.moengage.core.internal.h.c(tVar).f24094c.c(context, true);
            }
            if (!lVar.a(dVar)) {
                hVar.d(context, iVar, aVar, aVar2, z, str);
                return;
            }
            try {
                lVar.b(context, dVar, new Function0() { // from class: com.moengage.core.internal.data.userattributes.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        this.f24058a.d(context, iVar, aVar, aVar2, z, str);
                        return Unit.f87273a;
                    }
                });
                return;
            } catch (Throwable th) {
                th = th;
                hVar = this;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.data.reports.h(hVar, 20), 4);
    }

    public final void d(Context context, com.moengage.core.internal.model.i iVar, com.moengage.core.internal.model.database.entity.a aVar, com.moengage.core.internal.model.database.entity.a aVar2, boolean z, String str) {
        boolean zG = g(context, iVar, aVar, aVar2);
        if (z) {
            t tVar = this.f24066a;
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 10, this), 7);
            if (tVar.b().f24495c.o.contains("uid")) {
                return;
            }
            LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
            String str2 = aVar.b;
            str2.getClass();
            com.moengage.core.internal.notifier.state.d dVarG = com.moengage.core.internal.notifier.c.g(tVar);
            com.moengage.core.internal.logger.g.a(dVarG.f24484a.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str2, 12, dVarG), 7);
            com.moengage.core.internal.collection.impl.a aVar3 = new com.moengage.core.internal.collection.impl.a();
            aVar3.f24003a.put("uid", str2);
            dVarG.a(new com.moengage.core.internal.notifier.action.a(UserState.USER_UNIQUE_ID_SET, true, aVar3));
            if (zG) {
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                r.d(context, tVar, ReportSyncTriggerPoint.SET_USER_ATTRIBUTE_UNIQUE_ID, false);
            }
        }
    }

    public final void e(Context context, com.moengage.core.internal.model.d dVar) {
        final h hVar = this;
        l lVar = hVar.b;
        t tVar = hVar.f24066a;
        context.getClass();
        final int i2 = 1;
        try {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = dVar;
            com.moengage.core.internal.logger.g.a(tVar.a(), 4, null, new a(dVar, 3), new f(hVar, 2), 2);
            if (!hVar.b(context, (com.moengage.core.internal.model.d) ref$ObjectRef.f87429a)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(hVar, dVar, 4), 7);
                return;
            }
            Object obj = ref$ObjectRef.f87429a;
            if (((com.moengage.core.internal.model.d) obj).b instanceof Object[]) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new f(hVar, 3), 7);
                ref$ObjectRef.f87429a = com.moengage.core.internal.model.d.a((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a, new JSONArray((Collection) x.v((Object[]) ((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a).b)));
            } else {
                boolean zV0 = com.google.android.gms.dynamite.f.v0(((com.moengage.core.internal.model.d) obj).b);
                Object obj2 = ref$ObjectRef.f87429a;
                if (zV0) {
                    ref$ObjectRef.f87429a = com.moengage.core.internal.model.d.a((com.moengage.core.internal.model.d) obj2, new JSONArray(((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a).b));
                } else if (((com.moengage.core.internal.model.d) obj2).b instanceof JSONArray) {
                    com.moengage.core.internal.model.d dVar2 = (com.moengage.core.internal.model.d) obj2;
                    Object obj3 = ((com.moengage.core.internal.model.d) obj2).b;
                    obj3.getClass();
                    ref$ObjectRef.f87429a = com.moengage.core.internal.model.d.a(dVar2, androidx.core.os.d.a((JSONArray) obj3));
                } else if (((com.moengage.core.internal.model.d) obj2).b instanceof JSONObject) {
                    com.moengage.core.internal.model.d dVar3 = (com.moengage.core.internal.model.d) obj2;
                    Object obj4 = ((com.moengage.core.internal.model.d) obj2).b;
                    obj4.getClass();
                    ref$ObjectRef.f87429a = com.moengage.core.internal.model.d.a(dVar3, androidx.core.os.d.b((JSONObject) obj4));
                }
            }
            com.moengage.core.internal.j jVar = new com.moengage.core.internal.j();
            Object obj5 = ref$ObjectRef.f87429a;
            com.moengage.core.internal.model.d dVar4 = (com.moengage.core.internal.model.d) obj5;
            Set set = com.google.android.gms.dynamite.f.x0((com.moengage.core.internal.model.d) obj5) ? tVar.b().f24495c.r : tVar.b().f24495c.f24437h;
            dVar4.getClass();
            set.getClass();
            boolean zContains = set.contains(dVar4.f24217a);
            final int i3 = 0;
            if (zContains) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new Function0(hVar) { // from class: com.moengage.core.internal.data.userattributes.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                        switch (i4) {
                            case 0:
                                return "Core_UserAttributeHandler trackUserAttribute() User attribute blacklisted. " + ref$ObjectRef2.f87429a;
                            default:
                                return "Core_UserAttributeHandler trackUserAttribute() : Will try to sync attribute to server, attribute: " + ref$ObjectRef2.f87429a;
                        }
                    }
                }, 6);
                return;
            }
            Object obj6 = ref$ObjectRef.f87429a;
            if (((com.moengage.core.internal.model.d) obj6).f24218c != AttributeType.TIMESTAMP && ((com.moengage.core.internal.model.d) obj6).f24218c != AttributeType.LOCATION) {
                if ((com.google.android.gms.dynamite.f.u0(((com.moengage.core.internal.model.d) obj6).b) || (((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a).b instanceof JSONArray)) && com.moengage.core.internal.j.d((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a)) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(hVar, 24), 6);
                    return;
                }
                com.moengage.core.internal.model.i iVarA = hVar.a((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a);
                String str = iVarA.f24341c;
                str.getClass();
                int length = kotlin.text.x.o(str).length;
                if (length > 199680) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new c(hVar, ref$ObjectRef, length), 6);
                    return;
                }
                Object obj7 = ref$ObjectRef.f87429a;
                String str2 = ((com.moengage.core.internal.model.d) obj7).f24217a;
                String string = ((com.moengage.core.internal.model.d) obj7).b.toString();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String string2 = com.google.android.gms.dynamite.f.d0(((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a).b).toString();
                UserAttributeLevel userAttributeLevel = ((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a).f24219d;
                final com.moengage.core.internal.model.database.entity.a aVar = new com.moengage.core.internal.model.database.entity.a(str2, string, jCurrentTimeMillis, string2, userAttributeLevel);
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(hVar) { // from class: com.moengage.core.internal.data.userattributes.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                        switch (i4) {
                            case 0:
                                return "Core_UserAttributeHandler trackUserAttribute() User attribute blacklisted. " + ref$ObjectRef2.f87429a;
                            default:
                                return "Core_UserAttributeHandler trackUserAttribute() : Will try to sync attribute to server, attribute: " + ref$ObjectRef2.f87429a;
                        }
                    }
                }, 7);
                com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
                str2.getClass();
                userAttributeLevel.getClass();
                final com.moengage.core.internal.model.database.entity.a aVarG = cVarF.b.G(str2, userAttributeLevel);
                if (str2.equals("USER_ATTRIBUTE_UNIQUE_ID")) {
                    if (jVar.f(string, tVar.b().f24495c.f24436g)) {
                        hVar.c(context, dVar, iVarA, aVar, aVarG);
                        return;
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new Function0(hVar) { // from class: com.moengage.core.internal.data.userattributes.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i3;
                                com.moengage.core.internal.model.database.entity.a aVar2 = aVar;
                                switch (i4) {
                                    case 0:
                                        return "Core_UserAttributeHandler trackUserAttribute() Not an acceptable unique id " + aVar2.b;
                                    default:
                                        return "Core_UserAttributeHandler trackUserAttribute(): Saved user attribute: " + aVar2;
                                }
                            }
                        }, 6);
                        return;
                    }
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(hVar) { // from class: com.moengage.core.internal.data.userattributes.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        com.moengage.core.internal.model.database.entity.a aVar2 = aVarG;
                        switch (i4) {
                            case 0:
                                return "Core_UserAttributeHandler trackUserAttribute() Not an acceptable unique id " + aVar2.b;
                            default:
                                return "Core_UserAttributeHandler trackUserAttribute(): Saved user attribute: " + aVar2;
                        }
                    }
                }, 7);
                boolean zA = lVar.a((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a);
                Object obj8 = ref$ObjectRef.f87429a;
                try {
                    if (zA) {
                        lVar.b(context, (com.moengage.core.internal.model.d) obj8, new androidx.compose.runtime.saveable.a(hVar, context, iVarA, aVar, aVarG, ref$ObjectRef, 1));
                        return;
                    } else {
                        f(context, (com.moengage.core.internal.model.d) obj8, iVarA, aVar, aVarG);
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    hVar = this;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new f(hVar, 1), 4);
                    return;
                }
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(hVar, 23), 7);
            com.google.android.gms.dynamite.f.K0(context, hVar.a((com.moengage.core.internal.model.d) ref$ObjectRef.f87429a), tVar);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void f(Context context, com.moengage.core.internal.model.d dVar, com.moengage.core.internal.model.i iVar, com.moengage.core.internal.model.database.entity.a aVar, com.moengage.core.internal.model.database.entity.a aVar2) {
        if (g(context, iVar, aVar, aVar2)) {
            LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
            t tVar = this.f24066a;
            tVar.getClass();
            dVar.getClass();
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(dVar), 7);
            com.moengage.core.internal.notifier.action.c cVarD = com.moengage.core.internal.notifier.c.d(tVar);
            t tVar2 = cVarD.f24476a;
            try {
                com.moengage.core.internal.collection.impl.a aVar3 = new com.moengage.core.internal.collection.impl.a();
                LinkedHashMap linkedHashMap2 = aVar3.f24003a;
                String str = dVar.f24217a;
                str.getClass();
                linkedHashMap2.put("name", str);
                Object obj = dVar.b;
                obj.getClass();
                linkedHashMap2.put("value", obj);
                String string = com.google.android.gms.dynamite.f.d0(obj).toString();
                string.getClass();
                linkedHashMap2.put("datatype", string);
                String strName = dVar.f24219d.name();
                strName.getClass();
                linkedHashMap2.put("attribute_level", strName);
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(12, cVarD, aVar3), 7);
                cVarD.a(new com.moengage.core.internal.notifier.action.a(Action.USER_ATTRIBUTE_TRACKED, aVar3));
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.lifecycle.j(cVarD, 19), 4);
            }
        }
    }

    public final boolean g(Context context, com.moengage.core.internal.model.i iVar, com.moengage.core.internal.model.database.entity.a aVar, com.moengage.core.internal.model.database.entity.a aVar2) {
        UserAttributeLevel userAttributeLevel = aVar.f24301e;
        String str = aVar.f24298a;
        UserAttributeLevel userAttributeLevel2 = UserAttributeLevel.PORTFOLIO;
        t tVar = this.f24066a;
        long j2 = userAttributeLevel == userAttributeLevel2 ? tVar.b().f24495c.q : tVar.b().f24495c.f24435f;
        if (aVar2 != null && Intrinsics.e(str, aVar2.f24298a) && Intrinsics.e(aVar.b, aVar2.b) && Intrinsics.e(aVar.f24300d, aVar2.f24300d) && aVar2.f24299c + j2 >= aVar.f24299c) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 21), 7);
            return false;
        }
        com.google.android.gms.dynamite.f.K0(context, iVar, tVar);
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(10, this, aVar), 7);
        c1 c1Var = com.moengage.core.internal.h.f(context, tVar).b;
        if (!Intrinsics.e(str, "USER_ATTRIBUTE_UNIQUE_ID")) {
            c1Var.s(aVar);
            return true;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(this, 24), 7);
        c1Var.e0(aVar);
        return true;
    }
}
