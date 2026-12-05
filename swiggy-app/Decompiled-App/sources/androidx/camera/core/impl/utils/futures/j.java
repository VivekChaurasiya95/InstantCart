package androidx.camera.core.impl.utils.futures;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.loader.content.ModernAsyncTask$Status;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.ads.internal.client.d2;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.x0;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.common.api.internal.zabs;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.t;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.a1;
import com.google.android.gms.measurement.internal.c3;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.q0;
import com.google.android.gms.measurement.internal.q1;
import com.google.android.gms.measurement.internal.r2;
import com.google.android.gms.measurement.internal.t2;
import com.google.android.gms.measurement.internal.u0;
import com.google.android.gms.measurement.internal.u2;
import com.google.android.gms.measurement.internal.x1;
import com.google.android.play.core.splitinstall.p;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.blpathways.view.AdaptiveBlPathwaysTabRow;
import in.swiggy.android.blpathways.view.s;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1591a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1592c;

    public j(com.facebook.internal.b bVar, zzbz zzbzVar, com.facebook.internal.b bVar2) {
        this.f1591a = 11;
        this.b = zzbzVar;
        this.f1592c = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.camera.core.impl.utils.futures.b] */
    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        int i2 = 1;
        try {
            switch (this.f1591a) {
                case 0:
                    c cVar = (c) this.f1592c;
                    try {
                        cVar.onSuccess(k.a((Future) this.b));
                        return;
                    } catch (Error e2) {
                        e = e2;
                        cVar.onFailure(e);
                        return;
                    } catch (RuntimeException e3) {
                        e = e3;
                        cVar.onFailure(e);
                        return;
                    } catch (ExecutionException e4) {
                        Throwable cause = e4.getCause();
                        if (cause == null) {
                            cVar.onFailure(e4);
                            return;
                        } else {
                            cVar.onFailure(cause);
                            return;
                        }
                    }
                case 1:
                    try {
                        b bVar = (b) this.f1592c;
                        Object objB = k.b((com.google.common.util.concurrent.j) this.b);
                        androidx.concurrent.futures.j jVar = bVar.b;
                        if (jVar != null) {
                            jVar.b(objB);
                        }
                        break;
                    } catch (CancellationException unused) {
                        ((b) this.f1592c).cancel(false);
                    } catch (ExecutionException e5) {
                        b bVar2 = (b) this.f1592c;
                        Throwable cause2 = e5.getCause();
                        androidx.concurrent.futures.j jVar2 = bVar2.b;
                        if (jVar2 != null) {
                            jVar2.d(cause2);
                        }
                    }
                    return;
                case 2:
                    ((Application) this.b).unregisterActivityLifecycleCallbacks((androidx.core.app.e) this.f1592c);
                    return;
                case 3:
                    i.c cVar2 = (i.c) this.b;
                    Typeface typeface = (Typeface) this.f1592c;
                    in.swiggy.android.feature.logout.a aVar = (in.swiggy.android.feature.logout.a) cVar2.b;
                    if (aVar != null) {
                        aVar.P(typeface);
                        return;
                    }
                    return;
                case 4:
                    androidx.loader.content.a aVar2 = (androidx.loader.content.a) this.f1592c;
                    Object obj = this.b;
                    boolean z = aVar2.f10892c.get();
                    com.google.android.gms.auth.api.signin.internal.c cVar3 = aVar2.f10894e;
                    if (z) {
                        if (cVar3.f20515h == aVar2) {
                            SystemClock.uptimeMillis();
                            cVar3.f20515h = null;
                            cVar3.b();
                        }
                    } else if (cVar3.f20514g != aVar2) {
                        if (cVar3.f20515h == aVar2) {
                            SystemClock.uptimeMillis();
                            cVar3.f20515h = null;
                            cVar3.b();
                        }
                    } else if (!cVar3.f20510c) {
                        SystemClock.uptimeMillis();
                        cVar3.f20514g = null;
                        androidx.loader.app.b bVar3 = cVar3.f20509a;
                        if (bVar3 != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                bVar3.setValue(obj);
                            } else {
                                bVar3.postValue(obj);
                            }
                        }
                    }
                    aVar2.b = ModernAsyncTask$Status.FINISHED;
                    return;
                case 5:
                    synchronized (((androidx.work.impl.utils.i) this.f1592c).f12759c) {
                        try {
                            Object objMo2apply = ((androidx.work.impl.utils.i) this.f1592c).f12760d.mo2apply(this.b);
                            androidx.work.impl.utils.i iVar = (androidx.work.impl.utils.i) this.f1592c;
                            Object obj2 = iVar.f12758a;
                            if (obj2 == null && objMo2apply != null) {
                                iVar.f12758a = objMo2apply;
                                iVar.f12761e.postValue(objMo2apply);
                            } else if (obj2 != null && !obj2.equals(objMo2apply)) {
                                androidx.work.impl.utils.i iVar2 = (androidx.work.impl.utils.i) this.f1592c;
                                iVar2.f12758a = objMo2apply;
                                iVar2.f12761e.postValue(objMo2apply);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                case 6:
                    ((com.google.android.gms.ads.j) ((b2) this.b).f20071m).addView((View) com.google.android.gms.dynamic.b.k((com.google.android.gms.dynamic.a) this.f1592c));
                    return;
                case 7:
                    d2 d2Var = (d2) this.b;
                    Context context = (Context) this.f1592c;
                    synchronized (d2Var.f20079e) {
                        d2Var.b(context);
                        break;
                    }
                    return;
                case 8:
                    com.google.android.gms.ads.j jVar3 = (com.google.android.gms.ads.j) this.b;
                    try {
                        jVar3.f20226a.f(((com.google.android.gms.ads.f) this.f1592c).f20023a);
                        return;
                    } catch (IllegalStateException e6) {
                        zzbui.zza(jVar3.getContext()).zzh(e6, "BaseAdView.loadAd");
                        return;
                    }
                case 9:
                    o oVar = (o) this.b;
                    com.google.android.gms.common.api.internal.n nVar = (com.google.android.gms.common.api.internal.n) this.f1592c;
                    synchronized (o.f20650d) {
                        Object obj3 = oVar.b;
                        if (obj3 == null) {
                            nVar.onNotifyListenerFailed();
                        } else {
                            try {
                                nVar.notifyListener(obj3);
                            } catch (RuntimeException e7) {
                                nVar.onNotifyListenerFailed();
                                throw e7;
                            }
                        }
                        break;
                    }
                    return;
                case 10:
                    z zVar = (z) this.f1592c;
                    if (zVar.b) {
                        x0 x0Var = (x0) this.b;
                        ConnectionResult connectionResult = x0Var.b;
                        if (connectionResult.a()) {
                            com.google.android.gms.common.api.internal.l lVar = zVar.f20643a;
                            Activity activityA = zVar.a();
                            PendingIntent pendingIntent = connectionResult.f20567c;
                            c0.i(pendingIntent);
                            int i3 = x0Var.f20676a;
                            int i4 = GoogleApiActivity.b;
                            Intent intent = new Intent(activityA, (Class<?>) GoogleApiActivity.class);
                            intent.putExtra("pending_intent", pendingIntent);
                            intent.putExtra("failing_client_id", i3);
                            intent.putExtra("notify_manager", false);
                            lVar.startActivityForResult(intent, 1);
                            return;
                        }
                        Activity activityA2 = zVar.a();
                        int i5 = connectionResult.b;
                        com.google.android.gms.common.c cVar4 = zVar.f20680e;
                        if (cVar4.b(activityA2, i5, null) != null) {
                            cVar4.h(zVar.a(), zVar.f20643a, connectionResult.b, zVar);
                            return;
                        }
                        if (connectionResult.b != 18) {
                            int i6 = x0Var.f20676a;
                            zVar.f20678c.set(null);
                            zVar.f20682g.j(connectionResult, i6);
                            return;
                        }
                        Activity activityA3 = zVar.a();
                        ProgressBar progressBar = new ProgressBar(activityA3, null, R.attr.progressBarStyleLarge);
                        progressBar.setIndeterminate(true);
                        progressBar.setVisibility(0);
                        AlertDialog.Builder builder = new AlertDialog.Builder(activityA3);
                        builder.setView(progressBar);
                        builder.setMessage(t.c(activityA3, 18));
                        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                        AlertDialog alertDialogCreate = builder.create();
                        com.google.android.gms.common.c.j(activityA3, alertDialogCreate, "GooglePlayServicesUpdatingDialog", zVar);
                        Context applicationContext = zVar.a().getApplicationContext();
                        com.google.net.cronet.okhttptransport.b bVar4 = new com.google.net.cronet.okhttptransport.b();
                        bVar4.f23455a = alertDialogCreate;
                        bVar4.b = this;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme(Constants.PACKAGE_DIR_NAME);
                        zabs zabsVar = new zabs(bVar4);
                        androidx.compose.ui.graphics.b.n(applicationContext, zabsVar, intentFilter, 2);
                        zabsVar.f20685a = applicationContext;
                        if (com.google.android.gms.common.e.c(applicationContext)) {
                            return;
                        }
                        bVar4.G();
                        zabsVar.a();
                        return;
                    }
                    return;
                case 11:
                    com.facebook.internal.b bVar5 = (com.facebook.internal.b) this.f1592c;
                    u0 u0Var = (u0) bVar5.f16266c;
                    String str = (String) bVar5.b;
                    zzbz zzbzVar = (zzbz) this.b;
                    f1 f1Var = u0Var.b;
                    a1 a1Var = f1Var.f21419j;
                    h0 h0Var = f1Var.f21418i;
                    f1.d(a1Var);
                    a1Var.v();
                    Bundle bundle = new Bundle();
                    bundle.putString(com.payu.otpparser.Constants.PACKAGE_NAME, str);
                    try {
                        if (zzbzVar.zza(bundle) == null) {
                            f1.d(h0Var);
                            h0Var.f21443g.b("Install Referrer Service returned a null response");
                        }
                        break;
                    } catch (Exception e8) {
                        f1.d(h0Var);
                        h0Var.f21443g.c("Exception occurred while retrieving the Install Referrer", e8.getMessage());
                    }
                    a1 a1Var2 = f1Var.f21419j;
                    f1.d(a1Var2);
                    a1Var2.v();
                    throw new IllegalStateException("Unexpected call on client side");
                case 12:
                    u2 u2VarM = ((AppMeasurementDynamiteService) this.f1592c).f21316a.m();
                    zzdl zzdlVar = (zzdl) this.b;
                    u2VarM.v();
                    u2VarM.z();
                    u2VarM.E(new androidx.core.provider.j(u2VarM, u2VarM.O(false), zzdlVar, false, 11));
                    return;
                case 13:
                    ((x1) this.f1592c).K((Boolean) this.b, true);
                    return;
                case 14:
                    x1 x1Var = (x1) this.f1592c;
                    f1 f1Var2 = (f1) x1Var.b;
                    q0 q0VarT = x1Var.t();
                    com.google.android.gms.measurement.internal.o oVar2 = (com.google.android.gms.measurement.internal.o) this.b;
                    q0VarT.v();
                    q0VarT.v();
                    com.google.android.gms.measurement.internal.o oVarB = com.google.android.gms.measurement.internal.o.b(q0VarT.E().getString("dma_consent_settings", null));
                    int i7 = oVar2.f21539a;
                    if (!q1.h(i7, oVarB.f21539a)) {
                        x1Var.zzj().f21449m.c("Lower precedence consent source ignored, proposed source", Integer.valueOf(i7));
                        return;
                    }
                    SharedPreferences.Editor editorEdit = q0VarT.E().edit();
                    editorEdit.putString("dma_consent_settings", oVar2.b);
                    editorEdit.apply();
                    x1Var.zzj().o.c("Setting DMA consent(FE)", oVar2);
                    u2 u2VarM2 = f1Var2.m();
                    u2VarM2.v();
                    u2VarM2.z();
                    if (u2VarM2.L() && u2VarM2.u().A0() < 241200) {
                        f1Var2.m().G(false);
                        return;
                    }
                    u2 u2VarM3 = f1Var2.m();
                    u2VarM3.v();
                    u2VarM3.z();
                    t2 t2Var = new t2(i2);
                    t2Var.b = u2VarM3;
                    u2VarM3.E(t2Var);
                    return;
                case 15:
                    u2 u2Var = (u2) this.f1592c;
                    com.google.android.gms.measurement.internal.c0 c0Var = u2Var.f21653e;
                    if (c0Var == null) {
                        u2Var.zzj().f21443g.b("Failed to send current screen to service");
                        return;
                    }
                    try {
                        r2 r2Var = (r2) this.b;
                        if (r2Var == null) {
                            c0Var.n(0L, null, null, ((f1) u2Var.b).f21411a.getPackageName());
                        } else {
                            c0Var.n(r2Var.f21604c, r2Var.f21603a, r2Var.b, ((f1) u2Var.b).f21411a.getPackageName());
                        }
                        u2Var.N();
                        return;
                    } catch (RemoteException e9) {
                        u2Var.zzj().f21443g.c("Failed to send current screen to the service", e9);
                        return;
                    }
                case 16:
                    u2 u2Var2 = ((c3) this.f1592c).f21365c;
                    ComponentName componentName = (ComponentName) this.b;
                    u2Var2.v();
                    if (u2Var2.f21653e != null) {
                        u2Var2.f21653e = null;
                        u2Var2.zzj().o.c("Disconnected from device MeasurementService", componentName);
                        u2Var2.v();
                        u2Var2.H();
                        return;
                    }
                    return;
                case 17:
                    synchronized (((c3) this.f1592c)) {
                        try {
                            ((c3) this.f1592c).f21364a = false;
                            if (!((c3) this.f1592c).f21365c.J()) {
                                ((c3) this.f1592c).f21365c.zzj().n.b("Connected to remote service");
                                u2 u2Var3 = ((c3) this.f1592c).f21365c;
                                com.google.android.gms.measurement.internal.c0 c0Var2 = (com.google.android.gms.measurement.internal.c0) this.b;
                                u2Var3.v();
                                c0.i(c0Var2);
                                u2Var3.f21653e = c0Var2;
                                u2Var3.N();
                                u2Var3.M();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                case 18:
                    Context context2 = (Context) this.b;
                    com.google.android.gms.tasks.i iVar3 = (com.google.android.gms.tasks.i) this.f1592c;
                    try {
                        com.google.android.gms.net.a.b(context2);
                        iVar3.b(null);
                        return;
                    } catch (Exception e10) {
                        iVar3.a(e10);
                        return;
                    }
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    ((EditText) this.b).removeTextChangedListener(((com.google.android.material.textfield.g) ((com.google.android.material.textfield.c) this.f1592c).b).f22485d);
                    return;
                case 20:
                    ((AutoCompleteTextView) this.b).removeTextChangedListener(((com.google.android.material.textfield.n) ((com.google.android.material.textfield.c) this.f1592c).b).f22495d);
                    return;
                case 21:
                    try {
                        ((com.google.android.play.core.splitcompat.a) this.f1592c).a((HashSet) this.b);
                        return;
                    } catch (Exception e11) {
                        LogInstrumentation.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e11);
                        return;
                    }
                case 22:
                    p pVar = ((com.google.android.play.core.splitinstall.c) this.f1592c).b;
                    in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar4 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.b;
                    ArrayList arrayList = (ArrayList) jVar4.b;
                    ArrayList arrayListE = com.google.android.play.core.splitinstall.c.e((ArrayList) jVar4.f69783c);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("session_id", 0);
                    bundle2.putInt("status", 5);
                    bundle2.putInt("error_code", 0);
                    if (!arrayList.isEmpty()) {
                        bundle2.putStringArrayList("module_names", new ArrayList<>(arrayList));
                    }
                    if (!arrayListE.isEmpty()) {
                        bundle2.putStringArrayList("languages", new ArrayList<>(arrayListE));
                    }
                    bundle2.putLong("total_bytes_to_download", 0L);
                    bundle2.putLong("bytes_downloaded", 0L);
                    pVar.c(com.google.android.play.core.splitinstall.b.d(bundle2));
                    return;
                case 23:
                    com.moengage.firebase.internal.observer.c.c((com.moengage.firebase.internal.observer.c) this.b, (com.moengage.core.internal.notifier.action.a) this.f1592c);
                    return;
                case 24:
                    com.moengage.campaigns.core.internal.observers.j jVar5 = (com.moengage.campaigns.core.internal.observers.j) this.b;
                    com.moengage.core.internal.model.t tVar = jVar5.f23896c;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.observers.e(jVar5, 0), 7);
                        Boolean boolA = ((com.moengage.core.internal.notifier.action.a) this.f1592c).b.a();
                        boolean zBooleanValue = boolA != null ? boolA.booleanValue() : false;
                        com.google.android.play.core.integrity.d dVar = com.moengage.pushamp.internal.g.f24635a;
                        com.moengage.pushamp.internal.g.a(tVar).b(jVar5.b, zBooleanValue);
                        return;
                    } catch (Throwable th3) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th3, null, new com.moengage.pushamp.internal.observers.e(jVar5, 1), 4);
                        return;
                    }
                case 25:
                    com.swiggy.lynx.model.request.c cVar5 = (com.swiggy.lynx.model.request.c) this.f1592c;
                    SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) this.b;
                    if (swiggyLynxWebView.getUrl() == null) {
                        String str2 = cVar5.b;
                        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str2, 1006, null, aVar3, aVar3.serializer());
                        return;
                    }
                    String strA = k.a.A(swiggyLynxWebView.getUrl());
                    ArrayList arrayList2 = swiggyLynxWebView.f27015d;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : arrayList2) {
                        if (x.p(strA, (String) obj4, false)) {
                            arrayList3.add(obj4);
                        }
                    }
                    if (arrayList3.isEmpty() || strA.equals("invalid")) {
                        String str3 = cVar5.b;
                        com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str3, RibbonData.CONTENT_MODE_IMAGE, null, aVar4, aVar4.serializer());
                        return;
                    }
                    String str4 = cVar5.f26937a.f27007a;
                    com.swiggy.lynx.plugin.core.f.f26974a.getClass();
                    boolean zE = Intrinsics.e(str4, com.swiggy.lynx.plugin.core.d.f26965i.f27007a);
                    LinkedHashMap linkedHashMap = swiggyLynxWebView.f27014c;
                    if (!zE) {
                        com.swiggy.lynx.plugin.a aVar5 = (com.swiggy.lynx.plugin.a) linkedHashMap.get(cVar5.f26937a);
                        if (aVar5 != null) {
                            aVar5.a(cVar5, swiggyLynxWebView, swiggyLynxWebView.getViewUpdateHandler());
                            return;
                        }
                        return;
                    }
                    Set setKeySet = linkedHashMap.keySet();
                    setKeySet.getClass();
                    Set set = setKeySet;
                    ArrayList arrayList4 = new ArrayList(b0.q(set, 10));
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((com.swiggy.lynx.plugin.d) it.next()).f27007a);
                    }
                    com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, cVar5.b, null, new com.swiggy.lynx.plugin.core.getsupportednbtypes.c(CollectionsKt.E0(arrayList4)), com.swiggy.lynx.plugin.core.getsupportednbtypes.c.Companion.serializer(), 6);
                    return;
                case 26:
                    Context context3 = (Context) this.b;
                    Toast toastMakeText = Toast.makeText(context3, (String) this.f1592c, 1);
                    View view = toastMakeText.getView();
                    if (view != null) {
                        view.setBackgroundColor(context3.getResources().getColor(com.wibmo.threeds2.sdk.b.color_for_toast));
                        view.setPadding(com.wibmo.threeds2.sdk.ui.t.a(context3, 12), com.wibmo.threeds2.sdk.ui.t.a(context3, 6), com.wibmo.threeds2.sdk.ui.t.a(context3, 12), com.wibmo.threeds2.sdk.ui.t.a(context3, 6));
                    }
                    toastMakeText.show();
                    return;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    in.swiggy.android.blpathways.view.n nVar2 = ((AdaptiveBlPathwaysTabRow) this.f1592c).f30656h;
                    if (nVar2 == null || (num = nVar2.f30717c) == null) {
                        return;
                    }
                    int iIntValue = num.intValue();
                    s sVar = nVar2.b;
                    if (sVar == null) {
                        return;
                    }
                    ValueAnimator valueAnimator = nVar2.f30718d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    nVar2.f30718d = null;
                    nVar2.f30721g = false;
                    int i8 = sVar.i(iIntValue);
                    if (i8 != 0) {
                        sVar.c(i8, nVar2.f30722h, nVar2.f30723i);
                    }
                    nVar2.d(iIntValue, 10);
                    return;
                case 28:
                    View view2 = (View) this.f1592c;
                    view2.setVisibility(0);
                    view2.animate().alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(400L).setInterpolator(in.swiggy.android.doutils.a.f47359a).withEndAction(new com.google.android.material.snackbar.g(view2, 7)).start();
                    return;
                default:
                    RecyclerView recyclerView = (RecyclerView) this.f1592c;
                    in.swiggy.android.imPdp.i.a(recyclerView);
                    if (recyclerView.getChildCount() == 0) {
                        recyclerView.post(new com.google.android.material.snackbar.g(recyclerView, 11));
                        return;
                    }
                    return;
            }
        } finally {
            ((b) this.f1592c).f1581g = null;
        }
        ((b) this.f1592c).f1581g = null;
    }

    public String toString() {
        switch (this.f1591a) {
            case 0:
                return j.class.getSimpleName() + "," + ((c) this.f1592c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, boolean z, int i2) {
        this.f1591a = i2;
        this.f1592c = obj;
        this.b = obj2;
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f1591a = i2;
        this.b = obj;
        this.f1592c = obj2;
    }
}
