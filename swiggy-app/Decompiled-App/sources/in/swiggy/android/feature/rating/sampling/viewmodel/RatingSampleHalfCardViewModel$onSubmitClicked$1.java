package in.swiggy.android.feature.rating.sampling.viewmodel;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.rating.sampling.viewmodel.RatingSampleHalfCardViewModel$onSubmitClicked$1", f = "RatingSampleHalfCardViewModel.kt", l = {294, 297}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RatingSampleHalfCardViewModel$onSubmitClicked$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49955a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f49956c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingSampleHalfCardViewModel$onSubmitClicked$1(c cVar, ArrayList arrayList, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f49956c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RatingSampleHalfCardViewModel$onSubmitClicked$1(this.b, this.f49956c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingSampleHalfCardViewModel$onSubmitClicked$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (in.swiggy.android.feature.rating.sampling.viewmodel.c.R3(r6, r7) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49955a;
        ArrayList arrayList = this.f49956c;
        c cVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.feature.rating.sampling.repository.b bVar = cVar.f49962d;
            this.f49955a = 1;
            obj = bVar.b(arrayList, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        f fVar = (f) obj;
        c.a4(cVar, false, 1);
        if (fVar instanceof h) {
            this.f49955a = 2;
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            arrayList.size();
            c.U3((g) fVar);
            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = cVar.f49963e;
            aVar.getClass();
            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.c(aVar, "sample-rating-error-toast-impression", o0.b(new Pair("error_msg", StringsKt.T("Sorry, we couldn’t submit the rating, please try again") ? "-" : "Sorry, we couldn’t submit the rating, please try again")));
            cVar.x.setValue(new in.swiggy.android.commons.utils.l("Sorry, we couldn’t submit the rating, please try again"));
        }
        return Unit.f87273a;
    }
}
