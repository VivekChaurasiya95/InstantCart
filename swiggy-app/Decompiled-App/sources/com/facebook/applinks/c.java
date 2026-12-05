package com.facebook.applinks;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.v;
import androidx.collection.p0;
import androidx.collection.w;
import androidx.collection.w0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.saveable.e;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.f;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.request.h;
import com.facebook.FacebookException;
import com.facebook.internal.x;
import com.facebook.k;
import com.facebook.p;
import com.google.android.gms.cloudmessaging.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.model.database.entity.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.repository.d;
import com.moengage.core.internal.repository.local.j;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.android.nux.login.LoginActivityV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c implements e, com.bumptech.glide.load.resource.transcode.a, com.google.android.play.core.appupdate.internal.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f16239e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16240a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16242d;

    public c(int i2) {
        this.f16240a = i2;
        switch (i2) {
            case 3:
                this.b = new w(16);
                long[] jArr = w0.f2204a;
                this.f16241c = new p0();
                this.f16242d = new com.moengage.firebase.a(3);
                break;
            case 4:
                this.b = new WeakHashMap();
                this.f16241c = new WeakHashMap();
                this.f16242d = new WeakHashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x008f A[Catch: JSONException -> 0x009c, Exception -> 0x00bc, TRY_ENTER, TryCatch #5 {JSONException -> 0x009c, blocks: (B:23:0x0087, B:26:0x008f, B:27:0x0092, B:29:0x0098), top: B:69:0x0087, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0098 A[Catch: JSONException -> 0x009c, Exception -> 0x00bc, TRY_LEAVE, TryCatch #5 {JSONException -> 0x009c, blocks: (B:23:0x0087, B:26:0x008f, B:27:0x0092, B:29:0x0098), top: B:69:0x0087, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8 A[Catch: JSONException -> 0x00b5, Exception -> 0x00bc, TRY_ENTER, TryCatch #1 {JSONException -> 0x00b5, blocks: (B:33:0x00a0, B:36:0x00a8, B:37:0x00ab, B:39:0x00b1), top: B:62:0x00a0, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1 A[Catch: JSONException -> 0x00b5, Exception -> 0x00bc, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00b5, blocks: (B:33:0x00a0, B:36:0x00a8, B:37:0x00ab, B:39:0x00b1), top: B:62:0x00a0, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Context context, String str, y yVar) {
        c cVarC;
        Uri uri;
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(LoggingConstants.THREE_DS_EVENT, "DEFERRED_APP_LINK");
            x.z0(jSONObject3, com.facebook.appevents.c.v(context), com.google.android.play.core.appupdate.b.W(context), k.e(context), context);
            x.A0(k.a(), jSONObject3);
            jSONObject3.put("application_package_name", context.getPackageName());
            String strConcat = str.concat("/activities");
            try {
                String str2 = p.f16375j;
                JSONObject jSONObject4 = com.moengage.pushbase.a.M(null, strConcat, jSONObject3, null).c().b;
                if (jSONObject4 != null) {
                    String strOptString = jSONObject4.optString("applink_args");
                    long jOptLong = jSONObject4.optLong("click_time", -1L);
                    String strOptString2 = jSONObject4.optString("applink_class");
                    String strOptString3 = jSONObject4.optString("applink_url");
                    if (TextUtils.isEmpty(strOptString)) {
                        cVarC = null;
                    } else {
                        cVarC = c(strOptString);
                        if (cVarC != null) {
                            if (jOptLong != -1) {
                                try {
                                    try {
                                        JSONObject jSONObject5 = (JSONObject) cVarC.f16241c;
                                        if (jSONObject5 != null) {
                                            jSONObject5.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                        }
                                        Bundle bundle3 = (Bundle) cVarC.f16242d;
                                        if (bundle3 != null) {
                                            bundle3.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                            if (strOptString2 != null) {
                                                try {
                                                    jSONObject = (JSONObject) cVarC.f16241c;
                                                    if (jSONObject != null) {
                                                        jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                    }
                                                    bundle = (Bundle) cVarC.f16242d;
                                                    if (bundle != null) {
                                                        bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                        if (strOptString3 != null) {
                                                            try {
                                                                jSONObject2 = (JSONObject) cVarC.f16241c;
                                                                if (jSONObject2 != null) {
                                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                                }
                                                                bundle2 = (Bundle) cVarC.f16242d;
                                                                if (bundle2 != null) {
                                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                                }
                                                            } catch (JSONException unused) {
                                                                k kVar = k.f16347a;
                                                            }
                                                        }
                                                    } else if (strOptString3 != null) {
                                                        jSONObject2 = (JSONObject) cVarC.f16241c;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                        bundle2 = (Bundle) cVarC.f16242d;
                                                        if (bundle2 != null) {
                                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                    }
                                                } catch (JSONException unused2) {
                                                    k kVar2 = k.f16347a;
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = (JSONObject) cVarC.f16241c;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = (Bundle) cVarC.f16242d;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } else if (strOptString2 != null) {
                                            jSONObject = (JSONObject) cVarC.f16241c;
                                            if (jSONObject != null) {
                                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                            }
                                            bundle = (Bundle) cVarC.f16242d;
                                            if (bundle != null) {
                                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                if (strOptString3 != null) {
                                                    jSONObject2 = (JSONObject) cVarC.f16241c;
                                                    if (jSONObject2 != null) {
                                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                    }
                                                    bundle2 = (Bundle) cVarC.f16242d;
                                                    if (bundle2 != null) {
                                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = (JSONObject) cVarC.f16241c;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = (Bundle) cVarC.f16242d;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } else if (strOptString3 != null) {
                                            jSONObject2 = (JSONObject) cVarC.f16241c;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                            bundle2 = (Bundle) cVarC.f16242d;
                                            if (bundle2 != null) {
                                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                        }
                                    } catch (JSONException unused3) {
                                        k kVar3 = k.f16347a;
                                    }
                                } catch (Exception unused4) {
                                    k kVar4 = k.f16347a;
                                }
                            } else if (strOptString2 != null) {
                                jSONObject = (JSONObject) cVarC.f16241c;
                                if (jSONObject != null) {
                                    jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                                bundle = (Bundle) cVarC.f16242d;
                                if (bundle != null) {
                                    bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                    if (strOptString3 != null) {
                                        jSONObject2 = (JSONObject) cVarC.f16241c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = (Bundle) cVarC.f16242d;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = (JSONObject) cVarC.f16241c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = (Bundle) cVarC.f16242d;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = (JSONObject) cVarC.f16241c;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                bundle2 = (Bundle) cVarC.f16242d;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            }
                        }
                    }
                } else {
                    cVarC = null;
                }
            } catch (Exception unused5) {
                cVarC = null;
            }
            LoginActivityV2 loginActivityV2 = (LoginActivityV2) yVar.b;
            if (cVarC == null || (uri = (Uri) cVarC.b) == null) {
                return;
            }
            io.reactivex.processors.a aVar = loginActivityV2.H;
            if (aVar == null) {
                Intrinsics.l("deeplinkProcessor");
                throw null;
            }
            String string = uri.toString();
            string.getClass();
            aVar.t(new in.swiggy.android.apputils.deeplink.a(string, DeeplinkSource.DEEPLINK_ACTIVITY));
            ((in.swiggy.android.analytics.interfaces.a) loginActivityV2.n.get()).d(((in.swiggy.android.analytics.interfaces.a) loginActivityV2.n.get()).t("appsflyer", "appsflyer_meta_deeplink_success", uri.toString(), 0));
        } catch (JSONException e2) {
            throw new FacebookException("An error occurred while preparing deferred app link", e2);
        }
    }

    public static c c(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(LoggingConstants.VERSION_KEY);
            if (!jSONObject.getJSONObject("bridge_args").getString(FirebaseAnalytics.Param.METHOD).equals("applink") || !string.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                return null;
            }
            c cVar = new c(0);
            JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
            cVar.f16241c = jSONObject2;
            boolean zHas = jSONObject2.has("ref");
            JSONObject jSONObject3 = (JSONObject) cVar.f16241c;
            if (zHas) {
                jSONObject3.getString("ref");
            } else if (jSONObject3.has("referer_data")) {
                JSONObject jSONObject4 = ((JSONObject) cVar.f16241c).getJSONObject("referer_data");
                if (jSONObject4.has("fb_ref")) {
                    jSONObject4.getString("fb_ref");
                }
            }
            if (((JSONObject) cVar.f16241c).has("target_url")) {
                Uri uri = Uri.parse(((JSONObject) cVar.f16241c).getString("target_url"));
                cVar.b = uri;
                e(uri);
            }
            if (((JSONObject) cVar.f16241c).has("extras")) {
                JSONObject jSONObject5 = ((JSONObject) cVar.f16241c).getJSONObject("extras");
                if (jSONObject5.has("deeplink_context")) {
                    JSONObject jSONObject6 = jSONObject5.getJSONObject("deeplink_context");
                    if (jSONObject6.has("promo_code")) {
                        jSONObject6.getString("promo_code");
                    }
                }
            }
            cVar.f16242d = k((JSONObject) cVar.f16241c);
            return cVar;
        } catch (FacebookException unused) {
            k kVar = k.f16347a;
            return null;
        } catch (JSONException unused2) {
            k kVar2 = k.f16347a;
            return null;
        }
    }

    public static void e(Uri uri) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class) || uri == null) {
            return;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return;
            }
            try {
                new JSONObject(queryParameter);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
        }
    }

    public static Bundle k(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, k((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i2 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i2 < jSONArray.length()) {
                            bundleArr[i2] = k(jSONArray.getJSONObject(i2));
                            i2++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new FacebookException("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i2 < jSONArray.length()) {
                            strArr[i2] = jSONArray.get(i2).toString();
                            i2++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    public boolean b() {
        synchronized (this) {
            if (((AtomicBoolean) this.f16242d).get()) {
                return false;
            }
            ((AtomicInteger) this.f16241c).incrementAndGet();
            return true;
        }
    }

    public g d() {
        Throwable th;
        Cursor cursor;
        try {
            Cursor cursorB = ((com.moengage.core.internal.storage.database.g) this.b).b("KEY_VALUE_STORE", new l(com.moengage.core.internal.storage.database.contract.b.f24585c, new androidx.work.impl.model.e(12, "key = ? ", new String[]{"remote_configuration"}), null, 0, 60));
            if (cursorB != null) {
                try {
                    if (cursorB.moveToFirst()) {
                        g gVarN = ((j) this.f16242d).n(cursorB);
                        cursorB.close();
                        return gVarN;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorB;
                    try {
                        com.moengage.core.internal.logger.g.a(((t) this.f16241c).a(), 1, th, null, new d(this, 10), 4);
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                    }
                }
            }
            if (cursorB != null) {
                cursorB.close();
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        return null;
    }

    public long f() {
        return ((com.moengage.core.internal.model.database.a) this.f16241c).f24296a.getLong("last_message_sync");
    }

    public void g(String str) {
        try {
            j jVar = (j) this.f16242d;
            String string = str.toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            string.getClass();
            jVar.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put(PayU3DS2Constants.KEY, "remote_configuration");
            com.facebook.appevents.cloudbridge.c.l(jVar.f24523a, jVar.b, string);
            contentValues.put("value", string);
            contentValues.put("timestamp", Long.valueOf(jCurrentTimeMillis));
            ((com.moengage.core.internal.storage.database.g) this.b).a("KEY_VALUE_STORE", contentValues);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(((t) this.f16241c).a(), 1, th, null, new d(this, 12), 4);
        }
    }

    @Override // com.bumptech.glide.load.resource.transcode.a
    public c0 h(c0 c0Var, com.bumptech.glide.load.g gVar) {
        Drawable drawable = (Drawable) c0Var.get();
        if (drawable instanceof BitmapDrawable) {
            return ((androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p) this.f16241c).h(com.bumptech.glide.load.resource.bitmap.d.e(((BitmapDrawable) drawable).getBitmap(), (com.bumptech.glide.load.engine.bitmap_recycle.b) this.b), gVar);
        }
        if (drawable instanceof com.bumptech.glide.load.resource.gif.b) {
            return ((com.bumptech.glide.load.resource.transcode.d) this.f16242d).h(c0Var, gVar);
        }
        return null;
    }

    public boolean i(int i2, androidx.constraintlayout.core.widgets.e eVar, androidx.constraintlayout.core.widgets.analyzer.c cVar) {
        androidx.constraintlayout.core.widgets.analyzer.b bVar = (androidx.constraintlayout.core.widgets.analyzer.b) this.f16241c;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
        int[] iArr = eVar.u;
        bVar.f9100a = constraintWidget$DimensionBehaviourArr[0];
        bVar.b = constraintWidget$DimensionBehaviourArr[1];
        bVar.f9101c = eVar.s();
        bVar.f9102d = eVar.m();
        bVar.f9107i = false;
        bVar.f9108j = i2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f9100a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z2 = bVar.b == constraintWidget$DimensionBehaviour2;
        boolean z3 = z && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z4 = z2 && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z3 && iArr[0] == 4) {
            bVar.f9100a = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (z4 && iArr[1] == 4) {
            bVar.b = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        cVar.b(eVar, bVar);
        eVar.S(bVar.f9103e);
        eVar.N(bVar.f9104f);
        eVar.F = bVar.f9106h;
        eVar.K(bVar.f9105g);
        bVar.f9108j = 0;
        return bVar.f9107i;
    }

    public void j(f fVar, int i2, int i3, int i4) {
        fVar.getClass();
        int i5 = fVar.d0;
        int i6 = fVar.e0;
        fVar.d0 = 0;
        fVar.e0 = 0;
        fVar.S(i3);
        fVar.N(i4);
        if (i5 < 0) {
            fVar.d0 = 0;
        } else {
            fVar.d0 = i5;
        }
        if (i6 < 0) {
            fVar.e0 = 0;
        } else {
            fVar.e0 = i6;
        }
        f fVar2 = (f) this.f16242d;
        fVar2.x0 = i2;
        fVar2.Z();
    }

    public void l() {
        synchronized (this) {
            ((AtomicInteger) this.f16241c).decrementAndGet();
            if (((AtomicInteger) this.f16241c).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public void m() {
        p0 p0Var = (p0) this.b;
        String str = (String) this.f16241c;
        List list = (List) p0Var.k(str);
        if (list != null) {
            list.remove((Function0) this.f16242d);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        p0Var.m(str, list);
    }

    public void n(g gVar) {
        try {
            ContentValues contentValuesI = ((j) this.f16242d).i(gVar);
            com.moengage.core.internal.storage.database.g gVar2 = (com.moengage.core.internal.storage.database.g) this.b;
            String[] strArr = {gVar.b};
            v vVar = gVar2.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                if (writableDatabase == null) {
                    writableDatabase.update("KEY_VALUE_STORE", contentValuesI, "key = ? ", strArr);
                } else {
                    SQLiteInstrumentation.update(writableDatabase, "KEY_VALUE_STORE", contentValuesI, "key = ? ", strArr);
                }
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(((t) this.f16241c).a(), 1, th2, null, new com.moengage.core.internal.repository.local.d(this, 8), 4);
        }
    }

    public void o(f fVar) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        int size = fVar.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) fVar.u0.get(i2);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                arrayList.add(eVar);
            }
        }
        fVar.w0.b = true;
    }

    public String toString() {
        switch (this.f16240a) {
            case 7:
                String str = (String) this.f16242d;
                String str2 = (String) this.f16241c;
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.b;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb.append(" action=");
                    sb.append(str2);
                }
                if (str != null) {
                    sb.append(" mimetype=");
                    sb.append(str);
                }
                sb.append(" }");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.play.core.appupdate.internal.c
    public Object zza() {
        return new com.google.android.play.core.appupdate.e((com.google.android.play.core.appupdate.j) ((com.google.android.play.core.appupdate.internal.c) this.b).zza(), (com.google.android.play.core.appupdate.c) ((com.google.android.play.core.appupdate.internal.c) this.f16241c).zza(), ((androidx.compose.ui.text.font.a) ((v) this.f16242d).b).f8412a);
    }

    public c(in.swiggy.android.nux.onboarding.services.c cVar, in.swiggy.android.nux.onboarding.services.interfaces.a aVar, LifecycleOwner lifecycleOwner, LiveData liveData) {
        this.f16240a = 18;
        cVar.getClass();
        aVar.getClass();
        lifecycleOwner.getClass();
        liveData.getClass();
        this.b = cVar;
        this.f16241c = aVar;
        this.f16242d = lifecycleOwner;
        liveData.observe(lifecycleOwner, new m(new androidx.compose.foundation.w(this, 24)));
    }

    public c(a2 a2Var) {
        this.f16240a = 1;
        this.b = new AtomicInt(0);
        this.f16241c = new androidx.compose.runtime.internal.b();
        this.f16242d = new androidx.compose.animation.core.d(3, this, a2Var);
    }

    public c(Context context, com.moengage.core.internal.model.database.a aVar, t tVar) {
        this.f16240a = 16;
        tVar.getClass();
        this.b = context;
        this.f16241c = aVar;
        this.f16242d = tVar;
    }

    public c(Context context, com.moengage.core.internal.storage.database.g gVar, t tVar) {
        this.f16240a = 15;
        context.getClass();
        tVar.getClass();
        this.b = gVar;
        this.f16241c = tVar;
        this.f16242d = new j(context, tVar, 0);
    }

    public c(Function0 function0) {
        this.f16240a = 8;
        this.b = function0;
        this.f16241c = new AtomicInteger(0);
        this.f16242d = new AtomicBoolean(false);
    }

    public /* synthetic */ c(int i2, Object obj, Object obj2, Object obj3) {
        this.f16240a = i2;
        this.b = obj;
        this.f16241c = obj2;
        this.f16242d = obj3;
    }

    public c(f fVar) {
        this.f16240a = 5;
        this.b = new ArrayList();
        this.f16241c = new androidx.constraintlayout.core.widgets.analyzer.b();
        this.f16242d = fVar;
    }

    public c(q qVar, h hVar, com.bumptech.glide.load.engine.v vVar) {
        this.f16240a = 10;
        this.f16242d = qVar;
        this.f16241c = hVar;
        this.b = vVar;
    }
}
