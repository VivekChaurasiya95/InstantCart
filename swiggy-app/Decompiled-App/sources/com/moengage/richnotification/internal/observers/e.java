package com.moengage.richnotification.internal.observers;

import android.content.Context;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.model.TaskType;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;
import com.moengage.richnotification.internal.builder.i;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.moengage.core.internal.notifier.state.e, com.moengage.core.internal.notifier.state.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24851a;
    public final t b;

    public e(Context context, t tVar) {
        context.getClass();
        this.f24851a = context;
        this.b = tVar;
    }

    public static final void b(e eVar) {
        t tVar = eVar.b;
        try {
            g.a(tVar.a(), 0, null, null, new i(eVar, 13), 7);
            com.google.android.play.core.integrity.d dVar = com.moengage.richnotification.internal.g.f24811a;
            com.moengage.richnotification.internal.g.b(tVar.f24462a.f24344a);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new i(eVar, 14), 4);
        }
    }

    @Override // com.moengage.core.internal.notifier.state.c
    public final void a(com.moengage.core.internal.notifier.action.a aVar) {
        t tVar = this.b;
        int i2 = 18;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.e(this, i2), 7);
            if (a.b[((SdkTrackingState) aVar.f24474d).ordinal()] == 1) {
                TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                if (!aVar.f24472a) {
                    b(this);
                    return;
                }
                int i3 = c.f24849a[taskType.ordinal()];
                if (i3 == 1) {
                    throw new ClassCastException();
                }
                int i4 = 2;
                if (i3 == 2) {
                    tVar.c().f(new d(this, i4));
                    return;
                }
                int i5 = 3;
                if (i3 == 3) {
                    throw new ClassCastException();
                }
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                tVar.c().d(new d(this, i5));
            }
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(this, i2), 4);
        }
    }

    @Override // com.moengage.core.internal.notifier.state.e
    public final void c(com.moengage.core.internal.notifier.action.a aVar) {
        t tVar = this.b;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.observers.a(this, aVar, 3), 7);
            int i2 = 1;
            if (a.f24847a[((UserState) aVar.f24474d).ordinal()] == 1) {
                TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                if (!aVar.f24472a) {
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.D(this.f24851a, tVar);
                    return;
                }
                int i3 = b.f24848a[taskType.ordinal()];
                if (i3 == 1) {
                    throw new ClassCastException();
                }
                if (i3 == 2) {
                    tVar.c().f(new d(this, 0));
                } else {
                    if (i3 == 3) {
                        throw new ClassCastException();
                    }
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    tVar.c().d(new d(this, i2));
                }
            }
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(this, 19), 4);
        }
    }
}
