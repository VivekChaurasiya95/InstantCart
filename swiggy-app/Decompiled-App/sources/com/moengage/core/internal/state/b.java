package com.moengage.core.internal.state;

import android.content.Context;
import com.facebook.appevents.j;
import com.google.android.play.core.integrity.d;
import com.moengage.core.internal.data.reports.l;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.model.w;
import com.moengage.core.internal.storage.c;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.y0;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f24565f = new d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24566a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f24567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f24568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f24569e;

    public b(t tVar) {
        tVar.getClass();
        this.f24566a = tVar;
        this.b = true;
        OperationBlocker operationBlocker = OperationBlocker.ACCOUNT_SUSPENDED;
        OperationBlocker operationBlocker2 = OperationBlocker.SDK_DISABLED;
        OperationBlocker operationBlocker3 = OperationBlocker.USER_STATE_CONTEXT_INVALID;
        this.f24567c = y0.d(operationBlocker, operationBlocker2, operationBlocker3);
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        this.f24568d = setSynchronizedSet;
        this.f24569e = new Object();
        if (!tVar.b().f24494a) {
            setSynchronizedSet.add(operationBlocker);
        }
        if (tVar.b.i().f23957a) {
            setSynchronizedSet.add(operationBlocker3);
        }
        this.b = setSynchronizedSet.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009e A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0009, B:10:0x002e, B:13:0x0036, B:34:0x0114, B:16:0x0053, B:17:0x006c, B:18:0x0071, B:19:0x0072, B:21:0x0089, B:24:0x00a3, B:27:0x00a9, B:28:0x00c1, B:23:0x009e, B:29:0x00d9, B:32:0x00e5, B:33:0x00fd), top: B:39:0x0009 }] */
    public final void a(Context context, OperationBlocker operationBlocker) {
        w wVar;
        context.getClass();
        operationBlocker.getClass();
        synchronized (this.f24569e) {
            try {
                g.a(this.f24566a.a(), 0, null, null, new l(12, this, operationBlocker), 7);
                int i2 = a.f24564a[operationBlocker.ordinal()];
                if (i2 == 1) {
                    boolean z = this.f24566a.b().f24494a;
                    t tVar = this.f24566a;
                    if (z) {
                        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 23), 7);
                        this.f24568d.remove(operationBlocker);
                    } else {
                        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 24), 7);
                        this.f24568d.add(operationBlocker);
                    }
                } else if (i2 == 2) {
                    String string = ((com.moengage.core.internal.model.database.a) j.q(context, this.f24566a).b.f7781e).f24296a.getString("feature_status", null);
                    if (string != null) {
                        r rVar = com.moengage.core.internal.utils.g.f24609a;
                        rVar.getClass();
                        wVar = (w) rVar.b(string, w.Companion.serializer());
                        if (wVar == null) {
                            wVar = new w(true);
                        }
                    } else {
                        wVar = new w(true);
                    }
                    boolean z2 = wVar.f24468a;
                    t tVar2 = this.f24566a;
                    if (z2) {
                        g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 25), 7);
                        this.f24568d.remove(operationBlocker);
                    } else {
                        g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 26), 7);
                        this.f24568d.add(operationBlocker);
                    }
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    boolean zC = c(context);
                    t tVar3 = this.f24566a;
                    if (zC) {
                        g.a(tVar3.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 27), 7);
                        this.f24568d.remove(operationBlocker);
                    } else {
                        g.a(tVar3.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, 28), 7);
                        this.f24568d.add(operationBlocker);
                    }
                }
                this.b = this.f24568d.isEmpty();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(OperationBlocker operationBlocker) {
        boolean z;
        operationBlocker.getClass();
        synchronized (this.f24569e) {
            z = !this.f24568d.contains(operationBlocker);
        }
        return z;
    }

    public final boolean c(Context context) {
        context.getClass();
        t tVar = this.f24566a;
        tVar.getClass();
        int i2 = 1;
        if (!tVar.b.i().f23957a) {
            g.a(tVar.a(), 0, null, null, new c(16), 7);
            return true;
        }
        if (!((com.moengage.core.internal.model.database.a) h.f(context, tVar).b.f7781e).f24296a.getBoolean("user_registration_state", false)) {
            g.a(tVar.a(), 0, null, null, new c(14), 7);
            return false;
        }
        g.a(tVar.a(), 0, null, null, new c(15), 7);
        return true;
    }
}
