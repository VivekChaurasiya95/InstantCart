package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.a0;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.internal.k0;
import com.google.android.gms.common.api.internal.m0;
import com.google.android.gms.common.api.internal.o0;
import com.google.android.gms.common.api.internal.t0;
import com.google.android.gms.common.api.internal.u0;
import com.google.android.gms.common.api.internal.v0;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    @NonNull
    protected final com.google.android.gms.common.api.internal.h zaa;
    private final Context zab;
    private final String zac;
    private final com.google.android.gms.common.wrappers.a zad;
    private final i zae;
    private final e zaf;
    private final com.google.android.gms.common.api.internal.a zag;
    private final Looper zah;
    private final int zai;
    private final n zaj;
    private final com.google.android.gms.common.api.internal.u zak;

    public k(Context context, Activity activity, i iVar, e eVar, j jVar) {
        String apiFallbackAttributionTag;
        c0.j(context, "Null context is not permitted.");
        c0.j(iVar, "Api must not be null.");
        c0.j(jVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        c0.j(applicationContext, "The provided context did not have an application context.");
        this.zab = applicationContext;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            apiFallbackAttributionTag = i2 >= 30 ? context.getAttributionTag() : null;
        } else {
            apiFallbackAttributionTag = getApiFallbackAttributionTag(context);
        }
        this.zac = apiFallbackAttributionTag;
        this.zad = i2 >= 31 ? new com.google.android.gms.common.wrappers.a(context.getAttributionSource()) : null;
        this.zae = iVar;
        this.zaf = eVar;
        this.zah = jVar.b;
        com.google.android.gms.common.api.internal.a aVar = new com.google.android.gms.common.api.internal.a(iVar, eVar, apiFallbackAttributionTag);
        this.zag = aVar;
        this.zaj = new f0(this);
        com.google.android.gms.common.api.internal.h hVarE = com.google.android.gms.common.api.internal.h.e(applicationContext);
        this.zaa = hVarE;
        this.zai = hVarE.f20630h.getAndIncrement();
        this.zak = jVar.f20688a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.common.api.internal.l lVarB = com.google.android.gms.common.api.internal.k.b(activity);
            z zVar = (z) lVarB.P(z.class, "ConnectionlessLifecycleHelper");
            if (zVar == null) {
                Object obj = com.google.android.gms.common.c.f20693c;
                zVar = new z(lVarB, hVarE);
            }
            zVar.f20681f.add(aVar);
            hVarE.f(zVar);
        }
        zao zaoVar = hVarE.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(7, this));
    }

    public final void a(int i2, com.google.android.gms.common.api.internal.d dVar) {
        dVar.zak();
        com.google.android.gms.common.api.internal.h hVar = this.zaa;
        hVar.getClass();
        k0 k0Var = new k0(new t0(i2, dVar), hVar.f20631i.get(), this);
        zao zaoVar = hVar.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(4, k0Var));
    }

    @NonNull
    public n asGoogleApiClient() {
        return this.zaj;
    }

    public final com.google.android.gms.tasks.q b(int i2, com.google.android.gms.common.api.internal.x xVar) {
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        com.google.android.gms.common.api.internal.u uVar = this.zak;
        com.google.android.gms.common.api.internal.h hVar = this.zaa;
        hVar.getClass();
        hVar.c(iVar, xVar.zab(), this);
        k0 k0Var = new k0(new v0(i2, xVar, iVar, uVar), hVar.f20631i.get(), this);
        zao zaoVar = hVar.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(4, k0Var));
        return iVar.f21802a;
    }

    @NonNull
    public com.google.android.gms.common.internal.g createClientSettingsBuilder() {
        com.google.android.gms.common.internal.g gVar = new com.google.android.gms.common.internal.g();
        Set set = Collections.EMPTY_SET;
        if (gVar.f20755a == null) {
            gVar.f20755a = new androidx.collection.h(0);
        }
        gVar.f20755a.addAll(set);
        Context context = this.zab;
        gVar.f20756c = context.getClass().getName();
        gVar.b = context.getPackageName();
        return gVar;
    }

    @NonNull
    public Task<Boolean> disconnectService() {
        com.google.android.gms.common.api.internal.h hVar = this.zaa;
        hVar.getClass();
        a0 a0Var = new a0(getApiKey());
        zao zaoVar = hVar.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(14, a0Var));
        return a0Var.b().f21802a;
    }

    @NonNull
    public <TResult, A extends b> Task<TResult> doBestEffortWrite(@NonNull com.google.android.gms.common.api.internal.x xVar) {
        return b(2, xVar);
    }

    @NonNull
    public <TResult, A extends b> Task<TResult> doRead(@NonNull com.google.android.gms.common.api.internal.x xVar) {
        return b(0, xVar);
    }

    @NonNull
    @Deprecated
    public <A extends b, T extends com.google.android.gms.common.api.internal.q, U extends com.google.android.gms.common.api.internal.y> Task<Void> doRegisterEventListener(@NonNull T t, @NonNull U u) {
        c0.i(t);
        c0.i(u);
        c0.j(t.a(), "Listener has already been released.");
        c0.b(com.facebook.appevents.j.t(t.a(), u.a()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.zaa.h(this, t, u, v.f20690a);
    }

    @NonNull
    public Task<Boolean> doUnregisterEventListener(@NonNull com.google.android.gms.common.api.internal.m mVar, int i2) {
        c0.j(mVar, "Listener key cannot be null.");
        com.google.android.gms.common.api.internal.h hVar = this.zaa;
        hVar.getClass();
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        hVar.c(iVar, i2, this);
        k0 k0Var = new k0(new u0(mVar, iVar), hVar.f20631i.get(), this);
        zao zaoVar = hVar.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(13, k0Var));
        return iVar.f21802a;
    }

    @NonNull
    public <TResult, A extends b> Task<TResult> doWrite(@NonNull com.google.android.gms.common.api.internal.x xVar) {
        return b(1, xVar);
    }

    public String getApiFallbackAttributionTag(@NonNull Context context) {
        return null;
    }

    @NonNull
    public final com.google.android.gms.common.api.internal.a getApiKey() {
        return this.zag;
    }

    @NonNull
    public e getApiOptions() {
        return this.zaf;
    }

    @NonNull
    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    @NonNull
    public Looper getLooper() {
        return this.zah;
    }

    @NonNull
    public <L> com.google.android.gms.common.api.internal.o registerListener(@NonNull L l2, @NonNull String str) {
        return in.swiggy.android.widget.list.expandable.cta.di.a.s(this.zah, l2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g zaa(Looper looper, com.google.android.gms.common.api.internal.c0 c0Var) {
        com.google.android.gms.common.internal.g gVarCreateClientSettingsBuilder = createClientSettingsBuilder();
        com.google.android.gms.common.internal.h hVar = new com.google.android.gms.common.internal.h(gVarCreateClientSettingsBuilder.b, gVarCreateClientSettingsBuilder.f20756c, gVarCreateClientSettingsBuilder.f20755a);
        a aVar = this.zae.f20595a;
        c0.i(aVar);
        g gVarBuildClient = aVar.buildClient(this.zab, looper, hVar, (Object) this.zaf, (l) c0Var, (m) c0Var);
        com.google.android.gms.common.wrappers.a aVar2 = this.zad;
        if (aVar2 != null && (gVarBuildClient instanceof com.google.android.gms.common.internal.f)) {
            ((com.google.android.gms.common.internal.f) gVarBuildClient).setAttributionSourceWrapper(aVar2);
            return gVarBuildClient;
        }
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (gVarBuildClient instanceof com.google.android.gms.common.internal.f)) {
            ((com.google.android.gms.common.internal.f) gVarBuildClient).setAttributionTag(contextAttributionTag);
        }
        return gVarBuildClient;
    }

    public final int zab() {
        return this.zai;
    }

    public final o0 zac(Context context, Handler handler) {
        com.google.android.gms.common.internal.g gVarCreateClientSettingsBuilder = createClientSettingsBuilder();
        return new o0(context, handler, new com.google.android.gms.common.internal.h(gVarCreateClientSettingsBuilder.b, gVarCreateClientSettingsBuilder.f20756c, gVarCreateClientSettingsBuilder.f20755a));
    }

    @NonNull
    public <A extends b, T extends com.google.android.gms.common.api.internal.d> T doBestEffortWrite(@NonNull T t) {
        a(2, t);
        return t;
    }

    @NonNull
    public <A extends b, T extends com.google.android.gms.common.api.internal.d> T doRead(@NonNull T t) {
        a(0, t);
        return t;
    }

    @NonNull
    public <A extends b, T extends com.google.android.gms.common.api.internal.d> T doWrite(@NonNull T t) {
        a(1, t);
        return t;
    }

    @NonNull
    public <A extends b> Task<Void> doRegisterEventListener(@NonNull com.google.android.gms.common.api.internal.r rVar) {
        c0.i(rVar);
        m0 m0Var = rVar.f20664a;
        c0.j(m0Var.a(), "Listener has already been released.");
        return this.zaa.h(this, m0Var, rVar.b, androidx.emoji2.text.m.b);
    }

    @NonNull
    public Task<Boolean> doUnregisterEventListener(@NonNull com.google.android.gms.common.api.internal.m mVar) {
        return doUnregisterEventListener(mVar, 0);
    }
}
