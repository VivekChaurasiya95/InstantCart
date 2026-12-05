package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.w0;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.foundation.pager.p;
import androidx.compose.foundation.pager.z;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.k;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import coil.util.m;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.m0;
import com.google.android.gms.measurement.internal.u3;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.l;
import com.moengage.pushbase.internal.o;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.wibmo.threeds2.sdk.cfg.ErrorMessage;
import com.wibmo.threeds2.sdk.event.ACSPageEvents;
import defpackage.w;
import in.juspay.hyperpayu.PayUBridge;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.listing.LongDistanceData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.dish.compose.kit.q;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements k, androidx.compose.foundation.lazy.layout.g, androidx.core.view.inputmethod.f, Lazy, coil.network.d, m0, com.google.android.play.core.splitcompat.e, in.swiggy.android.dls.imageloading.c, in.swiggy.android.menucommons.intefaces.d, in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f73381e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73382a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f73383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f73384d;

    public a(Context context, t tVar) {
        this.f73382a = 16;
        context.getClass();
        tVar.getClass();
        this.b = tVar;
        String str = context.getFilesDir().getAbsolutePath() + "/moengage/" + tVar.f24462a.f24344a;
        this.f73383c = str;
        File file = new File(str);
        if (file.exists()) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.storage.e(1, this), 7);
        } else {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(22, this, str), 7);
            file.mkdir();
        }
        this.f73384d = "Core_FileManager";
    }

    public static void E(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            file.delete();
            return;
        }
        int i2 = 0;
        while (i2 < fileArrListFiles.length) {
            int i3 = i2 + 1;
            try {
                File file2 = fileArrListFiles[i2];
                if (file2.isDirectory()) {
                    E(file2);
                } else {
                    file2.delete();
                }
                i2 = i3;
            } catch (ArrayIndexOutOfBoundsException e2) {
                com.google.gson.internal.c.u(e2.getMessage());
                return;
            }
        }
        file.delete();
    }

    public static a H(androidx.camera.core.resolutionselector.b bVar) {
        a aVar = new a(3);
        aVar.b = bVar.f1873a;
        aVar.f73383c = bVar.b;
        aVar.f73384d = bVar.f1874c;
        return aVar;
    }

    public static Bundle I(Context context, t tVar, String str) {
        Throwable th;
        Cursor cursorM;
        Bundle bundleB = null;
        if (str == null) {
            return null;
        }
        if (o.f24705a == null) {
            synchronized (o.class) {
                try {
                    o oVar = o.f24705a;
                    if (oVar == null) {
                        oVar = new o();
                    }
                    o.f24705a = oVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        context.getClass();
        com.moengage.pushbase.internal.repository.d dVarC = l.c(context, tVar);
        str.getClass();
        androidx.appcompat.view.f fVar = dVarC.f24719a;
        t tVar2 = (t) fVar.b;
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 27, fVar), 7);
        try {
            cursorM = fVar.M(str);
            if (cursorM != null) {
                try {
                    if (cursorM.moveToFirst()) {
                        bundleB = ((com.airbnb.lottie.network.f) fVar.f371e).B(cursorM);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 16), 4);
                        return bundleB;
                    } finally {
                        if (cursorM != null) {
                            cursorM.close();
                        }
                    }
                }
            }
            if (cursorM != null) {
            }
        } catch (Throwable th4) {
            th = th4;
            cursorM = null;
        }
        return bundleB;
    }

    public static a J(Context context) {
        if (f73381e == null) {
            Context applicationContext = context.getApplicationContext();
            f73381e = new a(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return f73381e;
    }

    public static final void l(a aVar, Network network, boolean z) {
        Unit unit;
        boolean z2;
        Network[] allNetworks = ((ConnectivityManager) aVar.b).getAllNetworks();
        int length = allNetworks.length;
        boolean z3 = false;
        int i2 = 0;
        while (i2 < length) {
            Network network2 = allNetworks[i2];
            i2++;
            if (Intrinsics.e(network2, network)) {
                z2 = z;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) aVar.b).getNetworkCapabilities(network2);
                z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z2) {
                z3 = true;
                break;
            }
        }
        m mVar = (m) aVar.f73383c;
        if (((coil.g) mVar.b.get()) == null) {
            unit = null;
        } else {
            mVar.f13431d = z3;
            unit = Unit.f87273a;
        }
        if (unit == null) {
            mVar.a();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public Object A(int i2) {
        int size = K().q.size();
        int size2 = K().f4439a.size();
        if (i2 < size) {
            return ((androidx.compose.foundation.pager.i) K().q.get(i2)).f4386d;
        }
        if (i2 < size || i2 >= size + size2) {
            return i2 >= size + size2 ? ((androidx.compose.foundation.pager.i) K().r.get((i2 - size) - size2)).f4386d : androidx.compose.foundation.lazy.layout.i.f3998c;
        }
        return ((androidx.compose.foundation.pager.i) K().f4439a.get(i2 - size)).f4386d;
    }

    public void B(com.payu.threedsui.uiCustomisation.c cVar) throws JSONException {
        String str = cVar.b;
        Activity activity = (Activity) this.b;
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            com.google.android.gms.internal.ads.a.n(((Ref$LongRef) this.f73383c).f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, str));
        }
        PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) this.f73384d;
        str.getClass();
        anonymousClass1.onError(5, str);
    }

    public void C() {
        File file = new File((String) this.f73383c);
        if (file.exists() && file.isDirectory()) {
            E(file);
        }
    }

    public void D(String str) {
        if (F(str)) {
            return;
        }
        new File(((String) this.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str).mkdirs();
    }

    public boolean F(String str) {
        try {
            return new File(((String) this.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str).exists();
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(((t) this.b).a(), 1, th, null, new com.moengage.core.internal.storage.e(0, this), 4);
            return false;
        }
    }

    public boolean G(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new File(((String) this.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str + IOUtils.DIR_SEPARATOR_UNIX + str2).exists();
    }

    public z K() {
        z zVar = (z) this.f73383c;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.l("layoutInfo");
        throw null;
    }

    public int L(MenuItem menuItem) {
        menuItem.getClass();
        return ((ICartService) this.b).getCart().c0(menuItem);
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public androidx.navigation.g getF87262a() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        kotlin.jvm.internal.f fVar = (kotlin.jvm.internal.f) this.b;
        androidx.navigation.g gVar = (androidx.navigation.g) this.f73384d;
        if (gVar != null) {
            return gVar;
        }
        Bundle bundle = (Bundle) ((Function0) this.f73383c).invoke();
        androidx.collection.g gVar2 = androidx.navigation.h.b;
        Method method = (Method) gVar2.get(fVar);
        if (method == null) {
            method = com.facebook.appevents.internal.e.u(fVar).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
            gVar2.put(fVar, method);
            method.getClass();
        }
        Object objInvoke = method.invoke(null, bundle);
        objInvoke.getClass();
        androidx.navigation.g gVar3 = (androidx.navigation.g) objInvoke;
        this.f73384d = gVar3;
        return gVar3;
    }

    public boolean N() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.f73383c;
        if (((String) this.f73384d) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.f73384d = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.b).readLine();
                this.f73384d = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f73384d = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    public void O(LiveData liveData) {
        liveData.getClass();
        liveData.observe((BaseFragment) this.b, new in.swiggy.android.commons.utils.m(new in.swiggy.android.feature.landing.navigation.a(2, this)));
    }

    public void P(LiveData liveData) {
        liveData.getClass();
        liveData.observe((BaseFragment) this.b, new in.swiggy.android.commons.utils.m(new in.swiggy.android.feature.landing.navigation.a(0, this)));
    }

    public void Q(LiveData liveData) {
        liveData.getClass();
        liveData.observe((BaseFragment) this.b, new in.swiggy.android.commons.utils.m(new in.swiggy.android.feature.landing.navigation.a(1, this)));
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        str.getClass();
        Context context = ((in.swiggy.android.commonsui.utils.dls.i) this.b).b;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context.getApplicationContext());
        eVar.getClass();
        com.bumptech.glide.l lVarZ = eVar.l();
        Integer num = (Integer) this.f73383c;
        if (num != null) {
            com.bumptech.glide.request.a aVarV = lVarZ.v(num.intValue());
            aVarV.getClass();
            lVarZ = (com.bumptech.glide.l) aVarV;
        }
        ((com.bumptech.glide.l) lVarZ.X(str).C(new com.bumptech.glide.load.engine.d((BucketKey$BucketKeyValue) this.f73384d))).K(bVar2).a(new in.swiggy.android.commonsui.glide.g(context, false)).b0();
    }

    public String S() {
        if (!N()) {
            retrofit2.b.a();
            return null;
        }
        String str = (String) this.f73384d;
        this.f73384d = null;
        return str;
    }

    public io.reactivex.disposables.b T(MenuItem menuItem, Function1 function1) {
        menuItem.getClass();
        ICartService iCartService = (ICartService) this.b;
        String str = menuItem.mId;
        if (str == null) {
            str = "";
        }
        io.reactivex.d dVarSubscribeMenuItemChanged = iCartService.subscribeMenuItemChanged(str);
        if (dVarSubscribeMenuItemChanged != null) {
            return dVarSubscribeMenuItemChanged.l(new in.swiggy.android.commonsui.utils.dls.f(new androidx.compose.foundation.i(function1, iCartService, menuItem, 24), 8), new com.squareup.wire.a(new in.swiggy.android.composer.feature.remindNudge.c(26), 9));
        }
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        emptyDisposable.getClass();
        return emptyDisposable;
    }

    public void U(com.google.android.gms.dynamic.d dVar) throws JSONException {
        String str;
        PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) this.f73384d;
        Ref$LongRef ref$LongRef = (Ref$LongRef) this.f73383c;
        Activity activity = (Activity) this.b;
        com.wibmo.threeds2.sdk.impl.e eVar = b0.b;
        if (eVar != null) {
            eVar.f27228c = null;
            eVar.f27230e = null;
            eVar.f27231f = null;
            eVar.f27229d = null;
            eVar.b = null;
            eVar.f27227a = null;
            eVar.f27233h = null;
            eVar.f27235j = null;
            eVar.f27234i = null;
            eVar.f27238m = 0;
            eVar.f27237l = 0;
            com.wibmo.threeds2.sdk.ui.c cVar = eVar.f27236k;
            if (cVar != null) {
                cVar.dismiss();
                eVar.f27236k = null;
            }
            com.wibmo.threeds2.sdk.ui.a aVar = com.wibmo.threeds2.sdk.ui.a.x;
            if (aVar != null) {
                if (!aVar.isFinishing()) {
                    com.wibmo.threeds2.sdk.ui.a.x.finish();
                }
                com.wibmo.threeds2.sdk.ui.a.x = null;
            }
            com.wibmo.threeds2.sdk.ui.a.w = null;
            com.wibmo.threeds2.sdk.ui.a.w = null;
        }
        ErrorMessage errorMessage = (ErrorMessage) dVar.b;
        if (errorMessage == null || (str = errorMessage.f27198a) == null || str.length() == 0) {
            com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Protocol error is null ");
            anonymousClass1.onError(4, "Something went wrong, please try again");
            return;
        }
        com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE + errorMessage.f27198a);
        String str2 = errorMessage.f27198a;
        str2.getClass();
        anonymousClass1.onError(4, str2);
    }

    public File V(String str, String str2, InputStream inputStream) {
        try {
            byte[] bArr = new byte[1024];
            D(str);
            File file = new File(((String) this.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str + IOUtils.DIR_SEPARATOR_UNIX + str2);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    fileOutputStream.close();
                    return file;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(((t) this.b).a(), 1, th, null, new com.moengage.core.internal.storage.e(4, this), 4);
            return null;
        }
    }

    public void W(String str, String str2, Bitmap bitmap) {
        Throwable th;
        t tVar = (t) this.b;
        str2.getClass();
        D(str);
        int i2 = 2;
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(((String) this.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str + IOUtils.DIR_SEPARATOR_UNIX + str2);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                try {
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, e2, null, new com.moengage.core.internal.storage.e(i2, this), 4);
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.storage.e(3, this), 4);
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 1, e3, null, new com.moengage.core.internal.storage.e(i2, this), 4);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void X() throws JSONException {
        Activity activity = (Activity) this.b;
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            com.google.android.gms.internal.ads.a.n(((Ref$LongRef) this.f73383c).f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response Time out");
        }
        ((PayUBridge.AnonymousClass1) this.f73384d).onError(3, PayU3DS2ErrorConstants.CHALLENGE_TIMEDOUT_ERROR_MESSAGE);
    }

    public void Y(String str) {
        this.b = str;
    }

    public void Z(boolean z) {
        this.f73383c = Boolean.valueOf(z);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public boolean a() {
        return !K().f4439a.isEmpty();
    }

    public void a0() {
        this.f73384d = Boolean.TRUE;
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(j jVar) {
        jVar.a(new androidx.camera.core.impl.utils.executor.j(this, 1), in.swiggy.android.dodineoutwidgets.di.a.m());
        ((androidx.camera.core.impl.utils.executor.c) this.f73384d).f1556a.set(jVar);
        return "HandlerScheduledFuture-" + ((Callable) this.f73383c).toString();
    }

    @Override // androidx.core.view.inputmethod.f
    public ClipDescription b() {
        return (ClipDescription) this.f73383c;
    }

    public com.bumptech.glide.manager.a b0() {
        Boolean bool = (Boolean) this.f73383c;
        if (bool == null) {
            defpackage.e.f("allowTestKeys must be set");
            return null;
        }
        if (((Boolean) this.f73384d) != null) {
            return new com.bumptech.glide.manager.a((String) this.b, bool.booleanValue(), ((Boolean) this.f73384d).booleanValue());
        }
        defpackage.e.f("isGoogleOrPlatformOnly must be set");
        return null;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        CustomDialogV4 customDialogV4 = (CustomDialogV4) this.f73383c;
        ((Function1) this.b).invoke(customDialogV4);
        customDialogV4.dismiss();
    }

    @Override // coil.network.d
    public boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.b;
        Network[] allNetworks = connectivityManager.getAllNetworks();
        int length = allNetworks.length;
        int i2 = 0;
        while (i2 < length) {
            Network network = allNetworks[i2];
            i2++;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        Function0 function0 = (Function0) this.f73384d;
        if (function0 != null) {
            function0.invoke();
        }
        ((CustomDialogV4) this.f73383c).dismiss();
    }

    @Override // androidx.core.view.inputmethod.f
    public Object f() {
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public List g(int i2, Function2 function2) {
        long j2 = K().u;
        c1 c1Var = (c1) this.f73384d;
        if (c1Var != null) {
            return kotlin.collections.z.c(c1Var.a(i2, j2, true, new p(0, function2, this)));
        }
        Intrinsics.l("state");
        throw null;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public androidx.compose.ui.unit.d getDensity() {
        return K().t;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int h() {
        if (K().f4439a.isEmpty()) {
            return -1;
        }
        long j2 = ((long) ((androidx.compose.foundation.pager.i) CollectionsKt.U(K().f4439a)).f4384a) - ((long) K().f4445h);
        if (j2 < 0) {
            j2 = 0;
        }
        return (int) j2;
    }

    @Override // androidx.core.view.inputmethod.f
    public Uri i() {
        return (Uri) this.b;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return ((androidx.navigation.g) this.f73384d) != null;
    }

    @Override // androidx.core.view.inputmethod.f
    public Uri k() {
        return (Uri) this.f73384d;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int m(int i2) {
        int size = K().q.size();
        int size2 = K().f4439a.size();
        if (i2 < size) {
            return ((androidx.compose.foundation.pager.i) K().q.get(i2)).f4384a;
        }
        if (i2 >= size && i2 < size + size2) {
            return ((androidx.compose.foundation.pager.i) K().f4439a.get(i2 - size)).f4384a;
        }
        if (i2 >= size + size2) {
            return ((androidx.compose.foundation.pager.i) K().r.get((i2 - size) - size2)).f4384a;
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int n() {
        return K().r.size() + K().f4439a.size() + K().q.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int p() {
        if (K().f4439a.isEmpty()) {
            return -1;
        }
        long j2 = ((long) ((androidx.compose.foundation.pager.i) CollectionsKt.c0(K().f4439a)).f4384a) + ((long) K().f4445h);
        long jW = ((long) w()) - 1;
        if (j2 > jW) {
            j2 = jW;
        }
        return (int) j2;
    }

    @Override // in.swiggy.android.menucommons.intefaces.d
    public void q(int i2, String str) {
        str.getClass();
        ((in.swiggy.android.widget.restaurant.card.compose.factory.i) this.f73384d).invoke(in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a((RestaurantEntity) this.b, (Map) this.f73383c), "swiggy://menu?restaurant_id=" + str + "&subSource=store-selector"));
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int r() {
        if (K().f4439a.isEmpty()) {
            return 0;
        }
        int i2 = ((androidx.compose.foundation.pager.i) CollectionsKt.U(K().f4439a)).f4392j + (-K().f4443f);
        return Math.abs(i2 <= 0 ? i2 : 0);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int s(int i2) {
        return K().b;
    }

    @Override // coil.network.d
    public void shutdown() {
        ((ConnectivityManager) this.b).unregisterNetworkCallback((androidx.work.impl.constraints.d) this.f73384d);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int t() {
        return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.u(K());
    }

    public String toString() {
        switch (this.f73382a) {
            case 15:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                com.google.net.cronet.okhttptransport.b bVar = (com.google.net.cronet.okhttptransport.b) ((com.google.net.cronet.okhttptransport.b) this.f73383c).b;
                String str = "";
                while (bVar != null) {
                    Object obj = bVar.f23455a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    bVar = (com.google.net.cronet.okhttptransport.b) bVar.b;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int u() {
        if (K().f4439a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((androidx.compose.foundation.pager.i) CollectionsKt.c0(K().f4439a)).f4392j + K().b) + K().f4440c) - K().f4444g);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.play.core.splitcompat.e
    public void v(com.google.android.play.core.splitcompat.f fVar, File file, boolean z) throws IllegalAccessException, IOException, InvocationTargetException {
        ((HashSet) this.b).add(file);
        if (z) {
            return;
        }
        com.google.android.play.core.splitcompat.b bVar = (com.google.android.play.core.splitcompat.b) this.f73383c;
        String str = bVar.b;
        String str2 = fVar.f22759a;
        ZipEntry zipEntry = fVar.b;
        String absolutePath = bVar.f22756a.getAbsolutePath();
        String name = zipEntry.getName();
        String absolutePath2 = file.getAbsolutePath();
        StringBuilder sbW = w.w("NativeLibraryExtractor: split '", str, "' has native library '", str2, "' that does not exist; extracting from '");
        androidx.compose.ui.unit.a.z(sbW, absolutePath, "!", name, "' to '");
        sbW.append(absolutePath2);
        sbW.append("'");
        LogInstrumentation.i("SplitCompat", sbW.toString());
        ZipFile zipFile = (ZipFile) this.f73384d;
        byte[] bArr = new byte[4096];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                file.setWritable(false, true);
                file.setWritable(false, false);
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th4;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int w() {
        return ((Number) ((androidx.compose.foundation.pager.d) this.b).invoke()).intValue();
    }

    public void x(ACSPageEvents aCSPageEvents) throws JSONException {
        Ref$LongRef ref$LongRef = (Ref$LongRef) this.f73383c;
        Activity activity = (Activity) this.b;
        aCSPageEvents.getClass();
        if (aCSPageEvents == ACSPageEvents.THREEDS_ACS_LOADED && !activity.isDestroyed() && !activity.isFinishing()) {
            com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.PAYU_THREE_DS_RENDER_TIME, aCSPageEvents.name());
        } else if (aCSPageEvents == ACSPageEvents.OTP_AUTO_SUBMIT || aCSPageEvents == ACSPageEvents.SUBMIT_OTP) {
            ref$LongRef.f87428a = System.currentTimeMillis();
        }
        h0.k(activity, aCSPageEvents.name(), "", b0.f42384d);
    }

    @Override // com.google.android.gms.measurement.internal.m0
    public void y(String str, int i2, Throwable th, byte[] bArr, Map map) {
        ((u3) this.f73384d).u(true, i2, th, bArr, (String) this.b, (ArrayList) this.f73383c);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int z() {
        if (K().f4439a.isEmpty()) {
            return -1;
        }
        return w() - 1;
    }

    @Override // androidx.core.view.inputmethod.f
    public void j() {
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int o(int i2) {
        return i2;
    }

    public /* synthetic */ a(int i2) {
        this.f73382a = i2;
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f73382a = i2;
        this.f73384d = obj;
        this.b = obj2;
        this.f73383c = obj3;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.f73382a = i2;
        this.b = obj;
        this.f73383c = obj2;
        this.f73384d = obj3;
    }

    public a(Context context) {
        this.f73382a = 19;
        context.getClass();
        this.b = context;
        this.f73384d = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 17));
        this.f73383c = a0.j(new Pair(3, "Music"), new Pair(2, "Ringtone"), new Pair(4, "Alarm"), new Pair(5, LongDistanceData.ITEM_LINK_NOTIFICATION), new Pair(0, "Voice Call"), new Pair(1, "System"));
    }

    public a(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        this.f73382a = 28;
        jVar.getClass();
        iVar.getClass();
        this.b = jVar;
        this.f73383c = iVar;
        this.f73384d = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 6));
    }

    public a(BaseFragment baseFragment, in.swiggy.android.feature.landing.service.g gVar, in.swiggy.android.discovery.services.a aVar) {
        this.f73382a = 26;
        gVar.getClass();
        aVar.getClass();
        this.b = baseFragment;
        this.f73383c = gVar;
        this.f73384d = aVar;
    }

    public a(MenuFragmentV4 menuFragmentV4, LifecycleOwner lifecycleOwner, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.menupage.service.b bVar) {
        this.f73382a = 29;
        lifecycleOwner.getClass();
        this.b = menuFragmentV4;
        this.f73383c = lifecycleOwner;
        this.f73384d = bVar;
    }

    public a(List list) {
        this.f73382a = 8;
        this.f73384d = list;
        this.b = new ArrayList(list.size());
        this.f73383c = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ArrayList) this.b).add(new com.airbnb.lottie.animation.keyframe.m((List) ((com.airbnb.lottie.model.content.g) list.get(i2)).b.b));
            ((ArrayList) this.f73383c).add(((com.airbnb.lottie.model.content.g) list.get(i2)).f14373c.c());
        }
    }

    public a(in.swiggy.android.discovery.services.d dVar, in.swiggy.android.discovery.services.a aVar, LifecycleOwner lifecycleOwner, in.swiggy.android.deeplink.c cVar, in.swiggy.android.navigation.a aVar2, FragmentActivity fragmentActivity) {
        this.f73382a = 24;
        aVar.getClass();
        lifecycleOwner.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.b = lifecycleOwner;
        this.f73383c = aVar2;
        this.f73384d = fragmentActivity;
    }

    public a(in.swiggy.android.commonapp.search.compose.result.t tVar, ICartServiceProvider iCartServiceProvider) {
        this.f73382a = 20;
        tVar.getClass();
        iCartServiceProvider.getClass();
        this.b = tVar;
        this.f73383c = iCartServiceProvider;
        this.f73384d = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11);
    }

    public /* synthetic */ a() {
        this.f73382a = 12;
        this.b = null;
        this.f73383c = null;
        this.f73384d = null;
    }

    public a(Context context, String str, Bundle bundle) {
        this.f73382a = 17;
        context.getClass();
        this.b = context;
        this.f73383c = str;
        this.f73384d = bundle;
    }

    public a(kotlin.jvm.internal.f fVar, Function0 function0) {
        this.f73382a = 6;
        this.b = fVar;
        this.f73383c = function0;
    }

    public a(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar, in.swiggy.android.crosspollination.feature.bottommediasheet.e eVar) {
        this.f73382a = 22;
        this.f73383c = aVar;
        this.f73384d = eVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarF = aVar.f();
        this.b = bVarF != null ? bVarF.getEngagementId() : null;
    }

    public a(androidx.compose.foundation.pager.d dVar) {
        this.f73382a = 4;
        this.b = dVar;
    }

    public a(Context context, LocationManager locationManager) {
        this.f73382a = 1;
        this.f73384d = new w0();
        this.b = context;
        this.f73383c = locationManager;
    }

    public a(ConnectivityManager connectivityManager, m mVar) {
        this.f73382a = 7;
        this.b = connectivityManager;
        this.f73383c = mVar;
        androidx.work.impl.constraints.d dVar = new androidx.work.impl.constraints.d(this, 1);
        this.f73384d = dVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), dVar);
    }

    public a(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        this.f73382a = 0;
        cVar.getClass();
        kVar.getClass();
        this.b = cVar;
        this.f73383c = kVar;
        this.f73384d = LazyKt.lazy(new q(this));
    }

    public a(int i2, String str, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.f73382a = 10;
        this.b = str;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f73383c = listUnmodifiableList;
        this.f73384d = bArr;
    }

    public a(String str) {
        this.f73382a = 15;
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
        this.f73383c = bVar;
        this.f73384d = bVar;
        this.b = str;
    }

    public a(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f73382a = 11;
        this.f73383c = arrayDeque;
        this.b = bufferedReader;
    }
}
