package in.swiggy.android.feature.rating.sampling.viewmodel;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.feature.rating.sampling.data.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.rating.sampling.viewmodel.RatingSampleHalfCardViewModel$autoSubmitRating$1", f = "RatingSampleHalfCardViewModel.kt", l = {277}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RatingSampleHalfCardViewModel$autoSubmitRating$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49951a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f49952c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingSampleHalfCardViewModel$autoSubmitRating$1(c cVar, f fVar, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f49952c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RatingSampleHalfCardViewModel$autoSubmitRating$1(this.b, this.f49952c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingSampleHalfCardViewModel$autoSubmitRating$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49951a;
        c cVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.feature.rating.sampling.repository.b bVar = cVar.f49962d;
            List listC = z.c(this.f49952c);
            this.f49951a = 1;
            obj = bVar.b(listC, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        if (fVar instanceof h) {
            cVar.G = true;
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = cVar.f49963e;
            String strU3 = c.U3((g) fVar);
            aVar.getClass();
            Pair pair = new Pair("item", "single_item_submit_fail");
            if (StringsKt.T(strU3)) {
                strU3 = "-";
            }
            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.c(aVar, "impression-rating-item-error", p0.g(pair, new Pair("error_reason", strU3)));
        }
        return Unit.f87273a;
    }
}
