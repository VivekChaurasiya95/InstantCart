package com.moengage.campaigns.core.internal.observers;

import android.content.Context;
import androidx.appcompat.app.u;
import androidx.work.impl.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.appstate.AppState;
import com.moengage.core.internal.notifier.model.TaskType;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.moengage.core.internal.notifier.appstate.b, com.moengage.core.internal.notifier.state.c, com.moengage.core.internal.notifier.state.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23895a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f23896c;

    public j(Context context, t tVar, int i2) {
        this.f23895a = i2;
        switch (i2) {
            case 1:
                tVar.getClass();
                this.b = context;
                this.f23896c = tVar;
                break;
            default:
                context.getClass();
                this.b = context;
                this.f23896c = tVar;
                break;
        }
    }

    public static final void d(j jVar) {
        t tVar = jVar.f23896c;
        try {
            com.moengage.core.internal.logger.g gVarA = tVar.a();
            String str = tVar.f24462a.f24344a;
            com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, new androidx.navigationevent.compose.c(jVar, 22), 7);
            com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.ulink.g.f23915c;
            str.getClass();
            com.moengage.campaigns.core.internal.ulink.g.f23915c.m(str);
            com.google.android.play.core.integrity.d dVar2 = com.moengage.campaigns.core.internal.repository.b.f23898d;
            str.getClass();
            com.moengage.campaigns.core.internal.repository.b.f23898d.m(str);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new androidx.navigationevent.compose.c(jVar, 23), 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.moengage.core.internal.notifier.state.c
    public final void a(com.moengage.core.internal.notifier.action.a aVar) {
        int i2 = this.f23895a;
        Context context = this.b;
        t tVar = this.f23896c;
        int i3 = 3;
        Object[] objArr = 0;
        int i4 = 1;
        int i5 = 2;
        switch (i2) {
            case 0:
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(this, 16), 7);
                SdkTrackingState sdkTrackingState = (SdkTrackingState) aVar.f24474d;
                boolean z = aVar.f24472a;
                int i6 = c.b[sdkTrackingState.ordinal()];
                if (i6 == 1 || i6 == 2) {
                    TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                    if (!z) {
                        com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.repository.b.f23898d;
                        com.moengage.firebase.a.r(context, tVar).a();
                        return;
                    }
                    int i7 = g.f23892a[taskType.ordinal()];
                    if (i7 == 1) {
                        defpackage.e.c();
                        return;
                    }
                    if (i7 == 2) {
                        tVar.c().f(new e(this, objArr == true ? 1 : 0));
                        return;
                    }
                    if (i7 == 3) {
                        defpackage.e.c();
                        return;
                    } else if (i7 == 4) {
                        tVar.c().d(new e(this, i4));
                        return;
                    } else {
                        p.j();
                        return;
                    }
                }
                if (i6 != 3) {
                    return;
                }
                TaskType taskType2 = TaskType.SUBMIT_RUNNABLE;
                if (!z) {
                    d(this);
                    return;
                }
                int i8 = h.f23893a[taskType2.ordinal()];
                if (i8 == 1) {
                    defpackage.e.c();
                    return;
                }
                if (i8 == 2) {
                    tVar.c().f(new e(this, i5));
                    return;
                }
                if (i8 == 3) {
                    defpackage.e.c();
                    return;
                } else if (i8 == 4) {
                    tVar.c().d(new e(this, i3));
                    return;
                } else {
                    p.j();
                    return;
                }
            default:
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.e(this, i5), 7);
                    if (com.moengage.pushamp.internal.observers.a.f24646c[((SdkTrackingState) aVar.f24474d).ordinal()] == 1) {
                        TaskType taskType3 = TaskType.SUBMIT_RUNNABLE;
                        if (!aVar.f24472a) {
                            try {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.observers.e(this, 0), 7);
                                Boolean boolA = aVar.b.a();
                                boolean zBooleanValue = boolA != null ? boolA.booleanValue() : false;
                                com.google.android.play.core.integrity.d dVar2 = com.moengage.pushamp.internal.g.f24635a;
                                com.moengage.pushamp.internal.g.a(tVar).b(context, zBooleanValue);
                                return;
                            } catch (Throwable th) {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.observers.e(this, 1), 4);
                                return;
                            }
                        }
                        int i9 = com.moengage.pushamp.internal.observers.c.f24648a[taskType3.ordinal()];
                        if (i9 == 1) {
                            throw new ClassCastException();
                        }
                        if (i9 == 2) {
                            tVar.c().f(new com.google.common.util.concurrent.h(25, this, aVar));
                            return;
                        } else {
                            if (i9 == 3) {
                                throw new ClassCastException();
                            }
                            if (i9 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            tVar.c().d(new androidx.camera.core.impl.utils.futures.j(24, this, aVar));
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.pushamp.internal.e(this, i5), 4);
                    return;
                }
        }
    }

    @Override // com.moengage.core.internal.notifier.appstate.b
    public final void b(com.moengage.core.internal.notifier.action.a aVar) {
        int i2 = this.f23895a;
        int i3 = 3;
        Context context = this.b;
        t tVar = this.f23896c;
        switch (i2) {
            case 0:
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, aVar, 0), 7);
                AppState appState = (AppState) aVar.f24474d;
                boolean z = aVar.f24472a;
                int i4 = c.f23887a[appState.ordinal()];
                int i5 = 6;
                if (i4 == 1) {
                    TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                    if (!z) {
                        com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.ulink.g.f23915c;
                        com.moengage.campaigns.core.internal.ulink.g gVarY = com.moengage.pushbase.a.y(tVar);
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        gVarY.b(applicationContext);
                    } else {
                        int i6 = d.f23889a[taskType.ordinal()];
                        if (i6 == 1) {
                            defpackage.e.c();
                        } else if (i6 == 2) {
                            tVar.c().f(new e(this, i5));
                        } else if (i6 == 3) {
                            defpackage.e.c();
                        } else if (i6 != 4) {
                            p.j();
                        } else {
                            tVar.c().d(new e(this, 7));
                        }
                    }
                } else if (i4 != 2) {
                    p.j();
                } else {
                    TaskType taskType2 = TaskType.SUBMIT_RUNNABLE;
                    if (!z) {
                        com.google.android.play.core.integrity.d dVar2 = com.moengage.campaigns.core.internal.ulink.g.f23915c;
                        com.moengage.campaigns.core.internal.ulink.g gVarY2 = com.moengage.pushbase.a.y(tVar);
                        Context applicationContext2 = context.getApplicationContext();
                        applicationContext2.getClass();
                        gVarY2.d(applicationContext2);
                    } else {
                        int i7 = f.f23891a[taskType2.ordinal()];
                        if (i7 == 1) {
                            defpackage.e.c();
                        } else if (i7 == 2) {
                            tVar.c().f(new u(this, 6));
                        } else if (i7 == 3) {
                            defpackage.e.c();
                        } else if (i7 != 4) {
                            p.j();
                        } else {
                            tVar.c().d(new e(this, 8));
                        }
                    }
                }
                break;
            default:
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, aVar, 2), 7);
                    if (com.moengage.pushamp.internal.observers.a.f24645a[((AppState) aVar.f24474d).ordinal()] == 1) {
                        com.google.android.play.core.integrity.d dVar3 = com.moengage.pushamp.internal.g.f24635a;
                        com.moengage.pushamp.internal.g.a(tVar).c(context, true);
                    }
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(this, i3), 4);
                    return;
                }
                break;
        }
    }

    @Override // com.moengage.core.internal.notifier.state.e
    public final void c(com.moengage.core.internal.notifier.action.a aVar) {
        int i2 = this.f23895a;
        int i3 = 0;
        Context context = this.b;
        t tVar = this.f23896c;
        int i4 = 4;
        int i5 = 3;
        int i6 = 1;
        switch (i2) {
            case 0:
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, aVar, 0), 7);
                if (c.f23888c[((UserState) aVar.f24474d).ordinal()] == 1) {
                    TaskType taskType = TaskType.SUBMIT_RUNNABLE;
                    if (!aVar.f24472a) {
                        com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.repository.b.f23898d;
                        com.moengage.firebase.a.r(context, tVar).a();
                        return;
                    }
                    int i7 = i.f23894a[taskType.ordinal()];
                    if (i7 == 1) {
                        defpackage.e.c();
                        return;
                    }
                    if (i7 == 2) {
                        tVar.c().f(new e(this, i4));
                        return;
                    }
                    if (i7 == 3) {
                        defpackage.e.c();
                        return;
                    } else if (i7 == 4) {
                        tVar.c().d(new e(this, 5));
                        return;
                    } else {
                        p.j();
                        return;
                    }
                }
                return;
            default:
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, aVar, 2), 7);
                    if (com.moengage.pushamp.internal.observers.a.b[((UserState) aVar.f24474d).ordinal()] == 1) {
                        TaskType taskType2 = TaskType.SUBMIT_RUNNABLE;
                        if (!aVar.f24472a) {
                            com.google.android.play.core.integrity.d dVar2 = com.moengage.pushamp.internal.g.f24635a;
                            com.moengage.pushamp.internal.g.a(tVar).d(context);
                            return;
                        }
                        int i8 = com.moengage.pushamp.internal.observers.b.f24647a[taskType2.ordinal()];
                        if (i8 == 1) {
                            throw new ClassCastException();
                        }
                        if (i8 == 2) {
                            tVar.c().f(new com.moengage.pushamp.internal.observers.d(this, i3));
                            return;
                        } else {
                            if (i8 == 3) {
                                throw new ClassCastException();
                            }
                            if (i8 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            tVar.c().d(new com.moengage.pushamp.internal.observers.d(this, i6));
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.e(this, i5), 4);
                    return;
                }
        }
    }
}
