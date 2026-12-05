package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import in.swiggy.android.mndutils.interfaces.p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.GiftCardOrdersViewModel$shareGiftCard$1", f = "GiftCardOrdersViewModel.kt", l = {253, 264}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftCardOrdersViewModel$shareGiftCard$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33460a;
    public final /* synthetic */ in.swiggy.android.compose.instamart.giftcard.orders.data.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f33461c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrdersViewModel$shareGiftCard$1(in.swiggy.android.compose.instamart.giftcard.orders.data.g gVar, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f33461c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardOrdersViewModel$shareGiftCard$1(this.b, this.f33461c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardOrdersViewModel$shareGiftCard$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r11 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (kotlinx.coroutines.n.l(1000, r10) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33460a;
        in.swiggy.android.compose.instamart.giftcard.orders.data.g gVar = this.b;
        h hVar = this.f33461c;
        String str = null;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            hVar.r = false;
            return Unit.f87273a;
        }
        l.b(obj);
        String str2 = gVar.f33395f;
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        if (str2 != null) {
            GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1 giftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1 = new GiftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1(hVar, str2, null);
            this.f33460a = 1;
            obj = f0.h(5000L, giftCardOrdersViewModel$shareGiftCard$1$cachedImagePath$2$1, this);
        } else {
            p pVar = (p) hVar.f33475h.get();
            Pair pair = new Pair("shareImageUrl", gVar.f33395f);
            Pair pair2 = new Pair("shareMessage", gVar.f33394e);
            if (str == null) {
                str = "";
            }
            pVar.k(p0.e(pair, pair2, new Pair("shareCacheImagePath", str), new Pair("shareTitle", ""), new Pair("sharePageType", "")));
            this.f33460a = 2;
        }
        return coroutineSingletons;
        str = (String) obj;
        p pVar2 = (p) hVar.f33475h.get();
        Pair pair3 = new Pair("shareImageUrl", gVar.f33395f);
        Pair pair4 = new Pair("shareMessage", gVar.f33394e);
        if (str == null) {
            str = "";
        }
        pVar2.k(p0.e(pair3, pair4, new Pair("shareCacheImagePath", str), new Pair("shareTitle", ""), new Pair("sharePageType", "")));
        this.f33460a = 2;
    }
}
