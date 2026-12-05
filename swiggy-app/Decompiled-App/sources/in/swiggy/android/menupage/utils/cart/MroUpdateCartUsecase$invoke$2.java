package in.swiggy.android.menupage.utils.cart;

import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.repositories.cart.services.MroUpdateCartInput;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.MroUpdateCartUsecase$invoke$2", f = "MroUpdateCartUsecase.kt", l = {58}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class MroUpdateCartUsecase$invoke$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56737a;
    public final /* synthetic */ MroUpdateCartInput b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f56738c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroUpdateCartUsecase$invoke$2(MroUpdateCartInput mroUpdateCartInput, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mroUpdateCartInput;
        this.f56738c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MroUpdateCartUsecase$invoke$2(this.b, this.f56738c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroUpdateCartUsecase$invoke$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56737a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                MroUpdateCartInput mroUpdateCartInput = this.b;
                l lVar = this.f56738c;
                String cartSource = mroUpdateCartInput.getCartSource();
                String scope = mroUpdateCartInput.getScope();
                MroParentCartMetadata mroParentCartMetadata = mroUpdateCartInput.getMroParentCartMetadata();
                LinkedHashMap linkedHashMapA = l.a(lVar, cartSource, scope, mroParentCartMetadata != null ? mroParentCartMetadata.getCartAddressId() : null, lVar.f56786i);
                b0 b0VarB = l.b(lVar, mroUpdateCartInput);
                if (b0VarB == null) {
                    throw new NoSuchElementException("No active carts for scope: " + mroUpdateCartInput.getScope());
                }
                this.f56737a = 1;
                obj = l.c(lVar, linkedHashMapA, b0VarB, this);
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
            return in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, (String) obj, null, 6);
        } catch (Exception e2) {
            return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new r(2, null, e2), null, null, 30);
        }
    }
}
