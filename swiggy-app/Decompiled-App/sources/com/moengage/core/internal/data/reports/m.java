package com.moengage.core.internal.data.reports;

import android.content.Context;
import androidx.compose.foundation.text.c0;
import androidx.compose.ui.node.c1;
import com.moengage.core.internal.model.data.a0;
import com.moengage.core.internal.model.data.d0;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24040a;
    public final androidx.work.impl.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24041c;

    public m(t tVar) {
        tVar.getClass();
        this.f24040a = tVar;
        this.b = new androidx.work.impl.model.e(tVar);
        this.f24041c = new Object();
    }

    public final void a(com.moengage.core.internal.model.data.a aVar, String str, ReportSyncTriggerPoint reportSyncTriggerPoint, z zVar) {
        t tVar = this.f24040a;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, 14), 7);
            d0 d0Var = aVar.b.f24225c;
            if (d0Var != null) {
                d0Var.f24242j = str;
                d0Var.f24243k = reportSyncTriggerPoint;
                int i2 = aVar.f24221c;
                d0Var.f24244l = i2 > 0 ? Integer.valueOf(i2) : null;
                d0Var.f24245m = aVar.f24221c > 0 ? aVar.f24222d : null;
                d0Var.n = zVar;
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new b(this, 14), 4);
        }
    }

    public final void b(Context context, boolean z) {
        t tVar = this.f24040a;
        context.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, 15), 7);
            androidx.work.impl.model.e eVar = this.b;
            com.google.android.play.core.integrity.d dVar = com.moengage.analytics.internal.h.f23857e;
            eVar.d(context, com.facebook.appevents.j.v(context, tVar).f23860d, z);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new b(this, 16), 4);
        }
    }

    public final void c(com.moengage.core.internal.model.network.a aVar, com.moengage.core.internal.model.data.a aVar2, Context context, ReportSyncTriggerPoint reportSyncTriggerPoint) {
        Integer numV;
        t tVar = this.f24040a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(16, this, aVar), 7);
        int iIntValue = aVar.b;
        com.moengage.core.internal.model.network.authentication.a aVar3 = aVar.f24359d;
        if (iIntValue == 1000) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.p(this, 29), 7);
            return;
        }
        d0 d0Var = aVar2.b.f24225c;
        if (d0Var == null) {
            defpackage.e.f("Batch meta should not be null at this state");
            return;
        }
        int i2 = 8;
        if (aVar2.f24221c >= tVar.b().f24495c.f24441l) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new h(this, 0), 7);
            context.getClass();
            com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
            com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
            in.swiggy.android.feature.logout.a.R(fVar, "b_num", Long.valueOf(d0Var.f24235c));
            in.swiggy.android.feature.logout.a.R(fVar, "r_c", Integer.valueOf(aVar2.f24221c));
            in.swiggy.android.feature.logout.a.S(fVar, "r_r", aVar2.f24222d);
            String string = fVar.b().toString();
            c1 c1Var = cVarF.b;
            try {
                ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.putString("last_failed_batch_data", string);
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(((t) c1Var.f7782f).a(), 1, th, null, new com.moengage.core.internal.repository.local.e(c1Var, 3), 4);
            }
            com.moengage.core.internal.h.f(context, tVar).b.z(aVar2.f24220a);
        } else {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(7, this, d0Var), 7);
            if (aVar3 != null && !x.u(new ReportSyncTriggerPoint[]{ReportSyncTriggerPoint.USER_LOGOUT, ReportSyncTriggerPoint.FORCE_LOGOUT, ReportSyncTriggerPoint.DELETE_USER}, reportSyncTriggerPoint)) {
                com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.authorization.a.f23991d;
                com.moengage.core.internal.authorization.a aVarV = com.facebook.internal.x.V(tVar);
                t tVar2 = aVarV.f23992a;
                try {
                    com.bumptech.glide.f.t(aVar3, tVar2);
                } catch (Throwable th2) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new com.moengage.core.internal.p(aVarV, 8), 4);
                }
            }
            aVar2.f24221c++;
            if (aVar3 != null && (numV = com.bumptech.glide.f.v(aVar3.a())) != null) {
                iIntValue = numV.intValue();
            }
            String str = aVar2.f24222d;
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, str, iIntValue), 7);
            kotlin.jvm.internal.l.f87442a.getClass();
            ArrayList arrayListG0 = CollectionsKt.G0((Collection) com.moengage.core.internal.utils.g.f24609a.b(str, new kotlinx.serialization.internal.e(o0.f88561a, 0)));
            if (arrayListG0.size() == 5) {
                arrayListG0.remove(0);
            }
            if (!arrayListG0.contains(Integer.valueOf(iIntValue))) {
                arrayListG0.add(Integer.valueOf(iIntValue));
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new j(this, arrayListG0), 7);
            String string2 = arrayListG0.toString();
            string2.getClass();
            aVar2.f24222d = string2;
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(i2, this, aVar2), 7);
            context.getClass();
            com.moengage.core.internal.h.f(context, tVar).M(aVar2);
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new h(this, 1), 7);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01bb  */
    public final boolean d(Context context, ReportSyncTriggerPoint reportSyncTriggerPoint, boolean z) {
        long jC;
        boolean z2;
        boolean z3;
        context.getClass();
        reportSyncTriggerPoint.getClass();
        synchronized (this.f24041c) {
            try {
                com.moengage.core.internal.logger.g.a(this.f24040a.a(), 0, null, null, new c0(this, reportSyncTriggerPoint, z, 2), 7);
                com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
                com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, this.f24040a);
                com.moengage.core.internal.initialisation.b bVar = new com.moengage.core.internal.initialisation.b(this.f24040a, 3);
                while (true) {
                    final ArrayList arrayListY = cVarF.y();
                    c1 c1Var = cVarF.b;
                    t tVar = (t) c1Var.f7782f;
                    int i2 = 28;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.f(c1Var, 27), 7);
                        jC = ((com.moengage.core.internal.storage.database.g) c1Var.f7786j).c("BATCH_DATA");
                    } catch (Throwable th) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.f(c1Var, 28), 4);
                        jC = 0;
                    }
                    final long j2 = jC;
                    boolean z4 = true;
                    if (arrayListY.isEmpty()) {
                        com.moengage.core.internal.logger.g.a(this.f24040a.a(), 0, null, null, new b(this, 17), 7);
                        return true;
                    }
                    Iterator it = arrayListY.iterator();
                    final int i3 = 0;
                    while (it.hasNext()) {
                        int i4 = i3 + 1;
                        com.moengage.core.internal.model.data.a aVarH = bVar.h(context, (com.moengage.core.internal.model.data.a) it.next());
                        com.moengage.core.internal.logger.g.a(this.f24040a.a(), 0, null, null, new androidx.compose.foundation.relocation.b(i2, this, aVarH), 7);
                        boolean z5 = z4;
                        final boolean z6 = ((j2 == -1 || ((long) i3) == j2 - 1) && !com.google.android.play.core.appupdate.b.b) ? z5 : false;
                        com.moengage.core.internal.logger.g.a(this.f24040a.a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                StringBuilder sbI = com.google.android.gms.internal.ads.a.i("Core_ReportsHandler syncData() : Connection Cache Data : closeConnection = ", ", currentBatchIndex = ", i3, " batchedDataSize = ", z6);
                                sbI.append(arrayListY.size());
                                sbI.append(", pendingBatchCount = ");
                                sbI.append(j2);
                                sbI.append(", ");
                                return sbI.toString();
                            }
                        }, 7);
                        String string = ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.getString("last_failed_batch_data", null);
                        z zVarJ = string != null ? kotlinx.serialization.json.m.j(e.a().e(string)) : null;
                        a(aVarH, com.google.android.play.core.appupdate.b.b ? "foreground" : AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, reportSyncTriggerPoint, zVarJ);
                        d0 d0Var = aVarH.b.f24225c;
                        if (d0Var == null) {
                            throw new IllegalStateException("Batch meta should not be null at this state");
                        }
                        com.moengage.core.internal.logger.g.a(this.f24040a.a(), 0, null, null, new androidx.compose.foundation.relocation.b(29, this, d0Var), 7);
                        String strM = com.moengage.core.internal.utils.d.m(d0Var.f24234a + d0Var.b + cVarF.b.I());
                        a0 a0Var = aVarH.b;
                        ArrayList arrayList = arrayListY;
                        t tVar2 = this.f24040a;
                        tVar2.getClass();
                        long j3 = j2;
                        com.moengage.core.config.z zVar = tVar2.b.d().b;
                        if (!zVar.f23983a || !z) {
                            z2 = z5;
                            z3 = false;
                        } else if (zVar.b) {
                            z3 = z5;
                            z2 = z3;
                        } else {
                            c1 c1Var2 = com.moengage.core.internal.h.f(context, tVar2).b;
                            String strV = c1Var2.V();
                            if (strV == null || StringsKt.T(strV)) {
                                Map mapU = c1Var2.U();
                                if (mapU != null) {
                                    z2 = z5;
                                    if ((!mapU.isEmpty()) == z2) {
                                    }
                                } else {
                                    z2 = z5;
                                }
                                z3 = false;
                            } else {
                                z2 = z5;
                            }
                            z3 = z2;
                        }
                        com.moengage.core.internal.model.network.a aVarL = cVarF.L(strM, a0Var, new com.moengage.core.internal.model.reports.b(z6, z3));
                        com.moengage.core.internal.logger.g.a(this.f24040a.a(), 0, null, null, new l(0, this, aVarL), 7);
                        if (!aVarL.f24357a) {
                            c(aVarL, aVarH, context, reportSyncTriggerPoint);
                            return false;
                        }
                        if (zVarJ != null) {
                            cVarF.s();
                        }
                        cVarF.b.z(aVarH.f24220a);
                        ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.p(System.currentTimeMillis(), "last_event_sync_time");
                        z4 = z2;
                        i3 = i4;
                        arrayListY = arrayList;
                        j2 = j3;
                        i2 = 28;
                    }
                }
            } catch (Throwable th2) {
                com.moengage.core.internal.logger.g.a(this.f24040a.a(), 1, th2, null, new b(this, 12), 4);
                return false;
            }
        }
    }

    public final void e(Context context, ReportSyncTriggerPoint reportSyncTriggerPoint) {
        t tVar = this.f24040a;
        context.getClass();
        reportSyncTriggerPoint.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, 13), 7);
            tVar.c().c(new com.moengage.core.internal.executor.e("SEND_INTERACTION_DATA", true, new g(this, context, reportSyncTriggerPoint, 0)));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new b(this, 13), 4);
        }
    }
}
