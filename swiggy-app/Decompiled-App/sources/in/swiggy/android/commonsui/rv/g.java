package in.swiggy.android.commonsui.rv;

import android.content.Context;
import android.view.ViewGroup;
import androidx.concurrent.futures.q;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.y;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f32353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f32354f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f32350a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f32351c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f32352d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f32355g = n.a(o0.f88175a.plus(n.d()));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f32356h = new ConcurrentHashMap();

    public static final void a(g gVar, int i2, z zVar, BusinessLine businessLine, boolean z) {
        Object objPutIfAbsent;
        gVar.getClass();
        String strC = c(i2, businessLine, z);
        ConcurrentHashMap concurrentHashMap = gVar.f32350a;
        Object concurrentLinkedQueue = concurrentHashMap.get(strC);
        if (concurrentLinkedQueue == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strC, (concurrentLinkedQueue = new ConcurrentLinkedQueue()))) != null) {
            concurrentLinkedQueue = objPutIfAbsent;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) concurrentLinkedQueue;
        if (concurrentLinkedQueue2.size() < 20) {
            concurrentLinkedQueue2.offer(zVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e2 -> B:28:0x00e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ed -> B:30:0x00f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(in.swiggy.android.commonsui.rv.g r20, int r21, int r22, in.swiggy.android.commonsui.inflater.c r23, android.view.ViewGroup r24, in.swiggy.android.commons.utils.imageutil.BusinessLine r25, boolean r26, kotlin.coroutines.jvm.internal.ContinuationImpl r27) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.commonsui.rv.g.b(in.swiggy.android.commonsui.rv.g, int, int, in.swiggy.android.commonsui.inflater.c, android.view.ViewGroup, in.swiggy.android.commons.utils.imageutil.BusinessLine, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static String c(int i2, BusinessLine businessLine, boolean z) {
        String strName;
        if (businessLine == null || (strName = businessLine.name()) == null) {
            strName = "default";
        }
        return i2 + "_" + strName + "_" + (z ? "dark" : "light");
    }

    public static void e(g gVar, Map map, ViewGroup viewGroup, BusinessLine businessLine) {
        in.swiggy.android.clusterwidget.themedrop.a aVar = new in.swiggy.android.clusterwidget.themedrop.a(22);
        gVar.getClass();
        map.getClass();
        viewGroup.getClass();
        n.w(gVar.f32355g, null, null, new ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2(map, gVar, viewGroup, businessLine, aVar, null), 3);
    }

    public final Pair d(Context context, BusinessLine businessLine) {
        String strName;
        String strName2;
        int iIntValue;
        int iIntValue2;
        in.swiggy.android.commonsui.inflater.c cVar;
        if (businessLine == null || (strName = businessLine.name()) == null) {
            strName = "default";
        }
        String strConcat = "light_".concat(strName);
        if (businessLine == null || (strName2 = businessLine.name()) == null) {
            strName2 = "default";
        }
        String strConcat2 = "dark_".concat(strName2);
        ConcurrentHashMap concurrentHashMap = this.f32352d;
        Object obj = concurrentHashMap.get(strConcat);
        int i2 = -1;
        if (obj == null) {
            synchronized (this) {
                Integer num = this.f32353e;
                if (businessLine != BusinessLine.Dineout || num == null) {
                    int i3 = businessLine == null ? -1 : y.f32693a[businessLine.ordinal()];
                    if (i3 == 1) {
                        iIntValue2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                    } else if (i3 == 2) {
                        iIntValue2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_GiftingLight;
                    } else if (i3 != 3) {
                        iIntValue2 = i3 != 4 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                    } else {
                        iIntValue2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                } else {
                    iIntValue2 = num.intValue();
                }
                cVar = new in.swiggy.android.commonsui.inflater.c(new androidx.appcompat.view.d(context, iIntValue2));
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strConcat, cVar);
            obj = objPutIfAbsent == null ? cVar : objPutIfAbsent;
        }
        in.swiggy.android.commonsui.inflater.c cVar2 = (in.swiggy.android.commonsui.inflater.c) obj;
        ConcurrentHashMap concurrentHashMap2 = this.f32352d;
        Object cVar3 = concurrentHashMap2.get(strConcat2);
        if (cVar3 == null) {
            synchronized (this) {
                Integer num2 = this.f32354f;
                if (businessLine != BusinessLine.Dineout || num2 == null) {
                    if (businessLine != null) {
                        i2 = y.f32693a[businessLine.ordinal()];
                    }
                    if (i2 != 1) {
                        iIntValue = i2 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        iIntValue = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Dark;
                    }
                } else {
                    iIntValue = num2.intValue();
                }
                cVar3 = new in.swiggy.android.commonsui.inflater.c(new androidx.appcompat.view.d(context, iIntValue));
            }
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(strConcat2, cVar3);
            if (objPutIfAbsent2 != null) {
                cVar3 = objPutIfAbsent2;
            }
        }
        return new Pair(cVar2, (in.swiggy.android.commonsui.inflater.c) cVar3);
    }
}
