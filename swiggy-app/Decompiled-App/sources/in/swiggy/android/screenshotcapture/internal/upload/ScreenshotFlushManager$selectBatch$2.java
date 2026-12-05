package in.swiggy.android.screenshotcapture.internal.upload;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotFlushManager$selectBatch$2", f = "ScreenshotFlushManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Pair;", "", "Lin/swiggy/android/screenshotcapture/kit/k;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
final class ScreenshotFlushManager$selectBatch$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Pair<? extends List<? extends in.swiggy.android.screenshotcapture.kit.k>, ? extends List<? extends in.swiggy.android.screenshotcapture.kit.k>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f63261a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotFlushManager$selectBatch$2(List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63261a = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScreenshotFlushManager$selectBatch$2(this.f63261a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotFlushManager$selectBatch$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        List list = this.f63261a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (new File(((in.swiggy.android.screenshotcapture.kit.k) obj2).b).exists()) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        return new Pair(arrayList, arrayList2);
    }
}
