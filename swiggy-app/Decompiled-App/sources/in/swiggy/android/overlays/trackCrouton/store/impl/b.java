package in.swiggy.android.overlays.trackCrouton.store.impl;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.commonsFeature.orderIdStore.BusinessLine;
import in.swiggy.android.overlays.c;
import in.swiggy.android.overlays.network.g;
import in.swiggy.android.overlays.network.h;
import in.swiggy.android.overlays.network.j;
import in.swiggy.android.overlays.network.k;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;
import kotlin.time.f;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.overlays.trackCrouton.store.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f61546a;
    public final in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f61547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f61548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f61549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61550f;

    public b(c cVar, in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a aVar) {
        this.f61546a = cVar;
        this.b = aVar;
        q0 q0VarA = i.a(EmptyList.f87280a);
        this.f61547c = q0VarA;
        this.f61548d = i.d(q0VarA);
        this.f61550f = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object d(b bVar, h hVar, ContinuationImpl continuationImpl) {
        TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1 trackCroutonStoreV4Impl$handlePersistentCroutonStore$1;
        in.swiggy.android.overlays.network.i iVar;
        CroutonSource croutonSource;
        in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a aVar = bVar.b;
        if (continuationImpl instanceof TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1) {
            trackCroutonStoreV4Impl$handlePersistentCroutonStore$1 = (TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1) continuationImpl;
            int i2 = trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.f61529d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.f61529d = i2 - Integer.MIN_VALUE;
            } else {
                trackCroutonStoreV4Impl$handlePersistentCroutonStore$1 = new TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1(bVar, continuationImpl);
            }
        } else {
            trackCroutonStoreV4Impl$handlePersistentCroutonStore$1 = new TrackCroutonStoreV4Impl$handlePersistentCroutonStore$1(bVar, continuationImpl);
        }
        Object obj = trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.f61529d;
        if (i3 == 0) {
            l.b(obj);
            if ((hVar instanceof g) && (iVar = ((g) hVar).b) != null) {
                CroutonSource croutonSourceA = iVar.a();
                trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.f61527a = croutonSourceA;
                trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.f61529d = 1;
                Object objC = in.swiggy.android.overlays.utils.a.c(hVar, trackCroutonStoreV4Impl$handlePersistentCroutonStore$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                croutonSource = croutonSourceA;
                obj = objC;
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        croutonSource = trackCroutonStoreV4Impl$handlePersistentCroutonStore$1.f61527a;
        l.b(obj);
        List<in.swiggy.android.overlays.trackCrouton.dataSource.a> list = (List) obj;
        int i4 = a.f61545a[croutonSource.ordinal()];
        if (i4 != 1) {
            if (i4 != 2 && i4 != 3) {
                p.j();
                return null;
            }
            if (list.isEmpty()) {
                aVar.b();
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj2).f61462f != CroutonOrderStatus.ACTIVE) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = ((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61458a;
                    str.getClass();
                    SharedPreferences sharedPreferences = aVar.f32078a.f16243a;
                    String string = sharedPreferences.getString("live_order_ids_list", null);
                    if (string != null && string.length() != 0) {
                        List<String> listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str2 : listSplit$default) {
                            if (!Intrinsics.e((String) StringsKt__StringsKt.split$default(str2, new String[]{":"}, false, 0, 6, null).get(0), str)) {
                                arrayList2.add(str2);
                            }
                        }
                        com.facebook.appevents.internal.e.P(sharedPreferences, "live_order_ids_list", CollectionsKt.b0(arrayList2, ",", null, null, null, 62));
                    }
                }
            }
        } else if (!list.isEmpty()) {
            aVar.b();
            for (in.swiggy.android.overlays.trackCrouton.dataSource.a aVar2 : list) {
                if (Intrinsics.e(aVar2.f61463g.getId(), "FOOD")) {
                    aVar.a(aVar2.f61458a, BusinessLine.FOOD);
                }
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(b bVar, h hVar, ContinuationImpl continuationImpl) {
        TrackCroutonStoreV4Impl$handlePollingDelay$1 trackCroutonStoreV4Impl$handlePollingDelay$1;
        List list;
        CroutonSource croutonSource;
        h hVar2;
        h hVar3;
        if (continuationImpl instanceof TrackCroutonStoreV4Impl$handlePollingDelay$1) {
            trackCroutonStoreV4Impl$handlePollingDelay$1 = (TrackCroutonStoreV4Impl$handlePollingDelay$1) continuationImpl;
            int i2 = trackCroutonStoreV4Impl$handlePollingDelay$1.f61535g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackCroutonStoreV4Impl$handlePollingDelay$1.f61535g = i2 - Integer.MIN_VALUE;
            } else {
                trackCroutonStoreV4Impl$handlePollingDelay$1 = new TrackCroutonStoreV4Impl$handlePollingDelay$1(bVar, continuationImpl);
            }
        } else {
            trackCroutonStoreV4Impl$handlePollingDelay$1 = new TrackCroutonStoreV4Impl$handlePollingDelay$1(bVar, continuationImpl);
        }
        Object objC = trackCroutonStoreV4Impl$handlePollingDelay$1.f61533e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackCroutonStoreV4Impl$handlePollingDelay$1.f61535g;
        boolean z = true;
        if (i3 == 0) {
            l.b(objC);
            n.n(trackCroutonStoreV4Impl$handlePollingDelay$1.getContext());
            if (bVar.f61549e == null) {
                bVar.f61550f = true;
                bVar.f61549e = hVar;
                return Unit.f87273a;
            }
            trackCroutonStoreV4Impl$handlePollingDelay$1.f61530a = hVar;
            trackCroutonStoreV4Impl$handlePollingDelay$1.f61535g = 1;
            objC = in.swiggy.android.overlays.utils.a.c(hVar, trackCroutonStoreV4Impl$handlePollingDelay$1);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            hVar = trackCroutonStoreV4Impl$handlePollingDelay$1.f61530a;
            l.b(objC);
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hVar3 = trackCroutonStoreV4Impl$handlePollingDelay$1.f61532d;
            croutonSource = trackCroutonStoreV4Impl$handlePollingDelay$1.f61531c;
            list = trackCroutonStoreV4Impl$handlePollingDelay$1.b;
            hVar2 = trackCroutonStoreV4Impl$handlePollingDelay$1.f61530a;
            l.b(objC);
        }
        List list2 = (List) objC;
        if (croutonSource == in.swiggy.android.overlays.utils.a.b(hVar3) && Intrinsics.e(list, list2)) {
            z = false;
        }
        bVar.f61550f = z;
        hVar = hVar2;
        bVar.f61549e = hVar;
        return Unit.f87273a;
        list = (List) objC;
        CroutonSource croutonSourceB = in.swiggy.android.overlays.utils.a.b(hVar);
        h hVar4 = bVar.f61549e;
        if (hVar4 != null) {
            trackCroutonStoreV4Impl$handlePollingDelay$1.f61530a = hVar;
            trackCroutonStoreV4Impl$handlePollingDelay$1.b = list;
            trackCroutonStoreV4Impl$handlePollingDelay$1.f61531c = croutonSourceB;
            trackCroutonStoreV4Impl$handlePollingDelay$1.f61532d = hVar4;
            trackCroutonStoreV4Impl$handlePollingDelay$1.f61535g = 2;
            Object objC2 = in.swiggy.android.overlays.utils.a.c(hVar4, trackCroutonStoreV4Impl$handlePollingDelay$1);
            if (objC2 != coroutineSingletons) {
                croutonSource = croutonSourceB;
                objC = objC2;
                hVar2 = hVar;
                hVar3 = hVar4;
                List list3 = (List) objC;
                if (croutonSource == in.swiggy.android.overlays.utils.a.b(hVar3)) {
                    z = false;
                }
                bVar.f61550f = z;
                hVar = hVar2;
            }
            return coroutineSingletons;
        }
        bVar.f61549e = hVar;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:75:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        if (r1 == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0115, code lost:
    
        if (kotlinx.coroutines.n.m(r5, r2) == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0118, code lost:
    
        r6 = r4;
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0128, code lost:
    
        if (kotlinx.coroutines.n.l(1000, r2) == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        if (((in.swiggy.android.overlays.impl.a) r0).e(r6, r2) == r3) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(b bVar, List list, ContinuationImpl continuationImpl) {
        TrackCroutonStoreV4Impl$initPolling$1 trackCroutonStoreV4Impl$initPolling$1;
        List list2;
        ArrayList arrayList;
        List list3;
        long j2;
        Iterator it;
        long j3;
        if (continuationImpl instanceof TrackCroutonStoreV4Impl$initPolling$1) {
            trackCroutonStoreV4Impl$initPolling$1 = (TrackCroutonStoreV4Impl$initPolling$1) continuationImpl;
            int i2 = trackCroutonStoreV4Impl$initPolling$1.f61541e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackCroutonStoreV4Impl$initPolling$1.f61541e = i2 - Integer.MIN_VALUE;
            } else {
                trackCroutonStoreV4Impl$initPolling$1 = new TrackCroutonStoreV4Impl$initPolling$1(bVar, continuationImpl);
            }
        } else {
            trackCroutonStoreV4Impl$initPolling$1 = new TrackCroutonStoreV4Impl$initPolling$1(bVar, continuationImpl);
        }
        Object objI = trackCroutonStoreV4Impl$initPolling$1.f61539c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackCroutonStoreV4Impl$initPolling$1.f61541e;
        List list4 = null;
        if (i3 == 0) {
            l.b(objI);
            if (list.isEmpty()) {
                trackCroutonStoreV4Impl$initPolling$1.f61538a = list;
                trackCroutonStoreV4Impl$initPolling$1.f61541e = 1;
                if (n.l(1000L, trackCroutonStoreV4Impl$initPolling$1) != obj) {
                    list2 = list;
                }
            } else {
                list2 = list;
                arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj2).f61462f == CroutonOrderStatus.ACTIVE) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    list3 = null;
                    j2 = 20;
                } else {
                    it = arrayList.iterator();
                    if (it.hasNext()) {
                        retrofit2.b.a();
                        return null;
                    }
                    j3 = ((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61466j;
                    while (it.hasNext()) {
                        list4 = list4;
                        long j4 = j3;
                        long j5 = ((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61466j;
                        if (j4 > j5) {
                        }
                    }
                    list3 = list4;
                    j2 = j3;
                }
                if (bVar.f61550f) {
                    kotlin.time.e eVar = f.b;
                    long jK0 = com.google.android.play.core.appupdate.b.K0(j2, DurationUnit.SECONDS);
                    trackCroutonStoreV4Impl$initPolling$1.f61538a = list2;
                    trackCroutonStoreV4Impl$initPolling$1.b = j2;
                    trackCroutonStoreV4Impl$initPolling$1.f61541e = 3;
                } else {
                    trackCroutonStoreV4Impl$initPolling$1.f61538a = list2;
                    trackCroutonStoreV4Impl$initPolling$1.b = j2;
                    trackCroutonStoreV4Impl$initPolling$1.f61541e = 4;
                }
            }
            return obj;
        }
        if (i3 == 1) {
            list2 = trackCroutonStoreV4Impl$initPolling$1.f61538a;
            l.b(objI);
        } else {
            if (i3 == 2) {
                list2 = trackCroutonStoreV4Impl$initPolling$1.f61538a;
                l.b(objI);
                if (((Boolean) objI).booleanValue()) {
                    return Unit.f87273a;
                }
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj2).f61462f == CroutonOrderStatus.ACTIVE) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    it = arrayList.iterator();
                    if (it.hasNext()) {
                        retrofit2.b.a();
                        return null;
                    }
                    j3 = ((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61466j;
                    while (it.hasNext()) {
                        list4 = list4;
                        long j6 = j3;
                        long j7 = ((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61466j;
                        j3 = j6 > j7 ? j7 : j6;
                    }
                    list3 = list4;
                    j2 = j3;
                } else {
                    list3 = null;
                    j2 = 20;
                }
                if (bVar.f61550f) {
                    kotlin.time.e eVar2 = f.b;
                    long jK1 = com.google.android.play.core.appupdate.b.K0(j2, DurationUnit.SECONDS);
                    trackCroutonStoreV4Impl$initPolling$1.f61538a = list2;
                    trackCroutonStoreV4Impl$initPolling$1.b = j2;
                    trackCroutonStoreV4Impl$initPolling$1.f61541e = 3;
                } else {
                    trackCroutonStoreV4Impl$initPolling$1.f61538a = list2;
                    trackCroutonStoreV4Impl$initPolling$1.b = j2;
                    trackCroutonStoreV4Impl$initPolling$1.f61541e = 4;
                }
                return obj;
            }
            if (i3 == 3 || i3 == 4) {
                long j8 = trackCroutonStoreV4Impl$initPolling$1.b;
                List list5 = trackCroutonStoreV4Impl$initPolling$1.f61538a;
                l.b(objI);
                list3 = null;
                bVar.f61550f = true;
                ListBuilder listBuilderH = h(list5);
                if (listBuilderH == null) {
                    return Unit.f87273a;
                }
                c cVar = bVar.f61546a;
                k kVar = new k(listBuilderH, new in.swiggy.android.overlays.network.i(CroutonSource.POLLING_API));
                trackCroutonStoreV4Impl$initPolling$1.f61538a = list3;
                trackCroutonStoreV4Impl$initPolling$1.b = j8;
                trackCroutonStoreV4Impl$initPolling$1.f61541e = 5;
            } else {
                if (i3 != 5) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objI);
            }
        }
        return Unit.f87273a;
        trackCroutonStoreV4Impl$initPolling$1.f61538a = list2;
        trackCroutonStoreV4Impl$initPolling$1.f61541e = 2;
        objI = bVar.i(trackCroutonStoreV4Impl$initPolling$1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(b bVar, h hVar, ContinuationImpl continuationImpl) {
        TrackCroutonStoreV4Impl$shouldTriggerPolling$1 trackCroutonStoreV4Impl$shouldTriggerPolling$1;
        if (continuationImpl instanceof TrackCroutonStoreV4Impl$shouldTriggerPolling$1) {
            trackCroutonStoreV4Impl$shouldTriggerPolling$1 = (TrackCroutonStoreV4Impl$shouldTriggerPolling$1) continuationImpl;
            int i2 = trackCroutonStoreV4Impl$shouldTriggerPolling$1.f61544d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackCroutonStoreV4Impl$shouldTriggerPolling$1.f61544d = i2 - Integer.MIN_VALUE;
            } else {
                trackCroutonStoreV4Impl$shouldTriggerPolling$1 = new TrackCroutonStoreV4Impl$shouldTriggerPolling$1(bVar, continuationImpl);
            }
        } else {
            trackCroutonStoreV4Impl$shouldTriggerPolling$1 = new TrackCroutonStoreV4Impl$shouldTriggerPolling$1(bVar, continuationImpl);
        }
        Object objC = trackCroutonStoreV4Impl$shouldTriggerPolling$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackCroutonStoreV4Impl$shouldTriggerPolling$1.f61544d;
        boolean z = true;
        if (i3 == 0) {
            l.b(objC);
            if (!(hVar instanceof g)) {
                return Boolean.FALSE;
            }
            trackCroutonStoreV4Impl$shouldTriggerPolling$1.f61542a = (g) hVar;
            trackCroutonStoreV4Impl$shouldTriggerPolling$1.f61544d = 1;
            objC = in.swiggy.android.overlays.utils.a.c(hVar, trackCroutonStoreV4Impl$shouldTriggerPolling$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hVar = trackCroutonStoreV4Impl$shouldTriggerPolling$1.f61542a;
            l.b(objC);
        }
        List list = (List) objC;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj).f61462f == CroutonOrderStatus.ACTIVE) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        in.swiggy.android.overlays.network.i iVar = ((g) hVar).b;
        if ((iVar == null || iVar.a() != CroutonSource.PERSISTENT_STORAGE) && !list.isEmpty() && zIsEmpty) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static ListBuilder h(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj).f61462f == CroutonOrderStatus.ACTIVE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            String id = ((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj2).f61463g.getId();
            Object arrayList2 = linkedHashMap.get(id);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(id, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ListBuilder listBuilderB = z.b();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List<in.swiggy.android.overlays.trackCrouton.dataSource.a> list2 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) obj3).n == null) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next()).f61458a);
            }
            ArrayList arrayList5 = new ArrayList();
            for (in.swiggy.android.overlays.trackCrouton.dataSource.a aVar : list2) {
                String str2 = aVar.n;
                j jVar = str2 != null ? new j(aVar.f61458a, str2) : null;
                if (jVar != null) {
                    arrayList5.add(jVar);
                }
            }
            listBuilderB.add(new in.swiggy.android.overlays.network.b(str, arrayList4, arrayList5));
        }
        return z.a(listBuilderB);
    }

    @Override // in.swiggy.android.overlays.trackCrouton.store.b
    public final Object a(d dVar) {
        ListBuilder listBuilderH = h((List) this.f61547c.getValue());
        if (listBuilderH == null) {
            return Unit.f87273a;
        }
        Object objE = ((in.swiggy.android.overlays.impl.a) this.f61546a).e(new k(listBuilderH, new in.swiggy.android.overlays.network.i(CroutonSource.POLLING_API)), (ContinuationImpl) dVar);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }

    @Override // in.swiggy.android.overlays.trackCrouton.store.b
    public final kotlinx.coroutines.flow.g b() {
        return i.v(((in.swiggy.android.overlays.impl.a) this.f61546a).f61425c, new TrackCroutonStoreV4Impl$getTrackCrouton$1(this, null));
    }

    @Override // in.swiggy.android.overlays.trackCrouton.store.b
    public final kotlinx.coroutines.flow.g c() {
        return this.f61548d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    public final Object i(ContinuationImpl continuationImpl) {
        TrackCroutonStoreV4Impl$initLocalPolling$1 trackCroutonStoreV4Impl$initLocalPolling$1;
        ?? arrayList;
        if (continuationImpl instanceof TrackCroutonStoreV4Impl$initLocalPolling$1) {
            trackCroutonStoreV4Impl$initLocalPolling$1 = (TrackCroutonStoreV4Impl$initLocalPolling$1) continuationImpl;
            int i2 = trackCroutonStoreV4Impl$initLocalPolling$1.f61537c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackCroutonStoreV4Impl$initLocalPolling$1.f61537c = i2 - Integer.MIN_VALUE;
            } else {
                trackCroutonStoreV4Impl$initLocalPolling$1 = new TrackCroutonStoreV4Impl$initLocalPolling$1(this, continuationImpl);
            }
        } else {
            trackCroutonStoreV4Impl$initLocalPolling$1 = new TrackCroutonStoreV4Impl$initLocalPolling$1(this, continuationImpl);
        }
        Object obj = trackCroutonStoreV4Impl$initLocalPolling$1.f61536a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackCroutonStoreV4Impl$initLocalPolling$1.f61537c;
        if (i3 == 0) {
            l.b(obj);
            BusinessLine businessLine = BusinessLine.FOOD;
            businessLine.getClass();
            String string = this.b.f32078a.f16243a.getString("live_order_ids_list", null);
            if (string == null || string.length() == 0) {
                arrayList = EmptyList.f87280a;
            } else {
                List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
                arrayList = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{":"}, false, 0, 6, null);
                    String str = (String) listSplit$default2.get(0);
                    if (Intrinsics.e((String) listSplit$default2.get(1), businessLine.name())) {
                        arrayList.add(str);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return Boolean.FALSE;
            }
            k kVar = new k(z.c(new in.swiggy.android.overlays.network.b(arrayList)), new in.swiggy.android.overlays.network.i(CroutonSource.PERSISTENT_STORAGE));
            trackCroutonStoreV4Impl$initLocalPolling$1.f61537c = 1;
            if (((in.swiggy.android.overlays.impl.a) this.f61546a).e(kVar, trackCroutonStoreV4Impl$initLocalPolling$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Boolean.TRUE;
    }

    @Override // in.swiggy.android.overlays.trackCrouton.store.b
    public final void reset() {
        ((in.swiggy.android.overlays.impl.a) this.f61546a).b.k(null);
        this.f61549e = null;
        this.f61550f = true;
    }
}
