package com.facebook.appevents.codeless;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.discovery.pageviewmodels.m;
import in.swiggy.android.menupage.viewmodel.s;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16013a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f16013a = i2;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        int i2 = this.f16013a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj;
                try {
                    Handler handler = null;
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(k.class)) {
                        weakReference = null;
                    } else {
                        try {
                            weakReference = kVar.b;
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, k.class);
                            weakReference = null;
                        }
                    }
                    Activity activity = (Activity) weakReference.get();
                    View viewA = com.facebook.appevents.internal.e.A(activity);
                    if (activity != null && viewA != null) {
                        String simpleName = activity.getClass().getSimpleName();
                        d dVar = d.f15975a;
                        boolean z = false;
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
                            try {
                                z = d.f15980g.get();
                            } catch (Throwable th2) {
                                com.facebook.internal.instrument.crashshield.a.a(th2, d.class);
                            }
                        }
                        if (z) {
                            FutureTask futureTask = new FutureTask(new androidx.loader.content.b(viewA));
                            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(k.class)) {
                                try {
                                    handler = kVar.f16015a;
                                } catch (Throwable th3) {
                                    com.facebook.internal.instrument.crashshield.a.a(th3, k.class);
                                }
                            }
                            handler.post(futureTask);
                            String str = "";
                            try {
                                str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                            } catch (Exception e2) {
                                LogInstrumentation.e(k.a(), "Failed to take screenshot.", e2);
                            }
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("screenname", simpleName);
                                jSONObject.put("screenshot", str);
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(com.facebook.appevents.codeless.internal.e.d(viewA));
                                jSONObject.put("view", jSONArray);
                            } catch (JSONException unused) {
                                LogInstrumentation.e(k.a(), "Failed to create JSONObject");
                            }
                            String string = JSONObjectInstrumentation.toString(jSONObject);
                            string.getClass();
                            Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                            if (!set.contains(k.class)) {
                                try {
                                    if (!set.contains(kVar)) {
                                        try {
                                            com.facebook.k.c().execute(new androidx.work.impl.utils.c(8, string, kVar));
                                        } catch (Throwable th4) {
                                            com.facebook.internal.instrument.crashshield.a.a(th4, kVar);
                                            return;
                                        }
                                        break;
                                    }
                                } catch (Throwable th5) {
                                    com.facebook.internal.instrument.crashshield.a.a(th5, k.class);
                                    return;
                                }
                            }
                            break;
                        }
                    }
                } catch (Exception e3) {
                    LogInstrumentation.e(k.a(), "UI Component tree indexing failure!", e3);
                    return;
                }
                break;
            case 1:
                ((com.mixpanel.android.sessionreplay.h) obj).c();
                break;
            case 2:
                ObservableInt observableInt = ((m) obj).w;
                observableInt.f(observableInt.b + 1);
                break;
            default:
                ObservableInt observableInt2 = ((s) obj).J2;
                observableInt2.f(observableInt2.b + 1);
                break;
        }
    }
}
