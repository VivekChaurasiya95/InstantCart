package androidx.compose.foundation.relocation;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.collection.q0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.contextmenu.modifier.m;
import androidx.compose.foundation.text.contextmenu.modifier.p;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.i2;
import androidx.compose.foundation.text.input.internal.n;
import androidx.compose.foundation.text.input.internal.t;
import androidx.compose.foundation.text.modifiers.i;
import androidx.compose.foundation.text.y0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.saveable.j;
import androidx.compose.runtime.snapshots.u;
import androidx.compose.runtime.snapshots.v;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.platform.p2;
import androidx.compose.ui.text.font.h0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.e0;
import androidx.navigation.f0;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.internal.h;
import androidx.navigation.l;
import androidx.navigation.r;
import androidx.navigation.s;
import androidx.navigation.t0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.x;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.data.d0;
import defpackage.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4471a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f4471a = i2;
        this.b = obj2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0517 */
    /* JADX WARN: Code duplicated, block: B:206:0x0500 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x0502 A[Catch: all -> 0x050f, LOOP:6: B:195:0x04bf->B:207:0x0502, LOOP_END, TryCatch #3 {all -> 0x050f, blocks: (B:190:0x04a2, B:192:0x04ab, B:195:0x04bf, B:197:0x04d2, B:199:0x04de, B:201:0x04e8, B:203:0x04f6, B:207:0x0502, B:208:0x0506), top: B:262:0x04a2, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x0506 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        Lazy lazy;
        Bundle[] bundleArr;
        Lifecycle lifecycle;
        androidx.sqlite.db.framework.e eVar;
        switch (this.f4471a) {
            case 0:
                return (androidx.compose.ui.geometry.c) this.b;
            case 1:
                return new i2((Orientation) this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            case 2:
                return ((i1) this.b).d();
            case 3:
                h0 h0Var = ((y0) this.b).v;
                if (h0Var == null) {
                    throw w.x("Font resolution state is not set.");
                }
                h0Var.getValue();
                return Unit.f87273a;
            case 4:
                p pVar = (p) this.b;
                if (pVar.n) {
                    return m.a(pVar);
                }
                androidx.compose.foundation.text.contextmenu.data.c cVar = androidx.compose.foundation.text.contextmenu.data.c.b;
                androidx.camera.core.impl.utils.p.w();
                return androidx.compose.foundation.text.contextmenu.data.c.b;
            case 5:
                Object systemService = ((View) ((n) this.b).b).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 6:
                return new BaseInputConnection(((t) this.b).f4826a, false);
            case 7:
                i iVar = (i) this.b;
                iVar.D = null;
                c0.e(iVar);
                c0.d(iVar);
                k.f(iVar);
                return Boolean.TRUE;
            case 8:
                return ((i0) this.b).o();
            case 9:
                androidx.compose.runtime.saveable.b bVar = (androidx.compose.runtime.saveable.b) this.b;
                j jVar = bVar.f6670a;
                Object obj = bVar.f6672d;
                if (obj != null) {
                    return jVar.a(bVar, obj);
                }
                com.google.gson.internal.c.t("Value should be initialized");
                return null;
            case 10:
                v vVar = (v) this.b;
                do {
                    synchronized (vVar.f6783g) {
                        if (!vVar.f6779c) {
                            vVar.f6779c = true;
                            try {
                                androidx.compose.runtime.collection.c cVar2 = vVar.f6782f;
                                Object[] objArr = cVar2.f6310a;
                                int i2 = cVar2.f6311c;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    u uVar = (u) objArr[i3];
                                    q0 q0Var = uVar.f6771g;
                                    Function1 function1 = uVar.f6766a;
                                    Object[] objArr2 = q0Var.b;
                                    long[] jArr = q0Var.f2188a;
                                    int length = jArr.length - 2;
                                    if (length >= 0) {
                                        int i4 = 0;
                                        while (true) {
                                            long j2 = jArr[i4];
                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i5 = 8;
                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                int i7 = 0;
                                                while (i7 < i6) {
                                                    if ((j2 & 255) < 128) {
                                                        function1.invoke(objArr2[(i4 << 3) + i7]);
                                                    }
                                                    j2 >>= i5;
                                                    i7++;
                                                    i5 = i5;
                                                }
                                                if (i6 == i5) {
                                                    if (i4 != length) {
                                                        i4++;
                                                    }
                                                }
                                            } else if (i4 != length) {
                                                i4++;
                                            }
                                        }
                                    }
                                    q0Var.b();
                                }
                                vVar.f6779c = false;
                            } catch (Throwable th) {
                                vVar.f6779c = false;
                                throw th;
                            }
                        }
                    }
                } while (vVar.c());
                return Unit.f87273a;
            case 11:
                return Float.valueOf(((androidx.compose.ui.text.style.b) ((androidx.compose.ui.text.style.n) this.b)).b);
            case 12:
                return SavedStateHandleSupport.getSavedStateHandlesVM((ViewModelStoreOwner) this.b);
            case 13:
                androidx.navigation.internal.c cVar3 = ((l) this.b).f11055h;
                if (!cVar3.f11008i) {
                    defpackage.e.f("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                } else {
                    if (cVar3.f11010k.getState() != Lifecycle.State.DESTROYED) {
                        return ((androidx.navigation.internal.b) ViewModelProvider.Companion.create$default(ViewModelProvider.INSTANCE, cVar3.f11001a, (ViewModelProvider.Factory) cVar3.n.getF87262a(), (CreationExtras) null, 4, (Object) null).get(q.a(androidx.navigation.internal.b.class))).J3();
                    }
                    defpackage.e.f("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                }
                return null;
            case 14:
                NavHostFragment navHostFragment = (NavHostFragment) this.b;
                Context context = navHostFragment.getF30397e();
                if (context != null) {
                    e0 e0Var = new e0(context);
                    Lazy lazy2 = e0Var.f11086h;
                    h hVar = e0Var.b;
                    p2 p2Var = hVar.q;
                    t0 t0Var = hVar.r;
                    if (!navHostFragment.equals(hVar.f11036m)) {
                        LifecycleOwner lifecycleOwner = hVar.f11036m;
                        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                            lifecycle.removeObserver(p2Var);
                        }
                        hVar.f11036m = navHostFragment;
                        navHostFragment.getLifecycle().addObserver(p2Var);
                    }
                    ViewModelStore viewModelStore = navHostFragment.get$viewModelStore();
                    viewModelStore.getClass();
                    r rVar = hVar.n;
                    ViewModelProvider.Companion companion = ViewModelProvider.INSTANCE;
                    ViewModelProvider.Factory factory = s.f11088a;
                    if (!Intrinsics.e(rVar, (r) ViewModelProvider.Companion.create$default(companion, viewModelStore, factory, (CreationExtras) null, 4, (Object) null).get(q.a(r.class)))) {
                        if (hVar.f11029f.isEmpty()) {
                            hVar.n = (r) ViewModelProvider.Companion.create$default(companion, viewModelStore, factory, (CreationExtras) null, 4, (Object) null).get(q.a(r.class));
                        } else {
                            defpackage.e.f("ViewModelStore should be set before setGraph call");
                        }
                    }
                    Context contextRequireContext = navHostFragment.requireContext();
                    contextRequireContext.getClass();
                    FragmentManager childFragmentManager = navHostFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    t0Var.a(new androidx.navigation.fragment.e(contextRequireContext, childFragmentManager));
                    Context contextRequireContext2 = navHostFragment.requireContext();
                    contextRequireContext2.getClass();
                    FragmentManager childFragmentManager2 = navHostFragment.getChildFragmentManager();
                    childFragmentManager2.getClass();
                    int id = navHostFragment.getId();
                    if (id == 0 || id == -1) {
                        id = androidx.navigation.fragment.k.nav_host_fragment_container;
                    }
                    t0Var.a(new androidx.navigation.fragment.g(contextRequireContext2, childFragmentManager2, id));
                    Bundle bundleA = navHostFragment.getSavedStateRegistry().a("android-support-nav:fragment:navControllerState");
                    if (bundleA != null) {
                        bundleA.setClassLoader(context.getClassLoader());
                        LinkedHashMap linkedHashMap = hVar.f11035l;
                        hVar.f11027d = bundleA.containsKey("android-support-nav:controller:navigatorState") ? com.google.android.play.core.appupdate.b.k0(bundleA, "android-support-nav:controller:navigatorState") : null;
                        if (bundleA.containsKey("android-support-nav:controller:backStack")) {
                            ArrayList arrayListF = Build.VERSION.SDK_INT >= 34 ? androidx.core.os.d.f(bundleA, "android-support-nav:controller:backStack", com.facebook.appevents.internal.e.u(q.a(Bundle.class))) : bundleA.getParcelableArrayList("android-support-nav:controller:backStack");
                            if (arrayListF == null) {
                                androidx.camera.core.impl.utils.p.L("android-support-nav:controller:backStack");
                                throw null;
                            }
                            bundleArr = (Bundle[]) arrayListF.toArray(new Bundle[0]);
                        } else {
                            bundleArr = null;
                        }
                        hVar.f11028e = bundleArr;
                        linkedHashMap.clear();
                        if (bundleA.containsKey("android-support-nav:controller:backStackDestIds") && bundleA.containsKey("android-support-nav:controller:backStackIds")) {
                            int[] iArrE0 = com.google.android.play.core.appupdate.b.e0(bundleA, "android-support-nav:controller:backStackDestIds");
                            ArrayList arrayListN0 = com.google.android.play.core.appupdate.b.n0(bundleA, "android-support-nav:controller:backStackIds");
                            int length2 = iArrE0.length;
                            int i8 = 0;
                            int i9 = 0;
                            while (i8 < length2) {
                                int i10 = i9 + 1;
                                int[] iArr = iArrE0;
                                int i11 = length2;
                                Lazy lazy3 = lazy2;
                                hVar.f11034k.put(Integer.valueOf(iArrE0[i8]), !Intrinsics.e(arrayListN0.get(i9), "") ? (String) arrayListN0.get(i9) : null);
                                i8++;
                                iArrE0 = iArr;
                                length2 = i11;
                                i9 = i10;
                                lazy2 = lazy3;
                            }
                        }
                        lazy = lazy2;
                        if (bundleA.containsKey("android-support-nav:controller:backStackStates")) {
                            for (String str : com.google.android.play.core.appupdate.b.n0(bundleA, "android-support-nav:controller:backStackStates")) {
                                if (bundleA.containsKey("android-support-nav:controller:backStackStates:" + str)) {
                                    String strK = w.k("android-support-nav:controller:backStackStates:", str);
                                    ArrayList arrayListF2 = Build.VERSION.SDK_INT >= 34 ? androidx.core.os.d.f(bundleA, strK, com.facebook.appevents.internal.e.u(q.a(Bundle.class))) : bundleA.getParcelableArrayList(strK);
                                    if (arrayListF2 == null) {
                                        androidx.camera.core.impl.utils.p.L(strK);
                                        throw null;
                                    }
                                    kotlin.collections.r rVar2 = new kotlin.collections.r(arrayListF2.size());
                                    Iterator it = arrayListF2.iterator();
                                    while (it.hasNext()) {
                                        rVar2.addLast(new androidx.navigation.m((Bundle) it.next()));
                                    }
                                    linkedHashMap.put(str, rVar2);
                                }
                            }
                        }
                        boolean z = bundleA.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                        Boolean boolValueOf = (z || !bundleA.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z) : null;
                        e0Var.f11083e = boolValueOf != null ? boolValueOf.booleanValue() : false;
                    } else {
                        lazy = lazy2;
                    }
                    navHostFragment.getSavedStateRegistry().c("android-support-nav:fragment:navControllerState", new androidx.activity.i(e0Var, 2));
                    Bundle bundleA2 = navHostFragment.getSavedStateRegistry().a("android-support-nav:fragment:graphId");
                    if (bundleA2 != null) {
                        navHostFragment.P = bundleA2.getInt("android-support-nav:fragment:graphId");
                    }
                    navHostFragment.getSavedStateRegistry().c("android-support-nav:fragment:graphId", new androidx.activity.i(navHostFragment, 3));
                    int i12 = navHostFragment.P;
                    if (i12 != 0) {
                        hVar.s(((f0) lazy.getF87262a()).b(i12), null);
                    } else {
                        Bundle arguments = navHostFragment.getArguments();
                        int i13 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
                        Bundle bundle = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
                        if (i13 != 0) {
                            hVar.s(((f0) lazy.getF87262a()).b(i13), bundle);
                        }
                    }
                    return e0Var;
                }
                defpackage.e.f("NavController cannot be created before the fragment is attached");
                return null;
            case 15:
                androidx.room.u uVar2 = ((androidx.room.i) this.b).f11817a;
                return Boolean.valueOf(!uVar2.p() || uVar2.t());
            case 16:
                ((Runnable) this.b).run();
                return Unit.f87273a;
            case 17:
                return ((Callable) this.b).call();
            case 18:
                androidx.compose.runtime.a aVar = (androidx.compose.runtime.a) this.b;
                String strM = aVar.m();
                androidx.room.u uVar3 = (androidx.room.u) aVar.f6272a;
                uVar3.getClass();
                uVar3.a();
                uVar3.b();
                return uVar3.k().I0().e(strM);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.savedstate.h hVar2 = (androidx.savedstate.h) this.b;
                hVar2.getLifecycle().addObserver(new androidx.savedstate.c(hVar2));
                return Unit.f87273a;
            case 20:
                androidx.sqlite.db.framework.f fVar = (androidx.sqlite.db.framework.f) this.b;
                String str2 = fVar.b;
                if (str2 == null || !fVar.f12012d) {
                    eVar = new androidx.sqlite.db.framework.e(fVar.f12010a, fVar.b, new androidx.appcompat.app.w(13), fVar.f12011c, fVar.f12013e);
                } else {
                    Context context2 = fVar.f12010a;
                    context2.getClass();
                    File noBackupFilesDir = context2.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    eVar = new androidx.sqlite.db.framework.e(fVar.f12010a, new File(noBackupFilesDir, str2).getAbsolutePath(), new androidx.appcompat.app.w(13), fVar.f12011c, fVar.f12013e);
                }
                eVar.setWriteAheadLoggingEnabled(fVar.f12015g);
                return eVar;
            case 21:
                androidx.work.impl.utils.e.a((androidx.work.impl.n) this.b);
                return Unit.f87273a;
            case 22:
                androidx.work.impl.q qVar = (androidx.work.impl.q) this.b;
                WorkDatabase workDatabase = qVar.f12701c;
                Context context3 = qVar.f12700a;
                String str3 = androidx.work.impl.background.systemjob.d.f12495f;
                if (Build.VERSION.SDK_INT >= 34) {
                    androidx.work.impl.background.systemjob.a.b(context3).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context3.getSystemService("jobscheduler");
                ArrayList arrayListE = androidx.work.impl.background.systemjob.d.e(context3, jobScheduler);
                if (arrayListE != null && !arrayListE.isEmpty()) {
                    Iterator it2 = arrayListE.iterator();
                    while (it2.hasNext()) {
                        androidx.work.impl.background.systemjob.d.c(jobScheduler, ((JobInfo) it2.next()).getId());
                    }
                }
                x xVarD = workDatabase.D();
                WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
                workDatabase_Impl.b();
                androidx.work.impl.model.i iVar2 = xVarD.n;
                androidx.sqlite.db.framework.h hVarG = iVar2.g();
                try {
                    workDatabase_Impl.c();
                    try {
                        hVarG.a();
                        workDatabase_Impl.v();
                        workDatabase_Impl.r();
                        iVar2.p(hVarG);
                        androidx.work.impl.j.b(qVar.b, workDatabase, qVar.f12703e);
                        return Unit.f87273a;
                    } catch (Throwable th2) {
                        workDatabase_Impl.r();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    iVar2.p(hVarG);
                    throw th3;
                }
            case 23:
                return "Core_SessionHandler onActivityStart() : Will try to process traffic information ".concat(((com.moengage.core.internal.model.a) this.b).f24198a);
            case 24:
                return new com.moengage.core.internal.data.device.c(((com.moengage.core.internal.f) this.b).f24093a);
            case 25:
                return "Core_DataUtils getPeriodicSyncInterval() : Sync Interval: " + ((Ref$LongRef) this.b).f87428a;
            case 26:
                return "Core_DeviceAddHandler processPendingRequestIfRequired() : " + ((com.moengage.core.internal.model.network.data.b) this.b);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_DeviceAddHandler initiateDeviceAdd() : Device add call initiated: " + ((com.moengage.core.internal.data.device.c) this.b).b;
            case 28:
                return "Core_ReportsHandler syncData() : Syncing batch, batch-id: " + ((com.moengage.core.internal.model.data.a) this.b).f24220a;
            default:
                return "Core_ReportsHandler syncData() : Syncing batch, batchNumber:" + ((d0) this.b).f24235c;
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f4471a = i2;
        this.b = obj;
    }
}
