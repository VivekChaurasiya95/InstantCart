package com.moengage.core.internal.lifecycle;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moengage.core.internal.q;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24166a;
    public final /* synthetic */ Application b;

    public /* synthetic */ l(Application application, int i2) {
        this.f24166a = i2;
        this.b = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24166a;
        Application application = this.b;
        switch (i2) {
            case 0:
                Set set = m.f24167a;
                application.getApplicationContext().getClass();
                try {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(22), 7);
                    synchronized (m.f24169d) {
                        Map map = q.b;
                        map.getClass();
                        if (map.size() > 1) {
                            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(23), 7);
                        } else {
                            i iVar = m.b;
                            if (iVar != null) {
                                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(24), 7);
                                ProcessLifecycleOwner.INSTANCE.get().getLifecycle().removeObserver(iVar);
                                m.b = null;
                            }
                        }
                    }
                } catch (Throwable th) {
                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.debugger.crashtracker.a(22), 4);
                }
                return Unit.f87273a;
            default:
                application.getClass();
                SharedPreferences sharedPreferences = application.getSharedPreferences(application.getPackageName() + "kmm_directions_shared_prefs", 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
