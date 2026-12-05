package in.swiggy.android.commons.breadcrumb;

import android.content.Context;
import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.cappingsdk.periodic.module.b;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f31856a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f31857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f31859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f31860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u1 f31861g;

    public a(javax.inject.a aVar, Context context) {
        aVar.getClass();
        context.getClass();
        this.f31856a = aVar;
        this.b = context;
        this.f31857c = LazyKt.lazy(new b(17));
        this.f31858d = LazyKt.lazy(new l(this, 18));
        this.f31859e = new ConcurrentLinkedQueue();
        this.f31860f = new AtomicInteger(0);
    }

    public static final Object a(a aVar, SuspendLambda suspendLambda) throws Throwable {
        String str;
        AtomicInteger atomicInteger = aVar.f31860f;
        if (atomicInteger.get() == 0) {
            return Unit.f87273a;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 20 && (str = (String) aVar.f31859e.poll()) != null; i2++) {
            arrayList.add(str);
        }
        if (arrayList.isEmpty()) {
            return Unit.f87273a;
        }
        atomicInteger.addAndGet(-arrayList.size());
        String strB0 = CollectionsKt.b0(arrayList, " | ", null, null, null, 62);
        e eVar = o0.f88175a;
        Object objD = n.D(d.f88225a, new FirebaseBreadCrumbLoggerImpl$logToFirebase$2(aVar, strB0, null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objD != coroutineSingletons) {
            objD = Unit.f87273a;
        }
        return objD == coroutineSingletons ? objD : Unit.f87273a;
    }

    public final void b(in.swiggy.android.commons.breadcrumb.model.b bVar) {
        n.w((d0) this.f31857c.getF87262a(), null, null, new FirebaseBreadCrumbLoggerImpl$log$1(this, bVar, null), 3);
    }

    public final void c(String str, String str2) {
        b(new in.swiggy.android.commons.breadcrumb.model.n(str, str2));
    }
}
