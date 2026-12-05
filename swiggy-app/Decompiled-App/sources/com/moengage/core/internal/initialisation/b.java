package com.moengage.core.internal.initialisation;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.compose.foundation.text.c0;
import androidx.compose.foundation.text.input.internal.n;
import com.facebook.internal.x;
import com.google.android.material.internal.l;
import com.moengage.core.config.x0;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.j;
import com.moengage.core.internal.model.data.a0;
import com.moengage.core.internal.model.data.d0;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.p;
import com.moengage.core.internal.push.PushManager;
import com.moengage.core.internal.push.fcm.FcmHandler;
import com.moengage.core.internal.q;
import com.moengage.pushbase.internal.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24132a;

    public b(t tVar, int i2) {
        switch (i2) {
            case 1:
                tVar.getClass();
                this.f24132a = tVar;
                break;
            case 2:
                tVar.getClass();
                this.f24132a = tVar;
                break;
            case 3:
                tVar.getClass();
                this.f24132a = tVar;
                break;
            case 4:
                tVar.getClass();
                this.f24132a = tVar;
                break;
            default:
                this.f24132a = tVar;
                break;
        }
    }

    public static void j(b bVar, Context context, boolean z, String str, Bundle bundle, boolean z2, int i2) {
        Bundle bundle2 = (i2 & 8) != 0 ? null : bundle;
        boolean z3 = (i2 & 16) != 0 ? false : z2;
        t tVar = bVar.f24132a;
        context.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new c0(z3, str, 4), 7);
            n nVarL = com.moengage.core.internal.h.f(context, tVar).b.L("moe_push_opted");
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new c0(z, nVarL, 5), 7);
            if (nVarL != null && Boolean.parseBoolean((String) nVarL.f4810c) == z) {
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.e(13), 7);
            if (nVarL != null) {
                bVar.f(context, z, str, bundle2, z3);
            }
            j.i(context, tVar, Boolean.valueOf(z));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(14), 4);
        }
    }

    public void a(Context context, boolean z) {
        b bVar;
        o oVar;
        context.getClass();
        try {
            boolean zR = com.moengage.core.internal.utils.d.r(context);
            com.moengage.core.internal.logger.g.a(this.f24132a.a(), 0, null, null, new com.moengage.core.internal.data.reports.o(zR, 1), 7);
            bVar = this;
            try {
                j(bVar, context, zR, "settings", null, z, 8);
                if (zR) {
                    try {
                        if (com.moengage.pushbase.a.b == null) {
                            synchronized (com.moengage.pushbase.a.class) {
                                try {
                                    com.moengage.pushbase.a aVar = com.moengage.pushbase.a.b;
                                    if (aVar == null) {
                                        aVar = new com.moengage.pushbase.a(0);
                                    }
                                    com.moengage.pushbase.a.b = aVar;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        o oVar2 = o.f24705a;
                        if (oVar2 == null) {
                            synchronized (o.class) {
                                try {
                                    oVar = o.f24705a;
                                    if (oVar == null) {
                                        oVar = new o();
                                    }
                                    o.f24705a = oVar;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            oVar2 = oVar;
                        }
                        oVar2.a(context);
                    } catch (Throwable th3) {
                        th = th3;
                        com.moengage.core.internal.logger.g.a(bVar.f24132a.a(), 1, th, null, new com.moengage.pushamp.internal.e(12), 4);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            bVar = this;
        }
    }

    public List b(Context context) {
        try {
            PackageManager packageManager = context.createPackageContext(context.getPackageName(), 0).getPackageManager();
            packageManager.getClass();
            String packageName = context.getPackageName();
            packageName.getClass();
            ActivityInfo[] activityInfoArr = androidx.core.os.d.c(packageManager, packageName).activities;
            if (activityInfoArr == null) {
                return EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList(activityInfoArr.length);
            for (ActivityInfo activityInfo : activityInfoArr) {
                arrayList.add(activityInfo.name);
            }
            return arrayList;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24132a.a(), 1, th, null, new com.moengage.core.internal.campaignscore.a(15), 4);
            return EmptyList.f87280a;
        }
    }

    public void c(Context context, boolean z) {
        t tVar = this.f24132a;
        context.getClass();
        try {
            final int i2 = 0;
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.o
                public final /* synthetic */ com.moengage.core.internal.initialisation.b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    com.moengage.core.internal.initialisation.b bVar = this.b;
                    switch (i3) {
                        case 0:
                            bVar.getClass();
                            return "Core_LogoutHandler handleLogout() : Logout process started.";
                        case 1:
                            bVar.getClass();
                            return "Core_LogoutHandler handleLogout() : Logout process completed.";
                        default:
                            bVar.getClass();
                            return "Core_LogoutHandler handleLogout() : ";
                    }
                }
            }, 7);
            if (com.bumptech.glide.e.L(tVar)) {
                e(context, z);
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                r.b(context, tVar, z ? ReportSyncTriggerPoint.FORCE_LOGOUT : ReportSyncTriggerPoint.USER_LOGOUT, false);
                com.moengage.core.internal.notifier.c.j(tVar, z);
                com.google.android.play.core.integrity.d dVar = com.moengage.analytics.internal.h.f23857e;
                com.facebook.appevents.j.v(context, tVar).c();
                com.moengage.core.internal.h.f(context, tVar).q();
                new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(context, tVar).C();
                com.google.android.play.core.integrity.d dVar2 = com.moengage.core.internal.authorization.a.f23991d;
                x.V(tVar).b();
                com.moengage.core.internal.notifier.c.i(tVar, z);
                com.moengage.analytics.internal.h hVarV = com.facebook.appevents.j.v(context, tVar);
                com.moengage.core.internal.logger.g.a(hVarV.b.a(), 0, null, null, new androidx.navigationevent.compose.c(hVarV, 21), 7);
                hVarV.b(hVarV.f23858a, null);
                FcmHandler fcmHandler = PushManager.b;
                if (fcmHandler != null) {
                    fcmHandler.registerForPushToken(context);
                }
                com.moengage.core.internal.data.device.c cVar = (com.moengage.core.internal.data.device.c) com.moengage.core.internal.h.c(tVar).f24095d.getF87262a();
                t tVar2 = cVar.f24015a;
                try {
                    if (cVar.b) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new p(cVar, 27), 7);
                    } else {
                        cVar.a(context);
                    }
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new p(cVar, 28), 4);
                }
                d();
                final int i3 = 1;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.o
                    public final /* synthetic */ com.moengage.core.internal.initialisation.b b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        com.moengage.core.internal.initialisation.b bVar = this.b;
                        switch (i4) {
                            case 0:
                                bVar.getClass();
                                return "Core_LogoutHandler handleLogout() : Logout process started.";
                            case 1:
                                bVar.getClass();
                                return "Core_LogoutHandler handleLogout() : Logout process completed.";
                            default:
                                bVar.getClass();
                                return "Core_LogoutHandler handleLogout() : ";
                        }
                    }
                }, 7);
            }
        } catch (Throwable th2) {
            final int i4 = 2;
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new Function0(this) { // from class: com.moengage.core.internal.o
                public final /* synthetic */ com.moengage.core.internal.initialisation.b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    com.moengage.core.internal.initialisation.b bVar = this.b;
                    switch (i5) {
                        case 0:
                            bVar.getClass();
                            return "Core_LogoutHandler handleLogout() : Logout process started.";
                        case 1:
                            bVar.getClass();
                            return "Core_LogoutHandler handleLogout() : Logout process completed.";
                        default:
                            bVar.getClass();
                            return "Core_LogoutHandler handleLogout() : ";
                    }
                }
            }, 4);
        }
    }

    public void d() {
        t tVar = this.f24132a;
        tVar.getClass();
        l lVar = new l(new com.moengage.core.model.a(tVar.f24462a.f24344a));
        Iterator it = com.moengage.core.internal.h.a(tVar).b.iterator();
        while (it.hasNext()) {
            androidx.activity.a.z(it.next());
            ((Handler) com.moengage.core.internal.global.b.b.getF87262a()).post(new com.appsflyer.internal.i(17, lVar, this));
        }
    }

    public void e(Context context, boolean z) {
        t tVar = this.f24132a;
        try {
            androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
            if (z) {
                aVar.a("forced", "type");
            }
            aVar.f7128a = false;
            com.moengage.core.internal.model.i iVar = new com.moengage.core.internal.model.i("MOE_LOGOUT", aVar.b());
            com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
            cVarF.b.q(new com.moengage.core.internal.model.database.entity.d(-1L, iVar.f24342d, iVar.f24341c));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 28), 4);
        }
    }

    public void f(Context context, boolean z, String str, Bundle bundle, boolean z2) {
        t tVar;
        Set<String> setKeySet;
        t tVar2 = this.f24132a;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(17), 7);
            String str2 = z ? "MOE_PUSH_PERMISSION_STATE_ALLOWED" : "MOE_PUSH_PERMISSION_STATE_BLOCKED";
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str2, 23), 7);
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(18), 7);
            androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
            aVar.a(Build.VERSION.RELEASE, "os_version");
            aVar.a(str, "source");
            if (!str.equals("settings") && bundle != null && (setKeySet = bundle.keySet()) != null) {
                for (String str3 : setKeySet) {
                    str3.getClass();
                    aVar.a(bundle.get(str3), str3);
                }
            }
            String str4 = tVar2.f24462a.f24344a;
            context.getClass();
            str4.getClass();
            t tVarB = q.b(str4);
            if (tVarB != null) {
                tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, context, str2, aVar, 2)));
            }
            if (z2 && (tVar = q.f24491c) != null) {
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                r.b(context, tVar, ReportSyncTriggerPoint.SYNC_INTERACTION_DATA_METHOD_TRIGGERED, true);
            }
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.pushbase.internal.action.c(19), 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    public void g(Context context) {
        Set<String> setI0;
        Context context2;
        context.getClass();
        t tVar = this.f24132a;
        x0 x0Var = tVar.b.h().f23944d;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(this, 14), 7);
        if (x0Var.f23981a) {
            Set set = x0Var.b;
            List<String> listB = b(context);
            set.getClass();
            listB.getClass();
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new p(this, 19), 7);
            setI0 = new LinkedHashSet();
            if (set.isEmpty()) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new p(this, 20), 7);
            } else {
                for (String str : listB) {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            if (kotlin.text.x.x(str, (String) it.next(), false)) {
                                setI0.add(str);
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            setI0 = CollectionsKt.I0(b(context));
        }
        Set setB = ((com.moengage.core.internal.model.database.a) com.moengage.core.internal.h.f(context, tVar).b.f7781e).f24296a.B(EmptySet.f87282a);
        if (setB == null) {
            setB = EmptySet.f87282a;
        }
        for (String str2 : setI0) {
            if (setB.contains(str2)) {
                context2 = context;
            } else {
                LinkedHashSet linkedHashSet = tVar.b.h().f23945e;
                str2.getClass();
                linkedHashSet.getClass();
                if (!linkedHashSet.isEmpty() && linkedHashSet.contains(str2)) {
                    context2 = context;
                } else {
                    androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
                    aVar.a(str2, "ACTIVITY_NAME");
                    aVar.f7128a = false;
                    String str3 = tVar.f24462a.f24344a;
                    str3.getClass();
                    t tVarB = q.b(str3);
                    if (tVarB == null) {
                        context2 = context;
                    } else {
                        context2 = context;
                        tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, context2, "EVENT_ACTION_ACTIVITY_START", aVar, 2)));
                    }
                }
            }
            context = context2;
        }
        ((com.moengage.core.internal.model.database.a) com.moengage.core.internal.h.f(context, tVar).b.f7781e).f24296a.putStringSet("sent_activity_list", setI0);
    }

    public com.moengage.core.internal.model.data.a h(Context context, com.moengage.core.internal.model.data.a aVar) {
        String str;
        String str2;
        t tVar = this.f24132a;
        context.getClass();
        aVar.getClass();
        a0 a0Var = aVar.b;
        try {
            a0Var.getClass();
            d0 d0Var = a0Var.f24225c;
            if (d0Var != null && (str = d0Var.f24234a) != null && !StringsKt.T(str) && (str2 = d0Var.b) != null && !StringsKt.T(str2)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 8), 7);
                return aVar;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 9), 7);
            d0 d0VarI = i(a0Var.f24225c);
            int i2 = a0Var.f24224a;
            List list = a0Var.b;
            com.moengage.core.internal.model.data.d dVar = a0Var.f24226d;
            list.getClass();
            com.moengage.core.internal.model.data.a aVar2 = new com.moengage.core.internal.model.data.a(aVar.f24220a, new a0(i2, list, d0VarI, dVar), aVar.f24221c, aVar.f24222d);
            com.moengage.core.internal.h.f(context, tVar).M(aVar2);
            return aVar2;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.data.reports.b(this, 10), 4);
            return aVar;
        }
    }

    public d0 i(d0 d0Var) {
        if (d0Var == null) {
            String strK = com.moengage.core.internal.utils.d.k();
            String strG = in.swiggy.android.feature.logout.a.G(System.currentTimeMillis());
            com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
            ArrayList arrayList = com.moengage.core.internal.h.b(this.f24132a).f24570a;
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new d0(strK, strG, arrayList);
        }
        String strK2 = d0Var.f24234a;
        if (strK2 == null) {
            strK2 = com.moengage.core.internal.utils.d.k();
        }
        d0Var.f24234a = strK2;
        String strG2 = d0Var.b;
        if (strG2 == null) {
            strG2 = in.swiggy.android.feature.logout.a.G(System.currentTimeMillis());
        }
        d0Var.b = strG2;
        return d0Var;
    }
}
