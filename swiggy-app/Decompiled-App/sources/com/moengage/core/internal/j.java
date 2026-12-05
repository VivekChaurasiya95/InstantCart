package com.moengage.core.internal;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.moengage.core.MoEngage;
import com.moengage.core.internal.model.PushTokenType;
import com.moengage.core.internal.model.t;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static String a(Context context) {
        context.getClass();
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(27), 7);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            String strG = new com.amazon.android.apay.commonlibrary.browsinglib.browsing.c(applicationContext).g();
            if (StringsKt.T(strG)) {
                return null;
            }
            return strG;
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(27), 4);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0011, B:5:0x0015, B:8:0x001e, B:12:0x002b, B:14:0x0031, B:18:0x003a, B:20:0x0040, B:25:0x0067, B:27:0x006c, B:22:0x004a, B:23:0x005a, B:6:0x001a), top: B:31:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0011, B:5:0x0015, B:8:0x001e, B:12:0x002b, B:14:0x0031, B:18:0x003a, B:20:0x0040, B:25:0x0067, B:27:0x006c, B:22:0x004a, B:23:0x005a, B:6:0x001a), top: B:31:0x0011 }] */
    public static t b(Context context, String str) {
        String strX;
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        int i2 = 0;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 6), 7);
        try {
            Object obj = q.f24490a;
            t tVarB = str != null ? q.b(str) : q.f24491c;
            if (tVarB != null) {
                com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(24), 7);
                return tVarB;
            }
            String strA = a(context);
            if (strA != null && !StringsKt.T(strA)) {
                if (str == null || strA.equals(str)) {
                    com.moengage.core.internal.initialisation.i iVar = MoEngage.f23920a;
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    strX = com.google.android.material.shape.e.x((Application) applicationContext);
                } else {
                    com.moengage.firebase.a.q(0, null, null, new i(strA, str, i2), 7);
                }
                return strX != null ? q.b(strX) : q.f24491c;
            }
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(25), 7);
            strX = null;
            if (strX != null) {
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(26), 4);
            return null;
        }
    }

    public static void c(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        String string = bundle.getString("moe_app_id", null);
        if (string == null) {
            string = null;
        } else if (x.p(string, "_DEBUG", false)) {
            string = string.substring(0, StringsKt.R(string, "_DEBUG", 0, false, 6));
        }
        if (string != null) {
            b(context, string);
        } else {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(23), 7);
        }
    }

    public static boolean d(com.moengage.core.internal.model.d dVar) {
        dVar.getClass();
        Object obj = dVar.b;
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length == 0;
        }
        if (obj instanceof int[]) {
            return ((int[]) obj).length == 0;
        }
        if (obj instanceof float[]) {
            return ((float[]) obj).length == 0;
        }
        if (obj instanceof double[]) {
            return ((double[]) obj).length == 0;
        }
        if (obj instanceof short[]) {
            return ((short[]) obj).length == 0;
        }
        if (obj instanceof long[]) {
            return ((long[]) obj).length == 0;
        }
        return (obj instanceof JSONArray) && ((JSONArray) obj).length() == 0;
    }

    public static void g(Context context, t tVar, com.moengage.core.internal.model.analytics.c cVar) {
        com.google.android.play.core.integrity.d dVar = com.moengage.analytics.internal.h.f23857e;
        com.facebook.appevents.j.v(context, tVar).e(cVar);
        Map map = q.b;
        map.getClass();
        for (t tVar2 : map.values()) {
            if (!Intrinsics.e(tVar2.f24462a.f24344a, tVar.f24462a.f24344a)) {
                com.google.android.play.core.integrity.d dVar2 = com.moengage.analytics.internal.h.f23857e;
                com.moengage.analytics.internal.h hVarV = com.facebook.appevents.j.v(context, tVar2);
                t tVar3 = hVarV.b;
                com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new androidx.navigationevent.compose.c(hVarV, 18), 7);
                tVar3.c().e(new com.moengage.core.internal.executor.e("SOURCE_UPDATE_NOTIFICATION_CLICK", false, new androidx.work.impl.utils.c(29, hVarV, cVar)));
            }
        }
    }

    public static void h(Context context, t tVar, PushTokenType pushTokenType) {
        context.getClass();
        tVar.getClass();
        pushTokenType.getClass();
        com.moengage.core.internal.data.device.c cVar = (com.moengage.core.internal.data.device.c) h.c(tVar).f24095d.getF87262a();
        cVar.getClass();
        t tVar2 = cVar.f24015a;
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(cVar, 26), 7);
        if (!cVar.b) {
            cVar.a(context);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(cVar, 27), 7);
        int i2 = com.moengage.core.internal.data.device.b.f24014a[pushTokenType.ordinal()];
        if (i2 == 1) {
            cVar.f24017d = true;
        } else if (i2 == 2) {
            cVar.f24018e = true;
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    public static void i(Context context, t tVar, final Boolean bool) {
        context.getClass();
        tVar.getClass();
        androidx.work.impl.model.j jVar = h.c(tVar).b;
        jVar.getClass();
        final b bVar = (b) jVar.b;
        bVar.getClass();
        t tVar2 = bVar.f23994a;
        final int i2 = 0;
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new Function0() { // from class: com.moengage.core.internal.data.deviceattributes.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                Boolean bool2 = bool;
                com.moengage.core.internal.b bVar2 = bVar;
                switch (i3) {
                    case 0:
                        StringBuilder sb = new StringBuilder("Core_DeviceAttributeHandler storeDeviceAttribute() : moe_push_opted : ");
                        bVar2.getClass();
                        sb.append(bool2);
                        return sb.toString();
                    default:
                        StringBuilder sb2 = new StringBuilder("Core_DeviceAttributeHandler storeDeviceAttribute(): unsupported data type for value ");
                        bVar2.getClass();
                        sb2.append(bool2);
                        return sb2.toString();
                }
            }
        }, 7);
        if (StringsKt.T("moe_push_opted") || StringsKt.T(bool.toString())) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.deviceattributes.b(bVar, i2), 6);
            return;
        }
        final int i3 = 1;
        if (!com.google.android.gms.dynamite.f.w0(context, tVar2)) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.deviceattributes.b(bVar, i3), 6);
        } else if (!b.c(bool)) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new Function0() { // from class: com.moengage.core.internal.data.deviceattributes.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    Boolean bool2 = bool;
                    com.moengage.core.internal.b bVar2 = bVar;
                    switch (i4) {
                        case 0:
                            StringBuilder sb = new StringBuilder("Core_DeviceAttributeHandler storeDeviceAttribute() : moe_push_opted : ");
                            bVar2.getClass();
                            sb.append(bool2);
                            return sb.toString();
                        default:
                            StringBuilder sb2 = new StringBuilder("Core_DeviceAttributeHandler storeDeviceAttribute(): unsupported data type for value ");
                            bVar2.getClass();
                            sb2.append(bool2);
                            return sb2.toString();
                    }
                }
            }, 6);
        } else {
            com.facebook.appevents.j.q(context, tVar2).b.v(new androidx.compose.foundation.text.input.internal.n("moe_push_opted", bool.toString()));
        }
    }

    public static void j(Context context, t tVar, String str, androidx.compose.ui.graphics.layer.a aVar) {
        context.getClass();
        androidx.work.impl.model.j jVar = h.c(tVar).b;
        jVar.getClass();
        t tVar2 = (t) jVar.f12629a;
        if (!tVar2.b().f24495c.f24439j.contains(str)) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new androidx.activity.compose.g(15, jVar, str), 7);
            return;
        }
        t tVar3 = q.f24491c;
        if (tVar3 == null) {
            return;
        }
        tVar3.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVar3, context, str, aVar, 2)));
    }

    public boolean e(String str) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            return !jSONObject.has("N_I_E") || jSONObject.getInt("N_I_E") == 0;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, 17), 4);
            return true;
        }
    }

    public boolean f(String str, Set set) {
        set.getClass();
        str.getClass();
        if (StringsKt.T(str)) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(2, null, null, new com.moengage.campaigns.core.internal.ulink.e(18), 6);
            return false;
        }
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (Pattern.matches((String) it.next(), str)) {
                    return false;
                }
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, 19), 4);
        }
        return true;
    }
}
