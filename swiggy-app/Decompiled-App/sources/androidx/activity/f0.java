package androidx.activity;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.View;
import androidx.core.view.h2;
import androidx.core.view.k2;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.sessions.EventGDTLogger;
import com.google.firebase.sessions.SessionEvent;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonsui.glide.GlideModuleConfiguration;
import in.swiggy.android.dagger.r9;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Constructor;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements androidx.navigationevent.n, androidx.core.view.x, com.google.android.datatransport.runtime.synchronization.a, Deferred.DeferredHandler, com.google.android.gms.tasks.c, com.google.android.gms.tasks.h, com.google.android.datatransport.e, ObjectConstructor, androidx.core.splashscreen.f, io.reactivex.functions.b, com.bumptech.glide.load.engine.cache.a, com.google.android.gms.tasks.e, com.google.android.gms.tasks.f, io.reactivex.functions.c, in.swiggy.android.categoryTab.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f164a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f0(Object obj, int i2) {
        this.f164a = i2;
        this.b = obj;
    }

    @Override // androidx.navigationevent.n
    public void a() {
        ((i0) this.b).f170a.run();
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws Exception {
        int i2 = this.f164a;
        Object obj2 = this.b;
        switch (i2) {
            case 15:
                ((in.swiggy.android.application.a) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.analytics.newrelic.h) obj2).invoke(obj);
                break;
            case 17:
                ((in.swiggy.android.application.a) obj2).invoke(obj);
                break;
            case 18:
                ((in.swiggy.android.analytics.newrelic.h) obj2).invoke(obj);
                break;
            case 28:
                ((in.swiggy.android.feature.landing.viewmodel.i0) obj2).invoke(obj);
                break;
            default:
                ((in.swiggy.android.analytics.newrelic.h) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.datatransport.e, io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f164a;
        Object obj2 = this.b;
        switch (i2) {
            case 11:
                return ((EventGDTLogger) obj2).encode((SessionEvent) obj);
            case 24:
                obj.getClass();
                return (List) ((r9) obj2).invoke(obj);
            case 25:
                obj.getClass();
                return (List) ((r9) obj2).invoke(obj);
            default:
                obj.getClass();
                return (List) ((in.swiggy.android.feature.landing.viewmodel.i0) obj2).invoke(obj);
        }
    }

    @Override // androidx.core.splashscreen.f
    public boolean b() {
        return ((HomeActivity) this.b).i2;
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public com.bumptech.glide.load.engine.cache.b build() {
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
        int i2 = GlideModuleConfiguration.f32264a;
        return new androidx.work.impl.model.o((Map) ref$ObjectRef.f87429a);
    }

    public com.google.android.datatransport.cct.b c(com.facebook.applinks.c cVar) throws IOException {
        com.google.android.datatransport.cct.c cVar2 = (com.google.android.datatransport.cct.c) this.b;
        URL url = (URL) cVar.b;
        String strC = com.facebook.appevents.internal.e.C("CctTransportBackend");
        if (Log.isLoggable(strC, 4)) {
            LogInstrumentation.i(strC, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar2.f16623g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
        httpURLConnection.setRequestProperty(Constants.Network.USER_AGENT_HEADER, "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) cVar.f16242d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    cVar2.f16618a.encode((com.google.android.datatransport.cct.internal.n) cVar.f16241c, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strC2 = com.facebook.appevents.internal.e.C("CctTransportBackend");
                    if (Log.isLoggable(strC2, 4)) {
                        LogInstrumentation.i(strC2, String.format("Status Code: %d", numValueOf));
                    }
                    com.facebook.appevents.internal.e.m(httpURLConnection.getHeaderField(Constants.Network.CONTENT_TYPE_HEADER), "CctTransportBackend", "Content-Type: %s");
                    com.facebook.appevents.internal.e.m(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new com.google.android.datatransport.cct.b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new com.google.android.datatransport.cct.b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            com.google.android.datatransport.cct.b bVar = new com.google.android.datatransport.cct.b(responseCode, null, com.google.android.datatransport.cct.internal.w.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f16703a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (gZIPInputStream != null) {
                                try {
                                    gZIPInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (EncodingException e2) {
            e = e2;
            com.facebook.appevents.internal.e.p("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new com.google.android.datatransport.cct.b(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, null, 0L);
        } catch (ConnectException e3) {
            e = e3;
            com.facebook.appevents.internal.e.p("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new com.google.android.datatransport.cct.b(500, null, 0L);
        } catch (UnknownHostException e4) {
            e = e4;
            com.facebook.appevents.internal.e.p("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new com.google.android.datatransport.cct.b(500, null, 0L);
        } catch (IOException e5) {
            e = e5;
            com.facebook.appevents.internal.e.p("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new com.google.android.datatransport.cct.b(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, null, 0L);
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        int i2 = this.f164a;
        Object obj = this.b;
        switch (i2) {
            case 12:
                return ConstructorConstructor.lambda$newUnsafeAllocator$19((Class) obj);
            default:
                return ConstructorConstructor.lambda$newDefaultConstructor$9((Constructor) obj);
        }
    }

    public void d() {
        Function2 function2 = (Function2) this.b;
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            androidx.compose.runtime.snapshots.m.f6754h = CollectionsKt.h0(androidx.compose.runtime.snapshots.m.f6754h, function2);
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        int i2 = this.f164a;
        Object obj = this.b;
        switch (i2) {
            case 4:
                com.google.android.datatransport.runtime.scheduling.persistence.j jVar = (com.google.android.datatransport.runtime.scheduling.persistence.j) ((com.google.android.datatransport.cct.internal.t) obj).f16688i;
                SQLiteDatabase sQLiteDatabaseA = jVar.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    sQLiteDatabaseA.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseA.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + jVar.b.e()).execute();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            default:
                com.google.android.datatransport.runtime.scheduling.persistence.j jVar2 = (com.google.android.datatransport.runtime.scheduling.persistence.j) obj;
                jVar2.getClass();
                int i3 = com.google.android.datatransport.runtime.firebase.transport.a.f16728e;
                androidx.work.impl.model.j jVar3 = new androidx.work.impl.model.j();
                jVar3.f12629a = null;
                jVar3.b = new ArrayList();
                jVar3.f12630c = null;
                jVar3.f12631d = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseA2 = jVar2.a();
                sQLiteDatabaseA2.beginTransaction();
                try {
                    com.google.android.datatransport.runtime.firebase.transport.a aVar = (com.google.android.datatransport.runtime.firebase.transport.a) com.google.android.datatransport.runtime.scheduling.persistence.j.u(SQLiteInstrumentation.rawQuery(sQLiteDatabaseA2, "SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new androidx.camera.core.impl.i0(5, jVar2, map, jVar3));
                    sQLiteDatabaseA2.setTransactionSuccessful();
                    return aVar;
                } finally {
                    sQLiteDatabaseA2.endTransaction();
                }
        }
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        int i2 = this.f164a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                androidx.core.view.insets.g gVar = (androidx.core.view.insets.g) obj;
                ArrayList arrayList = gVar.b;
                h2 h2Var = k2Var.f9964a;
                androidx.core.graphics.c cVarB = androidx.core.graphics.c.b(h2Var.g(519), h2Var.g(64));
                androidx.core.graphics.c cVarB2 = androidx.core.graphics.c.b(h2Var.h(519), h2Var.h(64));
                if (!cVarB.equals(gVar.f9951c) || !cVarB2.equals(gVar.f9952d)) {
                    gVar.f9951c = cVarB;
                    gVar.f9952d = cVarB2;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        androidx.core.view.insets.c cVar = (androidx.core.view.insets.c) arrayList.get(size);
                        cVar.f9941c = cVarB;
                        cVar.f9942d = cVarB2;
                        cVar.c();
                    }
                }
                break;
            default:
                View view2 = (View) obj;
                view.getClass();
                h2 h2Var2 = k2Var.f9964a;
                androidx.core.graphics.c cVarG = h2Var2.g(8);
                view.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), Math.max(cVarG.f9753d, com.airbnb.lottie.compose.a.d(cVarG, h2Var2, 2).f9753d));
                break;
        }
        return k2Var;
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        int i2 = this.f164a;
        Object obj = this.b;
        switch (i2) {
            case 6:
                ((CrashlyticsNativeComponentDeferredProxy) obj).lambda$new$0(provider);
                break;
            default:
                RemoteConfigDeferredProxy.lambda$setupListener$0((CrashlyticsRemoteConfigListener) obj, provider);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        in.swiggy.android.config.c cVar = (in.swiggy.android.config.c) this.b;
        in.swiggy.android.commons.utils.w.l("FirebaseConfig", exc);
        dagger.a aVar = cVar.f39044e;
        if (aVar != null) {
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).h("firebase_config_error_event", p0.i(new Pair("firebase_config_error", String.valueOf(exc.getMessage()))));
        } else {
            Intrinsics.l("newrelicePerformanceUtils");
            throw null;
        }
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        int i2 = this.f164a;
        Object obj2 = this.b;
        switch (i2) {
            case 22:
                ((androidx.compose.foundation.w) obj2).invoke(obj);
                break;
            default:
                ((in.swiggy.android.config.a) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        int i2 = this.f164a;
        Object obj = this.b;
        switch (i2) {
            case 8:
                return Boolean.valueOf(((SessionReportingCoordinator) obj).onReportSendComplete(task));
            default:
                return CrashlyticsWorker.lambda$submit$1((Runnable) obj, task);
        }
    }

    @Override // com.google.android.gms.tasks.h
    public Task then(Object obj) {
        return ConfigFetchHandler.lambda$fetchFromBackendAndCacheResponse$4((ConfigFetchHandler.FetchResponse) this.b, (ConfigContainer) obj);
    }
}
