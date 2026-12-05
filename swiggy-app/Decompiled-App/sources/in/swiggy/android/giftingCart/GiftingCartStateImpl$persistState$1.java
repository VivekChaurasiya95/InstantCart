package in.swiggy.android.giftingCart;

import android.content.SharedPreferences;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.giftingCart.GiftingCartStateImpl$persistState$1", f = "GiftingCartStateImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingCartStateImpl$persistState$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f51610a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f51611c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingCartStateImpl$persistState$1(e eVar, boolean z, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51610a = eVar;
        this.b = z;
        this.f51611c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftingCartStateImpl$persistState$1(this.f51610a, this.b, this.f51611c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingCartStateImpl$persistState$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        e eVar = this.f51610a;
        r rVar = eVar.f51657f;
        ArrayList arrayList = eVar.b;
        rVar.getClass();
        String strD = rVar.d(new kotlinx.serialization.internal.e(in.swiggy.android.giftingCartKit.models.d.Companion.serializer(), 0), arrayList);
        SharedPreferences sharedPreferences = eVar.f51655d;
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("item_type", strD);
        if (this.b) {
            editorEdit.remove("gifting_coupon_code");
        } else {
            String str = this.f51611c;
            if (str != null) {
                editorEdit.putString("gifting_coupon_code", str);
            }
        }
        editorEdit.apply();
        return Unit.f87273a;
    }
}
