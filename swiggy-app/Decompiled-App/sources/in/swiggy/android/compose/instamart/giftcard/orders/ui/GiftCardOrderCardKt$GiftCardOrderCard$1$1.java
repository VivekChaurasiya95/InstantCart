package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.foundation.lazy.staggeredgrid.t;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.orders.ui.GiftCardOrderCardKt$GiftCardOrderCard$1$1", f = "GiftCardOrderCard.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftCardOrderCardKt$GiftCardOrderCard$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f33402a;
    public final /* synthetic */ in.swiggy.android.compose.instamart.giftcard.orders.data.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrderCardKt$GiftCardOrderCard$1$1(t tVar, in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33402a = tVar;
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardOrderCardKt$GiftCardOrderCard$1$1(this.f33402a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardOrderCardKt$GiftCardOrderCard$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        t tVar = this.f33402a;
        if (tVar != null) {
            in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar = this.b;
            cVar.getClass();
            if (((LinkedHashSet) tVar.f4236e).add(Integer.valueOf(cVar.f33388h))) {
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                String strM = t.m(cVar);
                AnalyticsData analyticsData = cVar.f33387g;
                String str = null;
                String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
                if (impressionObjectName != null && !StringsKt.T(impressionObjectName)) {
                    str = impressionObjectName;
                }
                if (str == null) {
                    str = "order-summary-impression";
                }
                aVar.a(aVar.s(strM, str, tVar.n(cVar), 9999, tVar.d(cVar), tVar.e(cVar)));
            }
            Iterator it = cVar.f33384d.iterator();
            while (it.hasNext()) {
                String str2 = ((in.swiggy.android.compose.instamart.giftcard.orders.data.h) it.next()).f33397c;
                if (!StringsKt.T(str2) && !StringsKt.T(str2) && ((LinkedHashSet) tVar.f4239h).add(str2)) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                    aVar2.a(aVar2.s(t.m(cVar), "view-more-impression", tVar.n(cVar), 9999, tVar.d(cVar), tVar.e(cVar)));
                }
            }
            for (in.swiggy.android.compose.instamart.giftcard.orders.data.g gVar : cVar.f33385e) {
                gVar.getClass();
                String str3 = gVar.f33392c;
                if (x.x(str3, "swiggy://support", false)) {
                    if (((LinkedHashSet) tVar.f4237f).add(str3)) {
                        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                        aVar3.a(aVar3.s(t.m(cVar), "contact-support-impression", tVar.n(cVar), 9999, tVar.d(cVar), tVar.e(cVar)));
                    }
                } else if (gVar.b.equals("SHARE") && ((LinkedHashSet) tVar.f4238g).add(str3)) {
                    in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                    aVar4.a(aVar4.s(t.m(cVar), "share-impression", tVar.n(cVar), 9999, tVar.d(cVar), tVar.e(cVar)));
                }
            }
        }
        return Unit.f87273a;
    }
}
