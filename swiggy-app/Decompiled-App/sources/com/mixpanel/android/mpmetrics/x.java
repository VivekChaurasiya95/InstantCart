package com.mixpanel.android.mpmetrics;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public static Integer s = null;
    public static Boolean t = null;
    public static boolean u = true;
    public static final Object v = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FutureTask f23576a;
    public final Future b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FutureTask f23577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FutureTask f23578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f23579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f23580f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f23582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f23584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f23585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f23587m;
    public boolean n;
    public Boolean o;
    public final Object q;
    public boolean r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f23581g = new Object();
    public HashMap p = null;

    /* JADX WARN: Type inference failed for: r4v1, types: [com.mixpanel.android.mpmetrics.w] */
    public x(Future future, FutureTask futureTask, FutureTask futureTask2, FutureTask futureTask3) {
        Object obj = new Object();
        this.q = obj;
        this.r = false;
        this.b = future;
        this.f23576a = futureTask;
        this.f23577c = futureTask2;
        this.f23578d = futureTask3;
        this.f23580f = null;
        this.f23582h = null;
        this.f23583i = false;
        this.f23579e = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.mixpanel.android.mpmetrics.w
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                x xVar = this.f23575a;
                synchronized (x.v) {
                    xVar.f();
                    x.u = false;
                }
            }
        };
        synchronized (obj) {
            try {
                if (this.p == null && !this.r) {
                    this.r = true;
                    new Thread(new com.appsflyer.internal.i(this, 14)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized String a() {
        try {
            if (!this.f23583i) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23584j;
    }

    public final synchronized boolean b(String str, boolean z) {
        try {
            if (t == null) {
                try {
                    if (((SharedPreferences) this.f23578d.get()).getBoolean("has_launched_" + str, false)) {
                        t = Boolean.FALSE;
                    } else {
                        t = Boolean.valueOf(!z);
                        if (z) {
                            i(str);
                        }
                    }
                } catch (InterruptedException | ExecutionException unused) {
                    t = Boolean.FALSE;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return t.booleanValue();
    }

    public final HashMap c() {
        synchronized (this.q) {
            try {
                if (this.p != null) {
                    return new HashMap(this.p);
                }
                this.p = new HashMap();
                try {
                    try {
                        for (Map.Entry<String, ?> entry : ((SharedPreferences) this.f23577c.get()).getAll().entrySet()) {
                            this.p.put(entry.getKey(), Long.valueOf(entry.getValue().toString()));
                        }
                    } catch (InterruptedException e2) {
                        coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Failed to load time events", e2);
                    } catch (ExecutionException e3) {
                        coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Failed to load time events", e3.getCause());
                    }
                    this.r = false;
                    return new HashMap(this.p);
                } catch (Throwable th) {
                    this.r = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = (SharedPreferences) this.f23576a.get();
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot read distinct ids from sharedPreferences.", e2);
            sharedPreferences = null;
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot read distinct ids from sharedPreferences.", e3.getCause());
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return;
        }
        this.f23584j = sharedPreferences.getString("events_distinct_id", null);
        this.f23585k = sharedPreferences.getBoolean("events_user_id_present", false);
        this.f23586l = sharedPreferences.getString("people_distinct_id", null);
        this.f23587m = sharedPreferences.getString("anonymous_id", null);
        this.n = sharedPreferences.getBoolean("had_persisted_distinct_id", false);
        if (this.f23584j == null) {
            this.f23587m = UUID.randomUUID().toString();
            this.f23584j = "$device:" + this.f23587m;
            this.f23585k = false;
            k();
        }
        this.f23583i = true;
    }

    public final void e(String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = (SharedPreferences) this.f23578d.get();
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot read opt out flag from sharedPreferences.", e2);
            sharedPreferences = null;
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot read opt out flag from sharedPreferences.", e3.getCause());
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return;
        }
        this.o = Boolean.valueOf(sharedPreferences.getBoolean("opt_out_" + str, false));
    }

    public final void f() {
        w wVar = this.f23579e;
        this.f23582h = new HashMap();
        try {
            SharedPreferences sharedPreferences = (SharedPreferences) this.b.get();
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(wVar);
            sharedPreferences.registerOnSharedPreferenceChangeListener(wVar);
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                this.f23582h.put(entry.getKey(), entry.getValue().toString());
            }
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e2);
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e3.getCause());
        }
    }

    public final void g() {
        JSONObject jSONObject;
        try {
            try {
                String string = ((SharedPreferences) this.f23576a.get()).getString("super_properties", "{}");
                coil3.svg.internal.a.Z("MixpanelAPI.PIdentity", "Loading Super Properties " + string);
                this.f23580f = new JSONObject(string);
            } catch (InterruptedException e2) {
                coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot load superProperties from SharedPreferences.", e2);
                if (this.f23580f == null) {
                    jSONObject = new JSONObject();
                    this.f23580f = jSONObject;
                }
            } catch (ExecutionException e3) {
                coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot load superProperties from SharedPreferences.", e3.getCause());
                if (this.f23580f == null) {
                    jSONObject = new JSONObject();
                    this.f23580f = jSONObject;
                }
            } catch (JSONException unused) {
                coil3.svg.internal.a.w("MixpanelAPI.PIdentity", "Cannot parse stored superProperties");
                j();
                if (this.f23580f == null) {
                    jSONObject = new JSONObject();
                    this.f23580f = jSONObject;
                }
            }
        } catch (Throwable th) {
            if (this.f23580f == null) {
                this.f23580f = new JSONObject();
            }
            throw th;
        }
    }

    public final void h(String str) {
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f23577c.get()).edit();
            editorEdit.remove(str);
            editorEdit.apply();
            synchronized (this.q) {
                try {
                    HashMap map = this.p;
                    if (map != null) {
                        map.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Failed to remove time event", e2);
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Failed to remove time event", e3.getCause());
        }
    }

    public final synchronized void i(String str) {
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f23578d.get()).edit();
            editorEdit.putBoolean("has_launched_" + str, true);
            editorEdit.apply();
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e2);
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e3.getCause());
        }
    }

    public final void j() {
        JSONObject jSONObject = this.f23580f;
        if (jSONObject == null) {
            coil3.svg.internal.a.w("MixpanelAPI.PIdentity", "storeSuperProperties should not be called with uninitialized superPropertiesCache.");
            return;
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        coil3.svg.internal.a.Z("MixpanelAPI.PIdentity", "Storing Super Properties " + string);
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f23576a.get()).edit();
            editorEdit.putString("super_properties", string);
            editorEdit.apply();
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot store superProperties in shared preferences.", e2);
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Cannot store superProperties in shared preferences.", e3.getCause());
        }
    }

    public final void k() {
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f23576a.get()).edit();
            editorEdit.putString("events_distinct_id", this.f23584j);
            editorEdit.putBoolean("events_user_id_present", this.f23585k);
            editorEdit.putString("people_distinct_id", this.f23586l);
            editorEdit.putString("anonymous_id", this.f23587m);
            editorEdit.putBoolean("had_persisted_distinct_id", this.n);
            editorEdit.apply();
        } catch (InterruptedException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Can't write distinct ids to shared preferences.", e2);
        } catch (ExecutionException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Can't write distinct ids to shared preferences.", e3.getCause());
        }
    }
}
