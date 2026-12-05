package com.moengage.firebase.internal.observer;

import androidx.camera.core.impl.utils.futures.j;
import com.google.android.play.core.integrity.d;
import com.google.common.util.concurrent.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.model.TaskType;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.pushamp.internal.e;
import com.moengage.richnotification.internal.builder.i;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.moengage.core.internal.notifier.state.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24623a;
    public final t b;

    public c(t tVar, int i2) {
        this.f24623a = i2;
        switch (i2) {
            case 1:
                tVar.getClass();
                this.b = tVar;
                break;
            default:
                this.b = tVar;
                break;
        }
    }

    public static final void b(c cVar) {
        t tVar = cVar.b;
        try {
            g.a(tVar.a(), 0, null, null, new i(cVar, 22), 7);
            d dVar = com.moengage.sdk.debugger.internal.a.f24862a;
            com.moengage.sdk.debugger.internal.a.a(tVar.f24462a.f24344a);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new i(cVar, 23), 4);
        }
    }

    public static final void c(c cVar, com.moengage.core.internal.notifier.action.a aVar) {
        ScheduledExecutorService scheduledExecutorService;
        t tVar = cVar.b;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.storage.preference.a(cVar, 22), 7);
            Boolean boolA = aVar.b.a();
            if (boolA != null ? boolA.booleanValue() : false) {
                try {
                    Lazy lazy = g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(21), 7);
                    ScheduledExecutorService scheduledExecutorService2 = com.bumptech.glide.d.f14990g;
                    if (scheduledExecutorService2 != null && !scheduledExecutorService2.isShutdown() && (scheduledExecutorService = com.bumptech.glide.d.f14990g) != null) {
                        scheduledExecutorService.shutdownNow();
                    }
                } catch (Throwable th) {
                    Lazy lazy2 = g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(21), 4);
                }
            }
            d dVar = com.moengage.firebase.internal.d.f24618a;
            String str = tVar.f24462a.f24344a;
            str.getClass();
            com.moengage.firebase.internal.d.f24618a.m(str);
            com.moengage.firebase.internal.d.b.m(str);
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.storage.preference.a(cVar, 22), 4);
        }
    }

    @Override // com.moengage.core.internal.notifier.state.c
    public final void a(com.moengage.core.internal.notifier.action.a aVar) {
        int i2 = this.f24623a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                try {
                    g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.state.a(this, aVar, 1), 7);
                    if (a.f24621a[((SdkTrackingState) aVar.f24474d).ordinal()] == 1) {
                        TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                        if (!aVar.f24472a) {
                            c(this, aVar);
                            return;
                        }
                        int i3 = b.f24622a[taskType.ordinal()];
                        if (i3 == 1) {
                            throw new ClassCastException();
                        }
                        if (i3 == 2) {
                            tVar.c().f(new h(24, this, aVar));
                            return;
                        } else {
                            if (i3 == 3) {
                                throw new ClassCastException();
                            }
                            if (i3 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            tVar.c().d(new j(23, this, aVar));
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.storage.c(this, 29), 4);
                    return;
                }
            default:
                int i4 = 20;
                try {
                    g.a(tVar.a(), 0, null, null, new e(this, i4), 7);
                    if (com.moengage.sdk.debugger.internal.observers.a.f24873a[((SdkTrackingState) aVar.f24474d).ordinal()] == 1) {
                        TaskType taskType2 = TaskType.SUBMIT_RUNNABLE;
                        if (!aVar.f24472a) {
                            b(this);
                            return;
                        }
                        int i5 = com.moengage.sdk.debugger.internal.observers.b.f24874a[taskType2.ordinal()];
                        if (i5 == 1) {
                            throw new ClassCastException();
                        }
                        if (i5 == 2) {
                            tVar.c().f(new com.moengage.sdk.debugger.internal.observers.c(this, 0));
                            return;
                        } else {
                            if (i5 == 3) {
                                throw new ClassCastException();
                            }
                            if (i5 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            tVar.c().d(new com.moengage.sdk.debugger.internal.observers.c(this, 1));
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    g.a(tVar.a(), 1, th2, null, new e(this, i4), 4);
                    return;
                }
        }
    }
}
