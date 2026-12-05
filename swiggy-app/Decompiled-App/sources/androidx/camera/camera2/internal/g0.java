package androidx.camera.camera2.internal;

import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.core.CameraState$Type;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.CameraInternal$State;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements androidx.camera.core.impl.v {
    public final HashSet A;
    public androidx.camera.core.impl.n B;
    public final Object C;
    public boolean D;
    public final s1 E;
    public final androidx.camera.camera2.internal.compat.params.d F;
    public final h2 G;
    public final e H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f1076a;
    public final androidx.camera.camera2.internal.compat.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f1077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.d f1078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Camera2CameraImpl$InternalState f1079e = Camera2CameraImpl$InternalState.INITIALIZED;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.network.f f1080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f1081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f1082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0 f1083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f1084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CameraDevice f1085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public r1 f1087m;
    public final LinkedHashMap n;
    public int o;
    public final a0 p;
    public final androidx.camera.camera2.internal.concurrent.a q;
    public final androidx.camera.core.impl.a0 r;
    public final boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public f2 x;
    public final f2 y;
    public final f2 z;

    public g0(Context context, androidx.camera.camera2.internal.compat.r rVar, String str, j0 j0Var, androidx.camera.camera2.internal.concurrent.a aVar, androidx.camera.core.impl.a0 a0Var, Executor executor, Handler handler, s1 s1Var, long j2) throws CameraUnavailableException {
        com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(2);
        this.f1080f = fVar;
        this.f1086l = 0;
        new AtomicInteger(0);
        this.n = new LinkedHashMap();
        this.o = 0;
        this.u = false;
        this.v = false;
        int i2 = 1;
        this.w = true;
        this.A = new HashSet();
        this.B = androidx.camera.core.impl.q.f1525a;
        this.C = new Object();
        this.D = false;
        this.H = new e(this);
        this.b = rVar;
        this.q = aVar;
        this.r = a0Var;
        androidx.camera.core.impl.utils.executor.d dVar = new androidx.camera.core.impl.utils.executor.d(handler);
        this.f1078d = dVar;
        androidx.camera.core.impl.utils.executor.k kVar = new androidx.camera.core.impl.utils.executor.k(executor);
        this.f1077c = kVar;
        this.f1083i = new f0(this, kVar, dVar, j2);
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
        bVar.b = new LinkedHashMap();
        bVar.f23455a = str;
        this.f1076a = bVar;
        ((MutableLiveData) fVar.b).postValue(new androidx.camera.core.impl.u0(CameraInternal$State.CLOSED));
        e eVar = new e(a0Var);
        this.f1081g = eVar;
        f2 f2Var = new f2();
        f2Var.b = new Object();
        f2Var.f1068c = new LinkedHashSet();
        f2Var.f1069d = new LinkedHashSet();
        f2Var.f1070e = new LinkedHashSet();
        f2Var.f1071f = new i1(f2Var);
        f2Var.f1067a = kVar;
        this.y = f2Var;
        this.E = s1Var;
        try {
            androidx.camera.camera2.internal.compat.l lVarB = rVar.b(str);
            q qVar = new q(lVarB, dVar, kVar, new b0(this), j0Var.f1120i);
            this.f1082h = qVar;
            this.f1084j = j0Var;
            j0Var.k(qVar);
            j0Var.f1118g.a((MutableLiveData) eVar.b);
            this.F = androidx.camera.camera2.internal.compat.params.d.c(lVarB);
            this.f1087m = A();
            androidx.camera.core.impl.f1 f1Var = j0Var.f1120i;
            androidx.camera.core.impl.f1 f1Var2 = androidx.camera.camera2.internal.compat.quirk.b.f1028a;
            f2 f2Var2 = new f2();
            f2Var2.f1067a = kVar;
            f2Var2.b = dVar;
            f2Var2.f1068c = handler;
            f2Var2.f1069d = f2Var;
            f2Var2.f1070e = f1Var;
            f2Var2.f1071f = f1Var2;
            this.z = f2Var2;
            this.s = j0Var.f1120i.a(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.t = j0Var.f1120i.a(LegacyCameraSurfaceCleanupQuirk.class);
            a0 a0Var2 = new a0(this, str);
            this.p = a0Var2;
            b0 b0Var = new b0(this);
            synchronized (a0Var.b) {
                in.swiggy.android.feature.logout.a.o(!a0Var.f1418e.containsKey(this), "Camera is already registered: " + this);
                a0Var.f1418e.put(this, new androidx.camera.core.impl.z(kVar, b0Var, a0Var2));
            }
            rVar.f1030a.N(kVar, a0Var2);
            this.G = new h2(context, str, rVar, new in.swiggy.android.commonsui.ui.fragment.e(i2));
        } catch (CameraAccessExceptionCompat e2) {
            throw new CameraUnavailableException(e2);
        }
    }

    public static String w(int i2) {
        if (i2 == 0) {
            return "ERROR_NONE";
        }
        if (i2 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i2 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i2 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i2 != 4) {
            return i2 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static String x(f2 f2Var) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        f2Var.getClass();
        sb.append(f2Var.hashCode());
        return sb.toString();
    }

    public static String y(androidx.camera.core.t1 t1Var) {
        return t1Var.g() + t1Var.hashCode();
    }

    public final r1 A() {
        r1 r1Var;
        synchronized (this.C) {
            r1Var = new r1(this.F, this.f1084j.f1120i, false);
        }
        return r1Var;
    }

    public final void B(boolean z) {
        if (!z) {
            this.f1083i.f1065e.b = -1L;
        }
        this.f1083i.a();
        this.H.d();
        u("Opening camera.", null);
        F(Camera2CameraImpl$InternalState.OPENING);
        try {
            this.b.f1030a.L(this.f1084j.f1113a, this.f1077c, t());
        } catch (CameraAccessExceptionCompat e2) {
            u("Unable to open camera due to " + e2.getMessage(), null);
            if (e2.f949a == 10001) {
                G(Camera2CameraImpl$InternalState.INITIALIZED, new androidx.camera.core.e(7, e2), true);
                return;
            }
            e eVar = this.H;
            Camera2CameraImpl$InternalState camera2CameraImpl$InternalState = ((g0) eVar.b).f1079e;
            Camera2CameraImpl$InternalState camera2CameraImpl$InternalState2 = Camera2CameraImpl$InternalState.OPENING;
            g0 g0Var = (g0) eVar.b;
            if (camera2CameraImpl$InternalState != camera2CameraImpl$InternalState2) {
                g0Var.u("Don't need the onError timeout handler.", null);
                return;
            }
            g0Var.u("Camera waiting for onError.", null);
            eVar.d();
            eVar.f1055a = new io.ktor.client.plugins.api.c(eVar);
        } catch (SecurityException e3) {
            u("Unable to open camera due to " + e3.getMessage(), null);
            F(Camera2CameraImpl$InternalState.REOPENING);
            this.f1083i.b();
        }
    }

    public final void C() {
        int i2 = 0;
        int i3 = 1;
        in.swiggy.android.feature.logout.a.o(this.f1079e == Camera2CameraImpl$InternalState.OPENED, null);
        androidx.camera.core.impl.n1 n1VarQ = this.f1076a.q();
        if (!n1VarQ.f1514k || !n1VarQ.f1513j) {
            u("Unable to create capture session due to conflicting configurations", null);
            return;
        }
        if (!this.r.e(this.f1085k.getId(), this.q.f(this.f1085k.getId()))) {
            u("Unable to create capture session in camera operating mode = " + this.q.b, null);
            return;
        }
        HashMap map = new HashMap();
        Collection<androidx.camera.core.impl.o1> collectionW = this.f1076a.w();
        Collection collectionX = this.f1076a.x();
        androidx.camera.core.impl.c cVar = g2.f1089a;
        ArrayList arrayList = new ArrayList(collectionX);
        for (androidx.camera.core.impl.o1 o1Var : collectionW) {
            if (o1Var.f1522g.b.f1421a.containsKey(cVar) && o1Var.b().size() != 1) {
                in.swiggy.android.instamart_widgets.di.b.u("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(o1Var.b().size())));
                break;
            }
            if (o1Var.f1522g.b.f1421a.containsKey(cVar)) {
                int i4 = 0;
                for (androidx.camera.core.impl.o1 o1Var2 : collectionW) {
                    if (((androidx.camera.core.impl.w1) arrayList.get(i4)).x() == UseCaseConfigFactory$CaptureType.METERING_REPEATING) {
                        in.swiggy.android.feature.logout.a.o(!o1Var2.b().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put((androidx.camera.core.impl.h0) o1Var2.b().get(0), 1L);
                    } else if (o1Var2.f1522g.b.f1421a.containsKey(cVar) && !o1Var2.b().isEmpty()) {
                        map.put((androidx.camera.core.impl.h0) o1Var2.b().get(0), (Long) o1Var2.f1522g.b.e(cVar));
                    }
                    i4++;
                }
                break;
            }
        }
        r1 r1Var = this.f1087m;
        synchronized (r1Var.f1194a) {
            r1Var.f1204l = map;
        }
        r1 r1Var2 = this.f1087m;
        androidx.camera.core.impl.o1 o1VarB = n1VarQ.b();
        CameraDevice cameraDevice = this.f1085k;
        cameraDevice.getClass();
        f2 f2Var = this.z;
        com.google.common.util.concurrent.j jVarK = r1Var2.k(o1VarB, cameraDevice, new m2((androidx.camera.core.impl.f1) f2Var.f1070e, (androidx.camera.core.impl.f1) f2Var.f1071f, (f2) f2Var.f1069d, (androidx.camera.core.impl.utils.executor.k) f2Var.f1067a, (androidx.camera.core.impl.utils.executor.d) f2Var.b, (Handler) f2Var.f1068c));
        jVarK.addListener(new androidx.camera.core.impl.utils.futures.j(i2, jVarK, new z(this, r1Var2, i3)), this.f1077c);
    }

    public final void D() {
        if (this.x != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.x.getClass();
            sb.append(this.x.hashCode());
            String string = sb.toString();
            com.google.net.cronet.okhttptransport.b bVar = this.f1076a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.b;
            if (linkedHashMap.containsKey(string)) {
                androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) linkedHashMap.get(string);
                u1Var.f1543e = false;
                if (!u1Var.f1544f) {
                    linkedHashMap.remove(string);
                }
            }
            StringBuilder sb2 = new StringBuilder("MeteringRepeating");
            this.x.getClass();
            sb2.append(this.x.hashCode());
            String string2 = sb2.toString();
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) bVar.b;
            if (linkedHashMap2.containsKey(string2)) {
                androidx.camera.core.impl.u1 u1Var2 = (androidx.camera.core.impl.u1) linkedHashMap2.get(string2);
                u1Var2.f1544f = false;
                if (!u1Var2.f1543e) {
                    linkedHashMap2.remove(string2);
                }
            }
            f2 f2Var = this.x;
            f2Var.getClass();
            in.swiggy.android.instamart_widgets.di.b.s("MeteringRepeating", "MeteringRepeating clear!");
            androidx.camera.core.o1 o1Var = (androidx.camera.core.o1) f2Var.f1067a;
            if (o1Var != null) {
                o1Var.a();
            }
            f2Var.f1067a = null;
            this.x = null;
        }
    }

    public final void E() {
        androidx.camera.core.impl.o1 o1Var;
        List listUnmodifiableList;
        int i2 = 0;
        in.swiggy.android.feature.logout.a.o(this.f1087m != null, null);
        u("Resetting Capture Session", null);
        r1 r1Var = this.f1087m;
        synchronized (r1Var.f1194a) {
            o1Var = r1Var.f1198f;
        }
        synchronized (r1Var.f1194a) {
            listUnmodifiableList = Collections.unmodifiableList(r1Var.b);
        }
        r1 r1VarA = A();
        this.f1087m = r1VarA;
        r1VarA.m(o1Var);
        this.f1087m.i(listUnmodifiableList);
        if (this.f1079e.ordinal() != 8) {
            u("Skipping Capture Session state check due to current camera state: " + this.f1079e + " and previous session status: " + r1Var.g(), null);
        } else if (this.s && r1Var.g()) {
            u("Close camera before creating new session", null);
            F(Camera2CameraImpl$InternalState.REOPENING_QUIRK);
        }
        if (this.t && r1Var.g()) {
            u("ConfigAndClose is required when close the camera.", null);
            this.u = true;
        }
        r1Var.a();
        com.google.common.util.concurrent.j jVarL = r1Var.l();
        u("Releasing session in state " + this.f1079e.name(), null);
        this.n.put(r1Var, jVarL);
        jVarL.addListener(new androidx.camera.core.impl.utils.futures.j(i2, jVarL, new z(this, r1Var, i2)), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    public final void F(Camera2CameraImpl$InternalState camera2CameraImpl$InternalState) {
        G(camera2CameraImpl$InternalState, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void G(Camera2CameraImpl$InternalState camera2CameraImpl$InternalState, androidx.camera.core.e eVar, boolean z) {
        CameraInternal$State cameraInternal$State;
        CameraInternal$State cameraInternal$State2;
        androidx.camera.core.impl.z zVarA;
        HashMap map;
        androidx.camera.core.d dVar;
        u("Transitioning camera internal state: " + this.f1079e + " --> " + camera2CameraImpl$InternalState, null);
        if (com.bumptech.glide.d.b0()) {
            com.bumptech.glide.d.u0(camera2CameraImpl$InternalState.ordinal(), "CX:C2State[" + this + "]");
            if (eVar != null) {
                this.o++;
            }
            if (this.o > 0) {
                com.bumptech.glide.d.u0(eVar != null ? eVar.f1318a : 0, "CX:C2StateErrorCode[" + this + "]");
            }
        }
        this.f1079e = camera2CameraImpl$InternalState;
        switch (camera2CameraImpl$InternalState) {
            case RELEASED:
                cameraInternal$State = CameraInternal$State.RELEASED;
                break;
            case RELEASING:
                cameraInternal$State = CameraInternal$State.RELEASING;
                break;
            case INITIALIZED:
                cameraInternal$State = CameraInternal$State.CLOSED;
                break;
            case PENDING_OPEN:
                cameraInternal$State = CameraInternal$State.PENDING_OPEN;
                break;
            case CLOSING:
            case REOPENING_QUIRK:
                cameraInternal$State = CameraInternal$State.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                cameraInternal$State = CameraInternal$State.OPENING;
                break;
            case OPENED:
                cameraInternal$State = CameraInternal$State.OPEN;
                break;
            case CONFIGURED:
                cameraInternal$State = CameraInternal$State.CONFIGURED;
                break;
            default:
                com.facebook.appevents.h.j(camera2CameraImpl$InternalState, "Unknown state: ");
                return;
        }
        androidx.camera.core.impl.a0 a0Var = this.r;
        synchronized (a0Var.b) {
            try {
                int i2 = a0Var.f1419f;
                CameraInternal$State cameraInternal$State3 = CameraInternal$State.RELEASED;
                HashMap map2 = a0Var.f1418e;
                if (cameraInternal$State == cameraInternal$State3) {
                    androidx.camera.core.impl.z zVar = (androidx.camera.core.impl.z) map2.remove(this);
                    if (zVar != null) {
                        a0Var.b();
                        cameraInternal$State2 = zVar.f1644a;
                    } else {
                        cameraInternal$State2 = null;
                    }
                } else {
                    androidx.camera.core.impl.z zVar2 = (androidx.camera.core.impl.z) map2.get(this);
                    in.swiggy.android.feature.logout.a.n(zVar2, "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()");
                    CameraInternal$State cameraInternal$State4 = zVar2.f1644a;
                    zVar2.f1644a = cameraInternal$State;
                    CameraInternal$State cameraInternal$State5 = CameraInternal$State.OPENING;
                    if (cameraInternal$State == cameraInternal$State5) {
                        in.swiggy.android.feature.logout.a.o((cameraInternal$State != null && cameraInternal$State.holdsCameraSlot()) || cameraInternal$State4 == cameraInternal$State5, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
                    }
                    if (cameraInternal$State4 != cameraInternal$State) {
                        androidx.camera.core.impl.a0.c(this, cameraInternal$State);
                        a0Var.b();
                    }
                    cameraInternal$State2 = cameraInternal$State4;
                }
                if (cameraInternal$State2 != cameraInternal$State) {
                    if (a0Var.f1417d.b == 2 && cameraInternal$State == CameraInternal$State.CONFIGURED) {
                        String strF = a0Var.f1417d.f(h().b());
                        if (strF != null) {
                            zVarA = a0Var.a(strF);
                        } else {
                            zVarA = null;
                        }
                    } else {
                        zVarA = null;
                    }
                    if (i2 < 1 && a0Var.f1419f > 0) {
                        map = new HashMap();
                        for (Map.Entry entry : a0Var.f1418e.entrySet()) {
                            if (((androidx.camera.core.impl.z) entry.getValue()).f1644a == CameraInternal$State.PENDING_OPEN) {
                                map.put((androidx.camera.core.l) entry.getKey(), (androidx.camera.core.impl.z) entry.getValue());
                            }
                        }
                    } else if (cameraInternal$State != CameraInternal$State.PENDING_OPEN || a0Var.f1419f <= 0) {
                        map = null;
                    } else {
                        map = new HashMap();
                        map.put(this, (androidx.camera.core.impl.z) a0Var.f1418e.get(this));
                    }
                    if (map != null && !z) {
                        map.remove(this);
                    }
                    if (map != null) {
                        for (androidx.camera.core.impl.z zVar3 : map.values()) {
                            zVar3.getClass();
                            try {
                                zVar3.b.execute(new androidx.activity.o(zVar3.f1646d, 8));
                            } catch (RejectedExecutionException e2) {
                                in.swiggy.android.instamart_widgets.di.b.v("CameraStateRegistry", "Unable to notify camera to open.", e2);
                            }
                        }
                    }
                    if (zVarA != null) {
                        try {
                            zVarA.b.execute(new androidx.activity.o(zVarA.f1645c, 9));
                        } catch (RejectedExecutionException e3) {
                            in.swiggy.android.instamart_widgets.di.b.v("CameraStateRegistry", "Unable to notify camera to configure.", e3);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((MutableLiveData) this.f1080f.b).postValue(new androidx.camera.core.impl.u0(cameraInternal$State));
        e eVar2 = this.f1081g;
        eVar2.getClass();
        switch (k1.f1126a[cameraInternal$State.ordinal()]) {
            case 1:
                androidx.camera.core.impl.a0 a0Var2 = (androidx.camera.core.impl.a0) eVar2.f1055a;
                synchronized (a0Var2.b) {
                    Iterator it = a0Var2.f1418e.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            dVar = new androidx.camera.core.d(CameraState$Type.PENDING_OPEN, null);
                        } else if (((androidx.camera.core.impl.z) ((Map.Entry) it.next()).getValue()).f1644a == CameraInternal$State.CLOSING) {
                            dVar = new androidx.camera.core.d(CameraState$Type.OPENING, null);
                        }
                    }
                }
                break;
            case 2:
                dVar = new androidx.camera.core.d(CameraState$Type.OPENING, eVar);
                break;
            case 3:
            case 4:
                dVar = new androidx.camera.core.d(CameraState$Type.OPEN, eVar);
                break;
            case 5:
            case 6:
                dVar = new androidx.camera.core.d(CameraState$Type.CLOSING, eVar);
                break;
            case 7:
            case 8:
                dVar = new androidx.camera.core.d(CameraState$Type.CLOSED, eVar);
                break;
            default:
                com.facebook.appevents.h.j(cameraInternal$State, "Unknown internal camera state: ");
                return;
        }
        in.swiggy.android.instamart_widgets.di.b.s("CameraStateMachine", "New public camera state " + dVar + " from " + cameraInternal$State + " and " + eVar);
        if (Objects.equals((androidx.camera.core.d) ((MutableLiveData) eVar2.b).getValue(), dVar)) {
            return;
        }
        in.swiggy.android.instamart_widgets.di.b.s("CameraStateMachine", "Publishing new public camera state " + dVar);
        ((MutableLiveData) eVar2.b).postValue(dVar);
    }

    public final ArrayList H(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.camera.core.t1 t1Var = (androidx.camera.core.t1) it.next();
            arrayList2.add(new b(y(t1Var), t1Var.getClass(), this.w ? t1Var.f1932m : t1Var.n, t1Var.f1925f, t1Var.b(), t1Var.f1926g, t1Var.c() == null ? null : androidx.camera.core.streamsharing.d.H(t1Var)));
        }
        return arrayList2;
    }

    public final void I(ArrayList arrayList) {
        Size size;
        boolean zIsEmpty = this.f1076a.w().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b bVar = (b) it.next();
            if (!this.f1076a.C(bVar.f931a)) {
                com.google.net.cronet.okhttptransport.b bVar2 = this.f1076a;
                String str = bVar.f931a;
                androidx.camera.core.impl.o1 o1Var = bVar.f932c;
                androidx.camera.core.impl.w1 w1Var = bVar.f933d;
                androidx.camera.core.impl.g gVar = bVar.f935f;
                List list = bVar.f936g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) bVar2.b;
                androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) linkedHashMap.get(str);
                if (u1Var == null) {
                    u1Var = new androidx.camera.core.impl.u1(o1Var, w1Var, gVar, list);
                    linkedHashMap.put(str, u1Var);
                }
                u1Var.f1543e = true;
                bVar2.F(str, o1Var, w1Var, gVar, list);
                arrayList2.add(bVar.f931a);
                if (bVar.b == androidx.camera.core.g1.class && (size = bVar.f934e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        u("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED", null);
        if (zIsEmpty) {
            this.f1082h.v(true);
            q qVar = this.f1082h;
            synchronized (qVar.f1169d) {
                qVar.p++;
            }
        }
        q();
        M();
        L();
        E();
        Camera2CameraImpl$InternalState camera2CameraImpl$InternalState = this.f1079e;
        Camera2CameraImpl$InternalState camera2CameraImpl$InternalState2 = Camera2CameraImpl$InternalState.OPENED;
        if (camera2CameraImpl$InternalState == camera2CameraImpl$InternalState2) {
            C();
        } else {
            int iOrdinal = this.f1079e.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3) {
                J(false);
            } else if (iOrdinal != 4) {
                u("open() ignored due to being in state: " + this.f1079e, null);
            } else {
                F(Camera2CameraImpl$InternalState.REOPENING);
                if (!this.n.isEmpty() && !this.v && this.f1086l == 0) {
                    in.swiggy.android.feature.logout.a.o(this.f1085k != null, "Camera Device should be open if session close is not complete");
                    F(camera2CameraImpl$InternalState2);
                    C();
                }
            }
        }
        if (rational != null) {
            this.f1082h.f1173h.f922e = rational;
        }
    }

    public final void J(boolean z) {
        u("Attempting to force open the camera.", null);
        if (this.r.d(this)) {
            B(z);
        } else {
            u("No cameras available. Waiting for available camera before opening camera.", null);
            F(Camera2CameraImpl$InternalState.PENDING_OPEN);
        }
    }

    public final void K(boolean z) {
        u("Attempting to open the camera.", null);
        if (this.p.b && this.r.d(this)) {
            B(z);
        } else {
            u("No cameras available. Waiting for available camera before opening camera.", null);
            F(Camera2CameraImpl$InternalState.PENDING_OPEN);
        }
    }

    public final void L() {
        com.google.net.cronet.okhttptransport.b bVar = this.f1076a;
        bVar.getClass();
        androidx.camera.core.impl.n1 n1Var = new androidx.camera.core.impl.n1();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) bVar.b).entrySet()) {
            androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) entry.getValue();
            if (u1Var.f1544f && u1Var.f1543e) {
                String str = (String) entry.getKey();
                n1Var.a(u1Var.f1540a);
                arrayList.add(str);
            }
        }
        in.swiggy.android.instamart_widgets.di.b.s("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + ((String) bVar.f23455a));
        boolean z = n1Var.f1514k;
        q qVar = this.f1082h;
        if (!z || !n1Var.f1513j) {
            qVar.x = 1;
            qVar.f1173h.f930m = 1;
            qVar.n.f1047a = 1;
            this.f1087m.m(qVar.p());
            return;
        }
        int i2 = n1Var.b().f1522g.f1431c;
        qVar.x = i2;
        qVar.f1173h.f930m = i2;
        qVar.n.f1047a = i2;
        n1Var.a(qVar.p());
        this.f1087m.m(n1Var.b());
    }

    public final void M() {
        Iterator it = this.f1076a.x().iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((Boolean) ((androidx.camera.core.impl.w1) it.next()).i(androidx.camera.core.impl.w1.D0, Boolean.FALSE)).booleanValue();
        }
        this.f1082h.f1177l.f1241c = zBooleanValue;
    }

    @Override // androidx.camera.core.s1
    public final void c(androidx.camera.core.t1 t1Var) {
        this.f1077c.execute(new t(this, y(t1Var), this.w ? t1Var.f1932m : t1Var.n, t1Var.f1925f, t1Var.f1926g, t1Var.c() == null ? null : androidx.camera.core.streamsharing.d.H(t1Var), 2));
    }

    @Override // androidx.camera.core.s1
    public final void d(androidx.camera.core.t1 t1Var) {
        this.f1077c.execute(new t(this, y(t1Var), this.w ? t1Var.f1932m : t1Var.n, t1Var.f1925f, t1Var.f1926g, t1Var.c() == null ? null : androidx.camera.core.streamsharing.d.H(t1Var), 1));
    }

    @Override // androidx.camera.core.impl.v
    public final androidx.camera.core.impl.t e() {
        return this.f1082h;
    }

    @Override // androidx.camera.core.impl.v
    public final androidx.camera.core.impl.n f() {
        return this.B;
    }

    @Override // androidx.camera.core.impl.v
    public final void g(final boolean z) {
        this.f1077c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.u
            @Override // java.lang.Runnable
            public final void run() {
                g0 g0Var = this.f1235a;
                boolean z2 = z;
                g0Var.D = z2;
                if (z2 && g0Var.f1079e == Camera2CameraImpl$InternalState.PENDING_OPEN) {
                    g0Var.J(false);
                }
            }
        });
    }

    @Override // androidx.camera.core.impl.v
    public final androidx.camera.core.impl.u h() {
        return this.f1084j;
    }

    @Override // androidx.camera.core.impl.v
    public final void i(androidx.camera.core.impl.p pVar) {
        if (pVar == null) {
            pVar = androidx.camera.core.impl.q.f1525a;
        }
        pVar.q();
        this.B = pVar;
        synchronized (this.C) {
        }
    }

    @Override // androidx.camera.core.s1
    public final void j(androidx.camera.core.t1 t1Var) {
        this.f1077c.execute(new t(this, y(t1Var), this.w ? t1Var.f1932m : t1Var.n, t1Var.f1925f, t1Var.f1926g, t1Var.c() == null ? null : androidx.camera.core.streamsharing.d.H(t1Var), 0));
    }

    @Override // androidx.camera.core.impl.v
    public final androidx.camera.core.impl.z0 k() {
        return this.f1080f;
    }

    @Override // androidx.camera.core.impl.v
    public final void l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(H(arrayList2));
        for (androidx.camera.core.t1 t1Var : new ArrayList(arrayList2)) {
            String strY = y(t1Var);
            HashSet hashSet = this.A;
            if (hashSet.contains(strY)) {
                t1Var.v();
                hashSet.remove(strY);
            }
        }
        this.f1077c.execute(new s(this, arrayList3, 0));
    }

    @Override // androidx.camera.core.impl.v
    public final void m(ArrayList arrayList) {
        int i2;
        q qVar = this.f1082h;
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        synchronized (qVar.f1169d) {
            i2 = 1;
            qVar.p++;
        }
        ArrayList<androidx.camera.core.t1> arrayList3 = new ArrayList(arrayList2);
        HashSet hashSet = this.A;
        for (androidx.camera.core.t1 t1Var : arrayList3) {
            String strY = y(t1Var);
            if (!hashSet.contains(strY)) {
                hashSet.add(strY);
                t1Var.u();
                t1Var.s();
            }
        }
        try {
            this.f1077c.execute(new s(this, new ArrayList(H(arrayList2)), i2));
        } catch (RejectedExecutionException e2) {
            u("Unable to attach use cases.", e2);
            qVar.n();
        }
    }

    @Override // androidx.camera.core.impl.v
    public final void o(boolean z) {
        this.w = z;
    }

    @Override // androidx.camera.core.s1
    public final void p(androidx.camera.core.t1 t1Var) {
        this.f1077c.execute(new k(6, this, y(t1Var)));
    }

    public final void q() {
        int i2;
        Size size;
        com.google.net.cronet.okhttptransport.b bVar = this.f1076a;
        androidx.camera.core.impl.o1 o1VarB = bVar.q().b();
        androidx.camera.core.impl.c0 c0Var = o1VarB.f1522g;
        int size2 = Collections.unmodifiableList(c0Var.f1430a).size();
        int size3 = o1VarB.b().size();
        if (o1VarB.b().isEmpty()) {
            return;
        }
        int i3 = 1;
        if (!Collections.unmodifiableList(c0Var.f1430a).isEmpty()) {
            if (size3 == 1 && size2 == 1) {
                D();
                return;
            }
            if (size2 >= 2) {
                D();
                return;
            }
            if (this.x != null && !z()) {
                D();
                return;
            }
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size3 + ", CaptureConfig Surfaces: " + size2);
            return;
        }
        if (this.x == null) {
            androidx.camera.camera2.internal.compat.l lVar = this.f1084j.b;
            v vVar = new v(this, i3);
            f2 f2Var = new f2();
            androidx.camera.camera2.internal.compat.workaround.g gVar = new androidx.camera.camera2.internal.compat.workaround.g();
            f2Var.f1071f = null;
            f2Var.f1068c = new e2();
            f2Var.f1070e = vVar;
            Size[] sizeArrP = lVar.b().p(34);
            int i4 = 0;
            if (sizeArrP != null) {
                if (gVar.f1039a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                    ArrayList arrayList = new ArrayList();
                    for (Size size4 : sizeArrP) {
                        if (androidx.camera.camera2.internal.compat.workaround.g.f1038c.compare(size4, androidx.camera.camera2.internal.compat.workaround.g.b) >= 0) {
                            arrayList.add(size4);
                        }
                    }
                    sizeArrP = (Size[]) arrayList.toArray(new Size[0]);
                }
                List listAsList = Arrays.asList(sizeArrP);
                Collections.sort(listAsList, new d2(i4));
                Size sizeE = this.E.e();
                long jMin = Math.min(((long) sizeE.getWidth()) * ((long) sizeE.getHeight()), 307200L);
                int length = sizeArrP.length;
                int i5 = 0;
                Size size5 = null;
                while (true) {
                    if (i5 < length) {
                        Size size6 = sizeArrP[i5];
                        Size[] sizeArr = sizeArrP;
                        long width = ((long) size6.getWidth()) * ((long) size6.getHeight());
                        if (width == jMin) {
                            size = size6;
                            break;
                        }
                        if (width <= jMin) {
                            i5++;
                            size5 = size6;
                            sizeArrP = sizeArr;
                            i4 = 0;
                        } else {
                            if (size5 != null) {
                                size = size5;
                                break;
                            }
                            i2 = 0;
                        }
                    } else {
                        i2 = i4;
                    }
                    size = (Size) listAsList.get(i2);
                    break;
                }
            } else {
                in.swiggy.android.instamart_widgets.di.b.u("MeteringRepeating", "Can not get output size list.");
                size = new Size(0, 0);
            }
            f2Var.f1069d = size;
            in.swiggy.android.instamart_widgets.di.b.s("MeteringRepeating", "MeteringSession SurfaceTexture size: " + size);
            f2Var.b = f2Var.G();
            this.x = f2Var;
        }
        if (!z()) {
            in.swiggy.android.instamart_widgets.di.b.u("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
            return;
        }
        f2 f2Var2 = this.x;
        if (f2Var2 != null) {
            String strX = x(f2Var2);
            f2 f2Var3 = this.x;
            androidx.camera.core.impl.o1 o1Var = (androidx.camera.core.impl.o1) f2Var3.b;
            e2 e2Var = (e2) f2Var3.f1068c;
            UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType = UseCaseConfigFactory$CaptureType.METERING_REPEATING;
            List listSingletonList = Collections.singletonList(useCaseConfigFactory$CaptureType);
            LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.b;
            androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) linkedHashMap.get(strX);
            if (u1Var == null) {
                u1Var = new androidx.camera.core.impl.u1(o1Var, e2Var, null, listSingletonList);
                linkedHashMap.put(strX, u1Var);
            }
            u1Var.f1543e = true;
            bVar.F(strX, o1Var, e2Var, null, listSingletonList);
            f2 f2Var4 = this.x;
            androidx.camera.core.impl.o1 o1Var2 = (androidx.camera.core.impl.o1) f2Var4.b;
            e2 e2Var2 = (e2) f2Var4.f1068c;
            List listSingletonList2 = Collections.singletonList(useCaseConfigFactory$CaptureType);
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) bVar.b;
            androidx.camera.core.impl.u1 u1Var2 = (androidx.camera.core.impl.u1) linkedHashMap2.get(strX);
            if (u1Var2 == null) {
                u1Var2 = new androidx.camera.core.impl.u1(o1Var2, e2Var2, null, listSingletonList2);
                linkedHashMap2.put(strX, u1Var2);
            }
            u1Var2.f1544f = true;
        }
    }

    public final void r() {
        ArrayList<androidx.camera.core.impl.c0> arrayList;
        in.swiggy.android.feature.logout.a.o(this.f1079e == Camera2CameraImpl$InternalState.CLOSING || this.f1079e == Camera2CameraImpl$InternalState.RELEASING || (this.f1079e == Camera2CameraImpl$InternalState.REOPENING && this.f1086l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f1079e + " (error: " + w(this.f1086l) + ")");
        E();
        r1 r1Var = this.f1087m;
        synchronized (r1Var.f1194a) {
            try {
                if (r1Var.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(r1Var.b);
                    r1Var.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (androidx.camera.core.impl.c0 c0Var : arrayList) {
                Iterator it = c0Var.f1433e.iterator();
                while (it.hasNext()) {
                    ((androidx.camera.core.impl.j) it.next()).a(c0Var.a());
                }
            }
        }
    }

    public final void s() {
        int i2 = 0;
        in.swiggy.android.feature.logout.a.o(this.f1079e == Camera2CameraImpl$InternalState.RELEASING || this.f1079e == Camera2CameraImpl$InternalState.CLOSING, null);
        in.swiggy.android.feature.logout.a.o(this.n.isEmpty(), null);
        if (!this.u) {
            v();
            return;
        }
        if (this.v) {
            u("Ignored since configAndClose is processing", null);
            return;
        }
        if (!this.p.b) {
            this.u = false;
            v();
            u("Ignore configAndClose and finish the close flow directly since camera is unavailable.", null);
        } else {
            u("Open camera to configAndClose", null);
            androidx.concurrent.futures.m mVarP = in.swiggy.android.network.interceptors.v.p(new v(this, i2));
            this.v = true;
            mVarP.addListener(new x(this, i2), this.f1077c);
        }
    }

    public final CameraDevice.StateCallback t() {
        ArrayList arrayList = new ArrayList(this.f1076a.q().b().f1518c);
        arrayList.add((i1) this.y.f1071f);
        arrayList.add(this.f1083i);
        return com.facebook.appevents.ml.g.u(arrayList);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f1084j.f1113a);
    }

    public final void u(String str, Throwable th) {
        String strN = defpackage.w.n("{", toString(), "} ", str);
        String strF0 = in.swiggy.android.instamart_widgets.di.b.f0("Camera2CameraImpl");
        if (in.swiggy.android.instamart_widgets.di.b.O(3, strF0)) {
            Log.d(strF0, strN, th);
        }
    }

    public final void v() {
        in.swiggy.android.feature.logout.a.o(this.f1079e == Camera2CameraImpl$InternalState.RELEASING || this.f1079e == Camera2CameraImpl$InternalState.CLOSING, null);
        in.swiggy.android.feature.logout.a.o(this.n.isEmpty(), null);
        this.f1085k = null;
        if (this.f1079e == Camera2CameraImpl$InternalState.CLOSING) {
            F(Camera2CameraImpl$InternalState.INITIALIZED);
            return;
        }
        this.b.f1030a.R(this.p);
        F(Camera2CameraImpl$InternalState.RELEASED);
    }

    public final boolean z() {
        int i2;
        ArrayList arrayList = new ArrayList();
        synchronized (this.C) {
            try {
                i2 = this.q.b == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.net.cronet.okhttptransport.b bVar = this.f1076a;
        bVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) bVar.b).entrySet()) {
            if (((androidx.camera.core.impl.u1) entry.getValue()).f1543e) {
                arrayList2.add((androidx.camera.core.impl.u1) entry.getValue());
            }
        }
        for (androidx.camera.core.impl.u1 u1Var : Collections.unmodifiableCollection(arrayList2)) {
            List list = u1Var.f1542d;
            if (list == null || list.get(0) != UseCaseConfigFactory$CaptureType.METERING_REPEATING) {
                if (u1Var.f1541c == null || u1Var.f1542d == null) {
                    in.swiggy.android.instamart_widgets.di.b.h0("Camera2CameraImpl", "Invalid stream spec or capture types in " + u1Var);
                    return false;
                }
                androidx.camera.core.impl.o1 o1Var = u1Var.f1540a;
                androidx.camera.core.impl.w1 w1Var = u1Var.b;
                for (androidx.camera.core.impl.h0 h0Var : o1Var.b()) {
                    h2 h2Var = this.G;
                    int iL = w1Var.l();
                    androidx.camera.core.impl.h hVarC = androidx.camera.core.impl.h.c(i2, iL, h0Var.f1468h, h2Var.i(iL));
                    int iL2 = w1Var.l();
                    Size size = h0Var.f1468h;
                    androidx.camera.core.impl.g gVar = u1Var.f1541c;
                    arrayList.add(new androidx.camera.core.impl.a(hVarC, iL2, size, gVar.b, u1Var.f1542d, gVar.f1454d, (Range) w1Var.i(androidx.camera.core.impl.w1.B0, null)));
                }
            }
        }
        this.x.getClass();
        HashMap map = new HashMap();
        f2 f2Var = this.x;
        map.put((e2) f2Var.f1068c, Collections.singletonList((Size) f2Var.f1069d));
        try {
            this.G.g(i2, arrayList, map, false, false);
            u("Surface combination with metering repeating supported!", null);
            return true;
        } catch (IllegalArgumentException e2) {
            u("Surface combination with metering repeating  not supported!", e2);
            return false;
        }
    }
}
