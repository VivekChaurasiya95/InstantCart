package in.swiggy.android.dataencryption.userdetails;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dataencryption.userdetails.UserDetailsUseCase$invokeFallbackUserDetails$1", f = "UserDetailsUseCase.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/dataencryption/userdetails/d;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/dataencryption/userdetails/d;"}, k = 3, mv = {2, 2, 0})
final class UserDetailsUseCase$invokeFallbackUserDetails$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41387a;
    public final /* synthetic */ g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDetailsUseCase$invokeFallbackUserDetails$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UserDetailsUseCase$invokeFallbackUserDetails$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserDetailsUseCase$invokeFallbackUserDetails$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41387a;
        g gVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.g data = g.a(gVar, (Context) gVar.f41404e.getF87262a()).getData();
            this.f41387a = 1;
            obj = i.k(data, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        d dVar = (d) obj;
        if (dVar.f41396a != null || dVar.f41397c != null || dVar.b != null) {
            return dVar;
        }
        k[] kVarArr = g.f41400k;
        return new d(((in.swiggy.android.repositories.saveablecontexts.f) gVar.c()).B(), ((in.swiggy.android.repositories.saveablecontexts.f) gVar.c()).D(), ((in.swiggy.android.repositories.saveablecontexts.f) gVar.c()).w());
    }
}
