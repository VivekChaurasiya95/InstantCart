package in.swiggy.android.food.helpers;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.discovery.pageskeleton.datamanager.b;
import in.swiggy.android.discovery.pageskeleton.request.g;
import in.swiggy.android.discovery.pageskeleton.request.i;
import in.swiggy.koordinates.core.e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.food.helpers.PageSkeletonApiHelper$callPageSkeletonAgain$1", f = "PageSkeletonApiHelper.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/discovery/pageskeleton/request/i;", APIConstants.PAYMENT_API_RESULT, "", "<anonymous>", "(Lin/swiggy/android/discovery/pageskeleton/request/i;)V"}, k = 3, mv = {2, 2, 0})
final class PageSkeletonApiHelper$callPageSkeletonAgain$1 extends SuspendLambda implements Function2<i, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f50832a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f50834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f50835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageSkeletonApiHelper$callPageSkeletonAgain$1(a aVar, int i2, e eVar, d0 d0Var, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f50833c = i2;
        this.f50834d = eVar;
        this.f50835e = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        PageSkeletonApiHelper$callPageSkeletonAgain$1 pageSkeletonApiHelper$callPageSkeletonAgain$1 = new PageSkeletonApiHelper$callPageSkeletonAgain$1(this.b, this.f50833c, this.f50834d, this.f50835e, dVar);
        pageSkeletonApiHelper$callPageSkeletonAgain$1.f50832a = obj;
        return pageSkeletonApiHelper$callPageSkeletonAgain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PageSkeletonApiHelper$callPageSkeletonAgain$1) create((i) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i iVar = (i) this.f50832a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.b;
        in.swiggy.android.discovery.pageskeleton.datamanager.a aVar2 = aVar.f50839e;
        b bVar = aVar.f50837c;
        if (bVar == null) {
            Intrinsics.l("pageSkeletonDataManager");
            throw null;
        }
        in.swiggy.android.discovery.pageskeleton.datamanager.a aVarC = ((in.swiggy.android.discovery.datamanager.c) bVar).c();
        if (iVar instanceof g) {
            int i2 = this.f50833c - 1;
            b bVar2 = aVar.f50837c;
            if (bVar2 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            aVar.a(i2, ((in.swiggy.android.discovery.datamanager.c) bVar2).F, this.f50834d, this.f50835e);
        }
        if (aVar2 != null) {
            if (aVar2.equals(aVarC)) {
                aVar2 = null;
            }
            if (aVar2 != null) {
                in.swiggy.android.analytics.newrelic.b bVar3 = aVar.f50838d;
                if (bVar3 == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                bVar3.a("bottom_bar_diff", p0.i(new Pair("bottom_bar", aVar2), new Pair("bottom_bar_post_refresh", aVarC)));
            }
        }
        return Unit.f87273a;
    }
}
