package in.swiggy.android.instamart.usecase;

import defpackage.e;
import in.swiggy.android.tejas.f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.usecase.GetShoppingListUseCase$invoke$2", f = "GetShoppingListUseCase.kt", l = {38}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class GetShoppingListUseCase$invoke$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54156a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.models.f f54157c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetShoppingListUseCase$invoke$2(b bVar, in.swiggy.android.instamart.models.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f54157c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GetShoppingListUseCase$invoke$2(this.b, this.f54157c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GetShoppingListUseCase$invoke$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54156a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.instamart.repository.e eVar = this.b.f54166a;
        in.swiggy.android.instamart.models.f fVar = this.f54157c;
        n nVarD = in.swiggy.android.instamart.repository.e.d(eVar, fVar.f53984a, fVar.b, fVar.f53985c, new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, p0.g(new Pair("sec_pod_id", String.valueOf(fVar.f53988f)), new Pair("metainfo", String.valueOf(fVar.f53992j))), null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -262145, 15), fVar.f53987e, null, fVar.f53989g, null, fVar.f53990h, 512);
        this.f54156a = 1;
        Object objK = i.k(nVarD, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
