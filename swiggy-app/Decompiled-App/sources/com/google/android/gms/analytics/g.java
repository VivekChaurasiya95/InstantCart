package com.google.android.gms.analytics;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.gtm.zzft;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20298a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f20298a = i2;
        this.b = obj;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f20298a) {
            case 0:
                break;
            default:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        in.swiggy.android.screenshotcapture.internal.recording.h hVar;
        switch (this.f20298a) {
            case 0:
                break;
            default:
                activity.getClass();
                for (in.swiggy.android.screenshotcapture.internal.recording.c cVar : ((in.swiggy.android.screenshotcapture.internal.a) this.b).b) {
                    cVar.getClass();
                    in.swiggy.android.screenshotcapture.internal.recording.d dVar = cVar.f63109a;
                    in.swiggy.android.screenshotcapture.internal.recording.h hVar2 = dVar.f63113e;
                    if (hVar2 != null && hVar2.f63125f && hVar2.f63126g == activity && (hVar = dVar.f63113e) != null) {
                        hVar.a();
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f20298a) {
            case 0:
                break;
            default:
                activity.getClass();
                in.swiggy.android.screenshotcapture.internal.a aVar = (in.swiggy.android.screenshotcapture.internal.a) this.b;
                if (aVar.f62997a.get() == activity) {
                    aVar.f62997a = new WeakReference(null);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f20298a) {
            case 0:
                break;
            default:
                activity.getClass();
                ((in.swiggy.android.screenshotcapture.internal.a) this.b).f62997a = new WeakReference(activity);
                for (in.swiggy.android.screenshotcapture.internal.recording.c cVar : ((in.swiggy.android.screenshotcapture.internal.a) this.b).b) {
                    cVar.getClass();
                    if (cVar.f63109a.f63114f) {
                        cVar.f63109a.a(activity);
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f20298a) {
            case 0:
                break;
            default:
                activity.getClass();
                bundle.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) throws Throwable {
        String canonicalName;
        int i2 = this.f20298a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                for (q qVar : ((b) obj).f20284h) {
                    e eVar = qVar.f20324f;
                    if (qVar.b == 0) {
                        ((com.google.android.gms.common.util.c) qVar.zzC()).getClass();
                        if (SystemClock.elapsedRealtime() >= Math.max(1000L, qVar.f20321c) + qVar.f20323e) {
                            qVar.f20322d = true;
                        }
                    }
                    qVar.b++;
                    if (qVar.f20320a) {
                        Intent intent = activity.getIntent();
                        if (intent != null) {
                            Uri data = intent.getData();
                            HashMap map = eVar.b;
                            if (data != null && !data.isOpaque()) {
                                String queryParameter = data.getQueryParameter("referrer");
                                if (!TextUtils.isEmpty(queryParameter)) {
                                    Uri uri = Uri.parse("http://hostname/?".concat(String.valueOf(queryParameter)));
                                    String queryParameter2 = uri.getQueryParameter("utm_id");
                                    if (queryParameter2 != null) {
                                        map.put("&ci", queryParameter2);
                                    }
                                    String queryParameter3 = uri.getQueryParameter("anid");
                                    if (queryParameter3 != null) {
                                        map.put("&anid", queryParameter3);
                                    }
                                    String queryParameter4 = uri.getQueryParameter("utm_campaign");
                                    if (queryParameter4 != null) {
                                        map.put("&cn", queryParameter4);
                                    }
                                    String queryParameter5 = uri.getQueryParameter("utm_content");
                                    if (queryParameter5 != null) {
                                        map.put("&cc", queryParameter5);
                                    }
                                    String queryParameter6 = uri.getQueryParameter("utm_medium");
                                    if (queryParameter6 != null) {
                                        map.put("&cm", queryParameter6);
                                    }
                                    String queryParameter7 = uri.getQueryParameter("utm_source");
                                    if (queryParameter7 != null) {
                                        map.put("&cs", queryParameter7);
                                    }
                                    String queryParameter8 = uri.getQueryParameter("utm_term");
                                    if (queryParameter8 != null) {
                                        map.put("&ck", queryParameter8);
                                    }
                                    String queryParameter9 = uri.getQueryParameter("dclid");
                                    if (queryParameter9 != null) {
                                        map.put("&dclid", queryParameter9);
                                    }
                                    String queryParameter10 = uri.getQueryParameter("gclid");
                                    if (queryParameter10 != null) {
                                        map.put("&gclid", queryParameter10);
                                    }
                                    String queryParameter11 = uri.getQueryParameter(FirebaseAnalytics.Param.ACLID);
                                    if (queryParameter11 != null) {
                                        map.put("&aclid", queryParameter11);
                                    }
                                }
                            }
                        }
                        HashMap mapP = androidx.compose.ui.unit.a.p("&t", "screenview");
                        zzft zzftVar = eVar.f20294f;
                        if (zzftVar != null) {
                            canonicalName = activity.getClass().getCanonicalName();
                            String str = (String) zzftVar.zzg.get(canonicalName);
                            if (str != null) {
                                canonicalName = str;
                            }
                        } else {
                            canonicalName = activity.getClass().getCanonicalName();
                        }
                        eVar.e("&cd", canonicalName);
                        if (TextUtils.isEmpty((CharSequence) mapP.get("&dr"))) {
                            Intent intent2 = activity.getIntent();
                            String str2 = null;
                            if (intent2 != null) {
                                String stringExtra = intent2.getStringExtra("android.intent.extra.REFERRER_NAME");
                                if (!TextUtils.isEmpty(stringExtra)) {
                                    str2 = stringExtra;
                                }
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                mapP.put("&dr", str2);
                            }
                        }
                        eVar.d(mapP);
                    }
                }
                break;
            default:
                activity.getClass();
                in.swiggy.android.screenshotcapture.internal.a aVar = (in.swiggy.android.screenshotcapture.internal.a) obj;
                if (aVar.f62997a.get() == null) {
                    aVar.f62997a = new WeakReference(activity);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        in.swiggy.android.screenshotcapture.internal.recording.h hVar;
        switch (this.f20298a) {
            case 0:
                for (q qVar : ((b) this.b).f20284h) {
                    int i2 = qVar.b - 1;
                    qVar.b = i2;
                    int iMax = Math.max(0, i2);
                    qVar.b = iMax;
                    if (iMax == 0) {
                        ((com.google.android.gms.common.util.c) qVar.zzC()).getClass();
                        qVar.f20323e = SystemClock.elapsedRealtime();
                    }
                }
                break;
            default:
                activity.getClass();
                for (in.swiggy.android.screenshotcapture.internal.recording.c cVar : ((in.swiggy.android.screenshotcapture.internal.a) this.b).b) {
                    cVar.getClass();
                    in.swiggy.android.screenshotcapture.internal.recording.d dVar = cVar.f63109a;
                    in.swiggy.android.screenshotcapture.internal.recording.h hVar2 = dVar.f63113e;
                    if (hVar2 != null && hVar2.f63125f && hVar2.f63126g == activity && (hVar = dVar.f63113e) != null) {
                        hVar.a();
                    }
                }
                break;
        }
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void a(Activity activity, Bundle bundle) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }
}
