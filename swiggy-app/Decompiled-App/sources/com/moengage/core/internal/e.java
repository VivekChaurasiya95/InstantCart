package com.moengage.core.internal;

import android.content.Context;
import com.facebook.internal.x;
import com.moengage.core.config.s;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.appstate.AppState;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24078a = 0;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f24079c;

    public /* synthetic */ e(Context context, f fVar) {
        this.f24079c = context;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24078a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = new com.moengage.pushbase.a(29);
                t tVar = fVar.f24093a;
                Context context = this.f24079c;
                context.getClass();
                tVar.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(aVar, 18), 7);
                    if (StringsKt.T(tVar.b.f24133a)) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(aVar, 19), 7);
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(aVar, 20), 7);
                        if (h.f(context, tVar).I()) {
                            tVar.d(aVar.H(context, tVar));
                            com.moengage.pushbase.a.N(context, tVar);
                        }
                    }
                    break;
                } catch (Throwable th) {
                    if (th instanceof NetworkRequestDisabledException) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new com.moengage.core.internal.notifier.action.b(aVar, 21), 6);
                        return;
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(aVar, 22), 4);
                        return;
                    }
                }
                break;
            default:
                final b bVar = fVar.f24098g;
                t tVar2 = bVar.f23994a;
                Context context2 = this.f24079c;
                context2.getClass();
                try {
                    final int i3 = 0;
                    final int i4 = 1;
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 4, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            com.moengage.core.internal.b bVar2 = bVar;
                            switch (i5) {
                                case 0:
                                    return a0.j(new com.moengage.core.internal.model.logging.d("InitConfig", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.initialisation.d.Companion.serializer(), bVar2.f23994a.b)), new com.moengage.core.internal.model.logging.d("IntegratedModules", com.moengage.core.internal.logger.e.b(com.facebook.appevents.j.c(p.Companion.serializer()), com.moengage.core.internal.utils.d.f())));
                                case 1:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                case 2:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : SDK Disabled.";
                                case 3:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : Account Disabled";
                                default:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                            }
                        }
                    }, new Function0() { // from class: com.moengage.core.internal.lifecycle.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            com.moengage.core.internal.b bVar2 = bVar;
                            switch (i5) {
                                case 0:
                                    return a0.j(new com.moengage.core.internal.model.logging.d("InitConfig", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.initialisation.d.Companion.serializer(), bVar2.f23994a.b)), new com.moengage.core.internal.model.logging.d("IntegratedModules", com.moengage.core.internal.logger.e.b(com.facebook.appevents.j.c(p.Companion.serializer()), com.moengage.core.internal.utils.d.f())));
                                case 1:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                case 2:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : SDK Disabled.";
                                case 3:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : Account Disabled";
                                default:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                            }
                        }
                    }, 2);
                    bVar.h(context2);
                    final int i5 = 2;
                    if (!com.bumptech.glide.e.L(tVar2)) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i6 = i5;
                                com.moengage.core.internal.b bVar2 = bVar;
                                switch (i6) {
                                    case 0:
                                        return a0.j(new com.moengage.core.internal.model.logging.d("InitConfig", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.initialisation.d.Companion.serializer(), bVar2.f23994a.b)), new com.moengage.core.internal.model.logging.d("IntegratedModules", com.moengage.core.internal.logger.e.b(com.facebook.appevents.j.c(p.Companion.serializer()), com.moengage.core.internal.utils.d.f())));
                                    case 1:
                                        bVar2.getClass();
                                        return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                    case 2:
                                        bVar2.getClass();
                                        return "Core_ApplicationLifecycleHandler onAppOpen() : SDK Disabled.";
                                    case 3:
                                        bVar2.getClass();
                                        return "Core_ApplicationLifecycleHandler onAppOpen() : Account Disabled";
                                    default:
                                        bVar2.getClass();
                                        return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                }
                            }
                        }, 7);
                    } else {
                        com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.authorization.a.f23991d;
                        com.moengage.core.internal.authorization.a aVarV = x.V(tVar2);
                        t tVar3 = aVarV.f23992a;
                        if (tVar3.b.d().b.f23983a) {
                            com.moengage.core.internal.lifecycle.m.f24167a.add(aVarV);
                        } else {
                            com.moengage.core.internal.logger.g.a(tVar3.a(), 2, null, null, new com.moengage.campaigns.core.internal.ulink.e(aVarV, 28), 6);
                        }
                        h.c(tVar2).d(context2, 3600000L);
                        if (!com.bumptech.glide.e.z(tVar2)) {
                            final int i6 = 3;
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i7 = i6;
                                    com.moengage.core.internal.b bVar2 = bVar;
                                    switch (i7) {
                                        case 0:
                                            return a0.j(new com.moengage.core.internal.model.logging.d("InitConfig", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.initialisation.d.Companion.serializer(), bVar2.f23994a.b)), new com.moengage.core.internal.model.logging.d("IntegratedModules", com.moengage.core.internal.logger.e.b(com.facebook.appevents.j.c(p.Companion.serializer()), com.moengage.core.internal.utils.d.f())));
                                        case 1:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                        case 2:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler onAppOpen() : SDK Disabled.";
                                        case 3:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler onAppOpen() : Account Disabled";
                                        default:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                    }
                                }
                            }, 7);
                        } else {
                            String str = "EVENT_ACTION_ACTIVITY_START";
                            androidx.compose.ui.graphics.layer.a aVar2 = new androidx.compose.ui.graphics.layer.a(2);
                            String str2 = tVar2.f24462a.f24344a;
                            str2.getClass();
                            t tVarB = q.b(str2);
                            if (tVarB != null) {
                                tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, context2, str, aVar2, 2)));
                            }
                            com.moengage.core.internal.notifier.c.e(tVar2).a(new com.moengage.core.internal.notifier.action.a(AppState.ON_FOREGROUND, new com.moengage.core.internal.collection.impl.a()));
                            com.moengage.core.internal.repository.c cVarF = h.f(context2, tVar2);
                            cVarF.B();
                            bVar.f(context2);
                            if (cVarF.b.Z()) {
                                tVar2.b.j(new s(5, true));
                            }
                            com.moengage.core.internal.repository.c cVarF2 = h.f(context2, tVar2);
                            if (cVarF2.b.W() + 3600000 < System.currentTimeMillis()) {
                                ((com.moengage.core.internal.model.database.a) cVarF2.b.f7781e).f24296a.putBoolean("has_registered_for_verification", false);
                            }
                            bVar.g(context2);
                            new com.moengage.core.internal.initialisation.b(tVar2, 2).g(context2);
                            com.google.android.play.core.integrity.d dVar2 = com.moengage.core.internal.debugger.crashtracker.c.f24075c;
                            com.facebook.appevents.internal.e.t(context2, tVar2).b();
                        }
                    }
                } catch (Throwable th2) {
                    final int i7 = 4;
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i7;
                            com.moengage.core.internal.b bVar2 = bVar;
                            switch (i8) {
                                case 0:
                                    return a0.j(new com.moengage.core.internal.model.logging.d("InitConfig", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.initialisation.d.Companion.serializer(), bVar2.f23994a.b)), new com.moengage.core.internal.model.logging.d("IntegratedModules", com.moengage.core.internal.logger.e.b(com.facebook.appevents.j.c(p.Companion.serializer()), com.moengage.core.internal.utils.d.f())));
                                case 1:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                                case 2:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : SDK Disabled.";
                                case 3:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : Account Disabled";
                                default:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppOpen() : ";
                            }
                        }
                    }, 4);
                }
                break;
        }
    }

    public /* synthetic */ e(f fVar, Context context) {
        this.b = fVar;
        this.f24079c = context;
    }
}
