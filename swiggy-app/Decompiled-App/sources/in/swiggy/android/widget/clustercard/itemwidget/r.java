package in.swiggy.android.widget.clustercard.itemwidget;

import android.content.SharedPreferences;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.PreselectStatus;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.StealDealComm;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.StealDealStatus;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_tooltip_kit.q1;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButtonSize;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButtonState;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends v implements in.swiggy.android.imCart.listeners.b {
    public u0 A;
    public u0 B;
    public Boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public WeakReference H;
    public Function0 I;
    public boolean J;
    public u1 K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final in.swiggy.android.imCart.y t;
    public final in.swiggy.android.widget.instamart.item.kit.helpers.l u;
    public final in.swiggy.android.widget.instamart.item.dependencies.a v;
    public final Function1 w;
    public final Function0 x;
    public final ObservableField y;
    public final StealDealInfo z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i2, String str, ItemWidgetEntity itemWidgetEntity, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.imCart.listeners.k kVar2, in.swiggy.android.listingkit.interfaces.k kVar3, IFeatureFlags iFeatureFlags, in.swiggy.android.imCart.y yVar, in.swiggy.android.widget.instamart.item.kit.helpers.l lVar, int i3, com.moengage.core.internal.data.reports.j jVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.k kVar4, HashMap map, in.swiggy.android.widget.instamart.item.dependencies.a aVar2, Function1 function1, Function0 function0) {
        super(i2, str, itemWidgetEntity, jVar, iVar, kVar, kVar2, kVar3, iFeatureFlags, i3, jVar2, aVar, kVar4, map);
        str.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        yVar.getClass();
        aVar.getClass();
        kVar4.getClass();
        function0.getClass();
        this.t = yVar;
        this.u = lVar;
        this.v = aVar2;
        this.w = function1;
        this.x = function0;
        this.y = new ObservableField();
        Variation variation = (Variation) CollectionsKt.firstOrNull(d1().getVariations());
        this.z = variation != null ? variation.getStealDealInfo() : null;
        int i4 = 1;
        this.L = LazyKt.lazy(new in.swiggy.android.widget.cart.crouton.compose.p(i4, this, iFeatureFlags));
        this.M = LazyKt.lazy(new o(this, i4));
        this.N = LazyKt.lazy(new l(2, iFeatureFlags));
        this.O = LazyKt.lazy(new l(3, iFeatureFlags));
    }

    public static in.swiggy.dls.im.componentkit.items.selectButton.c X0(r rVar, boolean z, Set set, int i2) {
        SelectableButtonState selectableButtonState;
        if ((i2 & 2) != 0) {
            set = (Set) rVar.t.c().getValue();
        }
        int size = set.size();
        StealDealInfo stealDealInfo = rVar.z;
        int i3 = 0;
        boolean z2 = size >= (stealDealInfo != null ? stealDealInfo.getMaxAllowedCampaignQuantity() : 1);
        if (z) {
            selectableButtonState = SelectableButtonState.ICON_ENABLED;
        } else {
            selectableButtonState = (z2 || PreselectStatus.PRESELECT_STATUS_DISABLED == null) ? SelectableButtonState.TEXT_DISABLED : SelectableButtonState.TEXT_ENABLED;
        }
        return new in.swiggy.dls.im.componentkit.items.selectButton.c(selectableButtonState, "Select", new o(rVar, i3), new o(rVar, 3), TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, SelectableButtonSize.SMALL, in.swiggy.dls.im.componentkit.c.im_ck_selectable_button_enabled_bg);
    }

    public static u0 Y0(r rVar, boolean z, boolean z2) {
        return new u0(z, X0(rVar, z2, null, 2));
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v
    public final ObservableField F0() {
        return this.y;
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v
    public final Map I0() {
        String itemId;
        Variation variation = (Variation) CollectionsKt.firstOrNull(this.f69426c.getData().getItem().getVariations());
        if (variation == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        Pair pair = new Pair("itemId", itemId);
        String strA1 = a1();
        return p0.g(pair, new Pair("deficitMovText", strA1 != null ? strA1 : ""), new Pair("maxItemsReached", String.valueOf(this.E)), new Pair("claimable", String.valueOf(h1())), new Pair("itemType", "VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2"));
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v
    public final LinkedHashMap R0() {
        String screenName;
        ArrayList arrayListX;
        LinkedHashMap linkedHashMapU0 = U0(EventType.CLICK);
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        InstamartProduct item = itemWidgetEntity.getData().getItem();
        Variation variationK0 = K0(item);
        if (variationK0 == null) {
            return linkedHashMapU0;
        }
        HashMap mapE = p0.e(new Pair("INSTAMART_PRODUCT_ID", item.getProductId()));
        String parentProductId = item.getParentProductId();
        if (parentProductId != null) {
        }
        mapE.put("INSTAMART_SPIN_ID", variationK0.getSpinId());
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = itemWidgetEntity.getAnalyticsData();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.b;
        }
        businessLine.getClass();
        if (linkedHashMapU0 != null) {
            HashMap map = new HashMap();
            map.putAll(linkedHashMapU0);
            if (screenName != null) {
                map.put("screenName", screenName);
            }
            arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayListX.add(map);
        } else {
            arrayListX = null;
        }
        this.f69431h.h("OPEN_MINI_PDP", null, arrayListX, mapE);
        return linkedHashMapU0;
    }

    public final String a1() {
        StealDealComm disabledToastMsg;
        StealDealComm limitBreachToastMsg;
        StealDealComm limitBreachToastMsg2;
        u0 u0Var = this.A;
        if (u0Var == null) {
            u0Var = this.B;
        }
        boolean zE = Intrinsics.e(u0Var != null ? Boolean.valueOf(u0Var.f84166a) : null, Boolean.TRUE);
        StealDealInfo stealDealInfo = this.z;
        if (zE) {
            if (stealDealInfo == null || (limitBreachToastMsg2 = stealDealInfo.getLimitBreachToastMsg()) == null) {
                return null;
            }
            return limitBreachToastMsg2.getPreselectText();
        }
        if (this.E) {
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

    public final InstamartProduct d1() {
        return this.f69426c.getData().getItem();
    }

    public final String f1() {
        Variation variation;
        String spinId;
        InstamartProduct instamartProductD1 = d1();
        if (!n0.A(instamartProductD1)) {
            Iterator<T> it = instamartProductD1.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    variation = instamartProductD1.getVariations().get(0);
                    break;
                }
                variation = (Variation) it.next();
            } while (!variation.isListingVariant());
        } else {
            variation = null;
        }
        if (variation != null && (spinId = variation.getSpinId()) != null) {
            return spinId;
        }
        Variation variation2 = (Variation) CollectionsKt.firstOrNull(d1().getVariations());
        if (variation2 != null) {
            return variation2.getSpinId();
        }
        return null;
    }

    public final boolean h1() {
        Boolean bool = this.C;
        if (bool != null) {
            return bool.booleanValue();
        }
        StealDealInfo stealDealInfo = this.z;
        return (stealDealInfo != null ? stealDealInfo.getStatus() : null) == StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE && !this.E;
    }

    public final boolean i1(String str) {
        return str != null && ((Set) this.t.c().getValue()).contains(str);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        in.swiggy.android.imCart.y yVar = this.t;
        in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) yVar.e().getValue();
        m1(eVar != null ? eVar.f52405a : null);
        l1((Set) yVar.c().getValue());
        this.G = this.f69430g.A3(d1().getProductId(), ItemType.STEAL_DEAL);
        U0(EventType.IMPRESSION);
        V0();
        q1();
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null) {
            return;
        }
        u1 u1Var = this.K;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.K = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ItemWidgetReXStoreViewModel$initReactiveFlows$1(this, null), 3);
    }

    public final void k1() {
        StealDealComm disabledToastMsg;
        StealDealComm limitBreachToastMsg;
        StealDealComm limitBreachToastMsg2;
        String strA1 = a1();
        u0 u0Var = this.A;
        if (u0Var == null) {
            u0Var = this.B;
        }
        String iconId = null;
        boolean zE = Intrinsics.e(u0Var != null ? Boolean.valueOf(u0Var.f84166a) : null, Boolean.TRUE);
        StealDealInfo stealDealInfo = this.z;
        if (zE) {
            if (stealDealInfo != null && (limitBreachToastMsg2 = stealDealInfo.getLimitBreachToastMsg()) != null) {
                iconId = limitBreachToastMsg2.getIconId();
            }
        } else if (this.E) {
            if (stealDealInfo != null && (limitBreachToastMsg = stealDealInfo.getLimitBreachToastMsg()) != null) {
                iconId = limitBreachToastMsg.getIconId();
            }
        } else if (stealDealInfo != null && (disabledToastMsg = stealDealInfo.getDisabledToastMsg()) != null) {
            iconId = disabledToastMsg.getIconId();
        }
        x1(strA1, iconId);
    }

    public final void l1(Set set) {
        String strF1 = f1();
        if (strF1 == null) {
            return;
        }
        in.swiggy.dls.im.componentkit.items.selectButton.c cVarX0 = X0(this, set.contains(strF1), set, 4);
        u0 u0Var = this.A;
        if (u0Var != null) {
            u0 u0VarA = u0.a(u0Var, cVarX0);
            this.A = u0VarA;
            this.B = u0VarA;
            u1(set);
            q1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(Map map) {
        String offerId;
        Object next;
        Variation variation;
        Price price;
        Variation variation2;
        String productId = d1().getProductId();
        ItemType itemType = ItemType.STEAL_DEAL;
        in.swiggy.android.imCart.listeners.k kVar = this.f69430g;
        this.G = kVar.A3(productId, itemType);
        e0 cart = kVar.getCart();
        boolean z = false;
        boolean zIsEmpty = cart instanceof c0 ? ((c0) cart).f52017a.b.isEmpty() : false;
        in.swiggy.android.imCart.y yVar = this.t;
        in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) yVar.e().getValue();
        in.swiggy.android.imCart.models.discount.c cVarA = null;
        cVarA = null;
        cVarA = null;
        cVarA = null;
        cVarA = null;
        Object[] objArr = (eVar != null ? eVar.b : null) != null;
        StealDealInfo stealDealInfo = this.z;
        if (!zIsEmpty || (!(map == null || map.isEmpty()) || objArr == true)) {
            in.swiggy.android.imCart.models.discount.e eVar2 = (in.swiggy.android.imCart.models.discount.e) yVar.e().getValue();
            if ((eVar2 != null ? eVar2.b : null) != null) {
                Iterator<T> it = d1().getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        variation2 = (Variation) next;
                    }
                } while (kVar.W1(variation2.getItemId(), variation2.getSpinId(), ItemType.STEAL_DEAL) <= 0);
                Variation variation3 = (Variation) next;
                if (variation3 != null) {
                    cVarA = eVar2.a((int) variation3.getPrice().getDiscounted(), variation3.getSpinId());
                } else {
                    InstamartProduct instamartProductD1 = d1();
                    if (!n0.A(instamartProductD1)) {
                        Iterator<T> it2 = instamartProductD1.getVariations().iterator();
                        do {
                            if (!it2.hasNext()) {
                                variation = instamartProductD1.getVariations().get(0);
                                break;
                            }
                            variation = (Variation) it2.next();
                        } while (!variation.isListingVariant());
                    } else {
                        variation = null;
                    }
                    if (variation == null) {
                        variation = (Variation) CollectionsKt.firstOrNull(d1().getVariations());
                    }
                    if (variation != null && (price = variation.getPrice()) != null) {
                        cVarA = eVar2.a((int) price.getDiscounted(), null);
                    }
                }
            } else if (stealDealInfo != null && (offerId = stealDealInfo.getOfferId()) != null && map != null) {
                cVarA = (in.swiggy.android.imCart.models.discount.c) map.get(offerId);
            }
            if (cVarA != null) {
                Boolean bool = cVarA.f52400d;
                this.D = false;
                Boolean bool2 = cVarA.f52402f;
                Boolean bool3 = Boolean.TRUE;
                this.E = Intrinsics.e(bool2, bool3);
                u1((Set) yVar.c().getValue());
                this.A = Y0(this, !Intrinsics.e(bool, bool3), i1(f1()));
                if (Intrinsics.e(bool, bool3) && !this.E) {
                    z = true;
                }
                this.C = Boolean.valueOf(z);
                this.B = this.A;
            } else {
                this.E = false;
                if (stealDealInfo != null) {
                    this.D = true;
                    u0 u0VarY0 = Y0(this, false, false);
                    this.A = u0VarY0;
                    this.C = Boolean.FALSE;
                    this.B = u0VarY0;
                }
            }
        } else {
            this.D = false;
            this.A = Y0(this, (stealDealInfo != null ? stealDealInfo.getStatus() : null) != StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE, i1(f1()));
            this.C = Boolean.valueOf(h1());
            this.B = this.A;
        }
        q1();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0013 A[EDGE_INSN: B:6:0x0013->B:41:0x00ab BREAK  A[LOOP:0: B:8:0x001a->B:48:?]] */
    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        boolean zE = true;
        if (!(iVar instanceof in.swiggy.android.imCart.operations.b)) {
            if (!(iVar instanceof in.swiggy.android.imCart.operations.d)) {
                if (!(iVar instanceof in.swiggy.android.imCart.operations.e)) {
                    if (!(iVar instanceof in.swiggy.android.imCart.operations.f)) {
                        if (iVar instanceof in.swiggy.android.imCart.operations.g) {
                            ArrayList arrayList = ((in.swiggy.android.imCart.operations.g) iVar).f52430a;
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            Iterator it = arrayList.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) it.next()).f52273a, d1().getProductId()));
                        } else if (!(iVar instanceof in.swiggy.android.imCart.operations.c) && !(iVar instanceof in.swiggy.android.imCart.operations.h)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        zE = false;
                        break;
                    }
                    zE = Intrinsics.e(((in.swiggy.android.imCart.operations.f) iVar).f52421a, d1().getProductId());
                } else {
                    this.E = false;
                    zE = Intrinsics.e(((in.swiggy.android.imCart.operations.e) iVar).f52417a, d1().getProductId());
                }
            } else {
                this.E = false;
                if (this.G <= 0) {
                    zE = false;
                    break;
                }
            }
        } else {
            ArrayList arrayList2 = ((in.swiggy.android.imCart.operations.b) iVar).f52410a;
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        zE = false;
                        break;
                    }
                } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) it2.next()).f52273a, d1().getProductId()));
            } else {
                zE = false;
                break;
            }
        }
        if (zE) {
            this.G = this.f69430g.A3(d1().getProductId(), ItemType.STEAL_DEAL);
            q1();
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.K;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.K = null;
        super.onRelease();
    }

    public final void p1(IMProductWithAnalytics iMProductWithAnalytics) {
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        Boolean bool = (Boolean) this.N.getF87262a();
        bool.getClass();
        this.f69431h.h("OPEN_VARIANT_SELECTION", null, null, p0.e(pair, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", bool)));
    }

    public final void q1() {
        Variation variation;
        Object bVar;
        Object cVar;
        InstamartProduct instamartProductD1 = d1();
        boolean z = false;
        if (!n0.A(instamartProductD1)) {
            Iterator<T> it = instamartProductD1.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    variation = instamartProductD1.getVariations().get(0);
                    break;
                }
                variation = (Variation) it.next();
            } while (!variation.isListingVariant());
        } else {
            variation = null;
        }
        if (variation == null) {
            return;
        }
        if (variation.getInStock() && d1().getInStock() && d1().isAvailable()) {
            z = true;
        }
        u0 u0Var = this.A;
        if (u0Var == null) {
            u0Var = this.B;
        }
        if (z) {
            int i2 = 4;
            if (u0Var == null || !u0Var.f84166a) {
                int i3 = this.G;
                if (i3 == 0 && (this.E || this.D)) {
                    cVar = new c(new ItemWidgetReXStoreViewModel$setActionButton$button$2(0, this, r.class, "launchToast", "launchToast()V", 0));
                } else {
                    bVar = new b(i3, new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.u.f43985c, new o(this, i2), new o(this, 5), new o(this, 6), null, i3, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, null, null, null, null, null, this.z != null ? new in.swiggy.android.dls.addbutton.n(h1(), 1) : null, null, 195328));
                }
            } else {
                cVar = new d(X0(this, i1(f1()), (Set) this.t.c().getValue(), 4), new ItemWidgetReXStoreViewModel$setActionButton$button$1(1, this, r.class, "onToolTipTargetsLocked", "onToolTipTargetsLocked(Ljava/util/List;)V", 0));
            }
            bVar = cVar;
        } else {
            bVar = e.f69359a;
        }
        this.y.f(bVar);
    }

    public final boolean s1(ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind itemWidgetReXStoreViewModel$ReXPreselectTooltipKind, Integer num) {
        final String str;
        ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind itemWidgetReXStoreViewModel$ReXPreselectTooltipKind2;
        WeakReference weakReference;
        View view;
        String str2;
        String str3;
        Pair pair;
        String screenName;
        String str4;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        ArrayList arrayList;
        String strValueOf4;
        Price price;
        MaxSaverPrice maxSaverPrice;
        String value;
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        final in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.v;
        if (aVar != null) {
            SharedPreferences sharedPreferences = aVar.f74131i;
            in.swiggy.android.discovery.usecases.w wVar = ((in.swiggy.android.discovery.datamanager.c) aVar.t).J;
            if (!(wVar != null ? ((Boolean) wVar.invoke()).booleanValue() : false) && ((Boolean) this.x.invoke()).booleanValue()) {
                int[] iArr = q.f69387a;
                int i2 = iArr[itemWidgetReXStoreViewModel$ReXPreselectTooltipKind.ordinal()];
                int i3 = 1;
                if (i2 == 1) {
                    str = "im_re_x_preselect_awareness_tooltip_shown";
                } else {
                    if (i2 != 2) {
                        androidx.work.impl.model.p.j();
                        return false;
                    }
                    str = "im_re_x_preselect_interaction_tooltip_shown";
                }
                if (!sharedPreferences.getBoolean(str, false) && this.G <= 0 && ((itemWidgetReXStoreViewModel$ReXPreselectTooltipKind != ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind.AWARENESS || !i1(f1())) && ((itemWidgetReXStoreViewModel$ReXPreselectTooltipKind != (itemWidgetReXStoreViewModel$ReXPreselectTooltipKind2 = ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind.INTERACTION) || !in.swiggy.android.instamart_tooltip_kit.u.f54445e) && (weakReference = this.H) != null && (view = (View) weakReference.get()) != null))) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    InstamartToolTipUrls instamartToolTipUrlsH = in.swiggy.android.instamart_tooltip_kit.u.h(sharedPreferences);
                    InstamartToolTipUrls instamartToolTipUrlsL = in.swiggy.android.instamart_tooltip_kit.u.l(sharedPreferences);
                    int i4 = iArr[itemWidgetReXStoreViewModel$ReXPreselectTooltipKind.ordinal()];
                    if (i4 == 1) {
                        str2 = instamartToolTipUrlsH.f57098e;
                    } else {
                        if (i4 != 2) {
                            androidx.work.impl.model.p.j();
                            return false;
                        }
                        str2 = instamartToolTipUrlsH.f57099f;
                    }
                    if (!StringsKt.T(str2)) {
                        int i5 = iArr[itemWidgetReXStoreViewModel$ReXPreselectTooltipKind.ordinal()];
                        if (i5 == 1) {
                            str3 = instamartToolTipUrlsL.f57098e;
                        } else {
                            if (i5 != 2) {
                                androidx.work.impl.model.p.j();
                                return false;
                            }
                            str3 = instamartToolTipUrlsL.f57099f;
                        }
                        String str5 = str3;
                        int i6 = iArr[itemWidgetReXStoreViewModel$ReXPreselectTooltipKind.ordinal()];
                        if (i6 == 1) {
                            pair = new Pair(ToolTipType.RE_X_PRESELECT_AWARENESS, CKToolTipType.RE_X_PRESELECT_AWARENESS);
                        } else {
                            if (i6 != 2) {
                                androidx.work.impl.model.p.j();
                                return false;
                            }
                            pair = new Pair(ToolTipType.RE_X_PRESELECT_INTERACTION, CKToolTipType.RE_X_PRESELECT_INTERACTION);
                        }
                        ToolTipType toolTipType = (ToolTipType) pair.f87263a;
                        CKToolTipType cKToolTipType = (CKToolTipType) pair.b;
                        in.swiggy.android.instamart_tooltip_kit.m mVar = (in.swiggy.android.instamart_tooltip_kit.m) this.M.getF87262a();
                        if (mVar != null) {
                            String uniqueItemId = d1().getUniqueItemId();
                            ToolTipConfig toolTipConfigA = mVar.a(cKToolTipType, null);
                            Function0 function0 = this.I;
                            a aVar2 = itemWidgetReXStoreViewModel$ReXPreselectTooltipKind == itemWidgetReXStoreViewModel$ReXPreselectTooltipKind2 ? new a(view, i3) : null;
                            AnalyticsData analyticsData = itemWidgetEntity.getData().getAnalyticsData();
                            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                                screenName = "Instamart";
                            }
                            String str6 = screenName;
                            AnalyticsData analyticsData2 = itemWidgetEntity.getData().getAnalyticsData();
                            String str7 = "-";
                            String str8 = (analyticsData2 == null || (value = analyticsData2.getValue()) == null) ? "-" : value;
                            int i7 = iArr[itemWidgetReXStoreViewModel$ReXPreselectTooltipKind.ordinal()];
                            if (i7 == 1) {
                                str4 = "awareness";
                            } else {
                                if (i7 != 2) {
                                    androidx.work.impl.model.p.j();
                                    return false;
                                }
                                str4 = "interaction";
                            }
                            Variation variation = (Variation) CollectionsKt.firstOrNull(d1().getVariations());
                            if (variation == null || (price = variation.getPrice()) == null || (maxSaverPrice = price.getMaxSaverPrice()) == null || (strValueOf = String.valueOf(maxSaverPrice.getMov())) == null) {
                                strValueOf = "-";
                            }
                            StealDealInfo stealDealInfo = this.z;
                            if (stealDealInfo != null && (strValueOf4 = String.valueOf(stealDealInfo.getMaxAllowedCampaignQuantity())) != null) {
                                str7 = strValueOf4;
                            }
                            e0 cart = this.f69430g.getCart();
                            if (cart instanceof c0) {
                                Iterator it = ((c0) cart).f52017a.b.iterator();
                                int i8 = 0;
                                while (it.hasNext()) {
                                    i8 += ((in.swiggy.android.imCart.data.l) it.next()).f52280i;
                                }
                                strValueOf2 = String.valueOf(i8);
                            } else {
                                strValueOf2 = "0";
                            }
                            if (num == null || (strValueOf3 = String.valueOf(num.intValue())) == null) {
                                strValueOf3 = String.valueOf(((Set) this.t.c().getValue()).size());
                            }
                            AnalyticsData analyticsData3 = new AnalyticsData(str6, str8, null, "popup-impression", "popup-click", null, null, p0.g(new Pair("kind", str4), new Pair("campaignName", "RS_X_DEAL"), new Pair("mov", strValueOf), new Pair("max_items", str7), new Pair("cartValue", strValueOf2), new Pair("items_selected_num", strValueOf3), new Pair("ftue", "true"), new Pair("bl", "IM")), 100, null);
                            BusinessLine businessLine = BusinessLine.Instamart;
                            ArrayList arrayList2 = this.f69434k.b;
                            AnalyticsData analyticsData4 = itemWidgetEntity.getData().getAnalyticsData();
                            Map<String, String> extraData = analyticsData4 != null ? analyticsData4.getExtraData() : null;
                            String str9 = this.b;
                            businessLine.getClass();
                            if (extraData != null) {
                                HashMap mapR = a1.r(extraData);
                                if (str9 != null) {
                                    mapR.put("screenName", str9);
                                }
                                ArrayList arrayList3 = new ArrayList();
                                if (arrayList2 != null) {
                                    arrayList3.addAll(arrayList2);
                                }
                                n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
                                mapR.remove("storeId");
                                arrayList3.add(mapR);
                                arrayList = arrayList3;
                            } else {
                                arrayList = null;
                            }
                            ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, uniqueItemId, str5, toolTipConfigA, aVar2, function0, analyticsData3, arrayList, false, 256);
                            toolTipTargetData.e(view);
                            Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.clustercard.itemwidget.n
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    ToolTipTargetData toolTipTargetData2 = (ToolTipTargetData) obj;
                                    toolTipTargetData2.getClass();
                                    SharedPreferences.Editor editorEdit = aVar.f74131i.edit();
                                    editorEdit.putBoolean(str, true);
                                    editorEdit.apply();
                                    Function1 function2 = this.w;
                                    if (function2 != null) {
                                        ((ItemsCollectionClusterCardViewModel$renderItems$factory$1) function2).invoke(new in.swiggy.android.widget.instamart.item.kit.e(toolTipTargetData2));
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            int i9 = q.f69387a[itemWidgetReXStoreViewModel$ReXPreselectTooltipKind.ordinal()];
                            if (i9 != 1) {
                                if (i9 != 2) {
                                    androidx.work.impl.model.p.j();
                                    return false;
                                }
                                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                in.swiggy.android.instamart_tooltip_kit.u.C(toolTipTargetData, function1, sharedPreferences, this.f69432i);
                                return true;
                            }
                            q1 q1Var = (q1) this.L.getF87262a();
                            if (q1Var == null) {
                                return false;
                            }
                            o oVar = new o(this, 2);
                            q1Var.f54418e = view;
                            q1Var.f54419f = function1;
                            q1Var.f54417d = toolTipTargetData;
                            q1Var.f54421h = oVar;
                            q1Var.b(true);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0035  */
    public final void u1(Set set) {
        StealDealComm readyToOrderToastMsg;
        String text;
        StealDealComm readyToOrderToastMsg2;
        StealDealComm readyToOrderToastMsg3;
        if (this.F) {
            u0 u0Var = this.A;
            if (u0Var == null) {
                u0Var = this.B;
            }
            int size = set.size();
            StealDealInfo stealDealInfo = this.z;
            if (size >= (stealDealInfo != null ? stealDealInfo.getMaxAllowedCampaignQuantity() : 1) || this.E) {
                String iconId = null;
                if (u0Var == null || !u0Var.f84166a) {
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
                x1(text, iconId);
            }
            this.F = false;
        }
    }

    public final void x1(String str, String str2) {
        WeakReference<LifecycleOwner> lifecycleOwner;
        LifecycleOwner lifecycleOwner2;
        if (str == null || (lifecycleOwner = getLifecycleOwner()) == null || (lifecycleOwner2 = lifecycleOwner.get()) == null) {
            return;
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), null, null, new ItemWidgetReXStoreViewModel$showStealDealToast$1(this, str, str2, null), 3);
    }
}
