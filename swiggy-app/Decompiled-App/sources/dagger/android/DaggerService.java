package dagger.android;

import android.app.Service;
import android.content.ComponentCallbacks2;
import com.facebook.appevents.internal.e;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        ComponentCallbacks2 application = getApplication();
        if (!(application instanceof d)) {
            kotlinx.io.a.s(w.m(application.getClass().getCanonicalName(), " does not implement ", d.class.getCanonicalName()));
            return;
        }
        d dVar = (d) application;
        b bVarT = dVar.t();
        e.g(bVarT, "%s.androidInjector() returned null", dVar.getClass());
        bVarT.inject(this);
        super.onCreate();
    }
}
