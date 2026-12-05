package com.moengage.core.internal;

import android.content.Context;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.appstate.AppState;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24004a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f24005c;

    public /* synthetic */ d(f fVar, Context context, int i2) {
        this.f24004a = i2;
        this.b = fVar;
        this.f24005c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24004a;
        Context context = this.f24005c;
        f fVar = this.b;
        final int i3 = 0;
        switch (i2) {
            case 0:
                fVar.f24094c.c(context, false);
                return;
            default:
                final b bVar = fVar.f24098g;
                t tVar = bVar.f23994a;
                context.getClass();
                final int i4 = 1;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            com.moengage.core.internal.b bVar2 = bVar;
                            switch (i5) {
                                case 0:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppClose() : ";
                                case 1:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppClose() : ";
                                default:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler notifyOnAppBackground() : ";
                            }
                        }
                    }, 7);
                    if (!com.bumptech.glide.e.z(tVar)) {
                        return;
                    }
                    tVar.f24462a.f24344a.getClass();
                    Iterator it = h.a(tVar).f24508a.iterator();
                    while (true) {
                        final int i5 = 2;
                        if (!it.hasNext()) {
                            ((com.moengage.core.internal.data.device.c) h.c(tVar).f24095d.getF87262a()).d(context);
                            ((com.moengage.analytics.internal.b) com.moengage.analytics.internal.b.b.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, i3))).a(context, "MOE_APP_EXIT", new androidx.compose.ui.graphics.layer.a(2));
                            com.google.android.play.core.integrity.d dVar = com.moengage.analytics.internal.h.f23857e;
                            com.moengage.analytics.internal.h hVarV = com.facebook.appevents.j.v(context, tVar);
                            t tVar2 = hVarV.b;
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new androidx.navigationevent.compose.c(hVarV, 20), 7);
                            if (com.bumptech.glide.e.L(tVar2)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                com.moengage.core.internal.model.analytics.d dVar2 = hVarV.f23860d;
                                if (dVar2 != null) {
                                    dVar2.f24211d = jCurrentTimeMillis;
                                }
                                hVarV.f(hVarV.f23858a, dVar2);
                            }
                            h.a(tVar).f24510d = false;
                            com.moengage.core.internal.notifier.c.e(tVar).a(new com.moengage.core.internal.notifier.action.a(AppState.ON_BACKGROUND, new com.moengage.core.internal.collection.impl.a()));
                            return;
                        }
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        try {
                            throw null;
                        } catch (Throwable th) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.e
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i6 = i5;
                                    com.moengage.core.internal.b bVar2 = bVar;
                                    switch (i6) {
                                        case 0:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler onAppClose() : ";
                                        case 1:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler onAppClose() : ";
                                        default:
                                            bVar2.getClass();
                                            return "Core_ApplicationLifecycleHandler notifyOnAppBackground() : ";
                                    }
                                }
                            }, 4);
                        }
                    }
                } catch (Throwable th2) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new Function0() { // from class: com.moengage.core.internal.lifecycle.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i4;
                            com.moengage.core.internal.b bVar2 = bVar;
                            switch (i6) {
                                case 0:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppClose() : ";
                                case 1:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler onAppClose() : ";
                                default:
                                    bVar2.getClass();
                                    return "Core_ApplicationLifecycleHandler notifyOnAppBackground() : ";
                            }
                        }
                    }, 4);
                    return;
                }
                break;
        }
    }
}
