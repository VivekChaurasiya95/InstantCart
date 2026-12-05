package in.swiggy.android.widget.clustercard.usecase;

import defpackage.e;
import in.swiggy.android.tejas.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.android.widget.clustercard.usecase.GetClusterCardsUseCase$invoke$2", f = "GetClusterCardsUseCase.kt", l = {34}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class GetClusterCardsUseCase$invoke$2 extends SuspendLambda implements Function2<d0, d<? super f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69490a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f69491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f69494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetClusterCardsUseCase$invoke$2(a aVar, String str, String str2, String str3, Map map, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f69491c = str;
        this.f69492d = str2;
        this.f69493e = str3;
        this.f69494f = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GetClusterCardsUseCase$invoke$2(this.b, this.f69491c, this.f69492d, this.f69493e, this.f69494f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GetClusterCardsUseCase$invoke$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69490a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        StringBuilder sbY = androidx.camera.camera2.internal.l.y(this.f69493e);
        for (Map.Entry entry : this.f69494f.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                sbY.append("&" + str + "=" + value);
            }
        }
        n nVarE = this.b.f69495a.e(sbY.toString(), this.f69491c, null, this.f69492d);
        this.f69490a = 1;
        Object objK = i.k(nVarE, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
