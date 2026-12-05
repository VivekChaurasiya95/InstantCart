package in.swiggy.android.services;

import androidx.work.m;
import androidx.work.p;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.FetchUserAddressesWorker$doWork$2", f = "FetchUserAddressesWorker.kt", l = {53}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class FetchUserAddressesWorker$doWork$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64269a;
    public final /* synthetic */ FetchUserAddressesWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserAddressesWorker$doWork$2(FetchUserAddressesWorker fetchUserAddressesWorker, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fetchUserAddressesWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FetchUserAddressesWorker$doWork$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FetchUserAddressesWorker$doWork$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FetchUserAddressesWorker fetchUserAddressesWorker = this.b;
        in.swiggy.android.repositories.interfaces.a aVar = fetchUserAddressesWorker.f64265g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64269a;
        try {
            if (i2 == 0) {
                l.b(obj);
                w.e("FetchUserAddressesWorker", "user.isLoggedIn " + ((in.swiggy.android.repositories.saveablecontexts.f) aVar).T() + " user.customerId " + ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t());
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
                    String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
                    strT.getClass();
                    if (strT.length() > 0) {
                        in.swiggy.android.tejas.feature.address.v2.usecase.e eVar = fetchUserAddressesWorker.f64266h;
                        String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
                        strT2.getClass();
                        kotlinx.coroutines.flow.g gVarB = eVar.b(strT2);
                        in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(fetchUserAddressesWorker, 18);
                        this.f64269a = 1;
                        if (gVarB.collect(dVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                w.e("FetchUserAddressesWorker", "Skipping fetch addresses, because user is not logged in");
                return new m();
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            return p.b();
        } catch (Throwable th) {
            w.l("FetchUserAddressesWorker", th);
            return new m();
        }
    }
}
