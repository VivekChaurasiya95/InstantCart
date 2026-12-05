package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;

/* JADX INFO: loaded from: classes.dex */
public final class r extends androidx.activity.result.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f188h;

    public r(ComponentActivity componentActivity) {
        this.f188h = componentActivity;
    }

    @Override // androidx.activity.result.g
    public final void b(int i2, androidx.activity.result.contract.a aVar, Object obj) {
        Bundle bundleExtra;
        int i3;
        aVar.getClass();
        ComponentActivity componentActivity = this.f188h;
        com.airbnb.lottie.network.d dVarB = aVar.b(componentActivity, obj);
        if (dVarB != null) {
            new Handler(Looper.getMainLooper()).post(new q(this, i2, dVarB, 0));
            return;
        }
        Intent intentA = aVar.a(componentActivity, obj);
        if (intentA.getExtras() != null) {
            Bundle extras = intentA.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentA.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            androidx.core.app.d.v(componentActivity, stringArrayExtra, i2);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            androidx.core.app.d.z(componentActivity, intentA, i2, bundle);
            return;
        }
        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            intentSenderRequest.getClass();
            i3 = i2;
            try {
                androidx.core.app.d.A(componentActivity, intentSenderRequest.getF190a(), i3, intentSenderRequest.getB(), intentSenderRequest.getF191c(), intentSenderRequest.getF192d(), 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                new Handler(Looper.getMainLooper()).post(new q(this, i3, e, 1));
            }
        } catch (IntentSender.SendIntentException e3) {
            e = e3;
            i3 = i2;
        }
    }
}
