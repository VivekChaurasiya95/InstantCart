package in.swiggy.android.feature.rating.sampling.repository;

import defpackage.e;
import in.swiggy.android.feature.rating.sampling.data.i;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.rating.sampling.repository.RatingSampleRepositoryImpl$submitRatings$2", f = "RatingSampleRepositoryImpl.kt", l = {44}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class RatingSampleRepositoryImpl$submitRatings$2 extends SuspendLambda implements Function2<d0, d<? super f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f49926a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f49927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f49928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingSampleRepositoryImpl$submitRatings$2(b bVar, List list, d dVar) {
        super(2, dVar);
        this.f49927c = bVar;
        this.f49928d = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RatingSampleRepositoryImpl$submitRatings$2(this.f49927c, this.f49928d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingSampleRepositoryImpl$submitRatings$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        r rVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                r rVar2 = r.INSTANCE;
                a aVar = this.f49927c.f49929a;
                i iVar = new i(this.f49928d);
                this.f49926a = rVar2;
                this.b = 1;
                Object objB = aVar.b("/api/v1/instamart/item-reviews/submit", iVar, this);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objB;
                rVar = rVar2;
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rVar = this.f49926a;
                l.b(obj);
            }
            rVar.getClass();
            return r.g((Response) obj);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            return new g(new q(message, null, null, null, e3, 14), null, null, 30);
        }
    }
}
