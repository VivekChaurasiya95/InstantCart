package in.swiggy.android.services;

import android.content.SharedPreferences;
import androidx.work.p;
import com.facebook.appevents.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.OverlaysEventWorker$doWork$2", f = "OverlaysEventWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class OverlaysEventWorker$doWork$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OverlaysEventWorker f64297a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlaysEventWorker$doWork$2(OverlaysEventWorker overlaysEventWorker, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64297a = overlaysEventWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OverlaysEventWorker$doWork$2(this.f64297a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlaysEventWorker$doWork$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        OverlaysEventWorker overlaysEventWorker = this.f64297a;
        SharedPreferences sharedPreferences = overlaysEventWorker.f64291g;
        String string = sharedPreferences.getString("overlay_log_dump", "");
        int iS = j.S(j.S(10, "10"), overlaysEventWorker.f64294j.getValue("overlay_event_step_size"));
        boolean zE = overlaysEventWorker.f64293i.e();
        if (string != null && string.length() != 0 && iS > 0 && zE) {
            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
            cVarT.getClass();
            List list = (List) cVarT.b(string, new OverlaysEventWorker$doWork$2$invokeSuspend$$inlined$fromJson$1().getType());
            if (list != null) {
                int i2 = 0;
                for (Object obj2 : CollectionsKt.M(list, iS)) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    List list2 = (List) obj2;
                    int size = list2.size() * i2;
                    int size2 = list2.size() + size;
                    in.swiggy.android.analytics.interfaces.a aVar = overlaysEventWorker.f64292h;
                    String strC = m.t().c(list2);
                    int size3 = list.size();
                    StringBuilder sb = new StringBuilder();
                    sb.append(size);
                    sb.append("-");
                    sb.append(size2);
                    sb.append(",");
                    sb.append(i2);
                    aVar.a(aVar.f(9999, "ux4-home-page", "overlay_inflation", strC, androidx.camera.camera2.internal.l.u(sb, ",", size3)));
                    i2 = i3;
                }
            }
        }
        sharedPreferences.edit().putString("overlay_log_dump", "").apply();
        return p.b();
    }
}
