package in.swiggy.android.screenshotcapture.internal.upload;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.screenshotcapture.kit.e0;
import in.swiggy.android.screenshotcapture.kit.f0;
import in.swiggy.android.screenshotcapture.kit.v;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadClient$upload$2", f = "ScreenshotUploadClient.kt", l = {72, 81, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/screenshotcapture/kit/f0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/screenshotcapture/kit/f0;"}, k = 3, mv = {2, 2, 0})
final class ScreenshotUploadClient$upload$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super f0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f63265a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f63266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f63267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.screenshotcapture.kit.l f63269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f63270g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadClient$upload$2(in.swiggy.android.screenshotcapture.kit.l lVar, p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63269f = lVar;
        this.f63270g = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotUploadClient$upload$2(this.f63269f, this.f63270g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotUploadClient$upload$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0147  */
    /* JADX WARN: Code duplicated, block: B:62:0x0181 A[LOOP:2: B:60:0x017b->B:62:0x0181, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d9 A[LOOP:4: B:72:0x01d3->B:74:0x01d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x021f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0229  */
    /* JADX WARN: Code duplicated, block: B:86:0x0248  */
    /* JADX WARN: Code duplicated, block: B:92:0x0270  */
    /* JADX WARN: Code duplicated, block: B:94:0x0286  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        List list;
        List list2;
        Map map;
        Object objK;
        List list3;
        List list4;
        i iVar;
        com.google.android.play.core.integrity.d dVar;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        ArrayList<in.swiggy.android.screenshotcapture.kit.k> arrayList2;
        ArrayList arrayList3;
        Object objA2;
        i iVar2;
        List list5;
        String downloadUrl;
        ArrayList arrayList4;
        Iterator it;
        long j2;
        com.google.android.play.core.integrity.d dVar2;
        int size;
        Object ref$IntRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63268e;
        in.swiggy.android.screenshotcapture.kit.l lVar = this.f63269f;
        boolean z = true;
        p pVar = this.f63270g;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ArrayList<in.swiggy.android.screenshotcapture.kit.k> arrayList5 = lVar.f63358d;
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (in.swiggy.android.screenshotcapture.kit.k kVar : arrayList5) {
                File file = new File(kVar.b);
                if (!file.canRead() || file.length() <= 0) {
                    arrayList6.add(kVar.f63349a);
                } else {
                    arrayList7.add(kVar);
                }
            }
            if (!arrayList6.isEmpty()) {
                pVar.f63310d.k(arrayList6.size(), "unreadable_file");
            }
            if (arrayList7.isEmpty()) {
                EmptyList emptyList = EmptyList.f87280a;
                return new e0(emptyList, emptyList, arrayList6);
            }
            this.f63265a = arrayList6;
            this.b = arrayList7;
            this.f63268e = 1;
            objA = p.a(pVar, arrayList7, this);
            list2 = arrayList6;
            list = arrayList7;
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            List list6 = this.b;
            List list7 = this.f63265a;
            kotlin.l.b(obj);
            list = list6;
            objA = obj;
            list2 = list7;
        } else {
            if (i2 == 2) {
                map = this.f63266c;
                List list8 = this.b;
                List list9 = this.f63265a;
                kotlin.l.b(obj);
                list3 = list8;
                objK = obj;
                list4 = list9;
                iVar = (i) objK;
                dVar = pVar.f63310d;
                ArrayList<String> arrayList8 = iVar.f63295d;
                arrayList = iVar.f63293a;
                linkedHashMap = new LinkedHashMap();
                for (String str : arrayList8) {
                    ref$IntRef = linkedHashMap.get(str);
                    if (ref$IntRef != null && !linkedHashMap.containsKey(str)) {
                        ref$IntRef = new Ref$IntRef();
                    }
                    boolean z2 = z;
                    Ref$IntRef ref$IntRef2 = (Ref$IntRef) ref$IntRef;
                    ref$IntRef2.f87427a++;
                    linkedHashMap.put(str, ref$IntRef2);
                    z = z2;
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    entry.getClass();
                    if (!(entry instanceof kotlin.jvm.internal.markers.a) && !(entry instanceof kotlin.jvm.internal.markers.d)) {
                        u.h0(entry, "kotlin.collections.MutableMap.MutableEntry");
                        throw null;
                    }
                    entry.setValue(Integer.valueOf(((Ref$IntRef) entry.getValue()).f87427a));
                }
                for (Map.Entry entry2 : u.k(linkedHashMap).entrySet()) {
                    dVar.k(((Number) entry2.getValue()).intValue(), (String) entry2.getKey());
                }
                kotlin.collections.f0.u(iVar.f63294c, list4);
                if (!arrayList.isEmpty()) {
                    arrayList4 = new ArrayList();
                    for (Object obj2 : list3) {
                        if (arrayList.contains(((in.swiggy.android.screenshotcapture.kit.k) obj2).f63349a)) {
                            arrayList4.add(obj2);
                        }
                    }
                    it = arrayList4.iterator();
                    j2 = 0;
                    while (it.hasNext()) {
                        j2 += ((in.swiggy.android.screenshotcapture.kit.k) it.next()).f63350c;
                    }
                    dVar2 = pVar.f63310d;
                    size = arrayList.size();
                    if (size > 0) {
                        dVar2.l("screenshot_upload", p0.g(new Pair("status", "success"), new Pair("total_bytes", Long.valueOf(j2)), new Pair("count", Integer.valueOf(size))));
                    }
                }
                if (arrayList.isEmpty()) {
                    return new e0(EmptyList.f87280a, iVar.b, list4);
                }
                this.f63265a = list4;
                this.b = null;
                this.f63266c = null;
                this.f63267d = iVar;
                this.f63268e = 3;
                ArrayList arrayList9 = lVar.f63358d;
                arrayList2 = new ArrayList();
                for (Object obj3 : arrayList9) {
                    if (arrayList.contains(((in.swiggy.android.screenshotcapture.kit.k) obj3).f63349a)) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                for (in.swiggy.android.screenshotcapture.kit.k kVar2 : arrayList2) {
                    downloadUrl = ((v) p0.d(map, kVar2.f63349a)).getDownloadUrl();
                    if (downloadUrl == null) {
                        downloadUrl = "";
                    }
                    arrayList3.add(new in.swiggy.android.screenshotcapture.internal.dataplatform.c(kVar2, downloadUrl));
                }
                objA2 = ((in.swiggy.android.screenshotcapture.internal.dataplatform.b) pVar.f63309c.get()).a(arrayList3, this);
                if (objA2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objA2 = Unit.f87273a;
                }
                if (objA2 != coroutineSingletons) {
                    iVar2 = iVar;
                    list5 = list4;
                }
                return coroutineSingletons;
            }
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iVar2 = this.f63267d;
            Map map2 = this.f63266c;
            List list10 = this.b;
            List list11 = this.f63265a;
            kotlin.l.b(obj);
            list5 = list11;
        }
        return new e0(iVar2.f63293a, iVar2.b, list5);
        map = (Map) objA;
        if (map == null) {
            pVar.f63310d.k(list.size(), "presigned_url_fetch_failed");
            return new in.swiggy.android.screenshotcapture.kit.d0();
        }
        this.f63265a = list2;
        this.b = list;
        this.f63266c = map;
        this.f63268e = 2;
        pVar.getClass();
        objK = kotlinx.coroutines.n.k(new ScreenshotUploadClient$uploadAllToS3$2(list, pVar, map, null), this);
        list4 = list2;
        list3 = list;
        if (objK != coroutineSingletons) {
            iVar = (i) objK;
            dVar = pVar.f63310d;
            ArrayList<String> arrayList10 = iVar.f63295d;
            arrayList = iVar.f63293a;
            linkedHashMap = new LinkedHashMap();
            while (r4.hasNext()) {
                ref$IntRef = linkedHashMap.get(str);
                if (ref$IntRef != null) {
                }
                boolean z3 = z;
                Ref$IntRef ref$IntRef3 = (Ref$IntRef) ref$IntRef;
                ref$IntRef3.f87427a++;
                linkedHashMap.put(str, ref$IntRef3);
                z = z3;
            }
            while (r4.hasNext()) {
                entry.getClass();
                if (!(entry instanceof kotlin.jvm.internal.markers.a)) {
                }
                entry.setValue(Integer.valueOf(((Ref$IntRef) entry.getValue()).f87427a));
            }
            while (r3.hasNext()) {
                dVar.k(((Number) entry2.getValue()).intValue(), (String) entry2.getKey());
            }
            kotlin.collections.f0.u(iVar.f63294c, list4);
            if (!arrayList.isEmpty()) {
                arrayList4 = new ArrayList();
                while (r4.hasNext()) {
                    if (arrayList.contains(((in.swiggy.android.screenshotcapture.kit.k) obj2).f63349a)) {
                        arrayList4.add(obj2);
                    }
                }
                it = arrayList4.iterator();
                j2 = 0;
                while (it.hasNext()) {
                    j2 += ((in.swiggy.android.screenshotcapture.kit.k) it.next()).f63350c;
                }
                dVar2 = pVar.f63310d;
                size = arrayList.size();
                if (size > 0) {
                    dVar2.l("screenshot_upload", p0.g(new Pair("status", "success"), new Pair("total_bytes", Long.valueOf(j2)), new Pair("count", Integer.valueOf(size))));
                }
            }
            if (arrayList.isEmpty()) {
                return new e0(EmptyList.f87280a, iVar.b, list4);
            }
            this.f63265a = list4;
            this.b = null;
            this.f63266c = null;
            this.f63267d = iVar;
            this.f63268e = 3;
            ArrayList arrayList11 = lVar.f63358d;
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                if (arrayList.contains(((in.swiggy.android.screenshotcapture.kit.k) obj3).f63349a)) {
                    arrayList2.add(obj3);
                }
            }
            arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            while (r4.hasNext()) {
                downloadUrl = ((v) p0.d(map, kVar2.f63349a)).getDownloadUrl();
                if (downloadUrl == null) {
                    downloadUrl = "";
                }
                arrayList3.add(new in.swiggy.android.screenshotcapture.internal.dataplatform.c(kVar2, downloadUrl));
            }
            objA2 = ((in.swiggy.android.screenshotcapture.internal.dataplatform.b) pVar.f63309c.get()).a(arrayList3, this);
            if (objA2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objA2 = Unit.f87273a;
            }
            if (objA2 != coroutineSingletons) {
                iVar2 = iVar;
                list5 = list4;
                return new e0(iVar2.f63293a, iVar2.b, list5);
            }
        }
        return coroutineSingletons;
    }
}
