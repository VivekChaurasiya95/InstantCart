package in.swiggy.android.mxn.feature.dineout.viewModels.services;

import defpackage.e;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dineout.viewModels.services.DineoutFavouriteService$favApi$1$1", f = "DineoutFavouriteService.kt", l = {SkeinParameters.PARAM_TYPE_MESSAGE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutFavouriteService$favApi$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58715a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.feature.dineout.favourite.a f58716c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutFavouriteService$favApi$1$1(c cVar, in.swiggy.android.tejas.commons.feature.dineout.favourite.a aVar, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f58716c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DineoutFavouriteService$favApi$1$1(this.b, this.f58716c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutFavouriteService$favApi$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s qVar;
        c cVar = this.b;
        io.reactivex.subjects.c cVar2 = cVar.f58721d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58715a;
        in.swiggy.android.tejas.commons.feature.dineout.favourite.a aVar = this.f58716c;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.tejas.commons.feature.dineout.favourite.b bVar = cVar.f58719a;
                this.f58715a = 1;
                if (bVar.a(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            cVar2.onNext(f.a.b(f.Companion, new in.swiggy.android.apputils.models.d(aVar.a(), 4, aVar.b(), false), null, 6));
        } catch (Exception e2) {
            w.l("NearbyFavourtieService", e2);
            f.a aVar2 = f.Companion;
            in.swiggy.android.apputils.models.d dVar = new in.swiggy.android.apputils.models.d(aVar.a(), 4, true ^ aVar.b(), false);
            if (e2 instanceof SwiggyExpiredTokenException) {
                ((in.swiggy.android.repositories.saveablecontexts.f) cVar.b).o0("");
                qVar = new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) e2).b);
            } else {
                String message = e2.getMessage();
                qVar = new q(message == null ? "" : message, null, null, null, null, 30);
            }
            cVar2.onNext(f.a.a(aVar2, qVar, dVar, null, 26));
        }
        return Unit.f87273a;
    }
}
