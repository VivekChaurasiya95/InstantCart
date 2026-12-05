package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.models.discount.StealDealDataSource;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.ProgressBarStyle;
import in.swiggy.android.instamart_base.product.StealDealComm;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.StealDealStatus;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButtonState;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class h2 extends h1 implements in.swiggy.android.imCart.listeners.o {
    public static final int A2 = in.swiggy.dls.im.componentkit.a.im_ck_steal_deal_bg;
    public static final int B2 = in.swiggy.dls.im.componentkit.a.im_ck_steal_deal_track_bg;
    public final IMProductWithAnalytics e2;
    public final AnalyticsData f2;
    public final Function0 g2;
    public final in.swiggy.android.imCart.y h2;
    public final in.swiggy.android.widget.instamart.item.dependencies.a i2;
    public final ItemWidgetType j2;
    public final ObservableField k2;
    public in.swiggy.dls.im.componentkit.items.z0 l2;
    public final StealDealInfo m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public final boolean q2;
    public androidx.concurrent.futures.q r2;
    public final boolean s2;
    public WeakReference t2;
    public boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public final ItemType y2;
    public final g2 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.imCart.y yVar2, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, ItemWidgetType itemWidgetType) {
        super(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, yVar, kVar2, false, cVar2, function3, observableInt, false, false, z, z2, aVar3, 6291456);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        itemWidgetType.getClass();
        this.e2 = iMProductWithAnalytics;
        this.f2 = analyticsData;
        this.g2 = function0;
        this.h2 = yVar2;
        this.i2 = aVar3;
        this.j2 = itemWidgetType;
        this.k2 = new ObservableField();
        Variation variation = (Variation) CollectionsKt.firstOrNull(this.d2.getVariations());
        this.m2 = variation != null ? variation.getStealDealInfo() : null;
        this.q2 = itemWidgetType == ItemWidgetType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM || itemWidgetType == ItemWidgetType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2;
        this.s2 = itemWidgetType == ItemWidgetType.VIEW_TYPE_SAMPLE_ITEM;
        this.y2 = ItemType.STEAL_DEAL;
        this.z2 = new g2(this);
    }

    public static int y2(int i2, String str) {
        TextColor textColorC = (str == null || StringsKt.T(str)) ? null : in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        return textColorC != null ? textColorC.getColorAttr() : i2;
    }

    public final void B2() {
        ArrayList arrayListX = null;
        Map mapZ1 = z1(EventType.CLICK, null);
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = this.f2;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        businessLine.getClass();
        if (mapZ1 != null) {
            HashMap mapR = androidx.appcompat.widget.a1.r(mapZ1);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayListX = in.swiggy.android.dagger.n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayListX.add(mapR);
        }
        ArrayList arrayList = arrayListX;
        IMProductWithAnalytics iMProductWithAnalytics = this.e2;
        Pair pair = new Pair("INSTAMART_PRODUCT_ID", iMProductWithAnalytics.getItem().getProductId());
        String frontSpinId = iMProductWithAnalytics.getFrontSpinId();
        if (frontSpinId == null) {
            frontSpinId = "";
        }
        in.swiggy.android.listingkit.interfaces.k.q(this.f74185k, "OPEN_MINI_PDP", null, kotlin.collections.p0.e(pair, new Pair("INSTAMART_SPIN_ID", frontSpinId)), arrayList, 2);
    }

    public final boolean D2(in.swiggy.android.imCart.models.discount.e eVar) {
        Map map;
        Map map2;
        if (eVar == null) {
            return false;
        }
        List<Variation> variations = this.d2.getVariations();
        if ((variations instanceof Collection) && variations.isEmpty()) {
            return false;
        }
        for (Variation variation : variations) {
            int discounted = (int) variation.getPrice().getDiscounted();
            String spinId = variation.getSpinId();
            if ((spinId == null || StringsKt.T(spinId) || (map = eVar.b) == null || (map2 = (Map) map.get(String.valueOf(discounted))) == null) ? false : map2.containsKey(spinId)) {
                return true;
            }
        }
        return false;
    }

    public final boolean E2(String str) {
        return CollectionsKt.N((Iterable) this.h2.c().getValue(), str);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        Map map;
        in.swiggy.android.dls.addbutton.g gVarQ0 = Q0(K1());
        in.swiggy.dls.im.componentkit.items.n0 n0VarN2 = n2();
        in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) this.k2.b;
        if (z0Var == null) {
            z0Var = null;
            StealDealInfo stealDealInfo = this.m2;
            if (stealDealInfo != null) {
                in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) this.h2.e().getValue();
                if (this.j2 == ItemWidgetType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2 && eVar != null && (((map = eVar.f52405a) == null || map.isEmpty()) && eVar.b == null && eVar.f52406c != StealDealDataSource.GET_CART)) {
                    z0Var = u2();
                } else {
                    String iconId = stealDealInfo.getStatusComm().getIconId();
                    String text = stealDealInfo.getStatusComm().getText();
                    Integer numValueOf = Integer.valueOf(stealDealInfo.getStatusComm().getProgressBarValue());
                    StealDealStatus status = stealDealInfo.getStatus();
                    boolean zG2 = G2();
                    StealDealStatus stealDealStatus = StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE;
                    boolean z = status == stealDealStatus && !((zG2 && this.n2) || (this.s2 && this.o2));
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(r6.getStatusComm().getTextColor(), "mc_lavender");
                    ProgressBarStyle progressBarStyle = r6.getProgressBarStyle();
                    int iY2 = y2(A2, progressBarStyle != null ? progressBarStyle.getBarColor() : null);
                    ProgressBarStyle progressBarStyle2 = r6.getProgressBarStyle();
                    z0Var = new in.swiggy.dls.im.componentkit.items.z0(iconId, text, numValueOf, z, textColorC, iY2, y2(B2, progressBarStyle2 != null ? progressBarStyle2.getTrackColor() : null), t2(stealDealInfo.getStatus() != stealDealStatus, E2(x2())), z2());
                }
                this.l2 = z0Var;
            }
        }
        in.swiggy.dls.im.componentkit.items.z0 z0Var2 = z0Var;
        IFeatureFlags iFeatureFlags = this.i2.f74126d;
        iFeatureFlags.getClass();
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarN2, null, null, null, null, null, null, null, 0, in.swiggy.android.dls.addbutton.g.a(gVarQ0, new in.swiggy.android.widget.cart.crouton.compose.p(27, this, gVarQ0), 0, Intrinsics.e(iFeatureFlags.getValue("add_to_cart_button_3x2_srp"), "green") ? AddItemButtonV2Variant.PRIMARY_BACKGROUND : AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, 261117), new e(this, 7), null, null, false, null, null, null, null, null, null, false, z0Var2, null, null, null, false, null, false, G2(), null, null, null, null, null, false, null, null, -393217, -16793601, 15);
    }

    public final boolean G2() {
        return this.q2 || D2((in.swiggy.android.imCart.models.discount.e) this.h2.e().getValue());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    public final void I2() {
        StealDealComm disabledToastMsg;
        String iconId;
        StealDealComm limitBreachToastMsg;
        StealDealComm limitBreachToastMsg2;
        StealDealComm limitBreachToastMsg3;
        in.swiggy.dls.im.componentkit.items.u0 u0Var;
        String strV2 = v2();
        in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) this.k2.b;
        if (z0Var == null) {
            z0Var = this.l2;
        }
        Boolean boolValueOf = (z0Var == null || (u0Var = z0Var.f84210h) == null) ? null : Boolean.valueOf(u0Var.f84166a);
        boolean zG2 = G2();
        StealDealInfo stealDealInfo = this.m2;
        if (zG2 && Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            if (stealDealInfo == null || (limitBreachToastMsg3 = stealDealInfo.getLimitBreachToastMsg()) == null) {
                iconId = null;
            } else {
                iconId = limitBreachToastMsg3.getIconId();
            }
        } else if (G2() && this.n2) {
            if (stealDealInfo == null || (limitBreachToastMsg2 = stealDealInfo.getLimitBreachToastMsg()) == null) {
                iconId = null;
            } else {
                iconId = limitBreachToastMsg2.getIconId();
            }
        } else if (this.s2 && this.o2) {
            if (stealDealInfo == null || (limitBreachToastMsg = stealDealInfo.getLimitBreachToastMsg()) == null) {
                iconId = null;
            } else {
                iconId = limitBreachToastMsg.getIconId();
            }
        } else if (stealDealInfo == null || (disabledToastMsg = stealDealInfo.getDisabledToastMsg()) == null) {
            iconId = null;
        } else {
            iconId = disabledToastMsg.getIconId();
        }
        N2(strV2, iconId, w2(null));
    }

    public final boolean J2(StealDealItemV3ViewModel$ReXPreselectTooltipKind stealDealItemV3ViewModel$ReXPreselectTooltipKind, Integer num) {
        String str;
        StealDealItemV3ViewModel$ReXPreselectTooltipKind stealDealItemV3ViewModel$ReXPreselectTooltipKind2;
        StealDealItemV3ViewModel$ReXPreselectTooltipKind stealDealItemV3ViewModel$ReXPreselectTooltipKind3;
        View view;
        String str2;
        String str3;
        Pair pair;
        String screenName;
        String str4;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        Price price;
        MaxSaverPrice maxSaverPrice;
        String value;
        AnalyticsData analyticsData = this.f2;
        InstamartProduct instamartProduct = this.d2;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.i2;
        in.swiggy.android.discovery.usecases.w wVar = ((in.swiggy.android.discovery.datamanager.c) aVar.t).J;
        if (!(wVar != null ? ((Boolean) wVar.invoke()).booleanValue() : false)) {
            int[] iArr = f2.f74208a;
            int i2 = iArr[stealDealItemV3ViewModel$ReXPreselectTooltipKind.ordinal()];
            if (i2 == 1) {
                str = "im_re_x_preselect_awareness_tooltip_shown";
            } else {
                if (i2 != 2) {
                    androidx.work.impl.model.p.j();
                    return false;
                }
                str = "im_re_x_preselect_interaction_tooltip_shown";
            }
            if (!aVar.f74131i.getBoolean(str, false) && G2() && this.q.b <= 0 && ((stealDealItemV3ViewModel$ReXPreselectTooltipKind != (stealDealItemV3ViewModel$ReXPreselectTooltipKind2 = StealDealItemV3ViewModel$ReXPreselectTooltipKind.AWARENESS) || !E2(x2())) && (stealDealItemV3ViewModel$ReXPreselectTooltipKind != (stealDealItemV3ViewModel$ReXPreselectTooltipKind3 = StealDealItemV3ViewModel$ReXPreselectTooltipKind.INTERACTION) || !in.swiggy.android.instamart_tooltip_kit.u.f54445e))) {
                WeakReference weakReference = this.t2;
                if (weakReference == null || (view = (View) weakReference.get()) == null) {
                    if (stealDealItemV3ViewModel$ReXPreselectTooltipKind != stealDealItemV3ViewModel$ReXPreselectTooltipKind2) {
                        return false;
                    }
                    this.v2 = true;
                    return false;
                }
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                InstamartToolTipUrls instamartToolTipUrlsH = in.swiggy.android.instamart_tooltip_kit.u.h(aVar.f74131i);
                InstamartToolTipUrls instamartToolTipUrlsL = in.swiggy.android.instamart_tooltip_kit.u.l(aVar.f74131i);
                int i3 = iArr[stealDealItemV3ViewModel$ReXPreselectTooltipKind.ordinal()];
                if (i3 == 1) {
                    str2 = instamartToolTipUrlsH.f57098e;
                } else {
                    if (i3 != 2) {
                        androidx.work.impl.model.p.j();
                        return false;
                    }
                    str2 = instamartToolTipUrlsH.f57099f;
                }
                int i4 = iArr[stealDealItemV3ViewModel$ReXPreselectTooltipKind.ordinal()];
                if (i4 == 1) {
                    str3 = instamartToolTipUrlsL.f57098e;
                } else {
                    if (i4 != 2) {
                        androidx.work.impl.model.p.j();
                        return false;
                    }
                    str3 = instamartToolTipUrlsL.f57099f;
                }
                String str5 = str3;
                int i5 = iArr[stealDealItemV3ViewModel$ReXPreselectTooltipKind.ordinal()];
                if (i5 == 1) {
                    pair = new Pair(ToolTipType.RE_X_PRESELECT_AWARENESS, CKToolTipType.RE_X_PRESELECT_AWARENESS);
                } else {
                    if (i5 != 2) {
                        androidx.work.impl.model.p.j();
                        return false;
                    }
                    pair = new Pair(ToolTipType.RE_X_PRESELECT_INTERACTION, CKToolTipType.RE_X_PRESELECT_INTERACTION);
                }
                ToolTipType toolTipType = (ToolTipType) pair.f87263a;
                CKToolTipType cKToolTipType = (CKToolTipType) pair.b;
                if (!StringsKt.T(str2)) {
                    String uniqueItemId = instamartProduct.getUniqueItemId();
                    ToolTipConfig toolTipConfigA = ((in.swiggy.android.instamart_tooltip_kit.m) this.W1.getF87262a()).a(cKToolTipType, null);
                    f fVar = stealDealItemV3ViewModel$ReXPreselectTooltipKind == stealDealItemV3ViewModel$ReXPreselectTooltipKind3 ? new f(view, 8) : null;
                    if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                        screenName = "Instamart";
                    }
                    String str6 = screenName;
                    String str7 = "-";
                    String str8 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "-" : value;
                    int i6 = iArr[stealDealItemV3ViewModel$ReXPreselectTooltipKind.ordinal()];
                    if (i6 == 1) {
                        str4 = "awareness";
                    } else {
                        if (i6 != 2) {
                            androidx.work.impl.model.p.j();
                            return false;
                        }
                        str4 = "interaction";
                    }
                    Variation variation = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                    if (variation == null || (price = variation.getPrice()) == null || (maxSaverPrice = price.getMaxSaverPrice()) == null || (strValueOf = String.valueOf(maxSaverPrice.getMov())) == null) {
                        strValueOf = "-";
                    }
                    StealDealInfo stealDealInfo = this.m2;
                    if (stealDealInfo != null && (strValueOf4 = String.valueOf(stealDealInfo.getMaxAllowedCampaignQuantity())) != null) {
                        str7 = strValueOf4;
                    }
                    in.swiggy.android.imCart.e0 cart = this.f74179e.getCart();
                    if (cart instanceof in.swiggy.android.imCart.c0) {
                        Iterator it = ((in.swiggy.android.imCart.c0) cart).f52017a.b.iterator();
                        int i7 = 0;
                        while (it.hasNext()) {
                            i7 += ((in.swiggy.android.imCart.data.l) it.next()).f52280i;
                        }
                        strValueOf2 = String.valueOf(i7);
                    } else {
                        strValueOf2 = "0";
                    }
                    if (num == null || (strValueOf3 = String.valueOf(num.intValue())) == null) {
                        strValueOf3 = String.valueOf(((Set) this.h2.c().getValue()).size());
                    }
                    ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, uniqueItemId, str5, toolTipConfigA, fVar, null, new AnalyticsData(str6, str8, null, "popup-impression", "popup-click", null, null, kotlin.collections.p0.g(new Pair("kind", str4), new Pair("campaignName", "RS_X_DEAL"), new Pair("mov", strValueOf), new Pair("max_items", str7), new Pair("cartValue", strValueOf2), new Pair("items_selected_num", strValueOf3), new Pair("ftue", "true"), new Pair("bl", "IM")), 100, null), Z1(), false, 288);
                    toolTipTargetData.e(view);
                    c2 c2Var = new c2(stealDealItemV3ViewModel$ReXPreselectTooltipKind, this, str);
                    int i8 = f2.f74208a[stealDealItemV3ViewModel$ReXPreselectTooltipKind.ordinal()];
                    if (i8 != 1) {
                        if (i8 != 2) {
                            androidx.work.impl.model.p.j();
                            return false;
                        }
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                        in.swiggy.android.instamart_tooltip_kit.u.C(toolTipTargetData, c2Var, aVar.f74131i, this.i2.f74126d);
                        return true;
                    }
                    this.w2 = true;
                    in.swiggy.android.instamart_tooltip_kit.q1 q1Var = (in.swiggy.android.instamart_tooltip_kit.q1) this.A1.getF87262a();
                    d2 d2Var = new d2(this, 0);
                    q1Var.f54418e = view;
                    q1Var.f54419f = c2Var;
                    q1Var.f54417d = toolTipTargetData;
                    q1Var.f54421h = d2Var;
                    q1Var.b(true);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003d  */
    public final void L2(Set set) {
        StealDealComm readyToOrderToastMsg;
        String text;
        StealDealComm readyToOrderToastMsg2;
        in.swiggy.dls.im.componentkit.items.u0 u0Var;
        StealDealComm readyToOrderToastMsg3;
        if (this.p2) {
            in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) this.k2.b;
            if (z0Var == null) {
                z0Var = this.l2;
            }
            int size = set.size();
            StealDealInfo stealDealInfo = this.m2;
            if (size >= (stealDealInfo != null ? stealDealInfo.getMaxAllowedCampaignQuantity() : 1) || this.n2) {
                String iconId = null;
                if (z0Var == null || (u0Var = z0Var.f84210h) == null || !u0Var.f84166a) {
                    if (stealDealInfo == null || (readyToOrderToastMsg = stealDealInfo.getReadyToOrderToastMsg()) == null) {
                        text = null;
                    } else {
                        text = readyToOrderToastMsg.getText();
                    }
                } else if (stealDealInfo == null || (readyToOrderToastMsg3 = stealDealInfo.getReadyToOrderToastMsg()) == null) {
                    text = null;
                } else {
                    text = readyToOrderToastMsg3.getPreselectText();
                }
                if (stealDealInfo != null && (readyToOrderToastMsg2 = stealDealInfo.getReadyToOrderToastMsg()) != null) {
                    iconId = readyToOrderToastMsg2.getIconId();
                }
                N2(text, iconId, w2(text));
            }
            this.p2 = false;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.dls.addbutton.n M0() {
        StealDealInfo stealDealInfo = this.m2;
        if (stealDealInfo == null) {
            return null;
        }
        StealDealStatus status = stealDealInfo.getStatus();
        boolean zG2 = G2();
        StealDealStatus stealDealStatus = StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE;
        boolean z = this.s2;
        return new in.swiggy.android.dls.addbutton.n(status == stealDealStatus && !((zG2 && this.n2) || (z && this.o2)), z ? Integer.MAX_VALUE : 1);
    }

    public final void N2(String str, String str2, AnalyticsData analyticsData) {
        if (str == null) {
            return;
        }
        androidx.concurrent.futures.q qVar = this.r2;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
        this.r2 = qVarA;
        kotlinx.coroutines.n.w(qVarA, null, null, new StealDealItemV3ViewModel$showStealDealToast$1(this, str, str2, analyticsData, null), 3);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final String P0() {
        Object failure;
        if (!this.s2) {
            return null;
        }
        AnalyticsData analyticsData = this.f2;
        String context = analyticsData != null ? analyticsData.getContext() : null;
        if (context == null) {
            return null;
        }
        if (StringsKt.T(context)) {
            context = null;
        }
        if (context == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new JSONObject(context).optString("adTrackingId");
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str = (String) failure;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.i2;
    }

    @Override // in.swiggy.android.imCart.listeners.o
    public final void U(Set set) {
        set.getClass();
        String strX2 = x2();
        if (strX2 == null) {
            return;
        }
        boolean zContains = set.contains(strX2);
        ObservableField observableField = this.k2;
        in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) observableField.b;
        if (z0Var == null && (z0Var = this.l2) == null) {
            return;
        }
        in.swiggy.dls.im.componentkit.items.selectButton.c cVarS2 = s2(set, zContains);
        in.swiggy.dls.im.componentkit.items.u0 u0Var = z0Var.f84210h;
        in.swiggy.dls.im.componentkit.items.u0 u0VarA = u0Var != null ? in.swiggy.dls.im.componentkit.items.u0.a(u0Var, cVarS2) : null;
        String str = z0Var.f84204a;
        String str2 = z0Var.b;
        Integer num = z0Var.f84205c;
        boolean z = z0Var.f84206d;
        TextColor textColor = z0Var.f84207e;
        int i2 = z0Var.f84208f;
        int i3 = z0Var.f84209g;
        boolean z2 = z0Var.f84211i;
        str.getClass();
        textColor.getClass();
        in.swiggy.dls.im.componentkit.items.z0 z0Var2 = new in.swiggy.dls.im.componentkit.items.z0(str, str2, num, z, textColor, i2, i3, u0VarA, z2);
        this.l2 = z0Var2;
        observableField.f(z0Var2);
        L2(set);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final ItemType X0() {
        return this.y2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        super.a0();
        J2(StealDealItemV3ViewModel$ReXPreselectTooltipKind.AWARENESS, null);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final void e2(List list) {
        Object next;
        Function0 function0;
        View view;
        CKToolTipType cKToolTipType;
        list.getClass();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            cKToolTipType = ((in.swiggy.dls.im.componentkit.items.tooltip.e) next).f84155a;
            if (cKToolTipType == CKToolTipType.RE_X_PRESELECT_AWARENESS) {
                break;
            }
        } while (cKToolTipType != CKToolTipType.RE_X_PRESELECT_INTERACTION);
        in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) next;
        if (eVar == null || (function0 = eVar.f84157d) == null || (view = (View) function0.invoke()) == null) {
            return;
        }
        this.t2 = new WeakReference(view);
        if (this.v2) {
            this.v2 = false;
            view.post(new Runnable() { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.e2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f74193a.J2(StealDealItemV3ViewModel$ReXPreselectTooltipKind.AWARENESS, null);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0197 A[PHI: r2
  0x0197: PHI (r2v2 in.swiggy.android.imCart.models.discount.c) = 
  (r2v1 in.swiggy.android.imCart.models.discount.c)
  (r2v1 in.swiggy.android.imCart.models.discount.c)
  (r2v1 in.swiggy.android.imCart.models.discount.c)
  (r2v6 in.swiggy.android.imCart.models.discount.c)
 binds: [B:115:0x019a, B:117:0x01a0, B:119:0x01a3, B:112:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x0199  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.imCart.listeners.o
    public final void h0(Map map) {
        boolean z;
        in.swiggy.android.imCart.models.discount.c cVar;
        String offerId;
        in.swiggy.android.imCart.models.discount.c cVarA;
        Object next;
        Price price;
        ProgressBarStyle progressBarStyle;
        ProgressBarStyle progressBarStyle2;
        StealDealComm statusComm;
        StealDealComm statusComm2;
        StealDealComm statusComm3;
        String text;
        StealDealComm statusComm4;
        String iconId;
        InstamartProduct instamartProduct = this.d2;
        String productId = instamartProduct.getProductId();
        ItemType itemType = ItemType.STEAL_DEAL;
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        this.q.f(kVar.A3(productId, itemType));
        in.swiggy.android.imCart.e0 cart = kVar.getCart();
        boolean zIsEmpty = cart instanceof in.swiggy.android.imCart.c0 ? ((in.swiggy.android.imCart.c0) cart).f52017a.b.isEmpty() : false;
        in.swiggy.android.imCart.y yVar = this.h2;
        in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) yVar.e().getValue();
        boolean z2 = this.q2 || D2(eVar);
        if (z2) {
            if ((eVar != null ? eVar.b : null) != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        int i2 = B2;
        int i3 = A2;
        boolean z3 = this.s2;
        ObservableField observableField = this.k2;
        StealDealInfo stealDealInfo = this.m2;
        if (zIsEmpty && !z && (!z2 || map == null || map.isEmpty())) {
            String str = (stealDealInfo == null || (statusComm4 = stealDealInfo.getStatusComm()) == null || (iconId = statusComm4.getIconId()) == null) ? "" : iconId;
            String str2 = (stealDealInfo == null || (statusComm3 = stealDealInfo.getStatusComm()) == null || (text = statusComm3.getText()) == null) ? "" : text;
            Integer numValueOf = Integer.valueOf((stealDealInfo == null || (statusComm2 = stealDealInfo.getStatusComm()) == null) ? 0 : statusComm2.getProgressBarValue());
            StealDealStatus status = stealDealInfo != null ? stealDealInfo.getStatus() : null;
            StealDealStatus stealDealStatus = StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE;
            observableField.f(new in.swiggy.dls.im.componentkit.items.z0(str, str2, numValueOf, status == stealDealStatus && !((z2 && this.n2) || (z3 && this.o2)), in.swiggy.android.dlsutils.e.c((stealDealInfo == null || (statusComm = stealDealInfo.getStatusComm()) == null) ? null : statusComm.getTextColor(), "mc_lavender"), y2(i3, (stealDealInfo == null || (progressBarStyle2 = stealDealInfo.getProgressBarStyle()) == null) ? null : progressBarStyle2.getBarColor()), y2(i2, (stealDealInfo == null || (progressBarStyle = stealDealInfo.getProgressBarStyle()) == null) ? null : progressBarStyle.getTrackColor()), t2((stealDealInfo != null ? stealDealInfo.getStatus() : null) != stealDealStatus, E2(x2())), z2()));
            return;
        }
        if (z2) {
            if ((eVar != null ? eVar.b : null) != null) {
                Iterator it = instamartProduct.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Variation variation = (Variation) next;
                    Iterator it2 = it;
                    if (kVar.W1(variation.getItemId(), variation.getSpinId(), ItemType.STEAL_DEAL) > 0) {
                        break;
                    } else {
                        it = it2;
                    }
                }
                Variation variation2 = (Variation) next;
                if (variation2 != null) {
                    cVarA = eVar.a((int) variation2.getPrice().getDiscounted(), variation2.getSpinId());
                    cVar = null;
                } else {
                    Variation variation3 = this.s;
                    if (variation3 == null) {
                        variation3 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                    }
                    if (variation3 == null || (price = variation3.getPrice()) == null) {
                        cVar = null;
                        cVarA = cVar;
                    } else {
                        cVar = null;
                        cVarA = eVar.a((int) price.getDiscounted(), null);
                    }
                }
            } else {
                cVar = null;
                if (stealDealInfo != null) {
                    cVarA = cVar;
                } else {
                    cVarA = cVar;
                }
            }
        } else {
            cVar = null;
            if (stealDealInfo != null || (offerId = stealDealInfo.getOfferId()) == null || map == null) {
                cVarA = cVar;
            } else {
                cVarA = (in.swiggy.android.imCart.models.discount.c) map.get(offerId);
            }
        }
        if (cVarA != null) {
            Boolean bool = cVarA.f52400d;
            if (stealDealInfo != null) {
                if (z2) {
                    this.n2 = Intrinsics.e(cVarA.f52402f, Boolean.TRUE);
                    L2((Set) yVar.c().getValue());
                }
                if (z3) {
                    this.o2 = Intrinsics.e(cVarA.f52403g, Boolean.TRUE);
                }
                String str3 = cVarA.f52401e;
                String str4 = str3 == null ? "" : str3;
                String str5 = cVarA.f52398a;
                Integer num = cVarA.b;
                Integer numValueOf2 = Integer.valueOf(num != null ? num.intValue() : 0);
                Boolean bool2 = Boolean.TRUE;
                boolean z4 = Intrinsics.e(bool, bool2) && !((z2 && this.n2) || (z3 && this.o2));
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(stealDealInfo.getStatusComm().getTextColor(), "mc_lavender");
                ProgressBarStyle progressBarStyle3 = stealDealInfo.getProgressBarStyle();
                int iY2 = y2(i3, progressBarStyle3 != null ? progressBarStyle3.getBarColor() : cVar);
                ProgressBarStyle progressBarStyle4 = stealDealInfo.getProgressBarStyle();
                observableField.f(new in.swiggy.dls.im.componentkit.items.z0(str4, str5, numValueOf2, z4, textColorC, iY2, y2(i2, progressBarStyle4 != null ? progressBarStyle4.getTrackColor() : cVar), t2(!Intrinsics.e(bool, bool2), E2(x2())), z2()));
                return;
            }
        }
        if (z2) {
            this.n2 = false;
        }
        if (z3) {
            this.o2 = false;
        }
        if (stealDealInfo != null) {
            observableField.f(u2());
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        Map map;
        super.init();
        in.swiggy.android.imCart.y yVar = this.h2;
        in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) yVar.e().getValue();
        if (eVar != null && ((map = eVar.f52405a) != null || eVar.b != null)) {
            h0(map);
        }
        U((Set) yVar.c().getValue());
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        androidx.concurrent.futures.q qVar = this.r2;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final String p1() {
        if (this.s2) {
            return "SAMPLING";
        }
        String str = !G2() ? "SLASHED_DEAL" : null;
        return str == null ? "RS_X_DEAL" : str;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final void q() {
        super.q();
        if (this.u2) {
            return;
        }
        J2(StealDealItemV3ViewModel$ReXPreselectTooltipKind.AWARENESS, null);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1
    public final View.OnClickListener q2() {
        return new v(this, 4);
    }

    public final void r2(HashMap map) {
        Price price;
        if (!G2()) {
            if (this.s2) {
                map.put("sampleState", z2() ? "locked" : "unlocked");
                return;
            }
            return;
        }
        Variation variation = (Variation) CollectionsKt.firstOrNull(this.d2.getVariations());
        if (variation != null && (price = variation.getPrice()) != null) {
            map.put("shown_price", String.valueOf(price.getDiscounted()));
            map.put("actual_price", String.valueOf(price.getActual()));
        }
        map.put("itemWidgetType", this.j2.name());
        map.put("isLoggedIn", String.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) this.i2.C).T()));
    }

    public final in.swiggy.dls.im.componentkit.items.selectButton.c s2(Set set, boolean z) {
        SelectableButtonState selectableButtonState;
        int size = set.size();
        StealDealInfo stealDealInfo = this.m2;
        boolean z2 = size >= (stealDealInfo != null ? stealDealInfo.getMaxAllowedCampaignQuantity() : 1);
        if (z) {
            selectableButtonState = SelectableButtonState.ICON_ENABLED;
        } else {
            selectableButtonState = z2 ? SelectableButtonState.TEXT_DISABLED : SelectableButtonState.TEXT_ENABLED;
        }
        return new in.swiggy.dls.im.componentkit.items.selectButton.c(selectableButtonState, "Select", new StealDealItemV3ViewModel$buildPreSelectButtonModel$1(0, this, h2.class, "handlePreSelectToggle", "handlePreSelectToggle()V", 0), new StealDealItemV3ViewModel$buildPreSelectButtonModel$2(0, this, h2.class, "launchToast", "launchToast()V", 0));
    }

    public final in.swiggy.dls.im.componentkit.items.u0 t2(boolean z, boolean z2) {
        if (this.j2 == ItemWidgetType.VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2) {
            return new in.swiggy.dls.im.componentkit.items.u0(z, s2((Set) this.h2.c().getValue(), z2));
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final Map u1(LinkedHashMap linkedHashMap) {
        boolean z;
        String strV2;
        HashMap map = new HashMap();
        map.putAll(linkedHashMap);
        ObservableField observableField = this.k2;
        in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) observableField.b;
        if (z0Var != null) {
            z = z0Var.f84206d;
        } else {
            StealDealInfo stealDealInfo = this.m2;
            z = (stealDealInfo != null ? stealDealInfo.getStatus() : null) == StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE && !((G2() && this.n2) || (this.s2 && this.o2));
        }
        map.put("claimable", String.valueOf(z));
        map.put("itemType", p1());
        in.swiggy.dls.im.componentkit.items.z0 z0Var2 = (in.swiggy.dls.im.componentkit.items.z0) observableField.b;
        if ((z0Var2 == null || (strV2 = z0Var2.b) == null) && (strV2 = v2()) == null) {
            strV2 = "";
        }
        map.put("deficitMovText", strV2);
        r2(map);
        return map;
    }

    public final in.swiggy.dls.im.componentkit.items.z0 u2() {
        StealDealInfo stealDealInfo = this.m2;
        if (stealDealInfo == null) {
            return null;
        }
        String iconId = stealDealInfo.getStatusComm().getIconId();
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(stealDealInfo.getStatusComm().getTextColor(), "mc_lavender");
        ProgressBarStyle progressBarStyle = stealDealInfo.getProgressBarStyle();
        int iY2 = y2(A2, progressBarStyle != null ? progressBarStyle.getBarColor() : null);
        ProgressBarStyle progressBarStyle2 = stealDealInfo.getProgressBarStyle();
        return new in.swiggy.dls.im.componentkit.items.z0(iconId, "The deal is temporarily unavailable", null, false, textColorC, iY2, y2(B2, progressBarStyle2 != null ? progressBarStyle2.getTrackColor() : null), t2(false, false), z2());
    }

    public final String v2() {
        StealDealComm disabledToastMsg;
        StealDealComm limitBreachToastMsg;
        StealDealComm limitBreachToastMsg2;
        StealDealComm limitBreachToastMsg3;
        in.swiggy.dls.im.componentkit.items.u0 u0Var;
        in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) this.k2.b;
        if (z0Var == null) {
            z0Var = this.l2;
        }
        Boolean boolValueOf = (z0Var == null || (u0Var = z0Var.f84210h) == null) ? null : Boolean.valueOf(u0Var.f84166a);
        boolean zG2 = G2();
        StealDealInfo stealDealInfo = this.m2;
        if (zG2 && Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            if (stealDealInfo == null || (limitBreachToastMsg3 = stealDealInfo.getLimitBreachToastMsg()) == null) {
                return null;
            }
            return limitBreachToastMsg3.getPreselectText();
        }
        if (G2() && this.n2) {
            if (stealDealInfo == null || (limitBreachToastMsg2 = stealDealInfo.getLimitBreachToastMsg()) == null) {
                return null;
            }
            return limitBreachToastMsg2.getText();
        }
        if (this.s2 && this.o2) {
            if (stealDealInfo == null || (limitBreachToastMsg = stealDealInfo.getLimitBreachToastMsg()) == null) {
                return null;
            }
            return limitBreachToastMsg.getText();
        }
        if (stealDealInfo == null || (disabledToastMsg = stealDealInfo.getDisabledToastMsg()) == null) {
            return null;
        }
        return disabledToastMsg.getText();
    }

    public final AnalyticsData w2(String str) {
        String itemId;
        AnalyticsData analyticsData = this.f2;
        if (analyticsData == null) {
            return null;
        }
        String screenName = analyticsData.getScreenName();
        Variation variation = (Variation) CollectionsKt.firstOrNull(this.e2.getItem().getVariations());
        if (variation == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        Pair pair = new Pair("itemId", itemId);
        if (str == null) {
            in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) this.k2.b;
            str = z0Var != null ? z0Var.b : null;
            if (str == null && (str = v2()) == null) {
                str = "";
            }
        }
        HashMap mapE = kotlin.collections.p0.e(pair, new Pair("deficitMovText", str), new Pair("itemType", p1()));
        if (G2()) {
            mapE.put("maxItemsReached", String.valueOf(this.n2));
        }
        if (this.s2) {
            mapE.put("maxItemsReached", String.valueOf(this.o2));
        }
        r2(mapE);
        return new AnalyticsData(screenName, null, null, "impression-deal-locked-warning", null, null, null, mapE, 118, null);
    }

    public final String x2() {
        String spinId;
        Variation variation = this.s;
        if (variation != null && (spinId = variation.getSpinId()) != null) {
            return spinId;
        }
        Variation variation2 = (Variation) CollectionsKt.firstOrNull(this.d2.getVariations());
        if (variation2 != null) {
            return variation2.getSpinId();
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        Function1 function1;
        super.z0();
        if (this.w2) {
            ((in.swiggy.android.instamart_tooltip_kit.q1) this.A1.getF87262a()).b(false);
            if (!in.swiggy.android.instamart_tooltip_kit.u.f54445e || (function1 = this.P) == null) {
                return;
            }
            function1.invoke(in.swiggy.android.widget.instamart.item.kit.d.f74369a);
        }
    }

    public final boolean z2() {
        StealDealInfo stealDealInfo;
        return (!this.s2 || (stealDealInfo = this.m2) == null || stealDealInfo.getRnrThresholdCrossed()) ? false : true;
    }
}
