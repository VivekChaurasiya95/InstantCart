package in.swiggy.android.docombinedinventory.viewmodels;

import androidx.camera.camera2.internal.m;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryOffers;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoInternal;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.SlotGroups;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.TicketListings;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.docombinedinventory.viewmodels.CombinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1", f = "CombinedInventoryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class CombinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45738a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f45739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a f45740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1(d dVar, a aVar, f fVar, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar2) {
        super(2, dVar);
        this.b = aVar;
        this.f45739c = fVar;
        this.f45740d = aVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        CombinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1 combinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1 = new CombinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f45739c, this.f45740d);
        combinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1.f45738a = obj;
        return combinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombinedInventoryViewModel$fetchSlotsInternal$lambda$0$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0115  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ObservableArrayList observableArrayList;
        List<TicketListings> ticketListings;
        Object next;
        Integer numValueOf;
        int iIntValue;
        BuyDealDateSlotWidget buyDealDateSlotWidget;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.b;
        int i2 = 0;
        aVar.L.f(false);
        f fVar = this.f45739c;
        boolean z = fVar instanceof h;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar2 = this.f45740d;
        if (z) {
            h hVar = (h) fVar;
            if (((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty()) {
                aVar.Y3(true, aVar2, null);
            } else {
                aVar2.f82522l = false;
                long j2 = aVar2.f82516f;
                aVar.J.f(false);
                aVar.I.f(true);
                ObservableArrayList observableArrayList2 = aVar.W;
                int i3 = 0;
                for (Object obj2 : ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw null;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                    if (listingCardEntity instanceof CombinedInventoryEntity) {
                        if (aVar.B) {
                            observableArrayList = observableArrayList2;
                        } else {
                            CombinedInventoryEntity combinedInventoryEntity = (CombinedInventoryEntity) listingCardEntity;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : observableArrayList2) {
                                if (obj3 instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) {
                                    arrayList.add(obj3);
                                }
                            }
                            Iterator<T> it = combinedInventoryEntity.getData().getDates().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (((DealDateInfoInternal) next).getTime() != j2);
                            DealDateInfoInternal dealDateInfoInternal = (DealDateInfoInternal) next;
                            List<SlotGroups> slotGroups = dealDateInfoInternal != null ? dealDateInfoInternal.getSlotGroups() : null;
                            if (slotGroups != null) {
                                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f fVar2 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) CollectionsKt.firstOrNull(arrayList);
                                List listQ0 = fVar2 != null ? fVar2.Q0(slotGroups) : null;
                                if (listQ0 != null) {
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVarA = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a.a(aVar2, listQ0, 1919);
                                    in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f fVar3 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) CollectionsKt.firstOrNull(arrayList);
                                    if (fVar3 == null || (list = fVar3.n) == null) {
                                        observableArrayList = observableArrayList2;
                                    } else {
                                        Iterator it2 = list.iterator();
                                        int i5 = i2;
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                observableArrayList = observableArrayList2;
                                                i5 = -1;
                                                break;
                                            }
                                            observableArrayList = observableArrayList2;
                                            if (((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) it2.next()).f82516f == j2) {
                                                break;
                                            }
                                            i5++;
                                            observableArrayList2 = observableArrayList;
                                        }
                                        numValueOf = Integer.valueOf(i5);
                                        if (i5 == -1) {
                                        }
                                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.h(aVarA, null);
                                        if (numValueOf != null) {
                                            iIntValue = numValueOf.intValue();
                                            buyDealDateSlotWidget = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.p;
                                            if (buyDealDateSlotWidget != null) {
                                                buyDealDateSlotWidget.f82624e.w.post(new m(buyDealDateSlotWidget, iIntValue, 12));
                                            } else {
                                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.q = Integer.valueOf(iIntValue);
                                            }
                                        }
                                    }
                                    numValueOf = null;
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.h(aVarA, null);
                                    if (numValueOf != null) {
                                        iIntValue = numValueOf.intValue();
                                        buyDealDateSlotWidget = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.p;
                                        if (buyDealDateSlotWidget != null) {
                                            buyDealDateSlotWidget.f82624e.w.post(new m(buyDealDateSlotWidget, iIntValue, 12));
                                        } else {
                                            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.q = Integer.valueOf(iIntValue);
                                        }
                                    }
                                } else {
                                    observableArrayList = observableArrayList2;
                                    aVar.Y3(true, aVar2, null);
                                }
                            } else {
                                observableArrayList = observableArrayList2;
                                aVar.Y3(true, aVar2, null);
                            }
                        }
                        CombinedInventoryOffers offers = ((CombinedInventoryEntity) listingCardEntity).getData().getOffers();
                        if (offers != null && (ticketListings = offers.getTicketListings()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj4 : observableArrayList) {
                                if (obj4 instanceof g) {
                                    arrayList2.add(obj4);
                                }
                            }
                            g gVar = (g) CollectionsKt.firstOrNull(arrayList2);
                            if (gVar != null) {
                                gVar.f45792l.f(gVar.Q0(gVar.R0(ticketListings)));
                            }
                        }
                    } else {
                        observableArrayList = observableArrayList2;
                    }
                    i2 = 0;
                    observableArrayList2 = observableArrayList;
                    i3 = i4;
                }
                if (aVar.A.length() > 0) {
                    aVar.a4(aVar.A);
                    aVar.A = "";
                }
            }
        } else if (fVar instanceof in.swiggy.android.tejas.g) {
            aVar.Y3(false, aVar2, (in.swiggy.android.tejas.g) fVar);
        }
        return Unit.f87273a;
    }
}
