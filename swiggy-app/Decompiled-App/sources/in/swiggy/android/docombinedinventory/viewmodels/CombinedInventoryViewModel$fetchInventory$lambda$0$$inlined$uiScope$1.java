package in.swiggy.android.docombinedinventory.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.services.b;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryOffers;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateAndGuestEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RxShortInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketDetailEntity;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.viewmodelfactoryutils.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.docombinedinventory.viewmodels.CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1", f = "CombinedInventoryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45733a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f45734c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1(d dVar, a aVar, f fVar) {
        super(2, dVar);
        this.b = aVar;
        this.f45734c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1 combinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1 = new CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f45734c);
        combinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1.f45733a = obj;
        return combinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Long lS0;
        String strValueOf;
        Throwable th;
        String link;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.b;
        aVar.L.f(false);
        f fVar = this.f45734c;
        Throwable th2 = null;
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            if (lVar.i().isEmpty()) {
                Integer numB = hVar.b();
                LinkedHashMap linkedHashMapT3 = aVar.T3();
                linkedHashMapT3.put("httpStatusCode", String.valueOf(numB));
                linkedHashMapT3.put("dataCount", String.valueOf(lVar.i().size()));
                aVar.X3(null, linkedHashMapT3);
            } else {
                aVar.J.f(false);
                List<HomeConfig> listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
                if (listF != null && !listF.isEmpty()) {
                    for (HomeConfig homeConfig : listF) {
                        if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.f) {
                            in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) homeConfig;
                            fVar2.y("DO-DealSelection");
                            b bVar = aVar.n;
                            if (bVar == null) {
                                Intrinsics.l("clickNavigatorService");
                                throw null;
                            }
                            bVar.f42381a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.f(fVar2)));
                        }
                    }
                }
                if (!aVar.C) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a = null;
                }
                LinkedHashMap linkedHashMap = aVar.C0;
                in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
                ObservableArrayList observableArrayList = aVar.W;
                observableArrayList.clear();
                int i2 = 0;
                for (Object obj2 : lVar2.i()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        Throwable th3 = th2;
                        a0.p();
                        throw th3;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                    if (listingCardEntity instanceof GridEntity) {
                        Object obj3 = aVar.W3().get();
                        obj3.getClass();
                        observableArrayList.add(e.b((e) obj3, i2, listingCardEntity, observableArrayList, null, BusinessLine.Dineout, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
                        th = th2;
                    } else if (listingCardEntity instanceof DateAndGuestEntity) {
                        Object obj4 = aVar.W3().get();
                        obj4.getClass();
                        BusinessLine businessLine = BusinessLine.Dineout;
                        th = th2;
                        in.swiggy.android.mvvm.base.a aVarB = e.b((e) obj4, i2, listingCardEntity, observableArrayList, null, businessLine, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d) {
                            linkedHashMap.put("ci_date_and_guest_entity_missing", Boolean.FALSE);
                            ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d) aVarB).f45772m.getF87262a()).f45778h = aVar;
                        }
                        DateAndGuestEntity dateAndGuestEntity = (DateAndGuestEntity) listingCardEntity;
                        CombinedInventoryEntity dealTimingInfo = dateAndGuestEntity.getData().getDealTimingInfo();
                        Object obj5 = aVar.W3().get();
                        obj5.getClass();
                        in.swiggy.android.mvvm.base.a aVarB2 = e.b((e) obj5, i2, dealTimingInfo, observableArrayList, null, businessLine, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        if (aVarB2 instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) {
                            linkedHashMap.put("ci_date_slot_entity_missing", Boolean.FALSE);
                            ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) aVarB2).f45778h = aVar;
                        }
                        CombinedInventoryOffers offers = dateAndGuestEntity.getData().getDealTimingInfo().getData().getOffers();
                        Object objG = offers != null ? ((in.swiggy.android.docombinedinventory.factories.a) aVar.W3().get()).g(i2, offers, observableArrayList) : th;
                        if (objG != null) {
                            linkedHashMap.put("ci_offers_entity_missing", Boolean.FALSE);
                            aVar.G = i2;
                        }
                        CombinedInventoryOffers offers2 = dateAndGuestEntity.getData().getDealTimingInfo().getData().getOffers();
                        ?? F = offers2 != null ? ((in.swiggy.android.docombinedinventory.factories.a) aVar.W3().get()).f(i2, offers2, observableArrayList) : th;
                        observableArrayList.add(aVarB);
                        observableArrayList.add(aVarB2);
                        if (objG != null) {
                            observableArrayList.add(objG);
                        }
                        if (F != 0) {
                            Iterator it = F.iterator();
                            while (it.hasNext()) {
                                observableArrayList.add((i) it.next());
                            }
                        }
                    } else {
                        th = th2;
                        if (listingCardEntity instanceof TicketDetailEntity) {
                            linkedHashMap.put("ci_ticket_detail_entity_missing", Boolean.FALSE);
                            Object obj6 = aVar.W3().get();
                            obj6.getClass();
                            observableArrayList.add(e.b((e) obj6, i2, listingCardEntity, observableArrayList, null, BusinessLine.Dineout, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
                        } else if (listingCardEntity instanceof CombinedInventoryEntity) {
                            Object obj7 = aVar.W3().get();
                            obj7.getClass();
                            in.swiggy.android.mvvm.base.a aVarB3 = e.b((e) obj7, i2, listingCardEntity, observableArrayList, null, BusinessLine.Dineout, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            if (aVarB3 instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) {
                                linkedHashMap.put("ci_date_slot_entity_missing", Boolean.FALSE);
                                ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) aVarB3).f45778h = aVar;
                            }
                            CombinedInventoryEntity combinedInventoryEntity = (CombinedInventoryEntity) listingCardEntity;
                            CombinedInventoryOffers offers3 = combinedInventoryEntity.getData().getOffers();
                            Object objG2 = offers3 != null ? ((in.swiggy.android.docombinedinventory.factories.a) aVar.W3().get()).g(i2, offers3, observableArrayList) : th;
                            if (objG2 != null) {
                                linkedHashMap.put("ci_offers_entity_missing", Boolean.FALSE);
                                aVar.G = i2;
                            }
                            CombinedInventoryOffers offers4 = combinedInventoryEntity.getData().getOffers();
                            ?? F2 = offers4 != null ? ((in.swiggy.android.docombinedinventory.factories.a) aVar.W3().get()).f(i2, offers4, observableArrayList) : th;
                            observableArrayList.add(aVarB3);
                            observableArrayList.add(objG2);
                            if (F2 != 0) {
                                Iterator it2 = F2.iterator();
                                while (it2.hasNext()) {
                                    observableArrayList.add((i) it2.next());
                                }
                            }
                        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a) {
                            Object obj8 = aVar.W3().get();
                            obj8.getClass();
                            in.swiggy.android.mvvm.base.a aVarB4 = e.b((e) obj8, i2, listingCardEntity, observableArrayList, null, BusinessLine.Dineout, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            CTA ctaB = ((in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity).a().b();
                            if (ctaB != null && (link = ctaB.getLink()) != null) {
                                aVar.F = link;
                            }
                            if (aVarB4 instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l) {
                                aVar.X.f(aVarB4);
                                linkedHashMap.put("ci_action_entity_missing", Boolean.FALSE);
                            }
                        } else if (listingCardEntity instanceof RxShortInfoEntity) {
                            RxShortInfoEntity rxShortInfoEntity = (RxShortInfoEntity) listingCardEntity;
                            aVar.N.f(rxShortInfoEntity.getData().getTitle());
                            String titleTextColor = rxShortInfoEntity.getData().getTitleTextColor();
                            if (titleTextColor != null && titleTextColor.length() != 0) {
                                aVar.P.f(Integer.valueOf(in.swiggy.android.dlsutils.e.c(rxShortInfoEntity.getData().getTitleTextColor(), "text_color_high_emphasis").getColorAttr()));
                            }
                            String subtitleTextColor = rxShortInfoEntity.getData().getSubtitleTextColor();
                            if (subtitleTextColor != null && subtitleTextColor.length() != 0) {
                                aVar.R.f(Integer.valueOf(in.swiggy.android.dlsutils.e.c(rxShortInfoEntity.getData().getSubtitleTextColor(), "text_color_high_emphasis").getColorAttr()));
                            }
                            aVar.O.f(rxShortInfoEntity.getData().getName());
                        }
                    }
                    th2 = th;
                    i2 = i3;
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        aVar.U3().a(str2, aVar.T3());
                    }
                }
                if (aVar.C) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    if (aVar3 != null) {
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.i(aVar3);
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
                    if (aVar4 == null || (strValueOf = String.valueOf(aVar4.f82516f)) == null) {
                        strValueOf = aVar.z;
                    }
                    if (aVar.D.length() > 0) {
                        aVar.A = aVar.D;
                    }
                    aVar.Z3(strValueOf);
                    aVar.C = false;
                    aVar.D = "";
                } else {
                    in.swiggy.android.commonapp.navigator.e eVar = aVar.E;
                    String str3 = aVar.z;
                    String str4 = aVar.A;
                    str3.getClass();
                    str4.getClass();
                    eVar.getClass();
                    if (str3.length() != 0 && str4.length() != 0 && !in.swiggy.android.swiggylynx.utils.f.y(str3) && (lS0 = StringsKt.s0(10, str4)) != null) {
                        long jLongValue = lS0.longValue();
                        if (jLongValue > 9999999999L) {
                            jLongValue /= 1000;
                        }
                        if (jLongValue >= System.currentTimeMillis() / 1000) {
                            aVar.Z3(aVar.z);
                        }
                    }
                }
                aVar.I.f(true);
            }
            str = "success";
        } else {
            if (fVar instanceof g) {
                n.w(ViewModelKt.getViewModelScope(aVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1(null, (g) fVar, aVar), 2);
            }
            str = LoggingConstants.FAILURE;
        }
        if (!aVar.Z) {
            HashMap mapE = p0.e(new Pair("status", str));
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("DO-DealSelection", (Map) mapE, false));
            aVar.Z = true;
        }
        return Unit.f87273a;
    }
}
