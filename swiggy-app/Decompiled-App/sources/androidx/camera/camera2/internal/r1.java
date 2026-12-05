package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.ArrayMap;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m2 f1196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m2 f1197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.camera.core.impl.o1 f1198f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CaptureSession$State f1201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.concurrent.futures.m f1202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.concurrent.futures.j f1203k;
    public final androidx.appcompat.app.t0 o;
    public final androidx.camera.camera2.internal.compat.params.d p;
    public final androidx.camera.camera2.internal.compat.workaround.a q;
    public final boolean r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1194a = new Object();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1199g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f1200h = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f1204l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f1205m = new androidx.camera.camera2.internal.compat.workaround.f(1);
    public final androidx.camera.camera2.internal.compat.workaround.f n = new androidx.camera.camera2.internal.compat.workaround.f(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q1 f1195c = new q1(this);

    public r1(androidx.camera.camera2.internal.compat.params.d dVar, androidx.camera.core.impl.f1 f1Var, boolean z) {
        this.f1201i = CaptureSession$State.UNINITIALIZED;
        this.f1201i = CaptureSession$State.INITIALIZED;
        this.p = dVar;
        this.o = new androidx.appcompat.app.t0(f1Var.a(CaptureNoResponseQuirk.class));
        this.q = new androidx.camera.camera2.internal.compat.workaround.a(f1Var, 2);
        this.r = z;
    }

    public static k0 b(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback k0Var;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.j jVar = (androidx.camera.core.impl.j) it.next();
            if (jVar == null) {
                k0Var = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                in.swiggy.android.foodcartcommons.services.c.g0(jVar, arrayList2);
                k0Var = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new k0(arrayList2);
            }
            arrayList.add(k0Var);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new k0(arrayList);
    }

    public static HashMap c(HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) map.get(num)).iterator();
            if (it.hasNext()) {
                SurfaceUtil.a((Surface) map2.get(((androidx.camera.core.impl.e) it.next()).f1441a));
                m1.c();
                throw null;
            }
            in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: 0, streamInfos size: " + arrayList.size());
        }
        return map3;
    }

    public static HashMap f(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.e eVar = (androidx.camera.core.impl.e) it.next();
            int i2 = eVar.f1443d;
            if (i2 > 0 && eVar.b.isEmpty()) {
                List arrayList2 = (List) map.get(Integer.valueOf(i2));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(Integer.valueOf(i2), arrayList2);
                }
                arrayList2.add(eVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    public final void a() {
        synchronized (this.f1194a) {
            try {
                int iOrdinal = this.f1201i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f1201i);
                }
                if (iOrdinal == 1) {
                    this.f1201i = CaptureSession$State.RELEASED;
                } else if (iOrdinal == 2) {
                    in.swiggy.android.feature.logout.a.n(this.f1196d, "The Opener shouldn't null in state:" + this.f1201i);
                    this.f1196d.q();
                    this.f1201i = CaptureSession$State.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    in.swiggy.android.feature.logout.a.n(this.f1196d, "The Opener shouldn't null in state:" + this.f1201i);
                    this.f1196d.q();
                    this.f1201i = CaptureSession$State.CLOSED;
                    this.o.r();
                    this.f1198f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        CaptureSession$State captureSession$State = this.f1201i;
        CaptureSession$State captureSession$State2 = CaptureSession$State.RELEASED;
        if (captureSession$State == captureSession$State2) {
            in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f1201i = captureSession$State2;
        this.f1197e = null;
        androidx.concurrent.futures.j jVar = this.f1203k;
        if (jVar != null) {
            jVar.b(null);
            this.f1203k = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    public final androidx.camera.camera2.internal.compat.params.i e(androidx.camera.core.impl.e eVar, HashMap map, String str) {
        long jLongValue;
        androidx.camera.core.impl.h0 h0Var = eVar.f1441a;
        List list = eVar.b;
        Surface surface = (Surface) map.get(h0Var);
        in.swiggy.android.feature.logout.a.n(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        androidx.camera.camera2.internal.compat.params.i iVar = new androidx.camera.camera2.internal.compat.params.i(eVar.f1443d, surface);
        androidx.camera.camera2.internal.compat.params.k kVar = iVar.f986a;
        if (str != null) {
            kVar.h(str);
        } else {
            kVar.h(null);
        }
        int i2 = eVar.f1442c;
        if (i2 == 0) {
            kVar.g(1);
        } else if (i2 == 1) {
            kVar.g(2);
        }
        if (!list.isEmpty()) {
            kVar.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((androidx.camera.core.impl.h0) it.next());
                in.swiggy.android.feature.logout.a.n(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                kVar.a(surface2);
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            androidx.camera.camera2.internal.compat.params.d dVar = this.p;
            dVar.getClass();
            in.swiggy.android.feature.logout.a.o(i3 >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
            DynamicRangeProfiles dynamicRangeProfilesUnwrap = ((androidx.camera.camera2.internal.compat.params.c) dVar.f982a).unwrap();
            if (dynamicRangeProfilesUnwrap == null) {
                jLongValue = 1;
            } else {
                androidx.camera.core.w wVar = eVar.f1444e;
                Long lA = androidx.camera.camera2.internal.compat.params.b.a(wVar, dynamicRangeProfilesUnwrap);
                if (lA == null) {
                    in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + wVar);
                    jLongValue = 1;
                } else {
                    jLongValue = lA.longValue();
                }
            }
        } else {
            jLongValue = 1;
        }
        kVar.f(jLongValue);
        return iVar;
    }

    public final boolean g() {
        boolean z;
        synchronized (this.f1194a) {
            try {
                CaptureSession$State captureSession$State = this.f1201i;
                z = captureSession$State == CaptureSession$State.OPENED || captureSession$State == CaptureSession$State.OPENING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(ArrayList arrayList) {
        androidx.camera.core.impl.m mVar;
        synchronized (this.f1194a) {
            try {
                if (this.f1201i != CaptureSession$State.OPENED) {
                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    o oVar = new o(1);
                    ArrayList arrayList2 = new ArrayList();
                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Issuing capture request.");
                    Iterator it = arrayList.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        androidx.camera.core.impl.c0 c0Var = (androidx.camera.core.impl.c0) it.next();
                        if (!Collections.unmodifiableList(c0Var.f1430a).isEmpty()) {
                            Iterator it2 = Collections.unmodifiableList(c0Var.f1430a).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    if (c0Var.f1431c == 2) {
                                        z = true;
                                    }
                                    d1 d1Var = new d1(c0Var);
                                    if (c0Var.f1431c == 5 && (mVar = c0Var.f1436h) != null) {
                                        d1Var.f1053h = mVar;
                                    }
                                    androidx.camera.core.impl.o1 o1Var = this.f1198f;
                                    if (o1Var != null) {
                                        d1Var.c(o1Var.f1522g.b);
                                    }
                                    d1Var.c(c0Var.b);
                                    androidx.camera.core.impl.c0 c0VarD = d1Var.d();
                                    m2 m2Var = this.f1197e;
                                    m2Var.f1140g.getClass();
                                    CaptureRequest captureRequestN = in.swiggy.android.discovery.viewmodels.l.n(c0VarD, ((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.f1140g.b).f23455a).getDevice(), this.f1199g, false, this.q);
                                    if (captureRequestN != null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it3 = c0Var.f1433e.iterator();
                                        while (it3.hasNext()) {
                                            in.swiggy.android.foodcartcommons.services.c.g0((androidx.camera.core.impl.j) it3.next(), arrayList3);
                                        }
                                        oVar.a(captureRequestN, arrayList3);
                                        arrayList2.add(captureRequestN);
                                        break;
                                    }
                                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issuing request without surface.");
                                    return;
                                }
                                androidx.camera.core.impl.h0 h0Var = (androidx.camera.core.impl.h0) it2.next();
                                if (!this.f1199g.containsKey(h0Var)) {
                                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping capture request with invalid surface: " + h0Var);
                                    break;
                                }
                            }
                        } else {
                            in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return;
                    }
                    if (this.f1205m.m(arrayList2, z)) {
                        m2 m2Var2 = this.f1197e;
                        in.swiggy.android.feature.logout.a.n(m2Var2.f1140g, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var2.f1140g.b).f23455a).stopRepeating();
                        oVar.f1154c = new o1(this);
                    }
                    if (this.n.j(arrayList2, z)) {
                        oVar.a((CaptureRequest) arrayList2.get(arrayList2.size() - 1), Collections.singletonList(new k0(this)));
                    }
                    this.f1197e.i(arrayList2, oVar);
                } catch (CameraAccessException e2) {
                    in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Unable to access camera: " + e2.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(List list) {
        synchronized (this.f1194a) {
            try {
                switch (this.f1201i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f1201i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.b.addAll(list);
                        break;
                    case OPENED:
                        this.b.addAll(list);
                        this.o.l().addListener(new x(this, 5), in.swiggy.android.dodineoutwidgets.di.a.m());
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(androidx.camera.core.impl.o1 o1Var) {
        synchronized (this.f1194a) {
            try {
                if (o1Var == null) {
                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return;
                }
                if (this.f1201i != CaptureSession$State.OPENED) {
                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return;
                }
                androidx.camera.core.impl.c0 c0Var = o1Var.f1522g;
                if (Collections.unmodifiableList(c0Var.f1430a).isEmpty()) {
                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        m2 m2Var = this.f1197e;
                        in.swiggy.android.feature.logout.a.n(m2Var.f1140g, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.f1140g.b).f23455a).stopRepeating();
                    } catch (CameraAccessException e2) {
                        in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Unable to access camera: " + e2.getMessage());
                        Thread.dumpStack();
                    }
                    return;
                }
                try {
                    in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Issuing request for session.");
                    m2 m2Var2 = this.f1197e;
                    m2Var2.f1140g.getClass();
                    CaptureRequest captureRequestN = in.swiggy.android.discovery.viewmodels.l.n(c0Var, ((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var2.f1140g.b).f23455a).getDevice(), this.f1199g, true, this.q);
                    if (captureRequestN == null) {
                        in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Skipping issuing empty request for session.");
                        return;
                    } else {
                        this.f1197e.o(captureRequestN, this.o.f(b(c0Var.f1433e, new CameraCaptureSession.CaptureCallback[0])));
                        return;
                    }
                } catch (CameraAccessException e3) {
                    in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Unable to access camera: " + e3.getMessage());
                    Thread.dumpStack();
                    return;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.common.util.concurrent.j k(final androidx.camera.core.impl.o1 o1Var, final CameraDevice cameraDevice, m2 m2Var) {
        com.google.common.util.concurrent.j jVarP;
        synchronized (this.f1194a) {
            try {
                if (this.f1201i.ordinal() != 1) {
                    in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Open not allowed in state: " + this.f1201i);
                    return new androidx.camera.core.impl.utils.futures.m(new IllegalStateException("open() should not allow the state: " + this.f1201i), 1);
                }
                this.f1201i = CaptureSession$State.GET_SURFACE;
                ArrayList arrayList = new ArrayList(o1Var.b());
                this.f1200h = arrayList;
                this.f1196d = m2Var;
                synchronized (m2Var.p) {
                    m2Var.q = arrayList;
                    jVarP = m2Var.p(arrayList);
                }
                androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(jVarP), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.n1
                    /* JADX WARN: Code duplicated, block: B:40:0x0149 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:4:0x0013, B:11:0x0024, B:12:0x003c, B:16:0x0041, B:17:0x0048, B:19:0x004e, B:20:0x0064, B:21:0x00c6, B:23:0x00cc, B:24:0x00e3, B:26:0x00f7, B:28:0x00fb, B:29:0x0107, B:30:0x011f, B:32:0x0125, B:34:0x0133, B:36:0x013b, B:40:0x0149, B:42:0x015b, B:44:0x0171, B:45:0x017c, B:46:0x018c, B:48:0x0192, B:51:0x01ab, B:52:0x01be, B:54:0x01d6, B:56:0x01da, B:57:0x01e3, B:58:0x0204, B:60:0x020a, B:61:0x021a, B:63:0x0230, B:64:0x0235, B:65:0x023d, B:68:0x0240, B:69:0x0246, B:71:0x0248, B:72:0x0261), top: B:78:0x0013, inners: #0 }] */
                    /* JADX WARN: Code duplicated, block: B:42:0x015b A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:4:0x0013, B:11:0x0024, B:12:0x003c, B:16:0x0041, B:17:0x0048, B:19:0x004e, B:20:0x0064, B:21:0x00c6, B:23:0x00cc, B:24:0x00e3, B:26:0x00f7, B:28:0x00fb, B:29:0x0107, B:30:0x011f, B:32:0x0125, B:34:0x0133, B:36:0x013b, B:40:0x0149, B:42:0x015b, B:44:0x0171, B:45:0x017c, B:46:0x018c, B:48:0x0192, B:51:0x01ab, B:52:0x01be, B:54:0x01d6, B:56:0x01da, B:57:0x01e3, B:58:0x0204, B:60:0x020a, B:61:0x021a, B:63:0x0230, B:64:0x0235, B:65:0x023d, B:68:0x0240, B:69:0x0246, B:71:0x0248, B:72:0x0261), top: B:78:0x0013, inners: #0 }] */
                    /* JADX WARN: Code duplicated, block: B:43:0x016f  */
                    /* JADX WARN: Code duplicated, block: B:83:0x0171 A[SYNTHETIC] */
                    @Override // androidx.camera.core.impl.utils.futures.a
                    public final com.google.common.util.concurrent.j apply(Object obj) {
                        InputConfiguration inputConfiguration;
                        Iterator it;
                        androidx.camera.camera2.internal.compat.params.i iVarE;
                        String str;
                        r1 r1Var = this.f1150a;
                        androidx.camera.core.impl.o1 o1Var2 = o1Var;
                        CameraDevice cameraDevice2 = cameraDevice;
                        List list = (List) obj;
                        synchronized (r1Var.f1194a) {
                            try {
                                int iOrdinal = r1Var.f1201i.ordinal();
                                if (iOrdinal != 0 && iOrdinal != 1) {
                                    if (iOrdinal == 2) {
                                        r1Var.f1199g.clear();
                                        for (int i2 = 0; i2 < list.size(); i2++) {
                                            r1Var.f1199g.put((androidx.camera.core.impl.h0) r1Var.f1200h.get(i2), (Surface) list.get(i2));
                                        }
                                        r1Var.f1201i = CaptureSession$State.OPENING;
                                        in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Opening capture session.");
                                        q1 q1Var = new q1(Arrays.asList(r1Var.f1195c, new q1(o1Var2.f1519d, 1)), 2);
                                        androidx.camera.core.impl.c0 c0Var = o1Var2.f1522g;
                                        androidx.camera.camera2.impl.b bVar = new androidx.camera.camera2.impl.b(c0Var.b, 7);
                                        HashSet hashSet = new HashSet();
                                        androidx.camera.core.impl.v0.j();
                                        ArrayList arrayList2 = new ArrayList();
                                        androidx.camera.core.impl.x0.a();
                                        hashSet.addAll(c0Var.f1430a);
                                        androidx.camera.core.impl.v0 v0VarM = androidx.camera.core.impl.v0.m(c0Var.b);
                                        int i3 = c0Var.f1431c;
                                        arrayList2.addAll(c0Var.f1433e);
                                        boolean z = c0Var.f1434f;
                                        androidx.camera.core.impl.s1 s1Var = c0Var.f1435g;
                                        ArrayMap arrayMap = new ArrayMap();
                                        for (String str2 : s1Var.f1534a.keySet()) {
                                            arrayMap.put(str2, s1Var.f1534a.get(str2));
                                            v0VarM = v0VarM;
                                        }
                                        androidx.camera.core.impl.v0 v0Var = v0VarM;
                                        androidx.camera.core.impl.x0 x0Var = new androidx.camera.core.impl.x0(arrayMap);
                                        boolean z2 = c0Var.f1432d;
                                        HashMap map = new HashMap();
                                        if (r1Var.r && Build.VERSION.SDK_INT >= 35) {
                                            map = r1.c(r1.f(o1Var2.f1517a), r1Var.f1199g);
                                        }
                                        ArrayList<androidx.camera.camera2.internal.compat.params.i> arrayList3 = new ArrayList();
                                        String str3 = (String) ((androidx.camera.core.impl.e0) bVar.b).i(androidx.camera.camera2.impl.b.f907i, null);
                                        Iterator it2 = o1Var2.f1517a.iterator();
                                        while (it2.hasNext()) {
                                            androidx.camera.core.impl.e eVar = (androidx.camera.core.impl.e) it2.next();
                                            boolean z3 = z;
                                            if (r1Var.r) {
                                                it = it2;
                                                iVarE = Build.VERSION.SDK_INT >= 35 ? (androidx.camera.camera2.internal.compat.params.i) map.get(eVar) : null;
                                                if (iVarE == null) {
                                                    iVarE = r1Var.e(eVar, r1Var.f1199g, str3);
                                                    str = str3;
                                                    if (r1Var.f1204l.containsKey(eVar.f1441a)) {
                                                        iVarE.f986a.i(((Long) r1Var.f1204l.get(eVar.f1441a)).longValue());
                                                    }
                                                } else {
                                                    str = str3;
                                                }
                                                arrayList3.add(iVarE);
                                                z = z3;
                                                it2 = it;
                                                str3 = str;
                                            } else {
                                                it = it2;
                                            }
                                            if (iVarE == null) {
                                                iVarE = r1Var.e(eVar, r1Var.f1199g, str3);
                                                str = str3;
                                                if (r1Var.f1204l.containsKey(eVar.f1441a)) {
                                                    iVarE.f986a.i(((Long) r1Var.f1204l.get(eVar.f1441a)).longValue());
                                                }
                                            } else {
                                                str = str3;
                                            }
                                            arrayList3.add(iVarE);
                                            z = z3;
                                            it2 = it;
                                            str3 = str;
                                        }
                                        boolean z4 = z;
                                        ArrayList arrayList4 = new ArrayList();
                                        ArrayList arrayList5 = new ArrayList();
                                        for (androidx.camera.camera2.internal.compat.params.i iVar : arrayList3) {
                                            if (!arrayList4.contains(((OutputConfiguration) iVar.f986a.c()).getSurface())) {
                                                arrayList4.add(((OutputConfiguration) iVar.f986a.c()).getSurface());
                                                arrayList5.add(iVar);
                                            }
                                        }
                                        m2 m2Var2 = r1Var.f1196d;
                                        m2Var2.f1139f = q1Var;
                                        androidx.camera.camera2.internal.compat.params.t tVar = new androidx.camera.camera2.internal.compat.params.t(arrayList5, m2Var2.f1137d, new g1(m2Var2, 1));
                                        if (o1Var2.f1522g.f1431c == 5 && (inputConfiguration = o1Var2.f1523h) != null) {
                                            tVar.f998a.a(androidx.camera.camera2.internal.compat.params.h.a(inputConfiguration));
                                        }
                                        try {
                                            ArrayList arrayList6 = new ArrayList(hashSet);
                                            androidx.camera.core.impl.a1 a1VarB = androidx.camera.core.impl.a1.b(v0Var);
                                            ArrayList arrayList7 = new ArrayList(arrayList2);
                                            androidx.camera.core.impl.s1 s1Var2 = androidx.camera.core.impl.s1.b;
                                            ArrayMap arrayMap2 = new ArrayMap();
                                            for (String str4 : x0Var.f1534a.keySet()) {
                                                arrayMap2.put(str4, x0Var.f1534a.get(str4));
                                            }
                                            CaptureRequest captureRequestO = in.swiggy.android.discovery.viewmodels.l.o(new androidx.camera.core.impl.c0(arrayList6, a1VarB, i3, z2, arrayList7, z4, new androidx.camera.core.impl.s1(arrayMap2), null), cameraDevice2, r1Var.q);
                                            if (captureRequestO != null) {
                                                tVar.f998a.g(captureRequestO);
                                            }
                                            return r1Var.f1196d.n(cameraDevice2, tVar, r1Var.f1200h);
                                        } catch (CameraAccessException e2) {
                                            return new androidx.camera.core.impl.utils.futures.m(e2, 1);
                                        }
                                    }
                                    if (iOrdinal != 4) {
                                        return new androidx.camera.core.impl.utils.futures.m(new CancellationException("openCaptureSession() not execute in state: " + r1Var.f1201i), 1);
                                    }
                                }
                                return new androidx.camera.core.impl.utils.futures.m(new IllegalStateException("openCaptureSession() should not be possible in state: " + r1Var.f1201i), 1);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }, this.f1196d.f1137d);
                bVarF.addListener(new androidx.camera.core.impl.utils.futures.j(0, bVarF, new p1(this, 0)), this.f1196d.f1137d);
                return androidx.camera.core.impl.utils.futures.k.d(bVarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.common.util.concurrent.j l() {
        synchronized (this.f1194a) {
            try {
                switch (this.f1201i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("release() should not be possible in state: " + this.f1201i);
                    case GET_SURFACE:
                        in.swiggy.android.feature.logout.a.n(this.f1196d, "The Opener shouldn't null in state:" + this.f1201i);
                        this.f1196d.q();
                    case INITIALIZED:
                        this.f1201i = CaptureSession$State.RELEASED;
                        return androidx.camera.core.impl.utils.futures.m.f1593c;
                    case OPENED:
                    case CLOSED:
                        m2 m2Var = this.f1197e;
                        if (m2Var != null) {
                            m2Var.j();
                            break;
                        }
                    case OPENING:
                        this.f1201i = CaptureSession$State.RELEASING;
                        this.o.r();
                        in.swiggy.android.feature.logout.a.n(this.f1196d, "The Opener shouldn't null in state:" + this.f1201i);
                        if (this.f1196d.q()) {
                            d();
                            return androidx.camera.core.impl.utils.futures.m.f1593c;
                        }
                    case RELEASING:
                        if (this.f1202j == null) {
                            this.f1202j = in.swiggy.android.network.interceptors.v.p(new o1(this));
                        }
                        return this.f1202j;
                    default:
                        return androidx.camera.core.impl.utils.futures.m.f1593c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(androidx.camera.core.impl.o1 o1Var) {
        synchronized (this.f1194a) {
            try {
                switch (this.f1201i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f1201i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f1198f = o1Var;
                        break;
                    case OPENED:
                        this.f1198f = o1Var;
                        if (o1Var == null) {
                            return;
                        }
                        if (!this.f1199g.keySet().containsAll(o1Var.b())) {
                            in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            j(this.f1198f);
                        }
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
