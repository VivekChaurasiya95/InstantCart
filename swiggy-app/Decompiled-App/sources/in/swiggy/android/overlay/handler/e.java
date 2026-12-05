package in.swiggy.android.overlay.handler;

import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.overlay.data.UpdateOverlaysStateAction;
import in.swiggy.android.overlay.data.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f61326j = q.a(e.class).f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f61327a = l.a(Integer.MAX_VALUE, 6, null);
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f61328c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f61329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f61333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f61334i;

    public e() {
        h1 h1VarD = f.d();
        androidx.concurrent.futures.q qVarA = n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(f.b().getDefault()));
        h1 h1VarD2 = f.d();
        androidx.concurrent.futures.q qVarA2 = n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(f.b().w2()));
        this.f61329d = l.a(Integer.MAX_VALUE, 6, null);
        this.f61331f = -1;
        this.f61332g = -1;
        this.f61333h = true;
        this.f61334i = l.a(0, 7, null);
        n.w(qVarA, null, null, new OverlayUseCaseHandler$handleOverlayIntent$1(this, null), 3);
        n.w(qVarA2, null, null, new OverlayUseCaseHandler$handleOverlayIntent$2(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:111:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x010b  */
    /* JADX WARN: Code duplicated, block: B:42:0x012e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0150  */
    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:51:0x0168  */
    /* JADX WARN: Code duplicated, block: B:53:0x0172  */
    /* JADX WARN: Code duplicated, block: B:55:0x0178  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x029d -> B:104:0x029e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x02f1 -> B:107:0x02f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0240 -> B:87:0x0241). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(in.swiggy.android.overlay.handler.e r19, in.swiggy.android.overlay.data.c r20, kotlin.coroutines.d r21) {
        /*
            Method dump skipped, instruction units count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.overlay.handler.e.a(in.swiggy.android.overlay.handler.e, in.swiggy.android.overlay.data.c, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:26:0x008f->B:51:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x006b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0089 -> B:26:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x006b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(in.swiggy.android.overlay.handler.e r17, kotlin.coroutines.d r18) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.overlay.handler.e.b(in.swiggy.android.overlay.handler.e, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c A[LOOP:0: B:49:0x0151->B:57:0x018c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x017c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [in.swiggy.android.overlay.handler.e] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0127 -> B:78:0x0201). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0129 -> B:46:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01ca -> B:76:0x01f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01f2 -> B:76:0x01f5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(in.swiggy.android.overlay.handler.e r19, in.swiggy.android.overlay.data.g r20, kotlin.coroutines.d r21) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.overlay.handler.e.c(in.swiggy.android.overlay.handler.e, in.swiggy.android.overlay.data.g, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0168, code lost:
    
        if (r18.f61329d.n(r1, r3) == r4) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(in.swiggy.android.overlay.data.e eVar, kotlin.coroutines.d dVar) {
        OverlayUseCaseHandler$initFetchOverlay$1 overlayUseCaseHandler$initFetchOverlay$1;
        List list;
        List list2;
        in.swiggy.android.overlay.data.b bVar;
        in.swiggy.android.overlay.data.e eVar2 = eVar;
        if (dVar instanceof OverlayUseCaseHandler$initFetchOverlay$1) {
            overlayUseCaseHandler$initFetchOverlay$1 = (OverlayUseCaseHandler$initFetchOverlay$1) dVar;
            int i2 = overlayUseCaseHandler$initFetchOverlay$1.f61286e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                overlayUseCaseHandler$initFetchOverlay$1.f61286e = i2 - Integer.MIN_VALUE;
            } else {
                overlayUseCaseHandler$initFetchOverlay$1 = new OverlayUseCaseHandler$initFetchOverlay$1(this, dVar);
            }
        } else {
            overlayUseCaseHandler$initFetchOverlay$1 = new OverlayUseCaseHandler$initFetchOverlay$1(this, dVar);
        }
        Object obj = overlayUseCaseHandler$initFetchOverlay$1.f61284c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = overlayUseCaseHandler$initFetchOverlay$1.f61286e;
        if (i3 != 0) {
            if (i3 == 1) {
                List list3 = overlayUseCaseHandler$initFetchOverlay$1.b;
                in.swiggy.android.overlay.data.e eVar3 = overlayUseCaseHandler$initFetchOverlay$1.f61283a;
                kotlin.l.b(obj);
                list = list3;
                eVar2 = eVar3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list4 = overlayUseCaseHandler$initFetchOverlay$1.b;
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (!this.f61330e) {
            return Unit.f87273a;
        }
        int iA = eVar2.a();
        Integer numValueOf = Integer.valueOf(iA);
        HashMap map = this.b;
        TreeMap treeMap = (TreeMap) map.get(numValueOf);
        Integer num = (treeMap == null || treeMap.isEmpty()) ? null : (Integer) treeMap.firstKey();
        list = null;
        while (list == null && num != null) {
            TreeMap treeMap2 = (TreeMap) map.get(Integer.valueOf(iA));
            if (treeMap2 != null && (list2 = (List) treeMap2.get(num)) != null) {
                if (list2.isEmpty()) {
                    TreeMap treeMap3 = (TreeMap) map.get(Integer.valueOf(iA));
                    if (treeMap3 != null) {
                    }
                } else {
                    list = list2;
                }
            }
        }
        String str = "Fetch-" + Thread.currentThread().getName() + "--" + list;
        String str2 = f61326j;
        w.e(str2, str);
        w.e(str2, "Fetch-All-" + Thread.currentThread().getName() + "--" + map);
        String strC = m.t().c(new in.swiggy.android.overlay.data.a("Fetch", System.currentTimeMillis(), z.c(Integer.valueOf(eVar2.a())), null));
        strC.getClass();
        this.f61328c.add(strC);
        com.google.android.gms.dynamite.f.B0(this, "Fetch-All", map, System.currentTimeMillis());
        overlayUseCaseHandler$initFetchOverlay$1.f61283a = eVar2;
        overlayUseCaseHandler$initFetchOverlay$1.b = list;
        overlayUseCaseHandler$initFetchOverlay$1.f61286e = 1;
        if (e(eVar2, list, overlayUseCaseHandler$initFetchOverlay$1) != obj2) {
        }
        return obj2;
        this.f61331f = eVar2.a();
        this.f61332g = (list == null || (bVar = (in.swiggy.android.overlay.data.b) CollectionsKt.firstOrNull(list)) == null) ? -1 : bVar.c();
        if (list != null) {
            List list5 = list;
            if (!list5.isEmpty()) {
                i iVar = new i(UpdateOverlaysStateAction.ADD, new ArrayList(list5));
                overlayUseCaseHandler$initFetchOverlay$1.f61283a = null;
                overlayUseCaseHandler$initFetchOverlay$1.b = null;
                overlayUseCaseHandler$initFetchOverlay$1.f61286e = 2;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(in.swiggy.android.overlay.data.e eVar, List list, ContinuationImpl continuationImpl) {
        OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1 overlayUseCaseHandler$initHandlePreviousScreenOverlays$1;
        int iA;
        Integer num;
        Iterator it;
        int i2;
        in.swiggy.android.overlay.data.b bVar;
        if (continuationImpl instanceof OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1) {
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1 = (OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1) continuationImpl;
            int i3 = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61292g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61292g = i3 - Integer.MIN_VALUE;
            } else {
                overlayUseCaseHandler$initHandlePreviousScreenOverlays$1 = new OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1(this, continuationImpl);
            }
        } else {
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1 = new OverlayUseCaseHandler$initHandlePreviousScreenOverlays$1(this, continuationImpl);
        }
        Object obj = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61290e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61292g;
        if (i4 == 0) {
            kotlin.l.b(obj);
            int i5 = this.f61331f;
            if (eVar.a() == i5) {
                return Unit.f87273a;
            }
            iA = eVar.a();
            Integer num2 = (list == null || (bVar = (in.swiggy.android.overlay.data.b) CollectionsKt.firstOrNull(list)) == null) ? null : new Integer(bVar.c());
            TreeMap treeMap = (TreeMap) this.b.get(new Integer(i5));
            num = num2;
            it = treeMap != null ? treeMap.entrySet().iterator() : null;
            i2 = i5;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iA = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61289d;
            i2 = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61288c;
            it = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.b;
            num = overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61287a;
            kotlin.l.b(obj);
        }
        while (it != null && it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            for (in.swiggy.android.overlay.data.b bVar2 : (List) ((Map.Entry) it.next()).getValue()) {
                int iC = bVar2.c();
                if (num == null || iC != num.intValue() || !bVar2.d().contains(new Integer(iA))) {
                    arrayList.add(bVar2);
                }
            }
            i iVar = new i(UpdateOverlaysStateAction.REMOVE, arrayList);
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61287a = num;
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.b = it;
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61288c = i2;
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61289d = iA;
            overlayUseCaseHandler$initHandlePreviousScreenOverlays$1.f61292g = 1;
            if (this.f61329d.n(iVar, overlayUseCaseHandler$initHandlePreviousScreenOverlays$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Integer num, int i2, ContinuationImpl continuationImpl) {
        OverlayUseCaseHandler$removeLowerOverlaysIfExists$1 overlayUseCaseHandler$removeLowerOverlaysIfExists$1;
        List list;
        Iterator it;
        if (continuationImpl instanceof OverlayUseCaseHandler$removeLowerOverlaysIfExists$1) {
            overlayUseCaseHandler$removeLowerOverlaysIfExists$1 = (OverlayUseCaseHandler$removeLowerOverlaysIfExists$1) continuationImpl;
            int i3 = overlayUseCaseHandler$removeLowerOverlaysIfExists$1.f61312c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                overlayUseCaseHandler$removeLowerOverlaysIfExists$1.f61312c = i3 - Integer.MIN_VALUE;
            } else {
                overlayUseCaseHandler$removeLowerOverlaysIfExists$1 = new OverlayUseCaseHandler$removeLowerOverlaysIfExists$1(this, continuationImpl);
            }
        } else {
            overlayUseCaseHandler$removeLowerOverlaysIfExists$1 = new OverlayUseCaseHandler$removeLowerOverlaysIfExists$1(this, continuationImpl);
        }
        Object obj = overlayUseCaseHandler$removeLowerOverlaysIfExists$1.f61311a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = overlayUseCaseHandler$removeLowerOverlaysIfExists$1.f61312c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            if (num == null) {
                return Boolean.FALSE;
            }
            int i5 = this.f61332g;
            int i6 = this.f61331f;
            if (i6 != i2 || i5 == -1) {
                return Boolean.FALSE;
            }
            ArrayList arrayList = new ArrayList();
            if (num.intValue() >= i5) {
                return Boolean.FALSE;
            }
            TreeMap treeMap = (TreeMap) this.b.get(new Integer(i6));
            if (treeMap == null || (list = (List) treeMap.get(new Integer(i5))) == null || (it = list.iterator()) == null) {
                return Boolean.FALSE;
            }
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            i iVar = new i(UpdateOverlaysStateAction.REMOVE, arrayList);
            overlayUseCaseHandler$removeLowerOverlaysIfExists$1.f61312c = 1;
            if (this.f61329d.n(iVar, overlayUseCaseHandler$removeLowerOverlaysIfExists$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Boolean.TRUE;
    }
}
