package com.moengage.richnotification.internal;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.os.Bundle;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.graphics.v0;
import com.google.android.gms.ads.y;
import com.google.android.gms.measurement.internal.x;
import com.moengage.core.internal.model.t;
import com.moengage.richnotification.internal.models.m;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24808a;

    public d(t tVar) {
        tVar.getClass();
        this.f24808a = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0156  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final com.moengage.pushbase.internal.model.c a(Context context, com.moengage.pushbase.internal.model.b bVar) {
        Throwable th;
        t tVar;
        androidx.profileinstaller.a aVarO;
        boolean z;
        com.moengage.richnotification.internal.models.j jVar;
        long j2;
        String str;
        context.getClass();
        bVar.getClass();
        x xVar = new x(22);
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        Bundle bundle = (Bundle) dVar.f24754c;
        t tVar2 = this.f24808a;
        tVar2.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.i(xVar, 0), 7);
            try {
                if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.F(dVar, tVar2)) {
                    return new com.moengage.pushbase.internal.model.c(7, false, false);
                }
                String string = bundle.getString("moeFeatures");
                try {
                    if (string == null || (aVarO = y.O(string)) == null) {
                        return new com.moengage.pushbase.internal.model.c(7, false, false);
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.j(xVar, aVarO, 0), 7);
                    tVar2.a().getClass();
                    androidx.browser.customtabs.d dVar2 = (androidx.browser.customtabs.d) aVarO.f11314g;
                    boolean zE = Intrinsics.e(dVar2 != null ? (String) dVar2.f896c : null, "imageCarousel");
                    try {
                        Object systemService = context.getSystemService("accessibility");
                        systemService.getClass();
                        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                        if (accessibilityManager.isEnabled()) {
                            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
                            enabledAccessibilityServiceList.getClass();
                            if (!enabledAccessibilityServiceList.isEmpty() && zE) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.i(xVar, 1), 7);
                                return new com.moengage.pushbase.internal.model.c(7, false, false);
                            }
                        }
                    } catch (Throwable th2) {
                        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th2, null, new com.moengage.campaigns.core.internal.repository.local.a(9), 4);
                    }
                    o.g0(aVarO, bVar, tVar2);
                    String str2 = aVarO.b;
                    str2.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("templateName", str2);
                    jSONObject.put("cardId", -1);
                    jSONObject.put("widgetId", -1);
                    String string2 = JSONObjectInstrumentation.toString(jSONObject);
                    string2.getClass();
                    bundle.putString("moe_template_meta", string2);
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.i(xVar, 2), 7);
                    com.moengage.core.internal.utils.d.u(tVar2.a(), "RichPush_6.4.1_TemplateBuilder", bundle);
                    tVar2.a().getClass();
                    io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVarO.f11313f;
                    String str3 = cVar != null ? (String) cVar.b : null;
                    androidx.browser.customtabs.d dVar3 = (androidx.browser.customtabs.d) aVarO.f11314g;
                    String str4 = dVar3 != null ? (String) dVar3.f896c : null;
                    if (str3 != null && str4 != null) {
                        try {
                            z = (str3.equals("timer") || str4.equals("timer") || str3.equals("timerWithProgressbar") || str4.equals("timerWithProgressbar")) && (aVarO instanceof m);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    if (aVarO instanceof m) {
                        androidx.camera.core.impl.utils.o oVar = ((m) aVarO).f24841k;
                        jVar = new com.moengage.richnotification.internal.models.j(v0.k(oVar.b, oVar.f1627c), oVar);
                        j2 = -1;
                    } else {
                        j2 = -1;
                        jVar = new com.moengage.richnotification.internal.models.j(-1L, new androidx.camera.core.impl.utils.o(-1L, -1L, 1, (byte) 0));
                    }
                    com.moengage.richnotification.internal.models.j jVar2 = jVar;
                    try {
                        if (aVarO instanceof m) {
                            if (jVar2.f24830a == j2) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new k(jVar2, 4), 7);
                                return new com.moengage.pushbase.internal.model.c(3, false, false);
                            }
                        }
                        boolean z2 = z;
                        xVar.s(z2, aVarO, bVar, tVar2, jVar2);
                        boolean zA = new com.moengage.richnotification.internal.builder.f(context, aVarO, bVar, tVar2, jVar2, 0).a();
                        boolean zA2 = new com.moengage.richnotification.internal.builder.f(context, aVarO, bVar, tVar2, jVar2, 1).a();
                        if (!zA && !zA2) {
                            return new com.moengage.pushbase.internal.model.c(7, false, false);
                        }
                        io.ktor.client.plugins.api.c cVar2 = (io.ktor.client.plugins.api.c) aVarO.f11313f;
                        if (cVar2 == null || (str = (String) cVar2.b) == null) {
                            if (zA && !zA2) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.i(xVar, 3), 7);
                                zA2 = xVar.n(context, aVarO, bVar, tVar2);
                            }
                        } else if (!"imageBanner".equals(str) && zA && !zA2) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.i(xVar, 3), 7);
                            zA2 = xVar.n(context, aVarO, bVar, tVar2);
                        }
                        if (zA || zA2) {
                            if (z2) {
                                androidx.camera.core.impl.utils.o oVar2 = jVar2.b;
                                jVar2.f24830a = v0.k(oVar2.b, oVar2.f1627c);
                                v0.o(context, aVarO, bVar, tVar2, jVar2);
                            }
                            x.v(context, aVarO, bVar);
                        }
                        return new com.moengage.pushbase.internal.model.c(4, zA, zA2);
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                tVar = tVar2;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        bundle = tVar2;
        th = th;
        tVar = bundle;
        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.richnotification.internal.builder.i(xVar, 4), 4);
        return new com.moengage.pushbase.internal.model.c(7, false, false);
    }
}
