package com.moengage.analytics.internal;

import android.content.Context;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.model.i;
import com.moengage.core.internal.model.t;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final com.google.android.play.core.integrity.d b = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f23843a;

    public b(t tVar) {
        tVar.getClass();
        p pVar = new p();
        pVar.b = tVar;
        this.f23843a = pVar;
    }

    public final void a(Context context, String str, androidx.compose.ui.graphics.layer.a aVar) {
        context.getClass();
        str.getClass();
        final p pVar = this.f23843a;
        pVar.getClass();
        final i iVar = new i(str, aVar.b());
        t tVar = (t) pVar.b;
        try {
            final int i2 = 1;
            final int i3 = 0;
            com.moengage.core.internal.logger.g.a(tVar.a(), 4, null, new f(iVar, 1), new Function0() { // from class: com.moengage.analytics.internal.events.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    p pVar2 = pVar;
                    switch (i4) {
                        case 0:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent(): ";
                        case 1:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : Sdk disabled or Storage and Network calls are disabled";
                        case 2:
                            StringBuilder sb = new StringBuilder("Core_EventHandler trackEvent() : Cache counter ");
                            pVar2.getClass();
                            sb.append(pVar2.f6494a);
                            return sb.toString();
                        case 3:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : Batch count reached will flush events";
                        default:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : ";
                    }
                }
            }, 2);
            if (!com.bumptech.glide.e.L(tVar)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0() { // from class: com.moengage.analytics.internal.events.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        p pVar2 = pVar;
                        switch (i4) {
                            case 0:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent(): ";
                            case 1:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent() : Sdk disabled or Storage and Network calls are disabled";
                            case 2:
                                StringBuilder sb = new StringBuilder("Core_EventHandler trackEvent() : Cache counter ");
                                pVar2.getClass();
                                sb.append(pVar2.f6494a);
                                return sb.toString();
                            case 3:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent() : Batch count reached will flush events";
                            default:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent() : ";
                        }
                    }
                }, 7);
                return;
            }
            com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
            com.moengage.core.internal.remoteconfig.c cVarB = tVar.b();
            if (!pVar.b(cVarF.b.N().f24338a, com.moengage.core.internal.c.f23995a, cVarB.f24495c.f24433d, str)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 3, null, null, new Function0() { // from class: com.moengage.analytics.internal.events.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        i iVar2 = iVar;
                        p pVar2 = pVar;
                        switch (i4) {
                            case 0:
                                StringBuilder sb = new StringBuilder("Core_EventHandler flushIfRequired() : flushing data, event: ");
                                pVar2.getClass();
                                sb.append(iVar2.f24340a);
                                return sb.toString();
                            default:
                                StringBuilder sb2 = new StringBuilder("Core_EventHandler trackEvent() : Cannot track event ");
                                pVar2.getClass();
                                sb2.append(iVar2.f24340a);
                                return sb2.toString();
                        }
                    }
                }, 6);
                return;
            }
            int length = x.o(iVar.toString()).length;
            if (length > 199680) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new com.moengage.analytics.internal.events.c(pVar, iVar, length), 6);
                return;
            }
            pVar.a(context, iVar);
            pVar.f6494a++;
            com.google.android.gms.dynamite.f.K0(context, iVar, tVar);
            if (tVar.b().f24495c.f24434e.contains(str)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0() { // from class: com.moengage.analytics.internal.events.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        i iVar2 = iVar;
                        p pVar2 = pVar;
                        switch (i4) {
                            case 0:
                                StringBuilder sb = new StringBuilder("Core_EventHandler flushIfRequired() : flushing data, event: ");
                                pVar2.getClass();
                                sb.append(iVar2.f24340a);
                                return sb.toString();
                            default:
                                StringBuilder sb2 = new StringBuilder("Core_EventHandler trackEvent() : Cannot track event ");
                                pVar2.getClass();
                                sb2.append(iVar2.f24340a);
                                return sb2.toString();
                        }
                    }
                }, 7);
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                r.b(context, tVar, ReportSyncTriggerPoint.EVENT_TRIGGERED_DATA_FLUSH, true);
                pVar.f6494a = 0;
            }
            final int i4 = 2;
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0() { // from class: com.moengage.analytics.internal.events.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    p pVar2 = pVar;
                    switch (i5) {
                        case 0:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent(): ";
                        case 1:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : Sdk disabled or Storage and Network calls are disabled";
                        case 2:
                            StringBuilder sb = new StringBuilder("Core_EventHandler trackEvent() : Cache counter ");
                            pVar2.getClass();
                            sb.append(pVar2.f6494a);
                            return sb.toString();
                        case 3:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : Batch count reached will flush events";
                        default:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : ";
                    }
                }
            }, 7);
            if (pVar.f6494a == cVarB.f24495c.f24432c) {
                final int i5 = 3;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0() { // from class: com.moengage.analytics.internal.events.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        p pVar2 = pVar;
                        switch (i6) {
                            case 0:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent(): ";
                            case 1:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent() : Sdk disabled or Storage and Network calls are disabled";
                            case 2:
                                StringBuilder sb = new StringBuilder("Core_EventHandler trackEvent() : Cache counter ");
                                pVar2.getClass();
                                sb.append(pVar2.f6494a);
                                return sb.toString();
                            case 3:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent() : Batch count reached will flush events";
                            default:
                                pVar2.getClass();
                                return "Core_EventHandler trackEvent() : ";
                        }
                    }
                }, 7);
                ScheduledExecutorService scheduledExecutorService2 = r.f24046a;
                r.b(context, tVar, ReportSyncTriggerPoint.EVENT_BATCH_COUNT_LIMIT_REACHED, true);
                pVar.f6494a = 0;
            }
        } catch (Throwable th) {
            final int i6 = 4;
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new Function0() { // from class: com.moengage.analytics.internal.events.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i6;
                    p pVar2 = pVar;
                    switch (i7) {
                        case 0:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent(): ";
                        case 1:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : Sdk disabled or Storage and Network calls are disabled";
                        case 2:
                            StringBuilder sb = new StringBuilder("Core_EventHandler trackEvent() : Cache counter ");
                            pVar2.getClass();
                            sb.append(pVar2.f6494a);
                            return sb.toString();
                        case 3:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : Batch count reached will flush events";
                        default:
                            pVar2.getClass();
                            return "Core_EventHandler trackEvent() : ";
                    }
                }
            }, 4);
        }
    }
}
