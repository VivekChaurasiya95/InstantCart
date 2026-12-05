package in.swiggy.android.dodigitalmenu.curation;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.OrderDetails;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import in.swiggy.android.dagger.a9;
import in.swiggy.android.dagger.b9;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.FoodOrderHistoryProvider$fetchFoodDeliveryOrders$2", f = "FoodOrderHistoryProvider.kt", l = {45}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/ondevicellm/food/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class FoodOrderHistoryProvider$fetchFoodDeliveryOrders$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.ondevicellm.food.b>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f45847a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f45850e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodOrderHistoryProvider$fetchFoodDeliveryOrders$2(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45850e = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodOrderHistoryProvider$fetchFoodDeliveryOrders$2(this.f45850e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodOrderHistoryProvider$fetchFoodDeliveryOrders$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    /* JADX WARN: Code duplicated, block: B:120:0x0206  */
    /* JADX WARN: Code duplicated, block: B:121:0x0209  */
    /* JADX WARN: Code duplicated, block: B:123:0x0215  */
    /* JADX WARN: Code duplicated, block: B:129:0x0230 A[PHI: r5
  0x0230: PHI (r5v12 ??) = (r5v18 ??), (r5v19 ??) binds: [B:128:0x022e, B:142:0x0259] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0234  */
    /* JADX WARN: Code duplicated, block: B:137:0x024f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0252  */
    /* JADX WARN: Code duplicated, block: B:13:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:0x0259  */
    /* JADX WARN: Code duplicated, block: B:143:0x025c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0279  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:161:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:77:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x017e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0195  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0093 -> B:14:0x0096). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws OrderHistoryUnavailableException {
        long jCurrentTimeMillis;
        List<Order> arrayList;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        String str3;
        ListBuilder listBuilderB;
        String str4;
        String str5;
        ListBuilder listBuilderA;
        Iterable<OrderItem> iterable;
        ArrayList arrayList3;
        boolean zIsEmpty;
        in.swiggy.android.tejas.feature.order.history.model.f fVar;
        String string;
        boolean z;
        ?? arrayList4;
        Iterator it;
        String string2;
        in.swiggy.android.ondevicellm.food.b bVar;
        String strB;
        String strM;
        String str6;
        String string3;
        int i3;
        in.swiggy.android.ondevicellm.food.b bVar2;
        Object objS;
        boolean z2;
        String str7;
        String lowerCase;
        AnyMessage card;
        OrderDetails orderDetails;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f45849d;
        o oVar = this.f45850e;
        int i5 = 1;
        if (i4 == 0) {
            kotlin.l.b(obj);
            jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - 2592000;
            arrayList = new ArrayList();
            str = null;
            i2 = 0;
            if (arrayList.size() < 40) {
                t orderHistory = oVar.f45885a.getOrderHistory(20, str);
                this.b = arrayList;
                this.f45847a = jCurrentTimeMillis;
                this.f45848c = i2;
                this.f45849d = i5;
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(i5, kotlin.coroutines.intrinsics.a.c(this));
                mVar.t();
                com.google.android.material.internal.l lVar = new com.google.android.material.internal.l(new b9(mVar, 4), 25);
                com.google.android.material.internal.l lVar2 = new com.google.android.material.internal.l(new b9(mVar, 5), 25);
                orderHistory.getClass();
                ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(lVar, lVar2);
                orderHistory.c(consumerSingleObserver);
                mVar.v(new a9(consumerSingleObserver, 2));
                objS = mVar.s();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            arrayList2 = new ArrayList();
            for (Order order : arrayList) {
                str2 = order.mRestaurantName;
                if (str2 != null || StringsKt.T(str2)) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                listBuilderB = z.b();
                str4 = order.mRestaurantAreaName;
                if (str4 != null) {
                    if (StringsKt.T(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        listBuilderB.add(str4);
                    }
                }
                str5 = order.categoryInfo;
                if (str5 != null) {
                    if (StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        listBuilderB.add(str5);
                    }
                }
                listBuilderA = z.a(listBuilderB);
                iterable = order.mOrderItems;
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                arrayList3 = new ArrayList();
                for (OrderItem orderItem : iterable) {
                    str6 = orderItem.mMenuItemName;
                    if (str6 != null) {
                        string3 = StringsKt.u0(str6).toString();
                    } else {
                        string3 = null;
                    }
                    if (string3 == null) {
                        string3 = "";
                    }
                    if (string3.length() == 0) {
                        bVar2 = null;
                    } else {
                        Boolean boolE = orderItem.e();
                        i3 = orderItem.mQuantity;
                        if (i3 < 1) {
                            i3 = 1;
                        }
                        bVar2 = new in.swiggy.android.ondevicellm.food.b(string3, boolE, i3, order.mOrderTime, str3, listBuilderA, order.mOrderId);
                    }
                    if (bVar2 != null) {
                        arrayList3.add(bVar2);
                    }
                }
                zIsEmpty = arrayList3.isEmpty();
                arrayList4 = arrayList3;
                if (zIsEmpty) {
                    fVar = order.mPLData;
                    if (fVar != null || (strB = fVar.b()) == null || (strM = com.airbnb.lottie.compose.a.m("<[^>]+>", strB, "")) == null) {
                        string = null;
                    } else {
                        string = StringsKt.u0(strM).toString();
                    }
                    if (string == null) {
                        string = "";
                    }
                    if (StringsKt.T(string)) {
                        arrayList4 = EmptyList.f87280a;
                    } else {
                        z = false;
                        List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
                        arrayList4 = new ArrayList();
                        it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            string2 = StringsKt.u0(new Regex("^\\d+\\s*x\\s*", RegexOption.IGNORE_CASE).replace(StringsKt.u0((String) it.next()).toString(), "")).toString();
                            if (string2.length() == 0) {
                                bVar = null;
                            } else {
                                bVar = new in.swiggy.android.ondevicellm.food.b(string2, null, 1, order.mOrderTime, str3, listBuilderA, order.mOrderId);
                            }
                            if (bVar != null) {
                                arrayList4.add(bVar);
                            }
                            z = z;
                        }
                    }
                }
                f0.u((Iterable) arrayList4, arrayList2);
            }
            return arrayList2;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = this.f45848c;
        jCurrentTimeMillis = this.f45847a;
        arrayList = this.b;
        kotlin.l.b(obj);
        objS = obj;
        Response response = (Response) objS;
        com.swiggy.gandalf.widgets.v2.Response response2 = (com.swiggy.gandalf.widgets.v2.Response) response.body();
        if (response2 == null && response.isSuccessful() && response2.getSuccess() != null) {
            i2++;
            oVar.getClass();
            SuccessResponse success = response2.getSuccess();
            List<CardInfo> cards = success != null ? success.getCards() : null;
            if (cards == null) {
                cards = EmptyList.f87280a;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = cards.iterator();
            while (it2.hasNext()) {
                Card card2 = ((CardInfo) it2.next()).getCard();
                Order orderA = (card2 == null || (card = card2.getCard()) == null || (orderDetails = (OrderDetails) card.unpackOrNull(OrderDetails.ADAPTER)) == null) ? null : ((in.swiggy.android.tejas.feature.order.history.model.e) oVar.b.transform(orderDetails)).a();
                if (orderA != null) {
                    arrayList5.add(orderA);
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it3 = arrayList5.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Order order2 = (Order) it3.next();
                        long j2 = order2.mOrderTime;
                        if (j2 <= 0 && j2 < jCurrentTimeMillis) {
                            z2 = true;
                            break;
                        }
                        str7 = order2.mOrderStatus;
                        if (str7 != null) {
                            lowerCase = str7.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        if (lowerCase == null) {
                            lowerCase = "";
                        }
                        if (!lowerCase.equals(Order.ORDER_STATUS_DELIVERED) || lowerCase.equals("completed")) {
                            arrayList.add(order2);
                            if (arrayList.size() >= 40) {
                            }
                        }
                        if (it3.hasNext()) {
                            Order order3 = (Order) it3.next();
                            long j3 = order3.mOrderTime;
                            if (j3 <= 0) {
                            }
                            str7 = order3.mOrderStatus;
                            if (str7 != null) {
                                lowerCase = str7.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                            } else {
                                lowerCase = null;
                            }
                            if (lowerCase == null) {
                                lowerCase = "";
                            }
                            if (!lowerCase.equals(Order.ORDER_STATUS_DELIVERED)) {
                            }
                            arrayList.add(order3);
                            if (arrayList.size() >= 40) {
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
                Order order4 = (Order) CollectionsKt.d0(arrayList5);
                str = order4 != null ? order4.mOrderId : null;
                if (!z2 && arrayList5.size() >= 20 && str != null && !StringsKt.T(str)) {
                    i5 = 1;
                    if (arrayList.size() < 40) {
                        t orderHistory2 = oVar.f45885a.getOrderHistory(20, str);
                        this.b = arrayList;
                        this.f45847a = jCurrentTimeMillis;
                        this.f45848c = i2;
                        this.f45849d = i5;
                        kotlinx.coroutines.m mVar2 = new kotlinx.coroutines.m(i5, kotlin.coroutines.intrinsics.a.c(this));
                        mVar2.t();
                        com.google.android.material.internal.l lVar3 = new com.google.android.material.internal.l(new b9(mVar2, 4), 25);
                        com.google.android.material.internal.l lVar4 = new com.google.android.material.internal.l(new b9(mVar2, 5), 25);
                        orderHistory2.getClass();
                        ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(lVar3, lVar4);
                        orderHistory2.c(consumerSingleObserver2);
                        mVar2.v(new a9(consumerSingleObserver2, 2));
                        objS = mVar2.s();
                        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objS == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        Response response3 = (Response) objS;
                        com.swiggy.gandalf.widgets.v2.Response response4 = (com.swiggy.gandalf.widgets.v2.Response) response3.body();
                        if (response4 == null) {
                            if (i2 == 0) {
                                throw new OrderHistoryUnavailableException();
                            }
                        } else if (i2 == 0) {
                            throw new OrderHistoryUnavailableException();
                        }
                    }
                }
            }
        } else if (i2 == 0) {
            throw new OrderHistoryUnavailableException();
        }
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            str2 = order.mRestaurantName;
            if (str2 != null) {
                str3 = null;
            } else {
                str3 = null;
            }
            listBuilderB = z.b();
            str4 = order.mRestaurantAreaName;
            if (str4 != null) {
                if (StringsKt.T(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    listBuilderB.add(str4);
                }
            }
            str5 = order.categoryInfo;
            if (str5 != null) {
                if (StringsKt.T(str5)) {
                    str5 = null;
                }
                if (str5 != null) {
                    listBuilderB.add(str5);
                }
            }
            listBuilderA = z.a(listBuilderB);
            iterable = order.mOrderItems;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            arrayList3 = new ArrayList();
            while (r4.hasNext()) {
                str6 = orderItem.mMenuItemName;
                if (str6 != null) {
                    string3 = StringsKt.u0(str6).toString();
                } else {
                    string3 = null;
                }
                if (string3 == null) {
                    string3 = "";
                }
                if (string3.length() == 0) {
                    bVar2 = null;
                } else {
                    Boolean boolE2 = orderItem.e();
                    i3 = orderItem.mQuantity;
                    if (i3 < 1) {
                        i3 = 1;
                    }
                    bVar2 = new in.swiggy.android.ondevicellm.food.b(string3, boolE2, i3, order.mOrderTime, str3, listBuilderA, order.mOrderId);
                }
                if (bVar2 != null) {
                    arrayList3.add(bVar2);
                }
            }
            zIsEmpty = arrayList3.isEmpty();
            arrayList4 = arrayList3;
            if (zIsEmpty) {
                fVar = order.mPLData;
                if (fVar != null) {
                    string = null;
                } else {
                    string = null;
                }
                if (string == null) {
                    string = "";
                }
                if (StringsKt.T(string)) {
                    arrayList4 = EmptyList.f87280a;
                } else {
                    z = false;
                    List listSplit$default2 = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
                    arrayList4 = new ArrayList();
                    it = listSplit$default2.iterator();
                    while (it.hasNext()) {
                        string2 = StringsKt.u0(new Regex("^\\d+\\s*x\\s*", RegexOption.IGNORE_CASE).replace(StringsKt.u0((String) it.next()).toString(), "")).toString();
                        if (string2.length() == 0) {
                            bVar = null;
                        } else {
                            bVar = new in.swiggy.android.ondevicellm.food.b(string2, null, 1, order.mOrderTime, str3, listBuilderA, order.mOrderId);
                        }
                        if (bVar != null) {
                            arrayList4.add(bVar);
                        }
                        z = z;
                    }
                }
            }
            f0.u((Iterable) arrayList4, arrayList2);
        }
        return arrayList2;
    }
}
