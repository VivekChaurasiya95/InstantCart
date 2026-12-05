package i;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.view.MenuItem;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a3;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.q;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.utils.futures.k;
import androidx.compose.animation.core.c0;
import androidx.compose.animation.core.p;
import androidx.compose.animation.u0;
import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.node.i1;
import androidx.compose.ui.unit.o;
import androidx.core.view.s;
import androidx.fragment.app.s0;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.a0;
import androidx.work.z;
import com.amazon.android.apay.commonlibrary.commonlib.arcus.AppConfigWorker;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.shared.APIListener;
import com.amazonaws.mobileconnectors.remoteconfiguration.Configuration;
import com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback;
import com.bumptech.glide.manager.RequestManagerFragment;
import com.bumptech.glide.manager.m;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.datatransport.cct.internal.r;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.source.g1;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.o0;
import com.google.common.util.concurrent.j;
import in.swiggy.android.mvvm.home.e1;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import j$.util.Base64;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import kotlin.collections.CollectionsKt;
import kotlin.v;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements a3, l, androidx.camera.core.impl.utils.futures.a, p, androidx.arch.core.util.a, coil.target.b, ConfigurationSyncCallback, APIListener, m, g1, d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f27501c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27502a;
    public Object b;

    public c(int i2) {
        this.f27502a = i2;
        switch (i2) {
            case 5:
                this.b = (ExtraSupportedSurfaceCombinationsQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ExtraSupportedSurfaceCombinationsQuirk.class);
                break;
            case 16:
                this.b = new AtomicBoolean(false);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.b = new HashSet();
                break;
            default:
                this.b = new WeakHashMap();
                break;
        }
    }

    public static synchronized c C() {
        try {
            if (f27501c == null) {
                f27501c = new c(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f27501c;
    }

    public com.google.android.exoplayer2.drm.h A() {
        return null;
    }

    public DrmSession$DrmSessionException B() {
        return (DrmSession$DrmSessionException) this.b;
    }

    public Typeface D() {
        return (Typeface) this.b;
    }

    public UUID E() {
        return com.google.android.exoplayer2.h.f17823a;
    }

    public int F() {
        return 1;
    }

    public boolean G(int i2) {
        if (i2 >= 0) {
            o1 o1Var = (o1) this.b;
            if (i2 < o1Var.f4037a) {
            }
        }
        return false;
    }

    public a1 H(androidx.compose.ui.layout.e eVar, i1 i1Var, long j2) {
        return ((u0) ((androidx.compose.ui.layout.f) this.b)).a1(eVar, i1Var, j2);
    }

    public boolean J(String str) {
        return false;
    }

    public String K(String str) {
        byte[] bArrDecode;
        Deobfuscator$devicefingerprint$Release.getString(-52636674807171L);
        Deobfuscator$devicefingerprint$Release.getString(-52671034545539L);
        String string = Deobfuscator$devicefingerprint$Release.getString(-52713984218499L);
        try {
            ((in.swiggy.android.discovery.sheets.a) this.b).getClass();
            String strG = in.swiggy.android.discovery.sheets.a.G();
            if (Build.VERSION.SDK_INT >= 26) {
                bArrDecode = Base64.getDecoder().decode(strG);
                Deobfuscator$devicefingerprint$Release.getString(-52718279185795L);
                bArrDecode.getClass();
            } else {
                bArrDecode = android.util.Base64.decode(strG, 2);
                Deobfuscator$devicefingerprint$Release.getString(-52937322517891L);
                bArrDecode.getClass();
            }
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(Deobfuscator$devicefingerprint$Release.getString(-53156365849987L)).generatePublic(new X509EncodedKeySpec(bArrDecode));
            Charset charset = StandardCharsets.UTF_8;
            Deobfuscator$devicefingerprint$Release.getString(-53173545719171L);
            charset.getClass();
            byte[] bytes = str.getBytes(charset);
            Deobfuscator$devicefingerprint$Release.getString(-53199315522947L);
            bytes.getClass();
            Cipher cipher = Cipher.getInstance(Deobfuscator$devicefingerprint$Release.getString(-53388294083971L));
            cipher.init(1, publicKeyGeneratePublic);
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Deobfuscator$devicefingerprint$Release.getString(-53478488397187L);
            bArrDoFinal.getClass();
            return com.bureau.base.g.a(bArrDoFinal);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public void L(r rVar) {
        this.b = rVar;
    }

    public boolean M() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = (TorchFlashRequiredFor3aUpdateQuirk) this.b;
        boolean z = false;
        if (torchFlashRequiredFor3aUpdateQuirk != null) {
            if (!(Build.VERSION.SDK_INT >= 28 && q.q(torchFlashRequiredFor3aUpdateQuirk.f1024a, 5) == 5)) {
                z = true;
            }
        }
        in.swiggy.android.instamart_widgets.di.b.s("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z);
        return z;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public j apply(Object obj) {
        return k.c(((androidx.arch.core.util.a) this.b).mo2apply(obj));
    }

    @Override // com.google.android.exoplayer2.source.g1
    public long c() {
        long jMin = Long.MAX_VALUE;
        for (g1 g1Var : (g1[]) this.b) {
            long jC = g1Var.c();
            if (jC != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jC);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public boolean e() {
        for (g1 g1Var : (g1[]) this.b) {
            if (g1Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.target.b
    public void f(Drawable drawable) {
        coil.compose.j jVar = (coil.compose.j) this.b;
        jVar.l(new coil.compose.e(drawable == null ? null : jVar.k(drawable)));
    }

    @Override // androidx.compose.animation.core.p
    public c0 get(int i2) {
        return (c0) this.b;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public void j(f0 f0Var, long j2, long j3, boolean z) {
        ((com.google.android.exoplayer2.source.dash.f) this.b).x((k0) f0Var, j3);
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean l(n nVar, MenuItem menuItem) {
        return false;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public void m(f0 f0Var, long j2, long j3) {
        k0 k0Var = (k0) f0Var;
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) this.b;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        fVar.n.getClass();
        fVar.q.j(uVar, k0Var.f19593c);
        fVar.L = ((Long) k0Var.f19596f).longValue() - j2;
        fVar.y(true);
    }

    @Override // androidx.appcompat.view.menu.l
    public void n(n nVar) {
        Toolbar toolbar = (Toolbar) this.b;
        androidx.appcompat.widget.m mVar = toolbar.f614a.t;
        if (mVar == null || !mVar.k()) {
            Iterator it = toolbar.G.b.iterator();
            while (it.hasNext()) {
                ((s0) ((s) it.next())).f10786a.dispatchPrepareOptionsMenu(nVar);
            }
        }
        e1 e1Var = toolbar.O;
        if (e1Var != null) {
            e1Var.n(nVar);
        }
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback
    public void onConfigurationModified(Configuration configuration) {
        configuration.getClass();
        e1 e1Var = (e1) this.b;
        JSONObject asJsonObject = configuration.getAsJsonObject();
        Long lValueOf = asJsonObject != null ? Long.valueOf(asJsonObject.optLong("syncInterval", 900000L)) : null;
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 900000L;
        e1Var.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        z zVar = new z(AppConfigWorker.class, jLongValue, timeUnit);
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.NOT_REQUIRED;
        zVar.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        ((androidx.work.impl.q) e1Var.f57568a).b("AppConfigWorker", ExistingPeriodicWorkPolicy.REPLACE, (a0) ((z) zVar.e(BackoffPolicy.LINEAR, 10000L, timeUnit)).b()).getClass();
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback
    public void onConfigurationUnmodified(Configuration configuration) {
        configuration.getClass();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onError(AuthError authError) {
        ((com.amazon.identity.auth.device.authorization.d) this.b).b.onError(authError);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback
    public void onFailure(Exception exc) {
        exc.getMessage();
        androidx.work.impl.q qVar = (androidx.work.impl.q) ((e1) this.b).f57568a;
        qVar.getClass();
        androidx.work.impl.utils.d.d(qVar, "AppConfigWorker");
    }

    @Override // androidx.appcompat.widget.a3
    public boolean onMenuItemClick(MenuItem menuItem) {
        return ((androidx.appcompat.app.u0) this.b).b.onMenuItemSelected(0, menuItem);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onSuccess(Bundle bundle) {
        ((com.amazon.identity.auth.device.authorization.d) this.b).b.onSuccess(bundle);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback
    public void onThrottle(long j2) {
        if (j2 > 900000) {
            androidx.work.impl.q qVar = (androidx.work.impl.q) ((e1) this.b).f57568a;
            qVar.getClass();
            androidx.work.impl.utils.d.d(qVar, "AppConfigWorker");
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public boolean p(long j2) {
        boolean zP;
        boolean z = false;
        do {
            long jC = c();
            if (jC == Long.MIN_VALUE) {
                return z;
            }
            zP = false;
            for (g1 g1Var : (g1[]) this.b) {
                long jC2 = g1Var.c();
                boolean z2 = jC2 != Long.MIN_VALUE && jC2 <= j2;
                if (jC2 == jC || z2) {
                    zP |= g1Var.p(j2);
                }
            }
            z |= zP;
        } while (zP);
        return z;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public long s() {
        long jMin = Long.MAX_VALUE;
        for (g1 g1Var : (g1[]) this.b) {
            long jS = g1Var.s();
            if (jS != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jS);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        k0 k0Var = (k0) f0Var;
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) this.b;
        com.android.volley.toolbox.d dVar = fVar.q;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        dVar.n(new u(o0Var.f19637c, o0Var.f19638d, j3), k0Var.f19593c, iOException, true);
        fVar.n.getClass();
        com.google.android.exoplayer2.util.b.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        fVar.y(true);
        return h0.f19584e;
    }

    public String toString() {
        switch (this.f27502a) {
            case 23:
                return super.toString() + "{fragment=" + ((RequestManagerFragment) this.b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public void w(long j2) {
        for (g1 g1Var : (g1[]) this.b) {
            g1Var.w(j2);
        }
    }

    public com.google.android.datatransport.cct.internal.s x() {
        return new com.google.android.datatransport.cct.internal.s((r) this.b);
    }

    public long y() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        long j2 = ((Parcel) this.b).readLong();
        long j3 = 63 & j2;
        if (j3 >= 16) {
            j2 = (j2 & (-64)) | (j3 + 1);
        }
        kotlin.u uVar = v.b;
        return j2;
    }

    public long z() {
        long j2;
        Parcel parcel = (Parcel) this.b;
        byte b = parcel.readByte();
        if (b == 1) {
            j2 = 4294967296L;
        } else {
            j2 = b == 2 ? 8589934592L : 0L;
        }
        return androidx.compose.ui.unit.p.a(j2, 0L) ? o.f8739c : com.google.android.gms.dynamite.f.F0(j2, parcel.readFloat());
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public Object mo2apply(Object obj) {
        return (androidx.activity.result.g) this.b;
    }

    public void I(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
    }

    @Override // coil.target.b
    public void a(Drawable drawable) {
    }

    @Override // coil.target.b
    public void q(Drawable drawable) {
    }

    public void v(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
    }

    public c(in.swiggy.android.discovery.sheets.a aVar) {
        this.f27502a = 24;
        Deobfuscator$devicefingerprint$Release.getString(-52542185526659L);
        this.b = aVar;
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f27502a = i2;
        this.b = obj;
    }

    public /* synthetic */ c(int i2, boolean z) {
        this.f27502a = i2;
    }

    public c(Context context) {
        this.f27502a = 20;
        context.getClass();
        this.b = new e1(context, 17);
    }

    public c(f1 f1Var) {
        this.f27502a = 6;
        this.b = (TorchFlashRequiredFor3aUpdateQuirk) f1Var.b(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public c(CameraDevice cameraDevice, Handler handler) {
        this.f27502a = 4;
        if (Build.VERSION.SDK_INT >= 28) {
            cameraDevice.getClass();
            this.b = new androidx.camera.camera2.internal.compat.n(cameraDevice, null);
        } else {
            this.b = new in.swiggy.android.mndutils.m(cameraDevice, new androidx.camera.camera2.internal.compat.o(handler));
        }
    }

    public c(String str) {
        this.f27502a = 10;
        Parcel parcelObtain = Parcel.obtain();
        this.b = parcelObtain;
        byte[] bArrDecode = android.util.Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }
}
