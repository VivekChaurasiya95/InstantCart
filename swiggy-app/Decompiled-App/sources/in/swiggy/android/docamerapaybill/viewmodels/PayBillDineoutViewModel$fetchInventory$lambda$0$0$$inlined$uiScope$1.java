package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputHeaderData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputTypeUi;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillToPayData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoDistance;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.feature.restaurant.model.ActionType;
import in.swiggy.android.tejas.feature.restaurant.model.CtaBehaviourType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1", f = "PayBillDineoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45413a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f45414c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, in.swiggy.android.tejas.f fVar, e eVar) {
        super(2, dVar);
        this.b = fVar;
        this.f45414c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1 payBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1 = new PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1(dVar, this.b, this.f45414c);
        payBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1.f45413a = obj;
        return payBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:257:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:259:0x06df  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v30, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        String str2;
        ObservableField observableField;
        f fVarE4;
        String str3;
        String str4;
        GenerateBillWidgetData data;
        BillInputData data2;
        BillToPayData billToPay;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        e eVar;
        ObservableField observableField2;
        in.swiggy.android.dodineoutwidgets.viewmodels.f fVar;
        String type;
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        String text;
        CtaMetaInfo meta3;
        String ctaTextColor;
        TextInfoV2 text2;
        AdditionalInfoData additionalInfo;
        AdditionalInfoData additionalInfo2;
        CTA cta;
        CtaMetaInfo meta4;
        e eVar2 = this.f45414c;
        String str5 = eVar2.f45446d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.tejas.f fVar2 = this.b;
        if (fVar2 instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar2;
            if (!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty()) {
                eVar2.R.f(false);
                ObservableField observableField3 = eVar2.Z;
                List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                f fVarE5 = eVar2.e4();
                dagger.b bVar = eVar2.f45448f;
                dagger.b bVar2 = eVar2.f45449g;
                dagger.b bVar3 = eVar2.f45450h;
                dagger.b bVar4 = eVar2.f45451i;
                boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) eVar2.c4()).T();
                b bVar5 = fVarE5.f45462j;
                String str6 = fVarE5.f45457e;
                HashMap map = fVarE5.V;
                LinkedHashMap linkedHashMap = fVarE5.e1;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = fVarE5.f45456d;
                listI.getClass();
                bVar.getClass();
                bVar2.getClass();
                bVar3.getClass();
                bVar4.getClass();
                fVarE5.A0 = null;
                fVarE5.C0 = null;
                fVarE5.H.setValue(null);
                Throwable th = null;
                fVarE5.E.f(false);
                fVarE5.F.f(true);
                fVarE5.G.f(fVarE5.n);
                List list = listI;
                Iterator it = list.iterator();
                int i2 = 0;
                while (true) {
                    List list2 = list;
                    if (!it.hasNext()) {
                        e eVar3 = eVar2;
                        String str7 = str5;
                        ObservableField observableField4 = observableField3;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            String str8 = (String) entry.getKey();
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                bVar5.invoke(str8);
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (obj2 instanceof BillInputEntity) {
                                arrayList.add(obj2);
                            }
                        }
                        BillInputEntity billInputEntity = (BillInputEntity) CollectionsKt.firstOrNull(arrayList);
                        if (billInputEntity == null || (data2 = billInputEntity.getData()) == null || (billToPay = data2.getBillToPay()) == null) {
                            eVar2 = eVar3;
                            observableField = observableField4;
                            observableField.f(null);
                            eVar2.p0 = 0L;
                            fVarE4 = eVar2.e4();
                            fVarE4.W = false;
                            fVarE4.V3(null);
                            if (!fVarE4.J.b) {
                                f.W3(fVarE4.O, fVarE4.N);
                            }
                            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.n(false);
                        } else {
                            int amount = billToPay.getAmount();
                            Integer numValueOf = Integer.valueOf(amount);
                            if (amount <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                long jIntValue = numValueOf.intValue();
                                eVar3.e4().Z3(jIntValue);
                                String str9 = new DecimalFormat("#,##,###").format(jIntValue);
                                str9.getClass();
                                observableField = observableField4;
                                observableField.f(str9);
                                eVar2 = eVar3;
                                ObservableBoolean observableBoolean = eVar2.C0;
                                BillToPayData billToPay2 = billInputEntity.getData().getBillToPay();
                                observableBoolean.f(!(billToPay2 != null ? billToPay2.getDisableEdit() : false));
                            } else {
                                eVar2 = eVar3;
                                observableField = observableField4;
                                observableField.f(null);
                                eVar2.p0 = 0L;
                                fVarE4 = eVar2.e4();
                                fVarE4.W = false;
                                fVarE4.V3(null);
                                if (!fVarE4.J.b) {
                                    f.W3(fVarE4.O, fVarE4.N);
                                }
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.n(false);
                            }
                        }
                        GenerateBillWidgetEntity generateBillWidgetEntity = eVar2.e4().A0;
                        GenerateBillWidgetState currentState = (generateBillWidgetEntity == null || (data = generateBillWidgetEntity.getData()) == null) ? null : data.getCurrentState();
                        int i3 = currentState == null ? -1 : c.f45444a[currentState.ordinal()];
                        if (i3 == 1) {
                            eVar2.i4();
                        } else if (i3 == 2) {
                            eVar2.e4().X3(GenerateBillWidgetState.Pending, Boolean.TRUE);
                            eVar2.r4();
                            eVar2.q4();
                        } else if (i3 == 3) {
                            eVar2.q4();
                        } else if (i3 == 4) {
                            eVar2.y1 = true;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarB4 = eVar2.b4();
                        HashMap map2 = eVar2.e4().V;
                        map2.put("source", eVar2.J);
                        aVarB4.a(eVar2.a4("paybill", map2));
                        String str10 = eVar2.B;
                        if (str10 != null) {
                            if (StringsKt.T(str10)) {
                                str10 = null;
                            }
                            if (str10 != null && (str3 = eVar2.B) != null && !StringsKt.T(str3)) {
                                DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) eVar2.e4().y.b;
                                if (doTextInfoV2 == null || (str4 = doTextInfoV2.f79601a) == null) {
                                    str4 = "";
                                }
                                DoTextInfoV2 doTextInfoV3 = (DoTextInfoV2) eVar2.e4().z.b;
                                String str11 = doTextInfoV3 != null ? doTextInfoV3.f79601a : null;
                                if (str11 == null) {
                                    str11 = "";
                                }
                                HashMap mapE = p0.e(new Pair("rid", str3), new Pair("Rx Name", str4), new Pair("Rx Area & City", str11));
                                in.swiggy.android.analytics.impl.a aVar = eVar2.p;
                                if (aVar == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                aVar.k("Dineout_Paybill Page View", mapE);
                            }
                        }
                        if (((in.swiggy.android.repositories.saveablecontexts.f) eVar2.c4()).T()) {
                            str = str7;
                        } else {
                            str = str7;
                            eVar2.b4().a(eVar2.b4().t(str, "logged_out_user_CTA", eVar2.B, 9999));
                        }
                        if (!StringsKt.T(eVar2.N)) {
                            observableField.f(eVar2.N);
                            eVar2.P.f(false);
                        }
                        eVar2.Q.f(true);
                        MutableLiveData mutableLiveData = eVar2.V;
                        Boolean bool = Boolean.TRUE;
                        mutableLiveData.postValue(bool);
                        eVar2.W.setValue(bool);
                        break;
                    }
                    Object next = it.next();
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) next;
                    Iterator it2 = it;
                    if (listingCardEntity instanceof GenerateBillWidgetEntity) {
                        fVarE5.U3((GenerateBillWidgetEntity) listingCardEntity);
                        eVar = eVar2;
                        str5 = str5;
                        observableField2 = observableField3;
                        cVar = cVar2;
                        zT = zT;
                    } else if (listingCardEntity instanceof GridEntity) {
                        GridEntity gridEntity = (GridEntity) listingCardEntity;
                        Padding widgetPadding = gridEntity.getData().getLayout().getWidgetPadding();
                        if (widgetPadding != null) {
                            in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) cVar2;
                            fVarE5.t.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(widgetPadding.getTop(), bVar6.f31949a)));
                            fVarE5.u.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(widgetPadding.getBottom(), bVar6.f31949a)));
                        }
                        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                        GridImageSection gridImageSection = widgetItem instanceof GridImageSection ? (GridImageSection) widgetItem : th;
                        if (gridImageSection != 0) {
                            GridImageItem gridImageItem = (GridImageItem) CollectionsKt.firstOrNull(gridImageSection.getInfo());
                            Map mapE2 = p0.e(new Pair("id", gridImageItem != null ? gridImageItem.getId() : th));
                            ObservableField observableField5 = fVarE5.s;
                            in.swiggy.android.commons.utils.contextservice.b bVar7 = (in.swiggy.android.commons.utils.contextservice.b) cVar2;
                            int iD = bVar7.b.d();
                            GridImageItem gridImageItem2 = (GridImageItem) CollectionsKt.firstOrNull(gridImageSection.getInfo());
                            GridImageSection gridImageSection2 = gridImageSection;
                            observableField5.f(bVar7.z(-1, iD, gridImageItem2 != null ? gridImageItem2.getImageId() : th, false, false, BusinessLine.Dineout, mapE2, fVarE5.f45460h, fVarE5.f45461i));
                            in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridEntity.getData().getLayout(), gridImageSection2.getStyle().getWidth(), gridImageSection2.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                            dVar.f(cVar2);
                            fVarE5.x.f(Integer.valueOf(dVar.d()));
                            fVarE5.w.f(Integer.valueOf(dVar.e()));
                        }
                        eVar = eVar2;
                        observableField2 = observableField3;
                        cVar = cVar2;
                    } else {
                        str5 = str5;
                        zT = zT;
                        if (listingCardEntity instanceof RestaurantInfoEntity) {
                            RestaurantInfoEntity restaurantInfoEntity = (RestaurantInfoEntity) listingCardEntity;
                            linkedHashMap.put("pay_bill_restaurant_info_entity_missing", Boolean.FALSE);
                            f.W3(restaurantInfoEntity.getData().getName(), fVarE5.y);
                            TextInfoV2 location = restaurantInfoEntity.getData().getLocation();
                            LocationInfo locationInfo = restaurantInfoEntity.getData().getLocationInfo();
                            cVar = cVar2;
                            TextInfoV2 textInfoV2 = new TextInfoV2(locationInfo != null ? locationInfo.getFormattedAddress() : th, TextColor.TEXT_COLOR_MED_EMPHASIS.toString(), LabelFont.DlsBody2Medium, 24);
                            LocationInfo locationInfo2 = restaurantInfoEntity.getData().getLocationInfo();
                            String ctaImage = (locationInfo2 == null || (additionalInfo2 = locationInfo2.getAdditionalInfo()) == null || (cta = additionalInfo2.getCta()) == null || (meta4 = cta.getMeta()) == null) ? th : meta4.getCtaImage();
                            if (ctaImage != 0 && ctaImage.length() != 0) {
                                fVarE5.c0.f(fVarE5.S3(ctaImage));
                                in.swiggy.android.analytics.interfaces.a aVar2 = fVarE5.Y;
                                if (aVar2 == null) {
                                    Intrinsics.l("mSwiggyEventHandler");
                                    throw th;
                                }
                                aVar2.a(fVarE5.T3(true));
                            }
                            String title = textInfoV2.getTitle();
                            f.W3((title == null || StringsKt.T(title)) ? location : textInfoV2, fVarE5.z);
                            RestaurantInfoDistance distance = restaurantInfoEntity.getData().getDistance();
                            f.W3(distance != null ? distance.getText() : th, fVarE5.A);
                            ObservableField observableField6 = fVarE5.v;
                            String imageUrl = restaurantInfoEntity.getData().getBackground().getImageUrl();
                            BusinessLine businessLine = BusinessLine.Dineout;
                            cVar.getClass();
                            businessLine.getClass();
                            observableField6.f(in.swiggy.android.commons.utils.contextservice.c.i(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), -1, 192, cVar, businessLine, imageUrl == null ? "" : imageUrl, false, false));
                            ObservableField observableField7 = fVarE5.B;
                            RestaurantInfoDistance distance2 = restaurantInfoEntity.getData().getDistance();
                            observableField7.f(fVarE5.S3(distance2 != null ? distance2.getDlsIcon() : th));
                            LocationInfo locationInfo3 = restaurantInfoEntity.getData().getLocationInfo();
                            CTA cta2 = (locationInfo3 == null || (additionalInfo = locationInfo3.getAdditionalInfo()) == null) ? th : additionalInfo.getCta();
                            fVarE5.p0 = cta2 != 0 ? cta2.getAnalytics() : th;
                            fVarE5.Z = cta2 != 0 ? cta2.getLink() : th;
                            RestaurantInfoDistance distance3 = restaurantInfoEntity.getData().getDistance();
                            String title2 = (distance3 == null || (text2 = distance3.getText()) == null) ? th : text2.getTitle();
                            map.put("locationCallout", title2 == 0 ? "" : title2);
                            if (com.google.android.play.core.appupdate.b.v0(title2)) {
                                fVarE5.C.f(true);
                                fVarE5.D.f(true);
                                ?? r4 = th;
                                n.w(ViewModelKt.getViewModelScope(fVarE5), r4, r4, new PayBillListingViewModel$triggerDistanceAnimation$1(fVarE5, r4), 3);
                            }
                            eVar = eVar2;
                            observableField2 = observableField3;
                        } else {
                            cVar = cVar2;
                            String str12 = "text_color_med_emphasis";
                            if (listingCardEntity instanceof BillInputEntity) {
                                linkedHashMap.put("pay_bill_bill_input_entity_missing", Boolean.FALSE);
                                fVarE5.I.f(true);
                                BillInputEntity billInputEntity2 = (BillInputEntity) listingCardEntity;
                                fVarE5.O = billInputEntity2.getData().getDescription();
                                TextInfoV2 callout = billInputEntity2.getData().getCallout();
                                ObservableField observableField8 = fVarE5.Q;
                                if (callout != null && callout.getTitle() != null) {
                                    observableField8.f(g0.c(callout));
                                }
                                fVarE5.M.f(billInputEntity2.getData().getPlaceholder());
                                fVarE5.S = billInputEntity2.getData().getValidation();
                                ObservableBoolean observableBoolean2 = fVarE5.J;
                                BillInputTypeUi type2 = billInputEntity2.getData().getType();
                                BillInputTypeUi billInputTypeUi = BillInputTypeUi.V2;
                                observableBoolean2.f(type2 == billInputTypeUi);
                                fVarE5.Y3();
                                if (billInputEntity2.getData().getType() == billInputTypeUi) {
                                    BillInputHeaderData header = billInputEntity2.getData().getHeader();
                                    HeaderStyling styling = header != null ? header.getStyling() : null;
                                    eVar = eVar2;
                                    observableField2 = observableField3;
                                    fVarE5.K.f(f.R3(header != null ? header.getTitle() : null, styling != null ? styling.getTitleColor() : null, styling != null ? styling.getTitleTypography() : null, "text_color_highest_emphasis", TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM));
                                    fVarE5.L.f(f.R3(header != 0 ? header.getSubtitle() : null, styling != 0 ? styling.getSubtitleColor() : null, styling != 0 ? styling.getSubtitleTypography() : null, "text_color_med_emphasis", TextStyleV2.BODY3_NEUTRAL_MEDIUM));
                                } else {
                                    eVar = eVar2;
                                    observableField2 = observableField3;
                                    f.W3(fVarE5.O, fVarE5.N);
                                }
                            } else {
                                eVar = eVar2;
                                observableField2 = observableField3;
                                if (listingCardEntity instanceof RestaurantOffersInfoEntity) {
                                    h hVar2 = new h((RestaurantOffersInfoEntity) listingCardEntity, str6, fVarE5.f45459g);
                                    bVar3.injectMembers(hVar2);
                                    hVar2.a();
                                    map.putAll(hVar2.f45477l);
                                    fVarE5.f45463k.f(hVar2);
                                } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a) {
                                    in.swiggy.android.tejas.feature.listing.cta.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity;
                                    CTA ctaB = aVar3.a().b();
                                    fVarE5.T = ctaB != null ? ctaB.getLink() : null;
                                    String strD = aVar3.a().d();
                                    CTA ctaB2 = aVar3.a().b();
                                    if (ctaB2 != null && (meta3 = ctaB2.getMeta()) != null && (ctaTextColor = meta3.getCtaTextColor()) != null) {
                                        str12 = ctaTextColor;
                                    }
                                    TextInfoV2 textInfoV3 = new TextInfoV2(strD, str12, null, 24);
                                    ObservableField observableField9 = fVarE5.R;
                                    if (textInfoV3.getTitle() != null) {
                                        observableField9.f(g0.c(textInfoV3));
                                    }
                                    if (com.google.android.play.core.appupdate.b.v0(strD)) {
                                        map.put("viewRxFlag", Boolean.TRUE);
                                    }
                                } else if (listingCardEntity instanceof CtaListEntity) {
                                    CtaListEntity ctaListEntity = (CtaListEntity) listingCardEntity;
                                    NudgeData nudges = ctaListEntity.getData().getNudges();
                                    if (nudges != null) {
                                        fVar = new in.swiggy.android.dodineoutwidgets.viewmodels.f(nudges, "DO-PayBill", (BusinessLine) null, 12);
                                        bVar2.injectMembers(fVar);
                                        fVar.n();
                                    } else {
                                        fVar = null;
                                    }
                                    linkedHashMap.put("pay_bill_cta_list_entity_missing", Boolean.FALSE);
                                    CTA cta3 = (CTA) CollectionsKt.firstOrNull(ctaListEntity.getData().getCta());
                                    String str13 = (cta3 == null || (text = cta3.getText()) == null) ? "" : text;
                                    CtaBehaviourType ctaBehaviourType = CtaBehaviourType.CTA_BEHAVIOUR_INVALID;
                                    String link = cta3 != null ? cta3.getLink() : null;
                                    String text3 = cta3 != null ? cta3.getText() : null;
                                    if (cta3 == null || (type = cta3.getType()) == null) {
                                        type = "primary";
                                    }
                                    in.swiggy.android.tejas.feature.listing.cta.model.a aVar4 = new in.swiggy.android.tejas.feature.listing.cta.model.a(new in.swiggy.android.tejas.feature.restaurant.model.a(str13, new CTA(link, text3, type, cta3 != null ? cta3.getSubText() : null, new CtaMetaInfo((Boolean) null, false, (cta3 == null || (meta2 = cta3.getMeta()) == null) ? null : meta2.getCtaBgColor(), (String) null, (cta3 == null || (meta = cta3.getMeta()) == null) ? null : meta.getCtaTextColor(), (String) null, (String) null, (String) null, (Long) null, (String) null, (PaddingInfo) null, (Float) null, (List) null, (List) null, (LabelFont) null, (CornerRadius) null, (Dimension) null, (List) null, (CtaPresentation) null, 524267, (DefaultConstructorMarker) null), null, null, null, null, null, null, null, 4064, null), ctaBehaviourType, null, null, ActionType.ACTION_TYPE_INVALID));
                                    CTA ctaB3 = aVar4.a().b();
                                    fVarE5.U = ctaB3 != null ? ctaB3.getLink() : null;
                                    in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l lVar = new in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l(aVar4, null, !zT, fVar != null ? fVar.F0() : null, 40);
                                    bVar.injectMembers(lVar);
                                    if (fVarE5.U != null) {
                                        lVar.f45822i.f(true);
                                    } else {
                                        bVar5.invoke("cta_exception");
                                    }
                                    fVarE5.f45464l.f(lVar);
                                } else if (listingCardEntity instanceof ScanWidgetEntity) {
                                    j jVar = new j((ScanWidgetEntity) listingCardEntity, str6);
                                    bVar4.injectMembers(jVar);
                                    jVar.init();
                                    fVarE5.f45465m.f(jVar);
                                }
                            }
                        }
                    }
                    eVar2 = eVar;
                    cVar2 = cVar;
                    observableField3 = observableField2;
                    list = list2;
                    i2 = i4;
                    it = it2;
                    zT = zT;
                    str5 = str5;
                    th = null;
                }
            } else {
                eVar2.g4();
                str = str5;
            }
            str2 = "success";
        } else {
            str = str5;
            if (fVar2 instanceof in.swiggy.android.tejas.g) {
                eVar2.g4();
            }
            str2 = LoggingConstants.FAILURE;
        }
        eVar2.T.f(false);
        if (!eVar2.A1) {
            HashMap mapE3 = p0.e(new Pair("status", str2));
            in.swiggy.android.perfmetrics.b bVar8 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(str, (Map) mapE3, false));
            eVar2.A1 = true;
        }
        return Unit.f87273a;
    }
}
