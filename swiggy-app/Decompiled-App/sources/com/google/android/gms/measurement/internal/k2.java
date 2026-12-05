package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class k2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f21510a;

    public k2(x1 x1Var) {
        this.f21510a = x1Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        x1 x1Var = this.f21510a;
        try {
            try {
                x1Var.zzj().o.b("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    return;
                }
                Uri data = intent.getData();
                if (data == null || !data.isHierarchical()) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        String string = extras.getString("com.android.vending.referral_url");
                        if (TextUtils.isEmpty(string)) {
                            data = null;
                        } else {
                            data = Uri.parse(string);
                        }
                    } else {
                        data = null;
                    }
                }
                Uri uri = data;
                if (uri != null && uri.isHierarchical()) {
                    x1Var.u();
                    x1Var.zzl().E(new h2(this, bundle == null, uri, a4.e0(intent) ? "gs" : ComposeSessionReplayConstants.CSS.AUTO, uri.getQueryParameter("referrer")));
                    return;
                }
                return;
            } catch (RuntimeException e2) {
                x1Var.zzj().f21443g.c("Throwable caught in onActivityCreated", e2);
                return;
            }
        } finally {
            x1Var.x().E(activity, bundle);
        }
        x1Var.x().E(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        q2 q2VarX = this.f21510a.x();
        synchronized (q2VarX.f21585m) {
            try {
                if (activity == q2VarX.f21580h) {
                    q2VarX.f21580h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((f1) q2VarX.b).f21416g.L()) {
            q2VarX.f21579g.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i2;
        q2 q2VarX = this.f21510a.x();
        synchronized (q2VarX.f21585m) {
            q2VarX.f21584l = false;
            i2 = 1;
            q2VarX.f21581i = true;
        }
        ((f1) q2VarX.b).n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((f1) q2VarX.b).f21416g.L()) {
            r2 r2VarI = q2VarX.I(activity);
            q2VarX.f21577e = q2VarX.f21576d;
            q2VarX.f21576d = null;
            q2VarX.zzl().E(new com.android.volley.f(jElapsedRealtime, q2VarX, r2VarI, 2));
        } else {
            q2VarX.f21576d = null;
            q2VarX.zzl().E(new u(q2VarX, jElapsedRealtime, i2));
        }
        i3 i3VarY = this.f21510a.y();
        ((f1) i3VarY.b).n.getClass();
        i3VarY.zzl().E(new h3(i3VarY, SystemClock.elapsedRealtime(), i2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        i3 i3VarY = this.f21510a.y();
        ((f1) i3VarY.b).n.getClass();
        int i2 = 0;
        i3VarY.zzl().E(new h3(i3VarY, SystemClock.elapsedRealtime(), i2));
        q2 q2VarX = this.f21510a.x();
        synchronized (q2VarX.f21585m) {
            q2VarX.f21584l = true;
            if (activity != q2VarX.f21580h) {
                synchronized (q2VarX.f21585m) {
                    q2VarX.f21580h = activity;
                    q2VarX.f21581i = false;
                }
                if (((f1) q2VarX.b).f21416g.L()) {
                    q2VarX.f21582j = null;
                    q2VarX.zzl().E(new s2(q2VarX, 1));
                }
            }
        }
        if (!((f1) q2VarX.b).f21416g.L()) {
            q2VarX.f21576d = q2VarX.f21582j;
            q2VarX.zzl().E(new s2(q2VarX, 0));
            return;
        }
        q2VarX.F(activity, q2VarX.I(activity), false);
        b bVarH = ((f1) q2VarX.b).h();
        ((f1) bVarH.b).n.getClass();
        bVarH.zzl().E(new u(bVarH, SystemClock.elapsedRealtime(), i2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        r2 r2Var;
        q2 q2VarX = this.f21510a.x();
        if (!((f1) q2VarX.b).f21416g.L() || bundle == null || (r2Var = (r2) q2VarX.f21579g.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", r2Var.f21604c);
        bundle2.putString("name", r2Var.f21603a);
        bundle2.putString("referrer_name", r2Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
