package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f54340a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.concurrent.futures.q f54341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f54342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f54343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f54344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f54345g;

    public e1(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f54340a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f54341c = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
        this.f54342d = new Object();
        this.f54343e = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[Catch: all -> 0x00be, TryCatch #0 {all -> 0x00be, blocks: (B:37:0x00b5, B:39:0x00bb, B:42:0x00c1), top: B:75:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: all -> 0x00be, TRY_LEAVE, TryCatch #0 {all -> 0x00be, blocks: (B:37:0x00b5, B:39:0x00bb, B:42:0x00c1), top: B:75:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[LOOP:0: B:48:0x00ea->B:50:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (kotlinx.coroutines.n.l(1000, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a8, code lost:
    
        if (kotlinx.coroutines.n.l(r5, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(e1 e1Var, long j2, ArrayList arrayList, ContinuationImpl continuationImpl) {
        ToolTipPageLevelHandler$collectCandidates$1 toolTipPageLevelHandler$collectCandidates$1;
        boolean zContains;
        boolean zContains2;
        List listE0;
        ArrayList arrayList2;
        Iterator it;
        ToolTipTargetData toolTipTargetDataM;
        d1 d1Var;
        e1Var.getClass();
        if (continuationImpl instanceof ToolTipPageLevelHandler$collectCandidates$1) {
            toolTipPageLevelHandler$collectCandidates$1 = (ToolTipPageLevelHandler$collectCandidates$1) continuationImpl;
            int i2 = toolTipPageLevelHandler$collectCandidates$1.f54307f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                toolTipPageLevelHandler$collectCandidates$1.f54307f = i2 - Integer.MIN_VALUE;
            } else {
                toolTipPageLevelHandler$collectCandidates$1 = new ToolTipPageLevelHandler$collectCandidates$1(e1Var, continuationImpl);
            }
        } else {
            toolTipPageLevelHandler$collectCandidates$1 = new ToolTipPageLevelHandler$collectCandidates$1(e1Var, continuationImpl);
        }
        Object obj = toolTipPageLevelHandler$collectCandidates$1.f54305d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = toolTipPageLevelHandler$collectCandidates$1.f54307f;
        d1 d1Var2 = null;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z = toolTipPageLevelHandler$collectCandidates$1.f54304c;
                boolean z2 = toolTipPageLevelHandler$collectCandidates$1.b;
                long j3 = toolTipPageLevelHandler$collectCandidates$1.f54303a;
                kotlin.l.b(obj);
                zContains2 = z;
                zContains = z2;
                j2 = j3;
                toolTipPageLevelHandler$collectCandidates$1.f54303a = j2;
                toolTipPageLevelHandler$collectCandidates$1.b = zContains;
                toolTipPageLevelHandler$collectCandidates$1.f54304c = zContains2;
                toolTipPageLevelHandler$collectCandidates$1.f54307f = 2;
            } else {
                if (i3 != 2 && i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = toolTipPageLevelHandler$collectCandidates$1.f54303a;
                kotlin.l.b(obj);
            }
            kotlinx.coroutines.n.n(toolTipPageLevelHandler$collectCandidates$1.getContext());
            synchronized (e1Var.f54342d) {
                try {
                    if (j2 != e1Var.f54345g) {
                        listE0 = EmptyList.f87280a;
                    } else {
                        Collection collectionValues = e1Var.f54343e.values();
                        collectionValues.getClass();
                        listE0 = CollectionsKt.E0(collectionValues);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (listE0.isEmpty()) {
                toolTipTargetDataM = null;
            } else {
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                List list = listE0;
                arrayList2 = new ArrayList(kotlin.collections.b0.q(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((d1) it.next()).f54328a);
                }
                toolTipTargetDataM = u.m(arrayList2, e1Var.f54340a, e1Var.b);
            }
            if (toolTipTargetDataM == null) {
                return Unit.f87273a;
            }
            synchronized (e1Var.f54342d) {
                if (j2 == e1Var.f54345g && (d1Var = (d1) e1Var.f54343e.get(new c1(toolTipTargetDataM.f57105a, toolTipTargetDataM.b))) != null) {
                    e1Var.f54343e.clear();
                    e1Var.f54344f = null;
                    d1Var2 = d1Var;
                }
            }
            if (d1Var2 != null) {
                d1Var2.f54329c.invoke(toolTipTargetDataM, d1Var2.b);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        zContains = arrayList.contains(ToolTipType.SRP_FILTER);
        zContains2 = arrayList.contains(ToolTipType.MENU_DYNAMIC_FILTER);
        if (zContains || zContains2) {
            if (zContains2) {
                String value = e1Var.b.getValue("android_filter_tooltip_delay_after_scroll");
                Long lS0 = StringsKt.s0(10, "5L");
                long jU = com.facebook.appevents.j.U(lS0 != null ? lS0.longValue() : 1100L, value);
                toolTipPageLevelHandler$collectCandidates$1.f54303a = j2;
                toolTipPageLevelHandler$collectCandidates$1.b = zContains;
                toolTipPageLevelHandler$collectCandidates$1.f54304c = zContains2;
                toolTipPageLevelHandler$collectCandidates$1.f54307f = 3;
            }
            kotlinx.coroutines.n.n(toolTipPageLevelHandler$collectCandidates$1.getContext());
            synchronized (e1Var.f54342d) {
                if (j2 != e1Var.f54345g) {
                    listE0 = EmptyList.f87280a;
                } else {
                    Collection collectionValues2 = e1Var.f54343e.values();
                    collectionValues2.getClass();
                    listE0 = CollectionsKt.E0(collectionValues2);
                }
                if (listE0.isEmpty()) {
                    toolTipTargetDataM = null;
                } else {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
                    List list2 = listE0;
                    arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((d1) it.next()).f54328a);
                    }
                    toolTipTargetDataM = u.m(arrayList2, e1Var.f54340a, e1Var.b);
                }
                if (toolTipTargetDataM == null) {
                    return Unit.f87273a;
                }
                synchronized (e1Var.f54342d) {
                    if (j2 == e1Var.f54345g) {
                        e1Var.f54343e.clear();
                        e1Var.f54344f = null;
                        d1Var2 = d1Var;
                    }
                    if (d1Var2 != null) {
                        d1Var2.f54329c.invoke(toolTipTargetDataM, d1Var2.b);
                    }
                    return Unit.f87273a;
                }
            }
        }
        toolTipPageLevelHandler$collectCandidates$1.f54303a = j2;
        toolTipPageLevelHandler$collectCandidates$1.b = zContains;
        toolTipPageLevelHandler$collectCandidates$1.f54304c = zContains2;
        toolTipPageLevelHandler$collectCandidates$1.f54307f = 1;
        if (kotlinx.coroutines.n.l(100L, toolTipPageLevelHandler$collectCandidates$1) != coroutineSingletons) {
            toolTipPageLevelHandler$collectCandidates$1.f54303a = j2;
            toolTipPageLevelHandler$collectCandidates$1.b = zContains;
            toolTipPageLevelHandler$collectCandidates$1.f54304c = zContains2;
            toolTipPageLevelHandler$collectCandidates$1.f54307f = 2;
        }
        return coroutineSingletons;
    }

    public final void b(ToolTipTargetData toolTipTargetData, in.swiggy.android.listingkit.interfaces.t tVar, Function2 function2) {
        tVar.getClass();
        synchronized (this.f54342d) {
            try {
                this.f54343e.put(new c1(toolTipTargetData.f57105a, toolTipTargetData.b), new d1(toolTipTargetData, tVar, function2));
                u1 u1Var = this.f54344f;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                long j2 = this.f54345g + 1;
                this.f54345g = j2;
                Collection collectionValues = this.f54343e.values();
                collectionValues.getClass();
                Collection collection = collectionValues;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(collection, 10));
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d1) it.next()).f54328a.f57105a);
                }
                this.f54344f = kotlinx.coroutines.n.w(this.f54341c, null, null, new ToolTipPageLevelHandler$addTooltipCandidate$1$1(this, j2, arrayList, null), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        u1 u1Var;
        synchronized (this.f54342d) {
            this.f54345g++;
            this.f54343e.clear();
            u1Var = this.f54344f;
            this.f54344f = null;
        }
        if (u1Var != null) {
            u1Var.e(null);
        }
    }
}
