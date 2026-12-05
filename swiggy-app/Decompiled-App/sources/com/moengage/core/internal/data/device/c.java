package com.moengage.core.internal.data.device;

import android.content.Context;
import com.bumptech.glide.e;
import com.google.android.play.core.integrity.d;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.model.x;
import com.moengage.core.internal.p;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24015a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24018e;

    public c(t tVar) {
        tVar.getClass();
        this.f24015a = tVar;
    }

    public final void a(final Context context) {
        try {
            g.a(this.f24015a.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(this, 16), 7);
            if (!e.L(this.f24015a)) {
                g.a(this.f24015a.a(), 3, null, null, new com.moengage.core.internal.campaignscore.a(this, 17), 6);
                return;
            }
            d dVar = h.f24118a;
            final int i2 = 1;
            final int i3 = 0;
            if (!h.a(this.f24015a).f24509c.f24338a) {
                g.a(this.f24015a.a(), 3, null, null, new com.moengage.core.internal.campaignscore.a(this, 18), 6);
                this.f24015a.c().e(new com.moengage.core.internal.executor.e("DEVICE_ADD_RETRY", true, new Runnable(this) { // from class: com.moengage.core.internal.data.device.a
                    public final /* synthetic */ c b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        Context context2 = context;
                        c cVar = this.b;
                        switch (i4) {
                            case 0:
                                g.a(cVar.f24015a.a(), 3, null, null, new p(cVar, 23), 6);
                                cVar.d(context2);
                                break;
                            default:
                                t tVar = cVar.f24015a;
                                g.a(tVar.a(), 0, null, null, new androidx.compose.foundation.relocation.b(cVar, 27), 7);
                                context2.getClass();
                                tVar.getClass();
                                try {
                                    if (StringsKt.T(tVar.b.f24133a)) {
                                        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(cVar, 22), 7);
                                    } else {
                                        cVar.b(context2, h.f(context2, tVar).J());
                                    }
                                    break;
                                } catch (Throwable th) {
                                    if (th instanceof NetworkRequestDisabledException) {
                                        g.a(tVar.a(), 1, null, null, new com.moengage.core.internal.campaignscore.a(cVar, 23), 6);
                                        return;
                                    } else {
                                        g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.campaignscore.a(cVar, 24), 4);
                                        return;
                                    }
                                }
                                break;
                        }
                    }
                }));
                return;
            }
            synchronized (c.class) {
                boolean z = this.b;
                t tVar = this.f24015a;
                if (z) {
                    g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(this, 19), 7);
                    return;
                }
                g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(this, 20), 7);
                context.getClass();
                h.f(context, this.f24015a).G(false);
                this.b = this.f24015a.c().c(new com.moengage.core.internal.executor.e("DEVICE_ADD", false, new Runnable(this) { // from class: com.moengage.core.internal.data.device.a
                    public final /* synthetic */ c b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i2;
                        Context context2 = context;
                        c cVar = this.b;
                        switch (i4) {
                            case 0:
                                g.a(cVar.f24015a.a(), 3, null, null, new p(cVar, 23), 6);
                                cVar.d(context2);
                                break;
                            default:
                                t tVar2 = cVar.f24015a;
                                g.a(tVar2.a(), 0, null, null, new androidx.compose.foundation.relocation.b(cVar, 27), 7);
                                context2.getClass();
                                tVar2.getClass();
                                try {
                                    if (StringsKt.T(tVar2.b.f24133a)) {
                                        g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(cVar, 22), 7);
                                    } else {
                                        cVar.b(context2, h.f(context2, tVar2).J());
                                    }
                                    break;
                                } catch (Throwable th) {
                                    if (th instanceof NetworkRequestDisabledException) {
                                        g.a(tVar2.a(), 1, null, null, new com.moengage.core.internal.campaignscore.a(cVar, 23), 6);
                                        return;
                                    } else {
                                        g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.campaignscore.a(cVar, 24), 4);
                                        return;
                                    }
                                }
                                break;
                        }
                    }
                }));
            }
        } catch (Throwable th) {
            g.a(this.f24015a.a(), 1, th, null, new com.moengage.core.internal.campaignscore.a(this, 16), 4);
        }
    }

    public final void b(Context context, com.moengage.core.internal.model.network.data.b bVar) {
        synchronized (c.class) {
            try {
                g.a(this.f24015a.a(), 0, null, null, new androidx.compose.foundation.relocation.b(26, this, bVar), 7);
                this.b = false;
                boolean z = bVar.f24384a;
                context.getClass();
                d dVar = h.f24118a;
                h.f(context, this.f24015a).G(z);
                if (!bVar.f24384a) {
                    return;
                }
                if (!this.f24015a.b.i().f23957a) {
                    g.a(this.f24015a.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(this, 21), 7);
                    x xVar = bVar.b;
                    if (this.f24018e && !xVar.b) {
                        this.f24018e = false;
                        a(context);
                    }
                    if (this.f24017d && !xVar.f24469a) {
                        this.f24017d = false;
                        a(context);
                    }
                }
                if (this.f24016c) {
                    this.f24016c = false;
                    c(context);
                }
            } catch (Throwable th) {
                g.a(this.f24015a.a(), 1, th, null, new com.moengage.core.internal.campaignscore.a(this, 25), 4);
            }
        }
    }

    public final void c(Context context) {
        t tVar = this.f24015a;
        context.getClass();
        try {
            g.a(tVar.a(), 0, null, null, new p(this, 24), 7);
            if (this.b) {
                g.a(tVar.a(), 0, null, null, new p(this, 25), 7);
                this.f24016c = true;
            } else {
                g.a(tVar.a(), 0, null, null, new p(this, 26), 7);
                a(context);
            }
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new p(this, 24), 4);
        }
    }

    public final void d(Context context) {
        t tVar = this.f24015a;
        context.getClass();
        try {
            if (((com.moengage.core.internal.model.database.a) h.f(context, tVar).b.f7781e).f24296a.getBoolean("is_device_registered", false)) {
                return;
            }
            g.a(tVar.a(), 0, null, null, new p(this, 21), 7);
            a(context);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new p(this, 22), 4);
        }
    }
}
