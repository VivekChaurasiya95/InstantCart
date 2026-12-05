package com.moengage.pushbase.internal.activity;

import android.os.Bundle;
import androidx.activity.compose.d;
import androidx.activity.result.b;
import androidx.activity.result.contract.k;
import androidx.appcompat.app.AppCompatActivity;
import com.moengage.core.internal.logger.g;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import kotlin.Lazy;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moengage/pushbase/internal/activity/PermissionActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PermissionActivity extends AppCompatActivity implements TraceFieldInterface {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f24674k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24675i = "PushBase_9.5.0_PermissionActivity";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f24676j;

    public PermissionActivity() {
        b bVarRegisterForActivityResult = registerForActivityResult(new k(1), new d(this, 1));
        bVarRegisterForActivityResult.getClass();
        this.f24676j = bVarRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("PermissionActivity");
        try {
            TraceMachine.enterMethod(null, "PermissionActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PermissionActivity#onCreate", null);
        }
        super.onCreate(bundle);
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 0), 7);
        try {
            com.moengage.firebase.a.q(0, null, null, new a(this, 1), 7);
            this.f24676j.a("android.permission.POST_NOTIFICATIONS");
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(this, 2), 4);
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 6), 7);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 3), 7);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 4), 7);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
        super.onStop();
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new a(this, 5), 7);
    }
}
