package com.moengage.pushbase.internal.observers;

import android.content.Context;
import androidx.appcompat.app.u;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.appstate.AppState;
import com.moengage.core.internal.notifier.model.TaskType;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.pushbase.internal.l;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.moengage.core.internal.notifier.appstate.b, com.moengage.core.internal.notifier.state.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24710a;
    public final t b;

    public e(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        this.f24710a = context;
        this.b = tVar;
    }

    public static final void c(e eVar) {
        t tVar = eVar.b;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(eVar, 16), 7);
            com.google.android.play.core.integrity.d dVar = l.f24692a;
            String str = tVar.f24462a.f24344a;
            str.getClass();
            l.f24692a.m(str);
            l.b.m(str);
            l.f24693c.m(str);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.action.c(eVar, 16), 4);
        }
    }

    @Override // com.moengage.core.internal.notifier.state.c
    public final void a(com.moengage.core.internal.notifier.action.a aVar) {
        t tVar = this.b;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.state.a(this, aVar, 2), 7);
            if (a.b[((SdkTrackingState) aVar.f24474d).ordinal()] == 1) {
                TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                if (!aVar.f24472a) {
                    c(this);
                    return;
                }
                int i2 = c.f24708a[taskType.ordinal()];
                if (i2 == 1) {
                    throw new ClassCastException();
                }
                if (i2 == 2) {
                    tVar.c().f(new d(this, 1));
                } else {
                    if (i2 == 3) {
                        throw new ClassCastException();
                    }
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    tVar.c().d(new d(this, 2));
                }
            }
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(this, 10), 4);
        }
    }

    @Override // com.moengage.core.internal.notifier.appstate.b
    public final void b(com.moengage.core.internal.notifier.action.a aVar) {
        t tVar = this.b;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.observers.b(this, aVar, 3), 7);
            if (a.f24706a[((AppState) aVar.f24474d).ordinal()] == 1) {
                TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                if (!aVar.f24472a) {
                    new com.moengage.core.internal.initialisation.b(tVar, 4).a(this.f24710a, false);
                    return;
                }
                int i2 = b.f24707a[taskType.ordinal()];
                if (i2 == 1) {
                    throw new ClassCastException();
                }
                if (i2 == 2) {
                    tVar.c().f(new u(this, 7));
                } else {
                    if (i2 == 3) {
                        throw new ClassCastException();
                    }
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    tVar.c().d(new d(this, 0));
                }
            }
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(this, 11), 4);
        }
    }
}
