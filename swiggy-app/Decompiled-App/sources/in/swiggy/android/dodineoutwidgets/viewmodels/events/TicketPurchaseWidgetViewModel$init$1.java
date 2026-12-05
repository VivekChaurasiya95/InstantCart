package in.swiggy.android.dodineoutwidgets.viewmodels.events;

import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.pager.x;
import androidx.databinding.ObservableField;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot;
import in.swiggy.android.tejas.feature.events.ticketPurchase.model.k;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.h;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.events.TicketPurchaseWidgetViewModel$init$1", f = "TicketPurchaseWidgetViewModel.kt", l = {117, ModuleDescriptor.MODULE_VERSION, 128, 130}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TicketPurchaseWidgetViewModel$init$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46734a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f46735c;

    /* JADX INFO: renamed from: in.swiggy.android.dodineoutwidgets.viewmodels.events.TicketPurchaseWidgetViewModel$init$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.events.TicketPurchaseWidgetViewModel$init$1$1", f = "TicketPurchaseWidgetViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f46736a;
        public final /* synthetic */ List b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f46737c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, List list, boolean z, d dVar) {
            super(2, dVar);
            this.f46736a = cVar;
            this.b = list;
            this.f46737c = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f46736a, this.b, this.f46737c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            final c cVar = this.f46736a;
            ObservableField observableField = cVar.f46745g;
            final boolean z = this.f46737c;
            observableField.f(new h(this.b, z, new e() { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.events.b
                @Override // kotlin.jvm.functions.e
                public final Object c0(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    Map<String, EventsCartItem> linkedHashMap;
                    Integer quantity;
                    String str = (String) obj2;
                    Integer num = (Integer) obj3;
                    int iIntValue = num.intValue();
                    float fFloatValue = ((Float) obj4).floatValue();
                    Integer num2 = (Integer) obj5;
                    num2.getClass();
                    Integer num3 = (Integer) obj6;
                    c cVar2 = cVar;
                    EventsTicketCartData eventsTicketCartData = cVar2.f46750l;
                    if (eventsTicketCartData == null || (linkedHashMap = eventsTicketCartData.getSelectedTicketInfo()) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    Map<String, EventsCartItem> map = linkedHashMap;
                    EventsCartItem eventsCartItem = map.get(str);
                    int iIntValue2 = iIntValue - ((eventsCartItem == null || (quantity = eventsCartItem.getQuantity()) == null) ? 0 : quantity.intValue());
                    boolean z2 = z;
                    if (!z2) {
                        map.clear();
                    }
                    if (eventsCartItem == null || map.isEmpty()) {
                        map.put(str, new EventsCartItem(num, num2, num3, false, (Slot) null, (String) null, 56, (DefaultConstructorMarker) null));
                    } else {
                        map.put(str, EventsCartItem.copy$default(eventsCartItem, num, null, null, false, null, null, 62, null));
                    }
                    EventsTicketCartData eventsTicketCartData2 = cVar2.f46750l;
                    cVar2.f46750l = eventsTicketCartData2 != null ? eventsTicketCartData2.copy((32639 & 1) != 0 ? eventsTicketCartData2.restaurantId : null, (32639 & 2) != 0 ? eventsTicketCartData2.metaType : null, (32639 & 4) != 0 ? eventsTicketCartData2.dealCategory : null, (32639 & 8) != 0 ? eventsTicketCartData2.serviceLine : null, (32639 & 16) != 0 ? eventsTicketCartData2.ticketCtx : null, (32639 & 32) != 0 ? eventsTicketCartData2.eventId : null, (32639 & 64) != 0 ? eventsTicketCartData2.requestType : null, (32639 & 128) != 0 ? eventsTicketCartData2.selectedTicketInfo : map, (32639 & 256) != 0 ? eventsTicketCartData2.lastSaveTimestamp : 0L, (32639 & 512) != 0 ? eventsTicketCartData2.requestTimeStamp : null, (32639 & 1024) != 0 ? eventsTicketCartData2.tableId : null, (32639 & Barcode.FORMAT_PDF417) != 0 ? eventsTicketCartData2.couponCode : null, (32639 & 4096) != 0 ? eventsTicketCartData2.totalBillAmount : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (32639 & 8192) != 0 ? eventsTicketCartData2.distanceFromRx : null, (32639 & 16384) != 0 ? eventsTicketCartData2.isNativeScreen : false) : null;
                    cVar2.R0(z2 ? cVar2.f46751m + iIntValue2 : iIntValue);
                    cVar2.T0(z2 ? (iIntValue2 * fFloatValue) + cVar2.n : cVar2.f46751m * fFloatValue);
                    c.K0(cVar2, str, iIntValue, fFloatValue);
                    return Unit.f87273a;
                }
            }, new v(cVar, 27), true));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketPurchaseWidgetViewModel$init$1(c cVar, d dVar) {
        super(2, dVar);
        this.f46735c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new TicketPurchaseWidgetViewModel$init$1(this.f46735c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TicketPurchaseWidgetViewModel$init$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b5 A[PHI: r2 r3 r30
  0x01b5: PHI (r2v24 ??) = (r2v27 ??), (r2v28 ??) binds: [B:96:0x01b2, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r3v17 java.lang.Object) = (r3v1 java.lang.Object), (r3v19 java.lang.Object) binds: [B:96:0x01b2, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r30v5 boolean) = (r30v1 boolean), (r30v6 boolean) binds: [B:96:0x01b2, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ce, code lost:
    
        if (kotlinx.coroutines.n.D(r5, r6, r31) == r1) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (in.swiggy.android.dodineoutwidgets.viewmodels.events.c.F0(r9, r2, r31) == r1) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        boolean z;
        k kVarA;
        ?? B;
        List list;
        Object objI0;
        Map<String, EventsCartItem> selectedTicketInfo;
        int quantity;
        ?? r2;
        boolean z2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        c cVar = this.f46735c;
        if (i2 == 0) {
            l.b(obj);
            cVar.Q0();
            dagger.a aVar = cVar.f46741c;
            if (aVar == null) {
                Intrinsics.l("eventsTicketCartStorage");
                throw null;
            }
            g gVar = (g) aVar.get();
            this.b = 1;
            objB = ((in.swiggy.android.docart.persistance.a) gVar).b("EVENT_BOOKING_CART");
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            objB = obj;
        } else {
            if (i2 == 2) {
                l.b(obj);
                List list2 = cVar.f46749k;
                if (list2 == null) {
                    Intrinsics.l("ticketList");
                    throw null;
                }
                EventsTicketCartData eventsTicketCartData = cVar.f46750l;
                if (eventsTicketCartData == null || (selectedTicketInfo = eventsTicketCartData.getSelectedTicketInfo()) == null) {
                    z = false;
                } else {
                    List<i> list3 = list2;
                    ArrayList arrayList = new ArrayList(b0.q(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((i) it.next()).f82736j);
                    }
                    f0.z(selectedTicketInfo.keySet(), new x(5, arrayList));
                    for (i iVar : list3) {
                        String str = iVar.f82736j;
                        in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c cVar2 = iVar.f82732f;
                        Integer num = cVar2.f82707f;
                        EventsCartItem eventsCartItem = selectedTicketInfo.get(str);
                        if (eventsCartItem != null) {
                            String str2 = iVar.f82736j;
                            Integer num2 = cVar2.f82708g;
                            int iIntValue = num != null ? num.intValue() : 0;
                            int iIntValue2 = num2 != null ? num2.intValue() : 0;
                            boolean z3 = cVar2.f82705d;
                            Integer quantity2 = eventsCartItem.getQuantity();
                            if ((quantity2 != null ? quantity2.intValue() : 0) > (num2 != null ? num2.intValue() : 0)) {
                                quantity = Integer.valueOf(num2 != null ? num2.intValue() : 0);
                            } else {
                                Integer quantity3 = eventsCartItem.getQuantity();
                                quantity = (quantity3 != null ? quantity3.intValue() : 0) < (num != null ? num.intValue() : 0) ? 0 : eventsCartItem.getQuantity();
                            }
                            selectedTicketInfo.put(str2, EventsCartItem.copy$default(eventsCartItem, quantity, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), z3, null, null, 48, null));
                        }
                    }
                    z = false;
                    EventsTicketCartData eventsTicketCartData2 = cVar.f46750l;
                    cVar.f46750l = eventsTicketCartData2 != null ? eventsTicketCartData2.copy((32639 & 1) != 0 ? eventsTicketCartData2.restaurantId : null, (32639 & 2) != 0 ? eventsTicketCartData2.metaType : null, (32639 & 4) != 0 ? eventsTicketCartData2.dealCategory : null, (32639 & 8) != 0 ? eventsTicketCartData2.serviceLine : null, (32639 & 16) != 0 ? eventsTicketCartData2.ticketCtx : null, (32639 & 32) != 0 ? eventsTicketCartData2.eventId : null, (32639 & 64) != 0 ? eventsTicketCartData2.requestType : null, (32639 & 128) != 0 ? eventsTicketCartData2.selectedTicketInfo : selectedTicketInfo, (32639 & 256) != 0 ? eventsTicketCartData2.lastSaveTimestamp : 0L, (32639 & 512) != 0 ? eventsTicketCartData2.requestTimeStamp : null, (32639 & 1024) != 0 ? eventsTicketCartData2.tableId : null, (32639 & Barcode.FORMAT_PDF417) != 0 ? eventsTicketCartData2.couponCode : null, (32639 & 4096) != 0 ? eventsTicketCartData2.totalBillAmount : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (32639 & 8192) != 0 ? eventsTicketCartData2.distanceFromRx : null, (32639 & 16384) != 0 ? eventsTicketCartData2.isNativeScreen : false) : null;
                }
                kVarA = cVar.f46740a.a();
                if (kVarA != null) {
                    B = kVarA.b();
                } else {
                    B = 1;
                }
                list = cVar.f46749k;
                if (list != null) {
                    Intrinsics.l("ticketList");
                    throw null;
                }
                this.f46734a = B;
                this.b = 3;
                objI0 = c.I0(cVar, list, B, this);
                r2 = B;
                if (objI0 != coroutineSingletons) {
                    List list4 = (List) objI0;
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.android.d dVar = m.f88127a;
                    if (r2 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar, list4, z2, null);
                    this.f46734a = r2;
                    this.b = 4;
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                int i3 = this.f46734a;
                l.b(obj);
                objI0 = obj;
                z = false;
                r2 = i3;
                List list5 = (List) objI0;
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.android.d dVar2 = m.f88127a;
                if (r2 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                AnonymousClass1 anonymousClass2 = new AnonymousClass1(cVar, list5, z2, null);
                this.f46734a = r2;
                this.b = 4;
            } else {
                if (i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        }
        return Unit.f87273a;
        cVar.f46750l = objB instanceof EventsTicketCartData ? (EventsTicketCartData) objB : null;
        if (cVar.f46749k == null) {
            List listP0 = cVar.P0();
            cVar.f46749k = listP0;
            if (listP0 == null) {
                Intrinsics.l("ticketList");
                throw null;
            }
            this.b = 2;
        } else {
            z = false;
            kVarA = cVar.f46740a.a();
            if (kVarA != null) {
                B = kVarA.b();
            } else {
                B = 1;
            }
            list = cVar.f46749k;
            if (list != null) {
                Intrinsics.l("ticketList");
                throw null;
            }
            this.f46734a = B;
            this.b = 3;
            objI0 = c.I0(cVar, list, B, this);
            r2 = B;
            if (objI0 != coroutineSingletons) {
                List list6 = (List) objI0;
                kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                kotlinx.coroutines.android.d dVar3 = m.f88127a;
                if (r2 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                AnonymousClass1 anonymousClass3 = new AnonymousClass1(cVar, list6, z2, null);
                this.f46734a = r2;
                this.b = 4;
            }
        }
        return coroutineSingletons;
    }
}
