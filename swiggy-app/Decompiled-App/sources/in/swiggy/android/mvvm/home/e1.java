package in.swiggy.android.mvvm.home;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.Rational;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.camera.core.r1;
import androidx.camera.view.PreviewView$ImplementationMode;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.k2;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.shared.APIListener;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.internal.maps.zzc;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 implements androidx.appcompat.view.menu.l, androidx.appcompat.view.menu.y, androidx.camera.core.f1, androidx.compose.ui.window.u, androidx.recyclerview.widget.l0, AuthorizationListener, com.bumptech.glide.load.engine.cache.a, com.google.android.exoplayer2.text.f, com.google.android.exoplayer2.upstream.d0, com.google.android.gms.common.api.internal.s, androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f57568a;

    public e1(int i2) {
        switch (i2) {
            case 21:
                this.f57568a = new androidx.appcompat.app.t0();
                break;
            case 22:
                this.f57568a = new com.bumptech.glide.util.a(10);
                break;
            default:
                this.f57568a = new androidx.camera.core.streamsharing.h();
                break;
        }
    }

    public static OkHttpGlideModule C(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                if (objNewInstance instanceof OkHttpGlideModule) {
                    return (OkHttpGlideModule) objNewInstance;
                }
                kotlinx.io.a.s(defpackage.w.j(objNewInstance, "Expected instanceof GlideModule, but found: "));
                return null;
            } catch (IllegalAccessException e2) {
                M(cls, e2);
                throw null;
            } catch (InstantiationException e3) {
                M(cls, e3);
                throw null;
            } catch (NoSuchMethodException e4) {
                M(cls, e4);
                throw null;
            } catch (InvocationTargetException e5) {
                M(cls, e5);
                throw null;
            }
        } catch (ClassNotFoundException e6) {
            kotlinx.io.a.t("Unable to find GlideModule implementation", e6);
            return null;
        }
    }

    public static void M(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(androidx.compose.ui.unit.a.m(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    public void A() {
        long j2;
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) this.f57568a;
        synchronized (com.google.android.exoplayer2.util.b.f19699f) {
            try {
                j2 = com.google.android.exoplayer2.util.b.f19700g ? com.google.android.exoplayer2.util.b.f19701h : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        fVar.L = j2;
        fVar.y(true);
    }

    public ArrayList B() {
        if (Log.isLoggable("ManifestParser", 3)) {
            LogInstrumentation.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            Context context = (Context) this.f57568a;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    LogInstrumentation.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(C(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            LogInstrumentation.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    LogInstrumentation.d("ManifestParser", "Finished loading Glide modules");
                    return arrayList;
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                LogInstrumentation.d("ManifestParser", "Got null app info metadata");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e2) {
            retrofit2.b.c("Unable to find metadata to parse GlideModules", e2);
            return null;
        }
    }

    public void D() {
        androidx.camera.core.streamsharing.h hVar = (androidx.camera.core.streamsharing.h) this.f57568a;
        androidx.compose.ui.input.pointer.util.d dVar = (androidx.compose.ui.input.pointer.util.d) hVar.b;
        androidx.compose.ui.input.pointer.util.a[] aVarArr = (androidx.compose.ui.input.pointer.util.a[]) dVar.f7587e;
        kotlin.collections.u.l(0, aVarArr.length, null, aVarArr);
        dVar.b = 0;
        androidx.compose.ui.input.pointer.util.d dVar2 = (androidx.compose.ui.input.pointer.util.d) hVar.f1918c;
        androidx.compose.ui.input.pointer.util.a[] aVarArr2 = (androidx.compose.ui.input.pointer.util.a[]) dVar2.f7587e;
        kotlin.collections.u.l(0, aVarArr2.length, null, aVarArr2);
        dVar2.b = 0;
        hVar.f1917a = 0L;
    }

    public void E(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(2, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void F(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(16, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void G(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(18, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void H(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(3, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void I(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(4, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void J(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(20, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void K(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(1, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public void L(boolean z) {
        try {
            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) this.f57568a;
            Parcel parcelZza = bVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            bVar.zzc(5, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    @Override // androidx.compose.ui.window.u
    public long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        long j4 = ((androidx.compose.ui.unit.k) ((Function0) this.f57568a).invoke()).f8732a;
        int iX = in.swiggy.android.feature.fingerprint.e.x(lVar.f8734a + ((int) (j4 >> 32)), (int) (j3 >> 32), (int) (j2 >> 32), layoutDirection == LayoutDirection.Ltr);
        return (((long) in.swiggy.android.feature.fingerprint.e.x(lVar.b + ((int) (j4 & 4294967295L)), (int) (j3 & 4294967295L), (int) (j2 & 4294967295L), true)) & 4294967295L) | (((long) iX) << 32);
    }

    @Override // com.google.android.gms.common.api.internal.s
    public void accept(Object obj, Object obj2) throws RemoteException {
        com.google.android.gms.common.internal.service.a aVar = (com.google.android.gms.common.internal.service.a) ((com.google.android.gms.common.internal.service.c) obj).getService();
        TelemetryData telemetryData = (TelemetryData) this.f57568a;
        Parcel parcelZaa = aVar.zaa();
        zac.zab(parcelZaa, telemetryData);
        aVar.zad(1, parcelZaa);
        ((com.google.android.gms.tasks.i) obj2).b(null);
    }

    @Override // androidx.appcompat.view.menu.y
    public void b(androidx.appcompat.view.menu.n nVar, boolean z) {
        if (nVar instanceof androidx.appcompat.view.menu.f0) {
            ((androidx.appcompat.view.menu.f0) nVar).z.l().d(false);
        }
        androidx.appcompat.view.menu.y yVar = ((androidx.appcompat.widget.m) this.f57568a).f744e;
        if (yVar != null) {
            yVar.b(nVar, z);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public com.bumptech.glide.load.engine.cache.b build() {
        File cacheDir = ((Context) ((i.c) this.f57568a).b).getCacheDir();
        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
        if (file != null && (file.isDirectory() || file.mkdirs())) {
            return new com.bumptech.glide.load.engine.cache.e(file);
        }
        return null;
    }

    @Override // androidx.camera.core.f1
    public void c(r1 r1Var) {
        androidx.camera.view.i rVar;
        if (!in.swiggy.android.nux.fragments.b.R()) {
            androidx.compose.ui.graphics.b.d(((androidx.camera.view.h) this.f57568a).getContext()).execute(new androidx.appcompat.app.q(23, this, r1Var));
            return;
        }
        in.swiggy.android.instamart_widgets.di.b.s("PreviewView", "Surface requested by Preview.");
        androidx.camera.core.impl.v vVar = r1Var.f1862d;
        ((androidx.camera.view.h) this.f57568a).f2000i = vVar.h();
        androidx.camera.view.j jVar = ((androidx.camera.view.h) this.f57568a).f1999h;
        Rect rectB = vVar.e().b();
        jVar.getClass();
        jVar.f1317a = new Rational(rectB.width(), rectB.height());
        synchronized (jVar) {
            jVar.f2010c = rectB;
        }
        r1Var.b(androidx.compose.ui.graphics.b.d(((androidx.camera.view.h) this.f57568a).getContext()), new androidx.camera.core.impl.i0(1, this, vVar, r1Var));
        androidx.camera.view.h hVar = (androidx.camera.view.h) this.f57568a;
        androidx.camera.view.i iVar = hVar.b;
        PreviewView$ImplementationMode previewView$ImplementationMode = hVar.f1993a;
        if (!(iVar instanceof androidx.camera.view.r) || androidx.camera.view.h.b(r1Var, previewView$ImplementationMode)) {
            androidx.camera.view.h hVar2 = (androidx.camera.view.h) this.f57568a;
            boolean zB = androidx.camera.view.h.b(r1Var, hVar2.f1993a);
            androidx.camera.view.h hVar3 = (androidx.camera.view.h) this.f57568a;
            androidx.camera.view.e eVar = hVar3.f1995d;
            if (zB) {
                androidx.camera.view.t tVar = new androidx.camera.view.t(hVar3, eVar);
                tVar.f2032i = false;
                tVar.f2034k = new AtomicReference();
                rVar = tVar;
            } else {
                rVar = new androidx.camera.view.r(hVar3, eVar);
            }
            hVar2.b = rVar;
        }
        androidx.camera.core.impl.u uVarH = vVar.h();
        androidx.camera.view.h hVar4 = (androidx.camera.view.h) this.f57568a;
        androidx.camera.view.c cVar = new androidx.camera.view.c(uVarH, hVar4.f1997f, hVar4.b);
        ((androidx.camera.view.h) this.f57568a).f1998g.set(cVar);
        vVar.k().b(androidx.compose.ui.graphics.b.d(((androidx.camera.view.h) this.f57568a).getContext()), cVar);
        ((androidx.camera.view.h) this.f57568a).b.e(r1Var, new androidx.camera.core.impl.i0(2, this, cVar, vVar));
        androidx.camera.view.h hVar5 = (androidx.camera.view.h) this.f57568a;
        if (hVar5.indexOfChild(hVar5.f1994c) == -1) {
            androidx.camera.view.h hVar6 = (androidx.camera.view.h) this.f57568a;
            hVar6.addView(hVar6.f1994c);
        }
    }

    @Override // androidx.recyclerview.widget.l0
    public void d(int i2, int i3) {
        ((androidx.recyclerview.widget.v0) this.f57568a).k(i2, i3);
    }

    @Override // androidx.recyclerview.widget.l0
    public void e(int i2, int i3) {
        ((androidx.recyclerview.widget.v0) this.f57568a).l(i2, i3);
    }

    @Override // androidx.recyclerview.widget.l0
    public void f(int i2, int i3, Object obj) {
        ((androidx.recyclerview.widget.v0) this.f57568a).f11568a.d(i2, i3, obj);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        com.google.android.material.bottomsheet.g gVar = (com.google.android.material.bottomsheet.g) this.f57568a;
        com.google.android.material.bottomsheet.f fVar = gVar.o;
        if (fVar != null) {
            gVar.f21958g.P.remove(fVar);
        }
        com.google.android.material.bottomsheet.f fVar2 = new com.google.android.material.bottomsheet.f(gVar.f21961j, k2Var);
        gVar.o = fVar2;
        gVar.f21958g.s(fVar2);
        return k2Var;
    }

    @Override // androidx.recyclerview.widget.l0
    public void i(int i2, int i3) {
        ((androidx.recyclerview.widget.v0) this.f57568a).f11568a.c(i2, i3);
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        return j2 >= 0 ? (List) this.f57568a : Collections.EMPTY_LIST;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean l(androidx.appcompat.view.menu.n nVar, MenuItem menuItem) {
        return false;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public void m(com.google.android.exoplayer2.upstream.f0 f0Var, long j2, long j3) {
        boolean z;
        e1 e1Var = (e1) this.f57568a;
        synchronized (com.google.android.exoplayer2.util.b.f19699f) {
            z = com.google.android.exoplayer2.util.b.f19700g;
        }
        if (z) {
            e1Var.A();
            return;
        }
        IOException iOException = new IOException(new ConcurrentModificationException());
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) e1Var.f57568a;
        com.google.android.exoplayer2.util.b.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        fVar.y(true);
    }

    @Override // androidx.appcompat.view.menu.l
    public void n(androidx.appcompat.view.menu.n nVar) {
        androidx.appcompat.app.u0 u0Var = (androidx.appcompat.app.u0) this.f57568a;
        boolean zP = u0Var.f319a.f659a.p();
        Window.Callback callback = u0Var.b;
        if (zP) {
            callback.onPanelClosed(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        } else if (callback.onPreparePanel(0, null, nVar)) {
            callback.onMenuOpened(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        com.google.android.exoplayer2.util.c.e(i2 == 0);
        return 0L;
    }

    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.api.CancellableListener
    public /* bridge */ /* synthetic */ void onCancel(Object obj) {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onError(AuthError authError) {
        APIListener aPIListener = (APIListener) this.f57568a;
        if (aPIListener != null) {
            aPIListener.onError(authError);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onSuccess(Bundle bundle) {
        APIListener aPIListener = (APIListener) this.f57568a;
        if (aPIListener != null) {
            aPIListener.onSuccess(bundle);
        }
    }

    public void p(int i2, boolean z) {
        androidx.appcompat.app.t0 t0Var = (androidx.appcompat.app.t0) this.f57568a;
        if (z) {
            t0Var.a(i2);
        } else {
            t0Var.getClass();
        }
    }

    public long q(long j2) {
        androidx.camera.core.streamsharing.h hVar = (androidx.camera.core.streamsharing.h) this.f57568a;
        hVar.getClass();
        if (androidx.compose.ui.unit.q.c(j2) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || androidx.compose.ui.unit.q.d(j2) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            androidx.compose.ui.internal.a.c("maximumVelocity should be a positive value. You specified=" + ((Object) androidx.compose.ui.unit.q.h(j2)));
        }
        return com.facebook.appevents.codeless.i.k(((androidx.compose.ui.input.pointer.util.d) hVar.b).b(androidx.compose.ui.unit.q.c(j2)), ((androidx.compose.ui.input.pointer.util.d) hVar.f1918c).b(androidx.compose.ui.unit.q.d(j2)));
    }

    public coil.disk.f r() {
        coil.disk.b bVarE;
        androidx.compose.foundation.lazy.layout.r1 r1Var = (androidx.compose.foundation.lazy.layout.r1) this.f57568a;
        coil.disk.d dVar = (coil.disk.d) r1Var.f4071e;
        synchronized (dVar) {
            r1Var.i(true);
            bVarE = dVar.e(((coil.disk.a) r1Var.f4069c).f13146a);
        }
        if (bVarE == null) {
            return null;
        }
        return new coil.disk.f(bVarE);
    }

    public void s(byte b) {
        ((Parcel) this.f57568a).writeByte(b);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public com.caverock.androidsvg.n t(com.google.android.exoplayer2.upstream.f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) ((e1) this.f57568a).f57568a;
        com.google.android.exoplayer2.util.b.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        fVar.y(true);
        return com.google.android.exoplayer2.upstream.h0.f19584e;
    }

    @Override // androidx.appcompat.view.menu.y
    public boolean u(androidx.appcompat.view.menu.n nVar) {
        androidx.appcompat.widget.m mVar = (androidx.appcompat.widget.m) this.f57568a;
        if (nVar == mVar.f742c) {
            return false;
        }
        ((androidx.appcompat.view.menu.f0) nVar).A.getClass();
        androidx.appcompat.view.menu.y yVar = mVar.f744e;
        if (yVar != null) {
            return yVar.u(nVar);
        }
        return false;
    }

    public void v(float f2) {
        ((Parcel) this.f57568a).writeFloat(f2);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return 1;
    }

    public void x(long j2) {
        long jB = androidx.compose.ui.unit.o.b(j2);
        byte b = 0;
        if (!androidx.compose.ui.unit.p.a(jB, 0L)) {
            if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
                b = 1;
            } else if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        s(b);
        if (androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j2), 0L)) {
            return;
        }
        v(androidx.compose.ui.unit.o.c(j2));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    public KeyCommand y(KeyEvent keyEvent) {
        KeyCommand keyCommand;
        KeyCommand keyCommand2;
        int iQ = in.swiggy.android.widget.clustercard.di.a.q(keyEvent);
        long jB = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
        if (androidx.compose.ui.input.key.a.a(jB, androidx.compose.ui.input.key.a.s)) {
            if (iQ == 0 || iQ == 8 || iQ == 12) {
                keyCommand = KeyCommand.DELETE_PREV_CHAR;
            } else if (iQ == 2 || iQ == 10) {
                keyCommand = KeyCommand.DELETE_PREV_WORD;
            } else {
                keyCommand = null;
            }
        } else if ((androidx.compose.ui.input.key.a.a(jB, androidx.compose.ui.input.key.a.r) || androidx.compose.ui.input.key.a.a(jB, androidx.compose.ui.input.key.a.E)) && (iQ == 0 || iQ == 8 || iQ == 2 || iQ == 10)) {
            keyCommand = KeyCommand.NEW_LINE;
        } else {
            keyCommand = null;
        }
        if (keyCommand != null) {
            return keyCommand;
        }
        int iQ2 = in.swiggy.android.widget.clustercard.di.a.q(keyEvent);
        if (iQ2 == 10) {
            long jB2 = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
            if (androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.f7468f) || androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.H)) {
                keyCommand2 = KeyCommand.SELECT_LEFT_WORD;
            } else if (androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.f7469g) || androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.I)) {
                keyCommand2 = KeyCommand.SELECT_RIGHT_WORD;
            } else if (androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.f7466d) || androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.F)) {
                keyCommand2 = KeyCommand.SELECT_PREV_PARAGRAPH;
            } else if (androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.f7467e) || androidx.compose.ui.input.key.a.a(jB2, androidx.compose.ui.input.key.a.G)) {
                keyCommand2 = KeyCommand.SELECT_NEXT_PARAGRAPH;
            } else {
                keyCommand2 = null;
            }
        } else if (iQ2 == 2) {
            long jB3 = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
            if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.f7468f) || androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.H)) {
                keyCommand2 = KeyCommand.LEFT_WORD;
            } else if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.f7469g) || androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.I)) {
                keyCommand2 = KeyCommand.RIGHT_WORD;
            } else if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.f7466d) || androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.F)) {
                keyCommand2 = KeyCommand.PREV_PARAGRAPH;
            } else if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.f7467e) || androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.G)) {
                keyCommand2 = KeyCommand.NEXT_PARAGRAPH;
            } else if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.f7473k)) {
                keyCommand2 = KeyCommand.DELETE_PREV_CHAR;
            } else if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.t)) {
                keyCommand2 = KeyCommand.DELETE_NEXT_WORD;
            } else if (androidx.compose.ui.input.key.a.a(jB3, androidx.compose.ui.input.key.a.B)) {
                keyCommand2 = KeyCommand.DESELECT;
            } else {
                keyCommand2 = null;
            }
        } else if (iQ2 == 8) {
            long jB4 = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
            if (androidx.compose.ui.input.key.a.a(jB4, androidx.compose.ui.input.key.a.v) || androidx.compose.ui.input.key.a.a(jB4, androidx.compose.ui.input.key.a.J)) {
                keyCommand2 = KeyCommand.SELECT_LINE_START;
            } else if (androidx.compose.ui.input.key.a.a(jB4, androidx.compose.ui.input.key.a.w) || androidx.compose.ui.input.key.a.a(jB4, androidx.compose.ui.input.key.a.K)) {
                keyCommand2 = KeyCommand.SELECT_LINE_END;
            } else {
                keyCommand2 = null;
            }
        } else if (iQ2 == 1 && androidx.compose.ui.input.key.a.a(in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode()), androidx.compose.ui.input.key.a.t)) {
            keyCommand2 = KeyCommand.DELETE_TO_LINE_END;
        } else {
            keyCommand2 = null;
        }
        if (keyCommand2 != null) {
            return keyCommand2;
        }
        int iQ3 = in.swiggy.android.widget.clustercard.di.a.q(keyEvent);
        if (iQ3 == 10) {
            if (androidx.compose.ui.input.key.a.a(in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode()), androidx.compose.ui.input.key.a.o)) {
                return KeyCommand.REDO;
            }
            return null;
        }
        if (iQ3 == 2) {
            long jB5 = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
            if (androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.f7472j) || androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.x) || androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.N)) {
                return KeyCommand.COPY;
            }
            if (androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.f7474l)) {
                return KeyCommand.PASTE;
            }
            if (androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.f7475m)) {
                return KeyCommand.CUT;
            }
            if (androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.f7471i)) {
                return KeyCommand.SELECT_ALL;
            }
            if (androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.n)) {
                return KeyCommand.REDO;
            }
            if (androidx.compose.ui.input.key.a.a(jB5, androidx.compose.ui.input.key.a.o)) {
                return KeyCommand.UNDO;
            }
            return null;
        }
        if (iQ3 == 8) {
            long jB6 = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.f7468f) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.H)) {
                return KeyCommand.SELECT_LEFT_CHAR;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.f7469g) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.I)) {
                return KeyCommand.SELECT_RIGHT_CHAR;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.f7466d) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.F)) {
                return KeyCommand.SELECT_UP;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.f7467e) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.G)) {
                return KeyCommand.SELECT_DOWN;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.C) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.L)) {
                return KeyCommand.SELECT_PAGE_UP;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.D) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.M)) {
                return KeyCommand.SELECT_PAGE_DOWN;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.v) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.J)) {
                return KeyCommand.SELECT_LINE_START;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.w) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.K)) {
                return KeyCommand.SELECT_LINE_END;
            }
            if (androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.x) || androidx.compose.ui.input.key.a.a(jB6, androidx.compose.ui.input.key.a.N)) {
                return KeyCommand.PASTE;
            }
            return null;
        }
        if (iQ3 != 0) {
            return null;
        }
        long jB7 = in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.f7468f) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.H)) {
            return KeyCommand.LEFT_CHAR;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.f7469g) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.I)) {
            return KeyCommand.RIGHT_CHAR;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.f7466d) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.F)) {
            return KeyCommand.UP;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.f7467e) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.G)) {
            return KeyCommand.DOWN;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.f7470h)) {
            return KeyCommand.CENTER;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.C) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.L)) {
            return KeyCommand.PAGE_UP;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.D) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.M)) {
            return KeyCommand.PAGE_DOWN;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.v) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.J)) {
            return KeyCommand.LINE_START;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.w) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.K)) {
            return KeyCommand.LINE_END;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.r) || androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.E)) {
            return KeyCommand.NEW_LINE;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.s)) {
            return KeyCommand.DELETE_PREV_CHAR;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.t)) {
            return KeyCommand.DELETE_NEXT_CHAR;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.A)) {
            return KeyCommand.PASTE;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.y)) {
            return KeyCommand.CUT;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.z)) {
            return KeyCommand.COPY;
        }
        if (androidx.compose.ui.input.key.a.a(jB7, androidx.compose.ui.input.key.a.p)) {
            return KeyCommand.TAB;
        }
        return null;
    }

    public androidx.compose.ui.layout.a1 z(androidx.compose.ui.layout.y yVar, androidx.compose.ui.node.i1 i1Var, long j2) {
        return ((androidx.compose.ui.node.w) this.f57568a).i(yVar, i1Var, j2);
    }

    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener
    public void onCancel(Bundle bundle) {
    }

    public e1(Context context, int i2) {
        switch (i2) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.f57568a = new i.c(context, 22);
                break;
            default:
                context.getClass();
                androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
                qVarE.getClass();
                this.f57568a = qVarE;
                break;
        }
    }

    public /* synthetic */ e1(Object obj) {
        this.f57568a = obj;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public void j(com.google.android.exoplayer2.upstream.f0 f0Var, long j2, long j3, boolean z) {
    }
}
