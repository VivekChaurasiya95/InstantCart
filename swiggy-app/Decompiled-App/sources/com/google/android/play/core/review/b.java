package com.google.android.play.core.review;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.i;
import com.google.android.gms.tasks.q;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.android.play.core.review.internal.h;
import com.google.android.play.core.review.internal.j;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f22722a;
    public final Handler b = new Handler(Looper.getMainLooper());

    public b(d dVar) {
        this.f22722a = dVar;
    }

    public final q a(Activity activity, ReviewInfo reviewInfo) {
        if (reviewInfo.b()) {
            return com.bumptech.glide.d.J(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        i iVar = new i();
        intent.putExtra("result_receiver", new zzc(this.b, iVar));
        activity.startActivity(intent);
        return iVar.f21802a;
    }

    public final q b() {
        d dVar = this.f22722a;
        androidx.camera.camera2.internal.compat.workaround.b bVar = d.f22725c;
        bVar.d("requestInAppReview (%s)", dVar.b);
        if (dVar.f22726a == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                LogInstrumentation.e("PlayCore", androidx.camera.camera2.internal.compat.workaround.b.e(bVar.b, "Play Store app is either not installed or not the official version", objArr));
            }
            Locale locale = Locale.getDefault();
            HashMap map = com.google.android.play.core.review.model.a.f22749a;
            return com.bumptech.glide.d.I(new ReviewException(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, !map.containsKey(-1) ? "" : l.p((String) map.get(-1), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) com.google.android.play.core.review.model.a.b.get(-1), ")")), null, null)));
        }
        i iVar = new i();
        j jVar = dVar.f22726a;
        h hVar = new h(dVar, iVar, iVar, 2);
        synchronized (jVar.f22740f) {
            jVar.f22739e.add(iVar);
            iVar.f21802a.addOnCompleteListener(new in.swiggy.android.web.intentChooser.b(10, jVar, iVar));
        }
        synchronized (jVar.f22740f) {
            try {
                if (jVar.f22745k.getAndIncrement() > 0) {
                    androidx.camera.camera2.internal.compat.workaround.b bVar2 = jVar.b;
                    Object[] objArr2 = new Object[0];
                    bVar2.getClass();
                    if (Log.isLoggable("PlayCore", 3)) {
                        LogInstrumentation.d("PlayCore", androidx.camera.camera2.internal.compat.workaround.b.e(bVar2.b, "Already connected to the service.", objArr2));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        jVar.a().post(new h(jVar, iVar, hVar, 0));
        return iVar.f21802a;
    }
}
