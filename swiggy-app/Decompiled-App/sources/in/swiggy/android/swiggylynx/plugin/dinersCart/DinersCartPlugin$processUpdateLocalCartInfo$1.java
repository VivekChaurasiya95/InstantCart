package in.swiggy.android.swiggylynx.plugin.dinersCart;

import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dinersCart.DinersCartPlugin$processUpdateLocalCartInfo$1", f = "DinersCartPlugin.kt", l = {88, 101, 113, 125, 138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DinersCartPlugin$processUpdateLocalCartInfo$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65248a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DinersCartPayLoad f65249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f65250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65252f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersCartPlugin$processUpdateLocalCartInfo$1(d dVar, DinersCartPayLoad dinersCartPayLoad, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f65249c = dinersCartPayLoad;
        this.f65250d = dVar;
        this.f65251e = str;
        this.f65252f = swiggyLynxWebView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        String str = this.f65251e;
        return new DinersCartPlugin$processUpdateLocalCartInfo$1(this.f65250d, this.f65249c, this.f65252f, str, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DinersCartPlugin$processUpdateLocalCartInfo$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0113 A[Catch: Exception -> 0x0027, TRY_LEAVE, TryCatch #1 {Exception -> 0x0027, blocks: (B:9:0x0022, B:88:0x0140, B:16:0x0032, B:25:0x0053, B:28:0x0059, B:35:0x006e, B:39:0x0078, B:44:0x0082, B:46:0x0094, B:49:0x00a5, B:53:0x00ae, B:58:0x00ba, B:60:0x00cc, B:63:0x00dc, B:67:0x00e5, B:72:0x00ef, B:74:0x0101, B:78:0x0113, B:83:0x011d, B:85:0x012f, B:22:0x0043), top: B:102:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0118  */
    /* JADX WARN: Code duplicated, block: B:83:0x011d A[Catch: Exception -> 0x0027, TRY_ENTER, TryCatch #1 {Exception -> 0x0027, blocks: (B:9:0x0022, B:88:0x0140, B:16:0x0032, B:25:0x0053, B:28:0x0059, B:35:0x006e, B:39:0x0078, B:44:0x0082, B:46:0x0094, B:49:0x00a5, B:53:0x00ae, B:58:0x00ba, B:60:0x00cc, B:63:0x00dc, B:67:0x00e5, B:72:0x00ef, B:74:0x0101, B:78:0x0113, B:83:0x011d, B:85:0x012f, B:22:0x0043), top: B:102:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012f A[Catch: Exception -> 0x0027, TryCatch #1 {Exception -> 0x0027, blocks: (B:9:0x0022, B:88:0x0140, B:16:0x0032, B:25:0x0053, B:28:0x0059, B:35:0x006e, B:39:0x0078, B:44:0x0082, B:46:0x0094, B:49:0x00a5, B:53:0x00ae, B:58:0x00ba, B:60:0x00cc, B:63:0x00dc, B:67:0x00e5, B:72:0x00ef, B:74:0x0101, B:78:0x0113, B:83:0x011d, B:85:0x012f, B:22:0x0043), top: B:102:0x0016 }] */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x013d, code lost:
    
        if (kotlin.Unit.f87273a == r3) goto L87;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String flowType;
        Object objB;
        EventsTicketCartData eventsTicketCartDataM;
        d dVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        SwiggyLynxWebView swiggyLynxWebView = this.f65252f;
        d dVar2 = this.f65250d;
        DinersCartPayLoad dinersCartPayLoad = this.f65249c;
        try {
            if (i2 == 0) {
                l.b(obj);
                flowType = dinersCartPayLoad != null ? dinersCartPayLoad.getFlowType() : null;
                g gVar = dVar2.f65256c;
                this.f65248a = flowType;
                this.b = 1;
                objB = ((in.swiggy.android.docart.persistance.a) gVar).b(flowType);
                if (objB == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                flowType = this.f65248a;
                l.b(obj);
                objB = obj;
            } else {
                if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            String str = this.f65251e;
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            try {
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar, aVar.serializer(), 6);
            } catch (Exception e2) {
                e = e2;
                swiggyLynxWebView = swiggyLynxWebView;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown storage fetch error";
                }
                String str2 = message;
                c cVar = d.Companion;
                this.f65250d.E(this.f65251e, swiggyLynxWebView, this.f65249c, "dineout_update_local_cart", "LOCAL_STORAGE_FETCH_FAILED", str2);
            }
            return Unit.f87273a;
            DinersCartStorageData dinersCartStorageData = (DinersCartStorageData) objB;
            if (flowType == null) {
                if (dinersCartPayLoad != null) {
                    eventsTicketCartDataM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.M(dinersCartPayLoad, dinersCartStorageData);
                } else {
                    eventsTicketCartDataM = null;
                }
                dVar = this.f65250d;
                if (eventsTicketCartDataM == null) {
                    String str3 = this.f65251e;
                    DinersCartPayLoad dinersCartPayLoad2 = this.f65249c;
                    c cVar2 = d.Companion;
                    dVar.E(str3, swiggyLynxWebView, dinersCartPayLoad2, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                    return Unit.f87273a;
                }
                g gVar2 = dVar.f65256c;
                this.f65248a = null;
                this.b = 5;
                ((in.swiggy.android.docart.persistance.a) gVar2).d("EVENT_BOOKING_CART", eventsTicketCartDataM);
            } else {
                int iHashCode = flowType.hashCode();
                if (iHashCode != -1817196730) {
                    if (iHashCode != -1361477629) {
                        if (iHashCode == -572024565 && flowType.equals("EVENT_BOOKING_CART")) {
                            EventsTicketCartData eventsTicketCartDataM2 = dinersCartPayLoad != null ? in.swiggy.android.widget.rxcards.viewmodels.rdg.h.M(dinersCartPayLoad, dinersCartStorageData) : null;
                            d dVar3 = this.f65250d;
                            if (eventsTicketCartDataM2 == null) {
                                String str4 = this.f65251e;
                                DinersCartPayLoad dinersCartPayLoad3 = this.f65249c;
                                c cVar3 = d.Companion;
                                dVar3.E(str4, swiggyLynxWebView, dinersCartPayLoad3, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                                return Unit.f87273a;
                            }
                            g gVar3 = dVar3.f65256c;
                            this.f65248a = null;
                            this.b = 3;
                            ((in.swiggy.android.docart.persistance.a) gVar3).d("EVENT_BOOKING_CART", eventsTicketCartDataM2);
                            if (Unit.f87273a == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            String str5 = this.f65251e;
                            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str5, null, aVar2, aVar2.serializer(), 6);
                        } else {
                            if (dinersCartPayLoad != null) {
                                eventsTicketCartDataM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.M(dinersCartPayLoad, dinersCartStorageData);
                            } else {
                                eventsTicketCartDataM = null;
                            }
                            dVar = this.f65250d;
                            if (eventsTicketCartDataM == null) {
                                String str6 = this.f65251e;
                                DinersCartPayLoad dinersCartPayLoad4 = this.f65249c;
                                c cVar4 = d.Companion;
                                dVar.E(str6, swiggyLynxWebView, dinersCartPayLoad4, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                                return Unit.f87273a;
                            }
                            g gVar4 = dVar.f65256c;
                            this.f65248a = null;
                            this.b = 5;
                            ((in.swiggy.android.docart.persistance.a) gVar4).d("EVENT_BOOKING_CART", eventsTicketCartDataM);
                        }
                    } else if (flowType.equals("STEAL_DEAL_CART")) {
                        StealDealCartData stealDealCartDataN = dinersCartPayLoad != null ? in.swiggy.android.widget.rxcards.viewmodels.rdg.h.N(dinersCartPayLoad, dinersCartStorageData, dVar2.f65260g) : null;
                        d dVar4 = this.f65250d;
                        if (stealDealCartDataN == null) {
                            String str7 = this.f65251e;
                            DinersCartPayLoad dinersCartPayLoad5 = this.f65249c;
                            c cVar5 = d.Companion;
                            dVar4.E(str7, swiggyLynxWebView, dinersCartPayLoad5, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                            return Unit.f87273a;
                        }
                        g gVar5 = dVar4.f65256c;
                        this.f65248a = null;
                        this.b = 4;
                        ((in.swiggy.android.docart.persistance.a) gVar5).d("STEAL_DEAL_CART", stealDealCartDataN);
                        if (Unit.f87273a == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        String str8 = this.f65251e;
                        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str8, null, aVar3, aVar3.serializer(), 6);
                    } else {
                        if (dinersCartPayLoad != null) {
                            eventsTicketCartDataM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.M(dinersCartPayLoad, dinersCartStorageData);
                        } else {
                            eventsTicketCartDataM = null;
                        }
                        dVar = this.f65250d;
                        if (eventsTicketCartDataM == null) {
                            String str9 = this.f65251e;
                            DinersCartPayLoad dinersCartPayLoad6 = this.f65249c;
                            c cVar6 = d.Companion;
                            dVar.E(str9, swiggyLynxWebView, dinersCartPayLoad6, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                            return Unit.f87273a;
                        }
                        g gVar6 = dVar.f65256c;
                        this.f65248a = null;
                        this.b = 5;
                        ((in.swiggy.android.docart.persistance.a) gVar6).d("EVENT_BOOKING_CART", eventsTicketCartDataM);
                    }
                } else if (flowType.equals("DIGITAL_MENU")) {
                    DineoutMenuCartData dineoutMenuCartDataG = dinersCartPayLoad != null ? in.swiggy.android.widget.rxcards.viewmodels.rdg.h.G(dinersCartPayLoad, dinersCartStorageData) : null;
                    d dVar5 = this.f65250d;
                    if (dineoutMenuCartDataG == null) {
                        String str10 = this.f65251e;
                        DinersCartPayLoad dinersCartPayLoad7 = this.f65249c;
                        c cVar7 = d.Companion;
                        dVar5.E(str10, swiggyLynxWebView, dinersCartPayLoad7, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                        return Unit.f87273a;
                    }
                    g gVar7 = dVar5.f65256c;
                    this.f65248a = null;
                    this.b = 2;
                    ((in.swiggy.android.docart.persistance.a) gVar7).d("DIGITAL_MENU", dineoutMenuCartDataG);
                    if (Unit.f87273a == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    String str11 = this.f65251e;
                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                    com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str11, null, aVar4, aVar4.serializer(), 6);
                } else {
                    if (dinersCartPayLoad != null) {
                        eventsTicketCartDataM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.M(dinersCartPayLoad, dinersCartStorageData);
                    } else {
                        eventsTicketCartDataM = null;
                    }
                    dVar = this.f65250d;
                    if (eventsTicketCartDataM == null) {
                        String str12 = this.f65251e;
                        DinersCartPayLoad dinersCartPayLoad8 = this.f65249c;
                        c cVar8 = d.Companion;
                        dVar.E(str12, swiggyLynxWebView, dinersCartPayLoad8, "dineout_update_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to local ticket cart data");
                        return Unit.f87273a;
                    }
                    g gVar8 = dVar.f65256c;
                    this.f65248a = null;
                    this.b = 5;
                    ((in.swiggy.android.docart.persistance.a) gVar8).d("EVENT_BOOKING_CART", eventsTicketCartDataM);
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return Unit.f87273a;
    }
}
