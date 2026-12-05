package in.swiggy.android.cappingsdk.integration;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.activity.compose.h;
import com.swiggy.sand.frequency.frequencyservice.v1.EntityCap;
import defpackage.e;
import in.swiggy.android.cappingsdk.core.d;
import in.swiggy.android.cappingsdk.data.repo.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.network.utils.i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30941a;
    public final in.swiggy.android.cappingsdk.data.repo.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f30942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f30943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f30944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30946g;

    public a(Context context, in.swiggy.android.cappingsdk.data.repo.a aVar, c cVar, d dVar) {
        aVar.getClass();
        cVar.getClass();
        dVar.getClass();
        this.f30941a = context;
        this.b = aVar;
        this.f30942c = cVar;
        this.f30943d = dVar;
        this.f30944e = new AtomicBoolean(false);
        this.f30945f = 5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (c(r10, r0) == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) throws Throwable {
        SyncWidgetUsecase$invoke$1 syncWidgetUsecase$invoke$1;
        String name;
        NetworkCapabilities networkCapabilities;
        if (continuationImpl instanceof SyncWidgetUsecase$invoke$1) {
            syncWidgetUsecase$invoke$1 = (SyncWidgetUsecase$invoke$1) continuationImpl;
            int i2 = syncWidgetUsecase$invoke$1.f30928c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                syncWidgetUsecase$invoke$1.f30928c = i2 - Integer.MIN_VALUE;
            } else {
                syncWidgetUsecase$invoke$1 = new SyncWidgetUsecase$invoke$1(this, continuationImpl);
            }
        } else {
            syncWidgetUsecase$invoke$1 = new SyncWidgetUsecase$invoke$1(this, continuationImpl);
        }
        Object objF = syncWidgetUsecase$invoke$1.f30927a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = syncWidgetUsecase$invoke$1.f30928c;
        d dVar = this.f30943d;
        AtomicBoolean atomicBoolean = this.f30944e;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(objF);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objF);
            }
            atomicBoolean.set(false);
            return Unit.f87273a;
        }
        l.b(objF);
        Context context = this.f30941a;
        i iVar = i.INSTANCE;
        try {
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    syncWidgetUsecase$invoke$1.f30928c = 1;
                    in.swiggy.android.cappingsdk.data.repo.a aVar = this.b;
                    objF = androidx.room.util.a.f(aVar.f30919a.f30873a, syncWidgetUsecase$invoke$1, new in.swiggy.android.cappingsdk.data.dao.b(aVar.b.f30891a, i4), true, false);
                    if (objF != obj) {
                    }
                    return obj;
                }
                dVar.a("sync call already in progress");
                return Unit.f87273a;
            }
        } catch (Exception e2) {
            if (i.INSTANCE.getClass().isAnonymousClass()) {
                name = i.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = i.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
        dVar.a("skip sync: no validated internet");
        return Unit.f87273a;
        List list = (List) objF;
        if (list.isEmpty()) {
            dVar.a("all data synced");
        } else {
            dVar.a("unsynced data size:" + list.size());
            syncWidgetUsecase$invoke$1.f30928c = 2;
        }
        atomicBoolean.set(false);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a5, code lost:
    
        if (kotlin.Unit.f87273a == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e0, code lost:
    
        if (a(r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
    
        if (r14 != r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, ContinuationImpl continuationImpl) throws Throwable {
        SyncWidgetUsecase$onSyncSuccess$1 syncWidgetUsecase$onSyncSuccess$1;
        Iterator it;
        int i2;
        int i3;
        EntityCap entityCap;
        Object objF;
        Object obj;
        if (continuationImpl instanceof SyncWidgetUsecase$onSyncSuccess$1) {
            syncWidgetUsecase$onSyncSuccess$1 = (SyncWidgetUsecase$onSyncSuccess$1) continuationImpl;
            int i4 = syncWidgetUsecase$onSyncSuccess$1.f30933f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                syncWidgetUsecase$onSyncSuccess$1.f30933f = i4 - Integer.MIN_VALUE;
            } else {
                syncWidgetUsecase$onSyncSuccess$1 = new SyncWidgetUsecase$onSyncSuccess$1(this, continuationImpl);
            }
        } else {
            syncWidgetUsecase$onSyncSuccess$1 = new SyncWidgetUsecase$onSyncSuccess$1(this, continuationImpl);
        }
        Object obj2 = syncWidgetUsecase$onSyncSuccess$1.f30931d;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = syncWidgetUsecase$onSyncSuccess$1.f30933f;
        d dVar = this.f30943d;
        int i6 = 1;
        if (i5 == 0) {
            l.b(obj2);
            dVar.a("sync successful: " + list.size() + " entities synced");
            if (!list.isEmpty()) {
                it = list.iterator();
                i2 = 0;
                if (it.hasNext()) {
                    entityCap = (EntityCap) it.next();
                    syncWidgetUsecase$onSyncSuccess$1.f30929a = it;
                    syncWidgetUsecase$onSyncSuccess$1.b = entityCap;
                    syncWidgetUsecase$onSyncSuccess$1.f30930c = i2;
                    syncWidgetUsecase$onSyncSuccess$1.f30933f = 1;
                    objF = androidx.room.util.a.f(this.b.f30919a.f30873a, syncWidgetUsecase$onSyncSuccess$1, new h(entityCap.getThreshold_reached(), entityCap.getEntity_id(), i6), false, true);
                    obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objF != obj) {
                        objF = Unit.f87273a;
                    }
                    if (objF == obj) {
                    }
                } else {
                    this.f30944e.set(false);
                    i3 = this.f30946g;
                    if (i3 >= this.f30945f) {
                        this.f30946g = i3 + 1;
                        syncWidgetUsecase$onSyncSuccess$1.f30929a = null;
                        syncWidgetUsecase$onSyncSuccess$1.b = null;
                        syncWidgetUsecase$onSyncSuccess$1.f30933f = 2;
                    } else {
                        this.f30946g = 0;
                    }
                }
                return obj3;
            }
            return Unit.f87273a;
        }
        if (i5 == 1) {
            i2 = syncWidgetUsecase$onSyncSuccess$1.f30930c;
            entityCap = syncWidgetUsecase$onSyncSuccess$1.b;
            it = syncWidgetUsecase$onSyncSuccess$1.f30929a;
            l.b(obj2);
            dVar.a(entityCap.getEntity_id() + " marked synced. Threshold reached: " + entityCap.getThreshold_reached());
            if (it.hasNext()) {
                entityCap = (EntityCap) it.next();
                syncWidgetUsecase$onSyncSuccess$1.f30929a = it;
                syncWidgetUsecase$onSyncSuccess$1.b = entityCap;
                syncWidgetUsecase$onSyncSuccess$1.f30930c = i2;
                syncWidgetUsecase$onSyncSuccess$1.f30933f = 1;
                objF = androidx.room.util.a.f(this.b.f30919a.f30873a, syncWidgetUsecase$onSyncSuccess$1, new h(entityCap.getThreshold_reached(), entityCap.getEntity_id(), i6), false, true);
                obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objF != obj) {
                    objF = Unit.f87273a;
                }
                if (objF == obj) {
                }
            } else {
                this.f30944e.set(false);
                i3 = this.f30946g;
                if (i3 >= this.f30945f) {
                    this.f30946g = 0;
                    return Unit.f87273a;
                }
                this.f30946g = i3 + 1;
                syncWidgetUsecase$onSyncSuccess$1.f30929a = null;
                syncWidgetUsecase$onSyncSuccess$1.b = null;
                syncWidgetUsecase$onSyncSuccess$1.f30933f = 2;
            }
            return obj3;
        }
        if (i5 != 2) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj2);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (b(r6, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, ContinuationImpl continuationImpl) {
        SyncWidgetUsecase$syncWithBE$1 syncWidgetUsecase$syncWithBE$1;
        if (continuationImpl instanceof SyncWidgetUsecase$syncWithBE$1) {
            syncWidgetUsecase$syncWithBE$1 = (SyncWidgetUsecase$syncWithBE$1) continuationImpl;
            int i2 = syncWidgetUsecase$syncWithBE$1.f30935c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                syncWidgetUsecase$syncWithBE$1.f30935c = i2 - Integer.MIN_VALUE;
            } else {
                syncWidgetUsecase$syncWithBE$1 = new SyncWidgetUsecase$syncWithBE$1(this, continuationImpl);
            }
        } else {
            syncWidgetUsecase$syncWithBE$1 = new SyncWidgetUsecase$syncWithBE$1(this, continuationImpl);
        }
        Object objD = syncWidgetUsecase$syncWithBE$1.f30934a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = syncWidgetUsecase$syncWithBE$1.f30935c;
        if (i3 == 0) {
            l.b(objD);
            syncWidgetUsecase$syncWithBE$1.f30935c = 1;
            objD = ((in.swiggy.android.cappingsdk.data.repo.b) this.f30942c).d(list, syncWidgetUsecase$syncWithBE$1);
            if (objD != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            l.b(objD);
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        return Unit.f87273a;
        f fVar = (f) objD;
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            if (fVar instanceof g) {
                this.f30943d.a("sync failure:" + ((g) fVar).a());
            }
            return Unit.f87273a;
        }
        List list2 = (List) ((in.swiggy.android.tejas.h) fVar).c();
        syncWidgetUsecase$syncWithBE$1.f30935c = 2;
    }
}
