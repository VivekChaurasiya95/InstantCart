package com.mixpanel.android.sessionreplay.services;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import io.ktor.client.plugins.api.c;
import java.util.ArrayList;
import java.util.Date;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23764a;
    public final com.bumptech.glide.manager.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f23765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f23766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mixpanel.android.sessionreplay.network.b f23767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f23769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f23770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f23772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f23773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f23774l;

    public a(String str, boolean z, com.bumptech.glide.manager.a aVar, LifecycleCoroutineScope lifecycleCoroutineScope, c cVar, long j2) {
        com.mixpanel.android.sessionreplay.network.b bVar = new com.mixpanel.android.sessionreplay.network.b(str);
        e eVar = o0.f88175a;
        d dVar = d.f88225a;
        lifecycleCoroutineScope.getClass();
        dVar.getClass();
        this.f23764a = z;
        this.b = aVar;
        this.f23765c = lifecycleCoroutineScope;
        this.f23766d = cVar;
        this.f23767e = bVar;
        this.f23768f = j2;
        this.f23769g = dVar;
        this.f23772j = new Date().getTime() / 1000.0d;
        this.f23773k = androidx.compose.ui.unit.a.g();
        this.f23774l = kotlinx.coroutines.sync.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:33:0x0146  */
    /* JADX WARN: Code duplicated, block: B:37:0x0174  */
    /* JADX WARN: Code duplicated, block: B:42:0x0190  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ed -> B:30:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(com.mixpanel.android.sessionreplay.services.a r21, boolean r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.sessionreplay.services.a.a(com.mixpanel.android.sessionreplay.services.a, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void b(Function0 function0) {
        boolean z = this.f23764a;
        d0 d0Var = this.f23765c;
        if (!z || this.b.b) {
            n.w(d0Var, this.f23769g, null, new FlushService$flushEvents$3(this, function0, null), 2);
        } else {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Device is not using Wi-Fi, skipping flush request");
            n.w(d0Var, null, null, new FlushService$flushEvents$2(function0, null), 3);
        }
    }

    public final void c() {
        this.f23771i = 0;
        this.f23772j = new Date().getTime() / 1000.0d;
        this.f23773k = UUID.randomUUID().toString();
        this.f23770h = n.w(this.f23765c, this.f23769g, null, new FlushService$start$1(this, null), 2);
    }
}
