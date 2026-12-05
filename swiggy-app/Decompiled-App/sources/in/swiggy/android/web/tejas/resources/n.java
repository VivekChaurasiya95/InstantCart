package in.swiggy.android.web.tejas.resources;

import io.reactivex.internal.operators.flowable.n0;
import io.reactivex.internal.operators.flowable.x;
import io.reactivex.s;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68632a;
    public final /* synthetic */ Ref$IntRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f68633c;

    public /* synthetic */ n(Ref$IntRef ref$IntRef, o oVar, int i2) {
        this.f68632a = i2;
        this.b = ref$IntRef;
        this.f68633c = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f68632a;
        o oVar = this.f68633c;
        Ref$IntRef ref$IntRef = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                io.reactivex.d dVar = (io.reactivex.d) obj;
                dVar.getClass();
                return dVar.f(new in.swiggy.android.tejas.payment.manager.b(new n(ref$IntRef, oVar, i3), 6));
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                int i4 = ref$IntRef.f87427a;
                if (i4 >= oVar.f68636d) {
                    oVar.f68640h = true;
                    int i5 = io.reactivex.d.f86431a;
                    return new io.reactivex.internal.operators.flowable.f(new androidx.loader.content.b(th, 2), i3);
                }
                int i6 = i4 + 1;
                ref$IntRef.f87427a = i6;
                oVar.f68639g = i6;
                x xVarH = io.reactivex.d.h(Unit.f87273a);
                long j2 = oVar.f68637e;
                s sVar = io.reactivex.schedulers.f.b;
                io.reactivex.internal.functions.d.b(TimeUnit.SECONDS, "unit is null");
                io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
                return new n0(xVarH, Math.max(0L, j2), sVar);
        }
    }
}
