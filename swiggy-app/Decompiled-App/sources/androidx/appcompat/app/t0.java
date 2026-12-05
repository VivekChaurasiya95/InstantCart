package androidx.appcompat.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Build;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.scottyab.rootbeer.RootBeerNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Scanner;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements androidx.appcompat.view.menu.y, in.swiggy.android.dls.imageloading.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f317a;
    public Object b;

    public t0(in.swiggy.android.commonsui.utils.h hVar) {
        this.b = hVar;
        RecyclerView recyclerView = hVar.f32604e;
        if (recyclerView == null) {
            Intrinsics.l("recyclerView");
            throw null;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        this.f317a = recyclerView.getLayoutDirection() == 1;
    }

    public static boolean e(String str) {
        boolean z = false;
        for (String str2 : com.scottyab.rootbeer.a.a()) {
            String strO = androidx.camera.camera2.internal.l.o(str2, str);
            if (new File(str2, str).exists()) {
                in.swiggy.android.dish.dishviewmodels.s.f0(strO.concat(" binary detected!"));
                z = true;
            }
        }
        return z;
    }

    public static String h(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cta-title", str);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public static Map j(int i2, String str) {
        return kotlin.collections.p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str), new Pair("facet_vpos", String.valueOf(i2)));
    }

    public static boolean q(in.swiggy.koordinates.core.e eVar) {
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        if (Math.abs(d2) > Double.MAX_VALUE || Math.abs(d3) > Double.MAX_VALUE || -90.0d > d2 || d2 > 90.0d || -180.0d > d3 || d3 > 180.0d) {
            return false;
        }
        return (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? false : true;
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        str.getClass();
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) this.b;
        Context applicationContext = ((in.swiggy.android.commonsui.utils.dls.i) eVar.f29598c).b.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        in.swiggy.android.commonsui.glide.e eVar2 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(applicationContext).f(applicationContext);
        eVar2.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) eVar.b;
        sharedPreferences.getClass();
        boolean z = true;
        if (com.facebook.appevents.j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true) && !this.f317a) {
            z = false;
        }
        ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.d) eVar2.l().Y(str)).C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE))).K(bVar2).a(new in.swiggy.android.commonsui.glide.g(applicationContext, z)).b0();
    }

    public void a(int i2) {
        com.google.android.exoplayer2.util.c.i(!this.f317a);
        ((SparseBooleanArray) this.b).append(i2, true);
    }

    @Override // androidx.appcompat.view.menu.y
    public void b(androidx.appcompat.view.menu.n nVar, boolean z) {
        androidx.appcompat.widget.m mVar;
        u0 u0Var = (u0) this.b;
        if (this.f317a) {
            return;
        }
        this.f317a = true;
        ActionMenuView actionMenuView = u0Var.f319a.f659a.f614a;
        if (actionMenuView != null && (mVar = actionMenuView.t) != null) {
            mVar.j();
            androidx.appcompat.widget.h hVar = mVar.t;
            if (hVar != null && hVar.b()) {
                hVar.f518i.dismiss();
            }
        }
        u0Var.b.onPanelClosed(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        this.f317a = false;
    }

    public com.google.android.exoplayer2.util.g c() {
        com.google.android.exoplayer2.util.c.i(!this.f317a);
        this.f317a = true;
        return new com.google.android.exoplayer2.util.g((SparseBooleanArray) this.b);
    }

    public int[] d(int i2, LinearLayoutManager linearLayoutManager) {
        int iG;
        in.swiggy.android.commonsui.utils.h hVar = (in.swiggy.android.commonsui.utils.h) this.b;
        int[] iArr = new int[2];
        int iB1 = linearLayoutManager.b1();
        if (linearLayoutManager.p() && i2 <= iB1) {
            if (this.f317a) {
                View viewC = linearLayoutManager.C(linearLayoutManager.d1());
                androidx.recyclerview.widget.n0 n0Var = hVar.f32610k;
                if (n0Var == null) {
                    Intrinsics.l("orientationHelper");
                    throw null;
                }
                iG = ((iB1 - i2) * hVar.f32607h) + n0Var.d(viewC);
            } else {
                View viewC2 = linearLayoutManager.C(iB1);
                androidx.recyclerview.widget.n0 n0Var2 = hVar.f32610k;
                if (n0Var2 == null) {
                    Intrinsics.l("orientationHelper");
                    throw null;
                }
                iG = n0Var2.g(viewC2) - ((iB1 - i2) * hVar.f32607h);
            }
            iArr[0] = iG;
        }
        if (!linearLayoutManager.q() || i2 > iB1) {
            return iArr;
        }
        View viewC3 = linearLayoutManager.C(iB1);
        if (viewC3 != null) {
            iArr[1] = viewC3.getTop() - ((iB1 - i2) * hVar.f32607h);
            return iArr;
        }
        defpackage.e.f(androidx.camera.camera2.internal.l.j(iB1, "layoutManager.findViewByPosition(", ") does not find any view!"));
        return null;
    }

    public CameraCaptureSession.CaptureCallback f(CameraCaptureSession.CaptureCallback captureCallback) {
        if (!this.f317a) {
            return captureCallback;
        }
        androidx.camera.camera2.internal.o oVar = new androidx.camera.camera2.internal.o(3);
        androidx.concurrent.futures.m mVar = (androidx.concurrent.futures.m) oVar.b;
        ((List) this.b).add(mVar);
        Log.d("RequestMonitor", "RequestListener " + oVar + " monitoring " + this);
        mVar.addListener(new androidx.camera.camera2.internal.compat.g(1, this, oVar, mVar), in.swiggy.android.dodineoutwidgets.di.a.m());
        return new androidx.camera.camera2.internal.k0(Arrays.asList(oVar, captureCallback));
    }

    public boolean g() {
        return this.f317a;
    }

    public in.swiggy.koordinates.core.e i() {
        return (in.swiggy.koordinates.core.e) this.b;
    }

    public int k(LinearLayoutManager linearLayoutManager, int i2, int i3) {
        in.swiggy.android.commonsui.utils.h hVar = (in.swiggy.android.commonsui.utils.h) this.b;
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf = null;
        }
        boolean z = true;
        int iL = hVar.l(((Math.abs(i2) / (numValueOf != null ? numValueOf.intValue() : 1)) + hVar.f32605f) - 1);
        int i4 = hVar.f32605f;
        if (iL < i4 || iL > (i4 = hVar.f32606g)) {
            iL = i4;
        }
        if (i2 < 0) {
            iL *= -1;
        }
        if (this.f317a) {
            iL *= -1;
        }
        t0 t0Var = hVar.f32611l;
        t0Var.getClass();
        boolean z2 = i2 < 0;
        if (t0Var.f317a) {
            z = z2;
        } else if (z2) {
            z = false;
        }
        return (z ? hVar.l(linearLayoutManager.b1()) : hVar.l(linearLayoutManager.d1())) + iL;
    }

    public com.google.common.util.concurrent.j l() {
        List list = (List) this.b;
        if (list.isEmpty()) {
            return androidx.camera.core.impl.utils.futures.m.f1593c;
        }
        androidx.camera.core.impl.utils.futures.n nVar = new androidx.camera.core.impl.utils.futures.n(new ArrayList(new ArrayList(list)), false, in.swiggy.android.dodineoutwidgets.di.a.m());
        c0 c0Var = new c0(20);
        return androidx.camera.core.impl.utils.futures.k.d(androidx.camera.core.impl.utils.futures.k.f(nVar, new i.c(c0Var, 8), in.swiggy.android.dodineoutwidgets.di.a.m()));
    }

    public int m(View view) {
        view.getClass();
        boolean z = this.f317a;
        in.swiggy.android.commonsui.utils.h hVar = (in.swiggy.android.commonsui.utils.h) this.b;
        androidx.recyclerview.widget.n0 n0Var = hVar.f32610k;
        if (!z) {
            if (n0Var != null) {
                return n0Var.g(view);
            }
            Intrinsics.l("orientationHelper");
            throw null;
        }
        if (n0Var == null) {
            Intrinsics.l("orientationHelper");
            throw null;
        }
        int iD = n0Var.d(view);
        RecyclerView recyclerView = hVar.f32604e;
        if (recyclerView != null) {
            return iD - recyclerView.getWidth();
        }
        Intrinsics.l("recyclerView");
        throw null;
    }

    public boolean n(ArrayList arrayList) {
        PackageManager packageManager = ((Context) this.b).getPackageManager();
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                in.swiggy.android.dish.dishviewmodels.s.p(str + " ROOT management app detected!");
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z;
    }

    public boolean o() {
        String[] strArrSplit;
        boolean z;
        String[] strArrSplit2;
        boolean z2;
        Process processExec;
        boolean z3;
        boolean z4;
        if (!n(new ArrayList(Arrays.asList(com.scottyab.rootbeer.a.f25433a)))) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(com.scottyab.rootbeer.a.b));
            if (!n(arrayList) && !e("su")) {
                HashMap mapS = com.airbnb.lottie.compose.a.s("ro.debuggable", "1", "ro.secure", "0");
                try {
                    InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
                    strArrSplit = inputStream == null ? null : new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
                } catch (IOException | NoSuchElementException e2) {
                    if (in.swiggy.android.dish.dishviewmodels.s.f43684a > 0) {
                        e2.printStackTrace();
                    }
                }
                if (strArrSplit == null) {
                    z = false;
                } else {
                    z = false;
                    for (String str : strArrSplit) {
                        for (String str2 : mapS.keySet()) {
                            if (str.contains(str2)) {
                                String strD = defpackage.w.D("[", (String) mapS.get(str2), "]");
                                if (str.contains(strD)) {
                                    in.swiggy.android.dish.dishviewmodels.s.f0(str2 + " = " + strD + " detected!");
                                    z = true;
                                }
                            }
                        }
                    }
                }
                if (!z) {
                    try {
                        InputStream inputStream2 = Runtime.getRuntime().exec("mount").getInputStream();
                        strArrSplit2 = inputStream2 == null ? null : new Scanner(inputStream2).useDelimiter("\\A").next().split("\n");
                    } catch (IOException | NoSuchElementException e3) {
                        if (in.swiggy.android.dish.dishviewmodels.s.f43684a > 0) {
                            e3.printStackTrace();
                        }
                    }
                    if (strArrSplit2 == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        for (String str3 : strArrSplit2) {
                            String[] strArrSplit3 = str3.split(" ");
                            if (strArrSplit3.length < 6) {
                                in.swiggy.android.dish.dishviewmodels.s.p("Error formatting mount line: ".concat(str3));
                            } else {
                                String str4 = strArrSplit3[2];
                                String strReplace = strArrSplit3[5];
                                for (int i2 = 0; i2 < 7; i2++) {
                                    String str5 = com.scottyab.rootbeer.a.f25435d[i2];
                                    if (str4.equalsIgnoreCase(str5)) {
                                        strReplace = strReplace.replace("(", "").replace(")", "");
                                        for (String str6 : strReplace.split(",")) {
                                            if (str6.equalsIgnoreCase("rw")) {
                                                in.swiggy.android.dish.dishviewmodels.s.f0(str5 + " path is mounted with rw permissions! " + str3);
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!z2) {
                        String str7 = Build.TAGS;
                        if (!(str7 != null && str7.contains("test-keys"))) {
                            try {
                                processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
                                try {
                                    z3 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                                    processExec.destroy();
                                } catch (Throwable unused) {
                                    if (processExec != null) {
                                        processExec.destroy();
                                    }
                                    z3 = false;
                                }
                            } catch (Throwable unused2) {
                                processExec = null;
                            }
                            if (!z3) {
                                if (RootBeerNative.f25432a) {
                                    String[] strArrA = com.scottyab.rootbeer.a.a();
                                    int length = strArrA.length;
                                    String[] strArr = new String[length];
                                    for (int i3 = 0; i3 < length; i3++) {
                                        strArr[i3] = androidx.camera.camera2.internal.l.v(new StringBuilder(), strArrA[i3], "su");
                                    }
                                    RootBeerNative rootBeerNative = new RootBeerNative();
                                    try {
                                        rootBeerNative.setLogDebugMessages(this.f317a);
                                        z4 = rootBeerNative.checkForRoot(strArr) > 0;
                                    } catch (UnsatisfiedLinkError unused3) {
                                    }
                                    if (z4 && !e("magisk")) {
                                        return false;
                                    }
                                } else {
                                    in.swiggy.android.dish.dishviewmodels.s.p("We could not load the native library to test for root");
                                }
                                if (z4) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    public boolean p(int i2, CharSequence charSequence) {
        char c2 = 0;
        if (charSequence == null || i2 < 0 || charSequence.length() - i2 < 0) {
            kotlinx.io.a.w();
            return false;
        }
        if (((androidx.core.text.e) this.b) == null) {
            return g();
        }
        c2 = 2;
        for (int i3 = 0; i3 < i2 && c2 == 2; i3++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i3));
            t0 t0Var = androidx.core.text.f.f9855a;
            if (directionality == 0) {
                c2 = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c2 = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c2 = 2;
                        continue;
                }
            }
        }
        if (c2 == 0) {
            return true;
        }
        if (c2 != 1) {
            return g();
        }
        return false;
    }

    public void r() {
        LinkedList linkedList = new LinkedList((List) this.b);
        while (!linkedList.isEmpty()) {
            com.google.common.util.concurrent.j jVar = (com.google.common.util.concurrent.j) linkedList.poll();
            Objects.requireNonNull(jVar);
            jVar.cancel(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    public boolean s(boolean z, String str, String str2, int i2, int i3, in.swiggy.koordinates.core.e eVar, in.swiggy.android.swiggylynx.ui.d dVar) {
        Object failure;
        in.swiggy.koordinates.core.e eVar2;
        Object failure2;
        str2.getClass();
        eVar.getClass();
        boolean z2 = true;
        if (this.f317a) {
            return true;
        }
        if (z && i2 <= 0 && i3 <= 1) {
            try {
                kotlin.k kVar = Result.b;
                String path = new URI(str2).getPath();
                String strX0 = path != null ? StringsKt.x0(path, IOUtils.DIR_SEPARATOR_UNIX) : null;
                if (strX0 == null || strX0.length() == 0 || str == null) {
                    z2 = false;
                } else {
                    String path2 = new URI(str).getPath();
                    if (!Intrinsics.e(path2 != null ? StringsKt.x0(path2, IOUtils.DIR_SEPARATOR_UNIX) : null, strX0)) {
                        z2 = false;
                    }
                }
                failure = Boolean.valueOf(z2);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            if (((Boolean) failure).booleanValue() && (eVar2 = (in.swiggy.koordinates.core.e) this.b) != null && q(eVar) && !eVar2.equals(eVar)) {
                try {
                    failure2 = (Boolean) dVar.invoke();
                } catch (Throwable th2) {
                    kotlin.k kVar3 = Result.b;
                    failure2 = new Result.Failure(th2);
                }
                Object obj2 = Boolean.FALSE;
                if (failure2 instanceof Result.Failure) {
                    failure2 = obj2;
                }
                boolean zBooleanValue = ((Boolean) failure2).booleanValue();
                this.f317a = zBooleanValue;
                return zBooleanValue;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.y
    public boolean u(androidx.appcompat.view.menu.n nVar) {
        ((u0) this.b).b.onMenuOpened(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        return true;
    }

    public /* synthetic */ t0(Object obj, boolean z) {
        this.b = obj;
        this.f317a = z;
    }

    public t0(in.swiggy.koordinates.core.e eVar) {
        this.b = (eVar == null || !q(eVar)) ? null : eVar;
    }

    public t0(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.b = aVar;
    }

    public t0() {
        this.b = new SparseBooleanArray();
    }

    public t0(boolean z) {
        this.b = Collections.synchronizedList(new ArrayList());
        this.f317a = z;
    }

    public t0(androidx.core.text.e eVar, boolean z) {
        this(eVar);
        this.f317a = z;
    }

    public /* synthetic */ t0(Object obj) {
        this.b = obj;
    }

    public t0(in.swiggy.android.commonsui.utils.h hVar, int i2) {
        this.b = hVar;
        this.f317a = false;
    }
}
