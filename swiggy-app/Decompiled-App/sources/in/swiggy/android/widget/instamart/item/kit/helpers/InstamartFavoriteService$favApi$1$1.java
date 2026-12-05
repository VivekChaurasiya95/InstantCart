package in.swiggy.android.widget.instamart.item.kit.helpers;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.kit.helpers.InstamartFavoriteService$favApi$1$1", f = "InstamartFavoriteService.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartFavoriteService$favApi$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74372a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.im.userPrefrence.b f74373c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartFavoriteService$favApi$1$1(k kVar, in.swiggy.android.tejas.im.userPrefrence.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f74373c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartFavoriteService$favApi$1$1(this.b, this.f74373c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartFavoriteService$favApi$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s qVar;
        k kVar = this.b;
        io.reactivex.subjects.c cVar = kVar.f74419f;
        dagger.a aVar = kVar.f74417d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74372a;
        in.swiggy.android.tejas.im.userPrefrence.b bVar = this.f74373c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.instamart.usecase.c cVar2 = kVar.f74415a;
                in.swiggy.android.tejas.im.userPrefrence.j jVar = in.swiggy.android.tejas.im.userPrefrence.j.INSTANCE;
                double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a.f85061a;
                double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a.b;
                jVar.getClass();
                in.swiggy.android.tejas.im.userPrefrence.l lVarA = in.swiggy.android.tejas.im.userPrefrence.j.a(bVar, d2, d3);
                this.f74372a = 1;
                obj = cVar2.a(lVarA, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                throw new Exception();
            }
            cVar.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, bVar, null, 6));
            return Unit.f87273a;
        } catch (Exception e2) {
            w.l("InstamartFavoriteService", e2);
            in.swiggy.android.tejas.f.a aVar2 = in.swiggy.android.tejas.f.Companion;
            in.swiggy.android.tejas.im.userPrefrence.b bVarA = in.swiggy.android.tejas.im.userPrefrence.b.a(bVar, !bVar.d());
            if (e2 instanceof SwiggyExpiredTokenException) {
                ((in.swiggy.android.repositories.saveablecontexts.f) kVar.b).o0("");
                qVar = new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) e2).b);
            } else {
                String message = e2.getMessage();
                qVar = new q(message == null ? "" : message, null, null, null, null, 30);
            }
            cVar.onNext(in.swiggy.android.tejas.f.a.a(aVar2, qVar, bVarA, null, 26));
        }
    }
}
