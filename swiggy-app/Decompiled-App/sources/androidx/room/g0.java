package androidx.room;

import androidx.compose.foundation.text.v0;
import androidx.compose.runtime.t0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f11804l = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f11805a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f11808e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f11810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t0 f11811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f11812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f11813j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function0 f11814k = new defpackage.h(23);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f11809f = new LinkedHashMap();

    public g0(u uVar, HashMap map, HashMap map2, String[] strArr, boolean z, Function1 function1) {
        String lowerCase;
        this.f11805a = uVar;
        this.b = map;
        this.f11806c = map2;
        this.f11807d = z;
        this.f11808e = function1;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f11809f.put(lowerCase2, Integer.valueOf(i2));
            String str2 = (String) this.b.get(strArr[i2]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i2] = lowerCase2;
        }
        this.f11810g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f11809f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = this.f11809f;
                linkedHashMap.put(lowerCase4, p0.d(linkedHashMap, lowerCase3));
            }
        }
        this.f11811h = new t0(this.f11810g.length);
        this.f11812i = new l(this.f11810g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(g0 g0Var, n nVar, ContinuationImpl continuationImpl) {
        TriggerBasedInvalidationTracker$checkInvalidatedTables$1 triggerBasedInvalidationTracker$checkInvalidatedTables$1;
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$checkInvalidatedTables$1) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1 = (TriggerBasedInvalidationTracker$checkInvalidatedTables$1) continuationImpl;
            int i2 = triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11625d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11625d = i2 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$checkInvalidatedTables$1 = new TriggerBasedInvalidationTracker$checkInvalidatedTables$1(g0Var, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1 = new TriggerBasedInvalidationTracker$checkInvalidatedTables$1(g0Var, continuationImpl);
        }
        Object objB = triggerBasedInvalidationTracker$checkInvalidatedTables$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11625d;
        if (i3 == 0) {
            kotlin.l.b(objB);
            v0 v0Var = new v0(20);
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11623a = nVar;
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11625d = 1;
            objB = nVar.b("SELECT * FROM room_table_modification_log WHERE invalidated = 1", v0Var, triggerBasedInvalidationTracker$checkInvalidatedTables$1);
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11623a;
            kotlin.l.b(objB);
            return set;
        }
        nVar = (n) triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11623a;
        kotlin.l.b(objB);
        Set set2 = (Set) objB;
        if (!set2.isEmpty()) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11623a = set2;
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.f11625d = 2;
            if (com.facebook.appevents.c.r(nVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", triggerBasedInvalidationTracker$checkInvalidatedTables$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008c A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:35:0x0081, B:37:0x008c, B:50:0x00c7, B:40:0x009b, B:41:0x009f, B:43:0x00ac, B:45:0x00b6, B:47:0x00bc, B:46:0x00ba, B:48:0x00c1, B:20:0x0047, B:22:0x004f, B:27:0x005b, B:29:0x0069, B:32:0x006f), top: B:59:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:35:0x0081, B:37:0x008c, B:50:0x00c7, B:40:0x009b, B:41:0x009f, B:43:0x00ac, B:45:0x00b6, B:47:0x00bc, B:46:0x00ba, B:48:0x00c1, B:20:0x0047, B:22:0x004f, B:27:0x005b, B:29:0x0069, B:32:0x006f), top: B:59:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:35:0x0081, B:37:0x008c, B:50:0x00c7, B:40:0x009b, B:41:0x009f, B:43:0x00ac, B:45:0x00b6, B:47:0x00bc, B:46:0x00ba, B:48:0x00c1, B:20:0x0047, B:22:0x004f, B:27:0x005b, B:29:0x0069, B:32:0x006f), top: B:59:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:35:0x0081, B:37:0x008c, B:50:0x00c7, B:40:0x009b, B:41:0x009f, B:43:0x00ac, B:45:0x00b6, B:47:0x00bc, B:46:0x00ba, B:48:0x00c1, B:20:0x0047, B:22:0x004f, B:27:0x005b, B:29:0x0069, B:32:0x006f), top: B:59:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:35:0x0081, B:37:0x008c, B:50:0x00c7, B:40:0x009b, B:41:0x009f, B:43:0x00ac, B:45:0x00b6, B:47:0x00bc, B:46:0x00ba, B:48:0x00c1, B:20:0x0047, B:22:0x004f, B:27:0x005b, B:29:0x0069, B:32:0x006f), top: B:59:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object b(g0 g0Var, ContinuationImpl continuationImpl) throws Throwable {
        TriggerBasedInvalidationTracker$notifyInvalidation$1 triggerBasedInvalidationTracker$notifyInvalidation$1;
        com.facebook.applinks.c cVar;
        Throwable th;
        com.facebook.applinks.c cVar2;
        Object objW;
        Set set;
        l lVar;
        q0 q0Var;
        Object value;
        int[] iArr;
        int length;
        int[] iArr2;
        int i2;
        int i3;
        u uVar = g0Var.f11805a;
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$notifyInvalidation$1) {
            triggerBasedInvalidationTracker$notifyInvalidation$1 = (TriggerBasedInvalidationTracker$notifyInvalidation$1) continuationImpl;
            int i4 = triggerBasedInvalidationTracker$notifyInvalidation$1.f11638e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$notifyInvalidation$1.f11638e = i4 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$notifyInvalidation$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$1(g0Var, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$notifyInvalidation$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$1(g0Var, continuationImpl);
        }
        Object obj = triggerBasedInvalidationTracker$notifyInvalidation$1.f11636c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = triggerBasedInvalidationTracker$notifyInvalidation$1.f11638e;
        if (i5 != 0) {
            if (i5 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar2 = triggerBasedInvalidationTracker$notifyInvalidation$1.b;
            g0 g0Var2 = triggerBasedInvalidationTracker$notifyInvalidation$1.f11635a;
            try {
                kotlin.l.b(obj);
                cVar = cVar2;
                g0Var = g0Var2;
                objW = obj;
                set = (Set) objW;
                if (!set.isEmpty()) {
                    lVar = g0Var.f11812i;
                    lVar.getClass();
                    set.getClass();
                    if (set.isEmpty()) {
                        q0Var = (q0) lVar.f11826a;
                        do {
                            value = q0Var.getValue();
                            iArr = (int[]) value;
                            length = iArr.length;
                            iArr2 = new int[length];
                            for (i2 = 0; i2 < length; i2++) {
                                if (set.contains(Integer.valueOf(i2))) {
                                    i3 = iArr[i2] + 1;
                                } else {
                                    i3 = iArr[i2];
                                }
                                iArr2[i2] = i3;
                            }
                        } while (!q0Var.j(value, iArr2));
                    }
                    ((InvalidationTracker$implementation$1) g0Var.f11808e).invoke(set);
                }
                cVar.l();
                return set;
            } catch (Throwable th2) {
                th = th2;
                cVar2.l();
                throw th;
            }
        }
        kotlin.l.b(obj);
        cVar = uVar.f11862g;
        if (!cVar.b()) {
            return EmptySet.f87282a;
        }
        try {
            if (!g0Var.f11813j.compareAndSet(true, false)) {
                EmptySet emptySet = EmptySet.f87282a;
                cVar.l();
                return emptySet;
            }
            if (!((Boolean) g0Var.f11814k.invoke()).booleanValue()) {
                EmptySet emptySet2 = EmptySet.f87282a;
                cVar.l();
                return emptySet2;
            }
            TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1(g0Var, null);
            triggerBasedInvalidationTracker$notifyInvalidation$1.f11635a = g0Var;
            triggerBasedInvalidationTracker$notifyInvalidation$1.b = cVar;
            triggerBasedInvalidationTracker$notifyInvalidation$1.f11638e = 1;
            objW = uVar.w(false, triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1, triggerBasedInvalidationTracker$notifyInvalidation$1);
            if (objW == coroutineSingletons) {
                return coroutineSingletons;
            }
            set = (Set) objW;
            if (!set.isEmpty()) {
                lVar = g0Var.f11812i;
                lVar.getClass();
                set.getClass();
                if (set.isEmpty()) {
                    q0Var = (q0) lVar.f11826a;
                    do {
                        value = q0Var.getValue();
                        iArr = (int[]) value;
                        length = iArr.length;
                        iArr2 = new int[length];
                        while (i2 < length) {
                            if (set.contains(Integer.valueOf(i2))) {
                                i3 = iArr[i2] + 1;
                            } else {
                                i3 = iArr[i2];
                            }
                            iArr2[i2] = i3;
                        }
                    } while (!q0Var.j(value, iArr2));
                }
                ((InvalidationTracker$implementation$1) g0Var.f11808e).invoke(set);
            }
            cVar.l();
            return set;
        } catch (Throwable th3) {
            th = th3;
            cVar2 = cVar;
            cVar2.l();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    /* JADX WARN: Code duplicated, block: B:23:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        if (com.facebook.appevents.c.r(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00df, code lost:
    
        if (com.facebook.appevents.c.r(r10, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e1, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00df -> B:28:0x00e2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(g0 g0Var, d0 d0Var, int i2, ContinuationImpl continuationImpl) {
        TriggerBasedInvalidationTracker$startTrackingTable$1 triggerBasedInvalidationTracker$startTrackingTable$1;
        String[] strArr;
        g0 g0Var2;
        int i3;
        n nVar;
        int i4;
        String str;
        String str2;
        boolean z;
        g0 g0Var3 = g0Var;
        n nVar2 = d0Var;
        int i5 = i2;
        g0Var3.getClass();
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$startTrackingTable$1) {
            triggerBasedInvalidationTracker$startTrackingTable$1 = (TriggerBasedInvalidationTracker$startTrackingTable$1) continuationImpl;
            int i6 = triggerBasedInvalidationTracker$startTrackingTable$1.f11653j;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$startTrackingTable$1.f11653j = i6 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$startTrackingTable$1 = new TriggerBasedInvalidationTracker$startTrackingTable$1(g0Var3, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$startTrackingTable$1 = new TriggerBasedInvalidationTracker$startTrackingTable$1(g0Var3, continuationImpl);
        }
        Object obj = triggerBasedInvalidationTracker$startTrackingTable$1.f11651h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = triggerBasedInvalidationTracker$startTrackingTable$1.f11653j;
        boolean z2 = true;
        if (i7 != 0) {
            if (i7 == 1) {
                int i8 = triggerBasedInvalidationTracker$startTrackingTable$1.f11648e;
                nVar2 = triggerBasedInvalidationTracker$startTrackingTable$1.b;
                g0 g0Var4 = triggerBasedInvalidationTracker$startTrackingTable$1.f11645a;
                kotlin.l.b(obj);
                i5 = i8;
                g0Var3 = g0Var4;
            } else {
                if (i7 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = triggerBasedInvalidationTracker$startTrackingTable$1.f11650g;
                i4 = triggerBasedInvalidationTracker$startTrackingTable$1.f11649f;
                i5 = triggerBasedInvalidationTracker$startTrackingTable$1.f11648e;
                strArr = triggerBasedInvalidationTracker$startTrackingTable$1.f11647d;
                str = triggerBasedInvalidationTracker$startTrackingTable$1.f11646c;
                nVar = triggerBasedInvalidationTracker$startTrackingTable$1.b;
                g0Var2 = triggerBasedInvalidationTracker$startTrackingTable$1.f11645a;
                kotlin.l.b(obj);
                z = true;
            }
            i4++;
            z2 = z;
            if (i4 < i3) {
                return Unit.f87273a;
            }
            String str3 = strArr[i4];
            if (g0Var2.f11807d) {
                str2 = "TEMP";
            } else {
                str2 = "";
            }
            z = z2;
            StringBuilder sbW = defpackage.w.w("CREATE ", str2, " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str3, "` AFTER ");
            androidx.compose.ui.unit.a.z(sbW, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            String strR = androidx.camera.camera2.internal.l.r(sbW, i5, " AND invalidated = 0; END");
            triggerBasedInvalidationTracker$startTrackingTable$1.f11645a = g0Var2;
            triggerBasedInvalidationTracker$startTrackingTable$1.b = nVar;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11646c = str;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11647d = strArr;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11648e = i5;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11649f = i4;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11650g = i3;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11653j = 2;
        } else {
            kotlin.l.b(obj);
            String str4 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i5 + ", 0)";
            triggerBasedInvalidationTracker$startTrackingTable$1.f11645a = g0Var3;
            triggerBasedInvalidationTracker$startTrackingTable$1.b = nVar2;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11648e = i5;
            triggerBasedInvalidationTracker$startTrackingTable$1.f11653j = 1;
        }
        String str5 = g0Var3.f11810g[i5];
        strArr = f11804l;
        g0Var2 = g0Var3;
        i3 = 3;
        nVar = nVar2;
        i4 = 0;
        str = str5;
        if (i4 < i3) {
            return Unit.f87273a;
        }
        String str6 = strArr[i4];
        if (g0Var2.f11807d) {
            str2 = "TEMP";
        } else {
            str2 = "";
        }
        z = z2;
        StringBuilder sbW2 = defpackage.w.w("CREATE ", str2, " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str6, "` AFTER ");
        androidx.compose.ui.unit.a.z(sbW2, str6, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
        String strR2 = androidx.camera.camera2.internal.l.r(sbW2, i5, " AND invalidated = 0; END");
        triggerBasedInvalidationTracker$startTrackingTable$1.f11645a = g0Var2;
        triggerBasedInvalidationTracker$startTrackingTable$1.b = nVar;
        triggerBasedInvalidationTracker$startTrackingTable$1.f11646c = str;
        triggerBasedInvalidationTracker$startTrackingTable$1.f11647d = strArr;
        triggerBasedInvalidationTracker$startTrackingTable$1.f11648e = i5;
        triggerBasedInvalidationTracker$startTrackingTable$1.f11649f = i4;
        triggerBasedInvalidationTracker$startTrackingTable$1.f11650g = i3;
        triggerBasedInvalidationTracker$startTrackingTable$1.f11653j = 2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0082 -> B:19:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(androidx.room.g0 r8, androidx.room.d0 r9, int r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1) r0
            int r1 = r0.f11660h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f11660h = r1
            goto L1b
        L16:
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f11658f
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f11660h
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L36
            int r8 = r0.f11657e
            int r9 = r0.f11656d
            java.lang.String[] r10 = r0.f11655c
            java.lang.String r2 = r0.b
            androidx.room.n r4 = r0.f11654a
            kotlin.l.b(r11)
            r11 = r10
            r10 = r4
            goto L85
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L3d:
            kotlin.l.b(r11)
            java.lang.String[] r8 = r8.f11810g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.g0.f11804l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L4f:
            if (r9 >= r8) goto L87
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = defpackage.w.e(r6, r5, r4)
            r0.f11654a = r10
            r0.b = r2
            r0.f11655c = r11
            r0.f11656d = r9
            r0.f11657e = r8
            r0.f11660h = r3
            java.lang.Object r4 = com.facebook.appevents.c.r(r10, r4, r0)
            if (r4 != r1) goto L85
            return r1
        L85:
            int r9 = r9 + r3
            goto L4f
        L87:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.g0.d(androidx.room.g0, androidx.room.d0, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void e(Function0 function0, Function0 function1) {
        function0.getClass();
        function1.getClass();
        if (this.f11813j.compareAndSet(false, true)) {
            function0.invoke();
            kotlinx.coroutines.n.w(this.f11805a.i(), new kotlinx.coroutines.c0("Room Invalidation Tracker Refresh"), null, new TriggerBasedInvalidationTracker$refreshInvalidationAsync$3(this, function1, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ContinuationImpl continuationImpl) throws Throwable {
        TriggerBasedInvalidationTracker$syncTriggers$1 triggerBasedInvalidationTracker$syncTriggers$1;
        com.facebook.applinks.c cVar;
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$syncTriggers$1) {
            triggerBasedInvalidationTracker$syncTriggers$1 = (TriggerBasedInvalidationTracker$syncTriggers$1) continuationImpl;
            int i2 = triggerBasedInvalidationTracker$syncTriggers$1.f11663d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$syncTriggers$1.f11663d = i2 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, continuationImpl);
        }
        Object obj = triggerBasedInvalidationTracker$syncTriggers$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = triggerBasedInvalidationTracker$syncTriggers$1.f11663d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            u uVar = this.f11805a;
            com.facebook.applinks.c cVar2 = uVar.f11862g;
            if (cVar2.b()) {
                try {
                    TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this, null);
                    triggerBasedInvalidationTracker$syncTriggers$1.f11661a = cVar2;
                    triggerBasedInvalidationTracker$syncTriggers$1.f11663d = 1;
                    if (uVar.w(false, triggerBasedInvalidationTracker$syncTriggers$2$1, triggerBasedInvalidationTracker$syncTriggers$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    cVar = cVar2;
                    cVar.l();
                } catch (Throwable th) {
                    th = th;
                    cVar = cVar2;
                    cVar.l();
                    throw th;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = triggerBasedInvalidationTracker$syncTriggers$1.f11661a;
            try {
                kotlin.l.b(obj);
                cVar.l();
            } catch (Throwable th2) {
                th = th2;
                cVar.l();
                throw th;
            }
        }
        return Unit.f87273a;
    }

    public final Pair g(String[] strArr) {
        strArr.getClass();
        SetBuilder setBuilder = new SetBuilder();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) this.f11806c.get(lowerCase);
            if (set != null) {
                setBuilder.addAll(set);
            } else {
                setBuilder.add(str);
            }
        }
        String[] strArr2 = (String[]) x0.a(setBuilder).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr2[i2];
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) this.f11809f.get(lowerCase2);
            if (num == null) {
                com.google.gson.internal.c.t("There is no table with name ".concat(str2));
                return null;
            }
            iArr[i2] = num.intValue();
        }
        return new Pair(strArr2, iArr);
    }
}
