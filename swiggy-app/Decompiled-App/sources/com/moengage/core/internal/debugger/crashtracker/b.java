package com.moengage.core.internal.debugger.crashtracker;

import android.content.Context;
import androidx.compose.material.i1;
import com.facebook.appevents.internal.e;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24074a;
    public final Thread.UncaughtExceptionHandler b;

    public b(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f24074a = context;
        this.b = uncaughtExceptionHandler;
    }

    public final void a(t tVar, Throwable th) {
        try {
            g.a(tVar.a(), 0, null, null, new a(this, 2), 7);
            if (!tVar.b().f24503k.f24429a) {
                g.a(tVar.a(), 0, null, null, new a(this, 3), 7);
                return;
            }
            c(tVar, th);
            com.google.android.play.core.integrity.d dVar = c.f24075c;
            e.t(this.f24074a, tVar).b();
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new a(this, 2), 4);
        }
    }

    public final void b(String str, Throwable th) {
        Map.Entry entry;
        try {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 11, this), 7);
            str.getClass();
            String str2 = StringsKt.K(str, "Instance", false) ? (String) StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null).get(2) : null;
            if (str2 == null) {
                Map map = q.b;
                map.getClass();
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    a((t) ((Map.Entry) it.next()).getValue(), th);
                }
                return;
            }
            Map map2 = q.b;
            map2.getClass();
            i1 i1Var = new i1(str2, 4);
            Iterator it2 = map2.entrySet().iterator();
            do {
                if (!it2.hasNext()) {
                    entry = null;
                    break;
                }
                entry = (Map.Entry) it2.next();
            } while (!((Boolean) i1Var.invoke(entry)).booleanValue());
            if (entry != null) {
                a((t) entry.getValue(), th);
            }
        } catch (Throwable th2) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new a(this, 2), 4);
        }
    }

    public final void c(t tVar, Throwable th) {
        try {
            g.a(tVar.a(), 0, null, null, new a(this, 4), 7);
            com.google.android.play.core.integrity.d dVar = h.f24118a;
            com.moengage.core.internal.repository.c cVarF = h.f(this.f24074a, tVar);
            if (!cVarF.b(com.moengage.core.internal.utils.d.m(kotlin.e.b(th))) && !cVarF.e(kotlin.e.b(th))) {
                cVarF.C(th);
                return;
            }
            g.a(tVar.a(), 0, null, null, new a(this, 5), 7);
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new a(this, 4), 4);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        thread.getClass();
        th.getClass();
        try {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.google.accompanist.drawablepainter.a(11, this, thread), 7);
            String name = thread.getName();
            name.getClass();
            if (x.x(name, "MoEngage", false)) {
                com.moengage.firebase.a.q(0, null, null, new a(this, 0), 7);
                String name2 = thread.getName();
                name2.getClass();
                b(name2, th);
            }
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            try {
                Lazy lazy2 = g.f24176c;
                com.moengage.firebase.a.q(1, th2, null, new a(this, 1), 4);
            } finally {
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        }
    }
}
