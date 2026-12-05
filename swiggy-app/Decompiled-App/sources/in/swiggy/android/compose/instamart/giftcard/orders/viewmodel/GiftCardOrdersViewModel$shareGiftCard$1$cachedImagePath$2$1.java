package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1", f = "GiftCardOrdersViewModel.kt", l = {253}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
final class GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33462a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33463c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1(h hVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
        this.f33463c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1(this.b, this.f33463c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33462a;
        if (i2 == 0) {
            l.b(obj);
            this.f33462a = 1;
            Object objR3 = h.R3(this.b, this.f33463c, this);
            return objR3 == coroutineSingletons ? coroutineSingletons : objR3;
        }
        if (i2 == 1) {
            l.b(obj);
            return obj;
        }
        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
