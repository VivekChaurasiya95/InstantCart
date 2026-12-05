package in.swiggy.android.screenshotcapture.internal.upload;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadClient$uploadAllToS3$2", f = "ScreenshotUploadClient.kt", l = {167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/screenshotcapture/internal/upload/i;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/screenshotcapture/internal/upload/i;"}, k = 3, mv = {2, 2, 0})
final class ScreenshotUploadClient$uploadAllToS3$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63271a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f63272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f63273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f63274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadClient$uploadAllToS3$2(List list, p pVar, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63272c = list;
        this.f63273d = pVar;
        this.f63274e = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScreenshotUploadClient$uploadAllToS3$2 screenshotUploadClient$uploadAllToS3$2 = new ScreenshotUploadClient$uploadAllToS3$2(this.f63272c, this.f63273d, this.f63274e, dVar);
        screenshotUploadClient$uploadAllToS3$2.b = obj;
        return screenshotUploadClient$uploadAllToS3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotUploadClient$uploadAllToS3$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? arrayList;
        ArrayList arrayList2;
        Iterator it;
        f fVar;
        String str;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63271a;
        List list = this.f63272c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                List<in.swiggy.android.screenshotcapture.kit.k> list2 = list;
                ArrayList arrayList3 = new ArrayList(b0.q(list2, 10));
                for (in.swiggy.android.screenshotcapture.kit.k kVar : list2) {
                    p pVar = this.f63273d;
                    arrayList3.add(kotlinx.coroutines.n.e(d0Var, pVar.f63311e, null, new ScreenshotUploadClient$uploadAllToS3$2$jobs$1$1(this.f63274e, kVar, pVar, null), 2));
                }
                kotlin.k kVar2 = Result.b;
                this.b = null;
                this.f63271a = 1;
                obj = kotlinx.coroutines.f.b(arrayList3, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            kotlin.k kVar3 = Result.b;
            arrayList = (List) obj;
            while (true) {
                boolean zHasNext = it.hasNext();
                fVar = f.f63291a;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.e(((c) next).b, fVar)) {
                    arrayList2.add(next);
                }
            }
        } catch (Throwable th) {
            kotlin.k kVar4 = Result.b;
            arrayList = new Result.Failure(th);
        }
        Throwable thA = Result.a(arrayList);
        if (thA != null) {
            if (thA instanceof CancellationException) {
                throw thA;
            }
            List list3 = list;
            arrayList = new ArrayList(b0.q(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new c(((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63349a, new e(null, thA, 1)));
            }
        }
        List list4 = (List) arrayList;
        arrayList2 = new ArrayList();
        it = list4.iterator();
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((c) it3.next()).f63288a);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list4) {
            if (((c) obj2).b instanceof e) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList(b0.q(arrayList5, 10));
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((c) it4.next()).f63288a);
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : list4) {
            if (((c) obj3).b instanceof d) {
                arrayList7.add(obj3);
            }
        }
        ArrayList arrayList8 = new ArrayList(b0.q(arrayList7, 10));
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            arrayList8.add(((c) it5.next()).f63288a);
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = list4.iterator();
        while (it6.hasNext()) {
            g gVar = ((c) it6.next()).b;
            Set set = h.f63292a;
            gVar.getClass();
            if (gVar.equals(fVar)) {
                str = null;
            } else if (gVar instanceof e) {
                e eVar = (e) gVar;
                if (eVar.b instanceof IOException) {
                    str = "s3_network_error";
                } else {
                    Integer num = eVar.f63290a;
                    str = num != null ? "s3_http_" + num : "s3_retryable";
                }
            } else {
                if (!(gVar instanceof d)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                d dVar = (d) gVar;
                String str2 = dVar.b;
                if (str2 == null || str2.length() == 0) {
                    Integer num2 = dVar.f63289a;
                    str = num2 != null ? "s3_http_" + num2 : "s3_non_retryable";
                } else {
                    str = str2;
                }
            }
            if (str != null) {
                arrayList9.add(str);
            }
        }
        return new i(arrayList4, arrayList6, arrayList8, arrayList9);
    }
}
