package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageWriter;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.Config$OptionPriority;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements androidx.camera.core.impl.t {
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f1168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1169d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.l f1170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f1171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.camera.core.impl.k1 f1172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a2 f1173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s2 f1174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p2 f1175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.appcompat.app.t0 f1176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u2 f1177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.camera.camera2.interop.c f1178m;
    public final d1 n;
    public final p1 o;
    public int p;
    public androidx.camera.core.s0 q;
    public volatile boolean r;
    public volatile int s;
    public final com.airbnb.lottie.network.d t;
    public final androidx.camera.camera2.internal.compat.workaround.a u;
    public final AtomicLong v;
    public volatile com.google.common.util.concurrent.j w;
    public int x;
    public long y;
    public final n z;

    public q(androidx.camera.camera2.internal.compat.l lVar, androidx.camera.core.impl.utils.executor.d dVar, androidx.camera.core.impl.utils.executor.k kVar, b0 b0Var, androidx.camera.core.impl.f1 f1Var) {
        androidx.camera.core.impl.k1 k1Var = new androidx.camera.core.impl.k1();
        this.f1172g = k1Var;
        this.p = 0;
        this.r = false;
        this.s = 2;
        this.v = new AtomicLong(0L);
        this.w = androidx.camera.core.impl.utils.futures.m.f1593c;
        this.x = 1;
        this.y = 0L;
        n nVar = new n();
        nVar.b = new HashSet();
        nVar.f1148c = new ArrayMap();
        this.z = nVar;
        this.f1170e = lVar;
        this.f1171f = b0Var;
        this.f1168c = kVar;
        this.o = new p1(kVar);
        o oVar = new o(kVar);
        this.b = oVar;
        k1Var.b.f1047a = this.x;
        k1Var.b.b(new l1(oVar));
        k1Var.b.b(nVar);
        androidx.appcompat.app.t0 t0Var = new androidx.appcompat.app.t0();
        t0Var.f317a = false;
        t0Var.b = new p1();
        this.f1176k = t0Var;
        this.f1173h = new a2(this, dVar, kVar, f1Var);
        this.f1174i = new s2(this, lVar, kVar);
        this.f1175j = new p2(this, lVar, kVar);
        this.f1177l = new u2(lVar);
        this.t = new com.airbnb.lottie.network.d(f1Var);
        this.u = new androidx.camera.camera2.internal.compat.workaround.a(f1Var, 0);
        androidx.camera.camera2.interop.c cVar = new androidx.camera.camera2.interop.c();
        cVar.f1283a = false;
        cVar.b = false;
        cVar.f1286e = new Object();
        cVar.f1287f = new androidx.camera.camera2.impl.a(0);
        cVar.f1284c = this;
        cVar.f1285d = kVar;
        this.f1178m = cVar;
        this.n = new d1(this, lVar, f1Var, kVar, dVar);
    }

    public static int q(androidx.camera.camera2.internal.compat.l lVar, int i2) {
        int[] iArr = (int[]) lVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (t(i2, iArr)) {
            return i2;
        }
        return t(1, iArr) ? 1 : 0;
    }

    public static boolean t(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i2 == i3) {
                return true;
            }
        }
        return false;
    }

    public static boolean u(TotalCaptureResult totalCaptureResult, long j2) {
        Long l2;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof androidx.camera.core.impl.s1) && (l2 = (Long) ((androidx.camera.core.impl.s1) tag).f1534a.get("CameraControlSessionUpdateId")) != null && l2.longValue() >= j2;
    }

    @Override // androidx.camera.core.impl.t
    public final com.google.common.util.concurrent.j a(float f2) {
        com.google.common.util.concurrent.j mVar;
        androidx.camera.core.internal.b bVarE;
        if (!s()) {
            return new androidx.camera.core.impl.utils.futures.m(new CameraControl$OperationCanceledException("Camera is not active."), 1);
        }
        s2 s2Var = this.f1174i;
        synchronized (s2Var.f1219c) {
            try {
                s2Var.f1219c.g(f2);
                bVarE = androidx.camera.core.internal.b.e(s2Var.f1219c);
            } catch (IllegalArgumentException e2) {
                mVar = new androidx.camera.core.impl.utils.futures.m(e2, 1);
            }
        }
        s2Var.a(bVarE);
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar2;
        jVar.f8880a = l.class;
        try {
            s2Var.b.execute(new h(3, s2Var, jVar, bVarE));
            jVar.f8880a = "setZoomRatio";
            mVar = mVar2;
        } catch (Exception e3) {
            mVar2.a(e3);
            mVar = mVar2;
        }
        return androidx.camera.core.impl.utils.futures.k.d(mVar);
    }

    @Override // androidx.camera.core.impl.t
    public final Rect b() {
        Rect rect = (Rect) this.f1170e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // androidx.camera.core.impl.t
    public final void c(int i2) {
        if (!s()) {
            in.swiggy.android.instamart_widgets.di.b.h0("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.s = i2;
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.s);
        int i3 = 1;
        this.f1177l.f1242d = this.s == 1 || this.s == 0;
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            this.f1168c.execute(new k(i3, this, jVar));
            jVar.f8880a = "updateSessionConfigAsync";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        this.w = androidx.camera.core.impl.utils.futures.k.d(mVar);
    }

    @Override // androidx.camera.core.impl.t
    public final com.google.common.util.concurrent.j d(boolean z) {
        com.google.common.util.concurrent.j mVar;
        int i2 = 1;
        if (!s()) {
            return new androidx.camera.core.impl.utils.futures.m(new CameraControl$OperationCanceledException("Camera is not active."), 1);
        }
        p2 p2Var = this.f1175j;
        if (p2Var.f1163c) {
            p2.b(p2Var.b, Integer.valueOf(z ? 1 : 0));
            androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
            jVar.f8881c = new androidx.concurrent.futures.o();
            androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar);
            jVar.b = mVar2;
            jVar.f8880a = l.class;
            try {
                p2Var.f1164d.execute(new w1(p2Var, jVar, z, i2));
                jVar.f8880a = "enableTorch: " + z;
            } catch (Exception e2) {
                mVar2.a(e2);
            }
            mVar = mVar2;
        } else {
            in.swiggy.android.instamart_widgets.di.b.s("TorchControl", "Unable to enableTorch due to there is no flash unit.");
            mVar = new androidx.camera.core.impl.utils.futures.m(new IllegalStateException("No flash unit"), 1);
        }
        return androidx.camera.core.impl.utils.futures.k.d(mVar);
    }

    @Override // androidx.camera.core.impl.t
    public final androidx.camera.core.impl.e0 e() {
        androidx.camera.camera2.impl.b bVar;
        androidx.camera.camera2.interop.c cVar = this.f1178m;
        synchronized (cVar.f1286e) {
            androidx.camera.camera2.impl.a aVar = (androidx.camera.camera2.impl.a) cVar.f1287f;
            aVar.getClass();
            bVar = new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(aVar.b), 7);
        }
        return bVar;
    }

    @Override // androidx.camera.core.impl.t
    public final void f(androidx.camera.core.impl.e0 e0Var) {
        androidx.camera.camera2.interop.c cVar = this.f1178m;
        com.google.android.gms.auth.api.signin.internal.h hVarC = androidx.camera.camera2.impl.a.d(e0Var).c();
        synchronized (cVar.f1286e) {
            androidx.camera.camera2.impl.a aVar = (androidx.camera.camera2.impl.a) cVar.f1287f;
            aVar.getClass();
            Config$OptionPriority config$OptionPriority = Config$OptionPriority.OPTIONAL;
            for (androidx.camera.core.impl.c cVar2 : hVarC.a()) {
                aVar.b.p(cVar2, config$OptionPriority, hVarC.e(cVar2));
            }
        }
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            ((androidx.camera.core.impl.utils.executor.k) cVar.f1285d).execute(new androidx.camera.camera2.interop.b(cVar, jVar, 1));
            jVar.f8880a = "addCaptureRequestOptions";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        androidx.camera.core.impl.utils.futures.k.d(mVar).addListener(new i(0), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    @Override // androidx.camera.core.impl.t
    public final void g(androidx.camera.core.impl.k1 k1Var) throws Exception {
        boolean zIsEmpty;
        HashMap map;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        u2 u2Var = this.f1177l;
        io.ktor.client.plugins.api.c cVar = u2Var.b;
        while (true) {
            synchronized (cVar.f85983c) {
                zIsEmpty = ((ArrayDeque) cVar.b).isEmpty();
            }
            if (zIsEmpty) {
                break;
            } else {
                ((androidx.camera.core.x0) cVar.G()).close();
            }
        }
        androidx.camera.core.o1 o1Var = u2Var.f1247i;
        int i2 = 7;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (o1Var != null) {
            defpackage.b bVar = u2Var.f1245g;
            if (bVar != null) {
                androidx.camera.core.impl.utils.futures.k.d(o1Var.f1465e).addListener(new x(bVar, i2), in.swiggy.android.dodineoutwidgets.di.a.C());
                u2Var.f1245g = null;
            }
            o1Var.a();
            u2Var.f1247i = null;
        }
        ImageWriter imageWriter = u2Var.f1248j;
        if (imageWriter != null) {
            imageWriter.close();
            u2Var.f1248j = null;
        }
        if (u2Var.f1241c) {
            k1Var.b.f1047a = 1;
            return;
        }
        if (u2Var.f1244f) {
            k1Var.b.f1047a = 1;
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) u2Var.f1240a.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e2) {
            in.swiggy.android.instamart_widgets.di.b.u("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e2.getMessage());
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            map = new HashMap();
        } else {
            map = new HashMap();
            for (int i3 : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i3);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new androidx.camera.core.impl.utils.d(true));
                    map.put(Integer.valueOf(i3), inputSizes[0]);
                }
            }
        }
        if (u2Var.f1243e && !map.isEmpty() && map.containsKey(34) && (streamConfigurationMap = (StreamConfigurationMap) u2Var.f1240a.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) != null) {
            for (int i4 : validOutputFormatsForInput) {
                if (i4 == 256) {
                    Size size = (Size) map.get(34);
                    androidx.camera.core.b1 b1Var = new androidx.camera.core.b1(size.getWidth(), size.getHeight(), 34, 9);
                    u2Var.f1246h = b1Var.b;
                    u2Var.f1245g = new defpackage.b(b1Var);
                    b1Var.m(new n0(u2Var), in.swiggy.android.dodineoutwidgets.di.a.t());
                    androidx.camera.core.o1 o1Var2 = new androidx.camera.core.o1(u2Var.f1245g.getSurface(), new Size(u2Var.f1245g.getWidth(), u2Var.f1245g.getHeight()), 34);
                    u2Var.f1247i = o1Var2;
                    defpackage.b bVar2 = u2Var.f1245g;
                    com.google.common.util.concurrent.j jVarD = androidx.camera.core.impl.utils.futures.k.d(o1Var2.f1465e);
                    Objects.requireNonNull(bVar2);
                    jVarD.addListener(new x(bVar2, i2), in.swiggy.android.dodineoutwidgets.di.a.C());
                    k1Var.b(u2Var.f1247i, androidx.camera.core.w.f1945d, -1);
                    androidx.camera.core.a1 a1Var = u2Var.f1246h;
                    k1Var.b.b(a1Var);
                    ArrayList arrayList = k1Var.f1487e;
                    if (!arrayList.contains(a1Var)) {
                        arrayList.add(a1Var);
                    }
                    g1 g1Var = new g1(u2Var, 2);
                    ArrayList arrayList2 = k1Var.f1486d;
                    if (!arrayList2.contains(g1Var)) {
                        arrayList2.add(g1Var);
                    }
                    k1Var.f1489g = new InputConfiguration(u2Var.f1245g.getWidth(), u2Var.f1245g.getHeight(), u2Var.f1245g.b());
                    return;
                }
            }
        }
        k1Var.b.f1047a = 1;
    }

    @Override // androidx.camera.core.impl.t
    public final com.google.common.util.concurrent.j h(final ArrayList arrayList, final int i2, final int i3) {
        if (s()) {
            final int i4 = this.s;
            return androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(androidx.camera.core.impl.utils.futures.k.d(this.w)), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.g
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.j apply(Object obj) {
                    d1 d1Var = this.f1072a.n;
                    int i5 = i2;
                    int i6 = i4;
                    v0 v0VarE = d1Var.e(i5, i6, i3);
                    androidx.camera.core.impl.utils.futures.d dVarA = androidx.camera.core.impl.utils.futures.d.a(v0VarE.a(i6));
                    r0 r0Var = new r0(v0VarE, arrayList, i6, 0);
                    Executor executor = v0VarE.b;
                    androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(dVarA, r0Var, executor);
                    bVarF.addListener(new x(v0VarE, 3), executor);
                    return androidx.camera.core.impl.utils.futures.k.d(bVarF);
                }
            }, this.f1168c);
        }
        in.swiggy.android.instamart_widgets.di.b.h0("Camera2CameraControlImp", "Camera is not active.");
        return new androidx.camera.core.impl.utils.futures.m(new CameraControl$OperationCanceledException("Camera is not active."), 1);
    }

    @Override // androidx.camera.core.impl.t
    public final com.google.common.util.concurrent.j i(int i2, int i3) {
        if (s()) {
            return androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(androidx.camera.core.impl.utils.futures.k.d(this.w)), new j(this, i2, this.s, i3), this.f1168c);
        }
        in.swiggy.android.instamart_widgets.di.b.h0("Camera2CameraControlImp", "Camera is not active.");
        return new androidx.camera.core.impl.utils.futures.m(new CameraControl$OperationCanceledException("Camera is not active."), 1);
    }

    @Override // androidx.camera.core.impl.t
    public final com.google.common.util.concurrent.j j(androidx.camera.core.y yVar) {
        if (!s()) {
            return new androidx.camera.core.impl.utils.futures.m(new CameraControl$OperationCanceledException("Camera is not active."), 1);
        }
        a2 a2Var = this.f1173h;
        a2Var.getClass();
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            a2Var.b.execute(new h(2, a2Var, jVar, yVar));
            jVar.f8880a = "startFocusAndMetering";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        return androidx.camera.core.impl.utils.futures.k.d(mVar);
    }

    @Override // androidx.camera.core.impl.t
    public final void k(androidx.camera.core.s0 s0Var) {
        this.q = s0Var;
    }

    @Override // androidx.camera.core.impl.t
    public final void l() {
        int i2;
        androidx.camera.camera2.interop.c cVar = this.f1178m;
        synchronized (cVar.f1286e) {
            i2 = 0;
            cVar.f1287f = new androidx.camera.camera2.impl.a(0);
        }
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            ((androidx.camera.core.impl.utils.executor.k) cVar.f1285d).execute(new androidx.camera.camera2.interop.b(cVar, jVar, i2));
            jVar.f8880a = "clearCaptureRequestOptions";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        androidx.camera.core.impl.utils.futures.k.d(mVar).addListener(new i(i2), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    public final void m(p pVar) {
        ((HashSet) this.b.b).add(pVar);
    }

    public final void n() {
        synchronized (this.f1169d) {
            try {
                int i2 = this.p;
                if (i2 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.p = i2 - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(boolean z) {
        this.r = z;
        if (!z) {
            d1 d1Var = new d1();
            d1Var.f1047a = this.x;
            d1Var.f1048c = true;
            androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            v0VarJ.r(androidx.camera.camera2.impl.b.q0(key), Integer.valueOf(q(this.f1170e, 1)));
            v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.FLASH_MODE), 0);
            d1Var.c(new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(v0VarJ), 7));
            w(Collections.singletonList(d1Var.d()));
        }
        x();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ff A[Catch: all -> 0x0143, LOOP:0: B:54:0x00f9->B:56:0x00ff, LOOP_END, TryCatch #0 {, blocks: (B:53:0x00e9, B:54:0x00f9, B:56:0x00ff, B:57:0x010f), top: B:66:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final androidx.camera.core.impl.o1 p() {
        int[] iArr;
        androidx.appcompat.app.t0 t0Var;
        androidx.camera.camera2.interop.c cVar;
        androidx.camera.core.impl.v0 v0Var;
        Config$OptionPriority config$OptionPriority;
        androidx.camera.core.impl.k1 k1Var = this.f1172g;
        k1Var.b.f1047a = this.x;
        androidx.camera.camera2.impl.a aVar = new androidx.camera.camera2.impl.a(0);
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        int i2 = 1;
        Config$OptionPriority config$OptionPriority2 = Config$OptionPriority.REQUIRED;
        aVar.e(key, 1, config$OptionPriority2);
        a2 a2Var = this.f1173h;
        int i3 = 3;
        aVar.e(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(a2Var.f919a.r(a2Var.f924g ? 1 : a2Var.f930m != 3 ? 4 : 3)), config$OptionPriority2);
        MeteringRectangle[] meteringRectangleArr = a2Var.o;
        if (meteringRectangleArr.length != 0) {
            aVar.e(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, config$OptionPriority2);
        }
        MeteringRectangle[] meteringRectangleArr2 = a2Var.p;
        if (meteringRectangleArr2.length != 0) {
            aVar.e(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, config$OptionPriority2);
        }
        MeteringRectangle[] meteringRectangleArr3 = a2Var.q;
        if (meteringRectangleArr3.length != 0) {
            aVar.e(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, config$OptionPriority2);
        }
        Range range = (Range) this.t.b;
        if (range != null) {
            aVar.e(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, config$OptionPriority2);
        }
        this.f1174i.f1221e.b(aVar);
        int i4 = this.f1173h.s ? 5 : 1;
        if (!this.r) {
            int i5 = this.s;
            if (i5 == 0) {
                androidx.camera.camera2.internal.compat.workaround.a aVar2 = this.u;
                if (aVar2.f1032a || aVar2.b) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
            } else if (i5 != 1) {
                if (i5 == 2) {
                    i3 = 1;
                }
            }
            aVar.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(q(this.f1170e, i3)), config$OptionPriority2);
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
            iArr = (int[]) this.f1170e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr != null || (!t(1, iArr) && !t(1, iArr))) {
                i2 = 0;
            }
            aVar.e(key2, Integer.valueOf(i2), config$OptionPriority2);
            t0Var = this.f1176k;
            t0Var.getClass();
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            synchronized (((p1) t0Var.b).b) {
            }
            aVar.e(key3, 0, config$OptionPriority2);
            cVar = this.f1178m;
            synchronized (cVar.f1286e) {
                v0Var = ((androidx.camera.camera2.impl.a) cVar.f1287f).b;
                config$OptionPriority = Config$OptionPriority.ALWAYS_OVERRIDE;
                for (androidx.camera.core.impl.c cVar2 : v0Var.a()) {
                    aVar.b.p(cVar2, config$OptionPriority, v0Var.e(cVar2));
                }
            }
            androidx.camera.camera2.impl.b bVar = new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(aVar.b), 7);
            d1 d1Var = k1Var.b;
            d1Var.getClass();
            d1Var.f1050e = androidx.camera.core.impl.v0.m(bVar);
            ((androidx.camera.core.impl.x0) this.f1172g.b.f1052g).f1534a.put("CameraControlSessionUpdateId", Long.valueOf(this.y));
            return this.f1172g.c();
        }
        aVar.e(CaptureRequest.FLASH_MODE, 2, config$OptionPriority2);
        i3 = i4;
        aVar.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(q(this.f1170e, i3)), config$OptionPriority2);
        CaptureRequest.Key key4 = CaptureRequest.CONTROL_AWB_MODE;
        iArr = (int[]) this.f1170e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr != null) {
            i2 = 0;
        } else {
            i2 = 0;
        }
        aVar.e(key4, Integer.valueOf(i2), config$OptionPriority2);
        t0Var = this.f1176k;
        t0Var.getClass();
        CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        synchronized (((p1) t0Var.b).b) {
            aVar.e(key5, 0, config$OptionPriority2);
            cVar = this.f1178m;
            synchronized (cVar.f1286e) {
                v0Var = ((androidx.camera.camera2.impl.a) cVar.f1287f).b;
                config$OptionPriority = Config$OptionPriority.ALWAYS_OVERRIDE;
                while (r5.hasNext()) {
                    aVar.b.p(cVar2, config$OptionPriority, v0Var.e(cVar2));
                }
                androidx.camera.camera2.impl.b bVar2 = new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(aVar.b), 7);
                d1 d1Var2 = k1Var.b;
                d1Var2.getClass();
                d1Var2.f1050e = androidx.camera.core.impl.v0.m(bVar2);
                ((androidx.camera.core.impl.x0) this.f1172g.b.f1052g).f1534a.put("CameraControlSessionUpdateId", Long.valueOf(this.y));
                return this.f1172g.c();
            }
        }
    }

    public final int r(int i2) {
        int[] iArr = (int[]) this.f1170e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (t(i2, iArr)) {
            return i2;
        }
        if (t(4, iArr)) {
            return 4;
        }
        return t(1, iArr) ? 1 : 0;
    }

    public final boolean s() {
        int i2;
        synchronized (this.f1169d) {
            i2 = this.p;
        }
        return i2 > 0;
    }

    public final void v(boolean z) {
        androidx.camera.core.internal.b bVarE;
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraControlImp", "setActive: isActive = " + z);
        a2 a2Var = this.f1173h;
        if (z != a2Var.f921d) {
            a2Var.f921d = z;
            if (!a2Var.f921d) {
                a2Var.b();
            }
        }
        s2 s2Var = this.f1174i;
        if (s2Var.f1222f != z) {
            s2Var.f1222f = z;
            if (!z) {
                synchronized (s2Var.f1219c) {
                    s2Var.f1219c.g(1.0f);
                    bVarE = androidx.camera.core.internal.b.e(s2Var.f1219c);
                }
                s2Var.a(bVarE);
                s2Var.f1221e.l();
                s2Var.f1218a.x();
            }
        }
        p2 p2Var = this.f1175j;
        int i2 = 0;
        if (p2Var.f1165e != z) {
            p2Var.f1165e = z;
            if (!z) {
                if (p2Var.f1167g) {
                    p2Var.f1167g = false;
                    p2Var.f1162a.o(false);
                    p2.b(p2Var.b, 0);
                }
                androidx.concurrent.futures.j jVar = p2Var.f1166f;
                if (jVar != null) {
                    jVar.d(new CameraControl$OperationCanceledException("Camera is not active."));
                    p2Var.f1166f = null;
                }
            }
        }
        androidx.appcompat.app.t0 t0Var = this.f1176k;
        if (z != t0Var.f317a) {
            t0Var.f317a = z;
            if (!z) {
                synchronized (((p1) t0Var.b).b) {
                }
            }
        }
        androidx.camera.camera2.interop.c cVar = this.f1178m;
        ((androidx.camera.core.impl.utils.executor.k) cVar.f1285d).execute(new androidx.camera.camera2.interop.a(cVar, z, i2));
        if (z) {
            return;
        }
        this.q = null;
        ((AtomicInteger) this.o.b).set(0);
        in.swiggy.android.instamart_widgets.di.b.s("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }

    public final void w(List list) {
        int iC;
        int iB;
        androidx.camera.core.impl.m mVar;
        g0 g0Var = this.f1171f.f937a;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.c0 c0Var = (androidx.camera.core.impl.c0) it.next();
            HashSet hashSet = new HashSet();
            androidx.camera.core.impl.v0.j();
            ArrayList arrayList2 = new ArrayList();
            androidx.camera.core.impl.x0.a();
            hashSet.addAll(c0Var.f1430a);
            androidx.camera.core.impl.v0 v0VarM = androidx.camera.core.impl.v0.m(c0Var.b);
            int i2 = c0Var.f1431c;
            arrayList2.addAll(c0Var.f1433e);
            boolean z = c0Var.f1434f;
            androidx.camera.core.impl.s1 s1Var = c0Var.f1435g;
            ArrayMap arrayMap = new ArrayMap();
            for (String str : s1Var.f1534a.keySet()) {
                arrayMap.put(str, s1Var.f1534a.get(str));
            }
            androidx.camera.core.impl.x0 x0Var = new androidx.camera.core.impl.x0(arrayMap);
            boolean z2 = c0Var.f1432d;
            androidx.camera.core.impl.m mVar2 = (c0Var.f1431c != 5 || (mVar = c0Var.f1436h) == null) ? null : mVar;
            if (Collections.unmodifiableList(c0Var.f1430a).isEmpty() && c0Var.f1434f) {
                if (hashSet.isEmpty()) {
                    com.google.net.cronet.okhttptransport.b bVar = g0Var.f1076a;
                    bVar.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : ((LinkedHashMap) bVar.b).entrySet()) {
                        androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) entry.getValue();
                        if (u1Var.f1544f && u1Var.f1543e) {
                            arrayList3.add(((androidx.camera.core.impl.u1) entry.getValue()).f1540a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        androidx.camera.core.impl.c0 c0Var2 = ((androidx.camera.core.impl.o1) it2.next()).f1522g;
                        List listUnmodifiableList = Collections.unmodifiableList(c0Var2.f1430a);
                        if (!listUnmodifiableList.isEmpty()) {
                            if (c0Var2.b() != 0 && (iB = c0Var2.b()) != 0) {
                                v0VarM.r(androidx.camera.core.impl.w1.G0, Integer.valueOf(iB));
                            }
                            if (c0Var2.c() != 0 && (iC = c0Var2.c()) != 0) {
                                v0VarM.r(androidx.camera.core.impl.w1.H0, Integer.valueOf(iC));
                            }
                            Iterator it3 = listUnmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((androidx.camera.core.impl.h0) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        in.swiggy.android.instamart_widgets.di.b.h0("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
                    }
                } else {
                    in.swiggy.android.instamart_widgets.di.b.h0("Camera2CameraImpl", "The capture config builder already has surface inside.");
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            androidx.camera.core.impl.a1 a1VarB = androidx.camera.core.impl.a1.b(v0VarM);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            androidx.camera.core.impl.s1 s1Var2 = androidx.camera.core.impl.s1.b;
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayMap arrayMap3 = x0Var.f1534a;
            for (String str2 : arrayMap3.keySet()) {
                arrayMap2.put(str2, arrayMap3.get(str2));
            }
            arrayList.add(new androidx.camera.core.impl.c0(arrayList4, a1VarB, i2, z2, arrayList5, z, new androidx.camera.core.impl.s1(arrayMap2), mVar2));
        }
        g0Var.u("Issue capture request", null);
        g0Var.f1087m.i(arrayList);
    }

    public final long x() {
        this.y = this.v.getAndIncrement();
        this.f1171f.f937a.L();
        return this.y;
    }
}
