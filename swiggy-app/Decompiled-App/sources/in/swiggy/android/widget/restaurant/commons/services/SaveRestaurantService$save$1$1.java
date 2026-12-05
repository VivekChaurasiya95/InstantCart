package in.swiggy.android.widget.restaurant.commons.services;

import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.oldapi.network.requests.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.commons.services.SaveRestaurantService$save$1$1", f = "SaveRestaurantService.kt", l = {83}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SaveRestaurantService$save$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77237a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f77238c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveRestaurantService$save$1$1(i iVar, o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f77238c = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SaveRestaurantService$save$1$1(this.b, this.f77238c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveRestaurantService$save$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s qVar;
        i iVar = this.b;
        io.reactivex.subjects.c cVar = iVar.f77246f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77237a;
        o oVar = this.f77238c;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.tejas.feature.menu.b bVar = iVar.f77242a;
                this.f77237a = 1;
                if (bVar.a(oVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            String str = oVar.entityId;
            str.getClass();
            cVar.onNext(in.swiggy.android.tejas.f.a.b(aVar, new in.swiggy.android.apputils.models.d(str, 4, oVar.markFavourite, false), null, 6));
        } catch (Exception e2) {
            w.l("SaveRestaurantService", e2);
            in.swiggy.android.tejas.f.a aVar2 = in.swiggy.android.tejas.f.Companion;
            String str2 = oVar.entityId;
            str2.getClass();
            in.swiggy.android.apputils.models.d dVar = new in.swiggy.android.apputils.models.d(str2, 4, true ^ oVar.markFavourite, false);
            if (e2 instanceof SwiggyExpiredTokenException) {
                ((in.swiggy.android.repositories.saveablecontexts.f) iVar.f77243c).o0("");
                qVar = new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) e2).b);
            } else {
                String message = e2.getMessage();
                qVar = new q(message == null ? "" : message, null, null, null, null, 30);
            }
            cVar.onNext(in.swiggy.android.tejas.f.a.a(aVar2, qVar, dVar, null, 26));
        }
        return Unit.f87273a;
    }
}
