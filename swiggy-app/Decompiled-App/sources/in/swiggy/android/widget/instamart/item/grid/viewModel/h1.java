package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.HealthTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3Component;
import in.swiggy.dls.im.componentkit.items.OpenCollectionVariant;
import in.swiggy.dls.im.componentkit.items.QATagType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class h1 extends w1 implements in.swiggy.android.listingkit.interfaces.t, in.swiggy.android.widget.instamart.item.kit.c, in.swiggy.android.listingkit.interfaces.o {
    public final Function0 A0;
    public final Lazy A1;
    public final WidgetVariant C0;
    public final Lazy C1;
    public final Lazy T1;
    public ToolTipTargetData U1;
    public final Lazy V1;
    public final Lazy W1;
    public boolean X1;
    public in.swiggy.dls.im.componentkit.items.n0 Y1;
    public final IMProductWithAnalytics Z;
    public int Z1;
    public int a2;
    public Boolean b2;
    public final AnalyticsData c0;
    public final in.swiggy.android.widget.grid.meals.view.di.a c1;
    public boolean c2;
    public final InstamartProduct d2;
    public final boolean e1;
    public final boolean g1;
    public final BusinessLine p0;
    public final in.swiggy.android.widget.instamart.item.dependencies.a p1;
    public final boolean x1;
    public final WeakReference y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, boolean z, boolean z2, in.swiggy.android.widget.grid.meals.view.di.a aVar3, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, boolean z3, boolean z4, boolean z5, boolean z6, in.swiggy.android.widget.instamart.item.dependencies.a aVar4) {
        super(iMProductWithAnalytics, analyticsData, new c1(1, function2), dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, null, aVar2, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3.INSTANCE, cVar, yVar, z, z2, function1, kVar2, function3, observableInt, z5, z6, aVar4);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        aVar3.getClass();
        observableInt.getClass();
        aVar4.getClass();
        this.Z = iMProductWithAnalytics;
        this.c0 = analyticsData;
        this.p0 = businessLine;
        this.A0 = function0;
        this.C0 = widgetVariant;
        this.c1 = aVar3;
        this.e1 = z3;
        this.g1 = z4;
        this.p1 = aVar4;
        this.x1 = true;
        this.y1 = cVar2 != null ? new WeakReference(cVar2) : null;
        this.A1 = LazyKt.lazy(new f1(this, 2));
        this.C1 = LazyKt.lazy(new f1(this, 3));
        this.T1 = LazyKt.lazy(new f1(this, 4));
        this.V1 = LazyKt.lazy(new f1(this, 5));
        this.W1 = LazyKt.lazy(new f1(this, 6));
        this.Z1 = -1;
        this.d2 = iMProductWithAnalytics.getItem();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void B1() {
        FlashSalePrice flashSalePrice;
        FlashSalePrice flashSalePrice2;
        Variation variation = this.s;
        if (variation == null) {
            InstamartProduct instamartProduct = this.d2;
            if (!in.swiggy.android.dagger.n0.A(instamartProduct)) {
                Iterator<T> it = instamartProduct.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation = instamartProduct.getVariations().get(0);
                        break;
                    }
                    Variation variation2 = (Variation) it.next();
                    if (variation2.isListingVariant()) {
                        variation = variation2;
                        break;
                    }
                }
            } else {
                variation = null;
            }
        }
        boolean z = true;
        boolean z2 = (variation == null || (flashSalePrice = variation.getPrice().getFlashSalePrice()) == null || this.a2 > flashSalePrice.getRedemptionUnits()) ? false : true;
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        kVar.getClass();
        itemType.getClass();
        if (!(((variation == null || (flashSalePrice2 = variation.getPrice().getFlashSalePrice()) == null || kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) > flashSalePrice2.getRedemptionUnits()) ? false : true) ^ z2) && !this.c2) {
            z = false;
        }
        this.a2 = this.q.b;
        if (z) {
            this.Y1 = null;
            this.Z1 = -1;
            this.c2 = false;
            super.B1();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void E1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        Variation variation = this.s;
        String itemId = variation != null ? variation.getItemId() : null;
        super.E1(iVar);
        Variation variation2 = this.s;
        boolean zE = Intrinsics.e(itemId, variation2 != null ? variation2.getItemId() : null);
        this.c2 = !zE;
        if (zE) {
            return;
        }
        this.Y1 = null;
        this.Z1 = -1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public in.swiggy.dls.im.componentkit.items.n0 F1() {
        return n2();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final boolean K0() {
        return l1();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public in.swiggy.android.dls.addbutton.w K1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final InstamartProduct N1() {
        return this.d2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.p1;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public void a0() {
        ToolTipTargetData toolTipTargetData;
        InstamartProduct instamartProduct = this.d2;
        if (instamartProduct.getInStock() && instamartProduct.isAvailable() && (toolTipTargetData = this.U1) != null) {
            in.swiggy.android.instamart_tooltip_kit.q1 q1Var = (in.swiggy.android.instamart_tooltip_kit.q1) this.A1.getF87262a();
            q1Var.c(toolTipTargetData.a(), toolTipTargetData, new e1(this, 2));
            q1Var.b(true);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.dls.im.componentkit.items.a0 a1(Variation variation) {
        if (variation != null) {
            return in.swiggy.android.imCart.utils.a.b(variation, this.r.b, true);
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final String a2(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return "";
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.c
    public final int b() {
        int iN;
        String str;
        float fN;
        int iN2;
        int iN3;
        String str2;
        in.swiggy.dls.im.componentkit.items.o oVar;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar;
        if (this.Z1 < 0) {
            in.swiggy.dls.im.componentkit.items.n0 n0VarN2 = n2();
            float fO = in.swiggy.android.utils.k.o(((in.swiggy.android.commons.utils.contextservice.b) T0().b).b.d(), T0().b);
            float fN2 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f3 = fN2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            int i2 = this.F;
            float fL2 = f3 + ((int) (((double) (l2(i2) - T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp))) * 1.12d));
            in.swiggy.dls.im.componentkit.items.s0 s0Var = n0VarN2.M;
            in.swiggy.dls.im.componentkit.items.a0 a0Var = n0VarN2.N;
            if (s0Var != null) {
                fL2 += fO > 410.0f ? T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_25dp) : T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp);
            }
            boolean z = this instanceof x1;
            if (!z || ((bVar = n0VarN2.S) != null && bVar.f83962a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                iN = fO > 410.0f ? T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp) : T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
            } else {
                iN = fO > 410.0f ? ((x1) this).f2.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) : ((x1) this).f2.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp);
            }
            float f4 = fL2 + iN;
            float fS = fO > 410.0f ? T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp) : T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp);
            String str3 = n0VarN2.f83918h;
            int iL2 = l2(i2) - T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
            Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) T0().f74127e.get()).a(Font.DLSGilroyMedium);
            float fK = T0().f74130h.k(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
            typefaceA.getClass();
            int lineCount = 1;
            if (iL2 > 0) {
                TextPaint textPaint = new TextPaint();
                textPaint.setAntiAlias(true);
                textPaint.setTextSize(fS);
                textPaint.setTypeface(typefaceA);
                textPaint.setLetterSpacing(fK);
                lineCount = new StaticLayout(str3, textPaint, iL2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
            }
            float fN3 = f4 + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) + (T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp) * Math.min(z ? 2 : 3, lineCount));
            String str4 = n0VarN2.z;
            if (str4 != null) {
                if ((!(str4.length() == 0)) == lineCount && Intrinsics.e(n0VarN2.P, in.swiggy.dls.im.componentkit.items.x.f84194e) && !z) {
                    fN3 = fN3 + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp) + (T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp) * 2);
                }
            }
            in.swiggy.dls.im.componentkit.items.s sVar = n0VarN2.g0;
            if (sVar != null) {
                List list = sVar.f83985a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!StringsKt.T((String) it.next())) {
                            float fN4 = fN3 + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
                            float fN5 = T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp);
                            float fN6 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                            if (!StringsKt.T(sVar.f83986c)) {
                                f2 = fN6;
                            }
                            fN3 = fN4 + Math.max(f2, fN5);
                            break;
                        }
                    }
                }
            }
            String str5 = n0VarN2.f83919i;
            if (str5 == null) {
                List list2 = n0VarN2.W;
                str5 = (list2 == null || (oVar = (in.swiggy.dls.im.componentkit.items.o) CollectionsKt.firstOrNull(list2)) == null) ? null : oVar.f83924a;
            }
            if (str5 != null && str5.length() != 0) {
                fN3 = fN3 + T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp) + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
            }
            Boolean boolValueOf = a0Var != null ? Boolean.valueOf(a0Var.f83756h) : null;
            Boolean bool = Boolean.TRUE;
            boolean zE = Intrinsics.e(boolValueOf, bool);
            boolean z2 = n0VarN2.b0;
            if (zE) {
                if (z2 && a0Var != null && (str2 = a0Var.f83759k) != null && str2.length() > 0) {
                    fN = fN3 + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                    iN2 = T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
                    fN3 = fN + iN2;
                }
            } else if (z2 && (str = n0VarN2.a0) != null && str.length() > 0) {
                fN = fN3 + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                iN2 = T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
                fN3 = fN + iN2;
            }
            if (a0Var == null) {
                iN3 = T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_27dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_26dp);
            } else if (Boolean.valueOf(a0Var.f83756h).equals(bool)) {
                iN3 = T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_48dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_46dp);
            } else {
                iN3 = T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_42dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_40dp);
            }
            float fN7 = fN3 + iN3;
            if (n0VarN2.X != null) {
                fN7 += T0().f74130h.n(fO > 410.0f ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_38dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_36dp);
            }
            this.Z1 = (int) fN7;
        }
        return this.Z1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public void e2(List list) {
        list.getClass();
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        ToolTipClassification toolTipClassification = ToolTipClassification.INSTAMART;
        toolTipClassification.getClass();
        if (Intrinsics.e(in.swiggy.android.instamart_tooltip_kit.u.f54443c.get(toolTipClassification), Boolean.TRUE)) {
            ToolTipTargetData toolTipTargetDataA = ((l) this.V1.getF87262a()).a(list, new OpenCollectionItemV3ViewModel$onToolTipTargetsLocked$1(1, this, h1.class, "buildToolTipTargetData", "buildToolTipTargetData(Lin/swiggy/dls/im/componentkit/items/tooltip/TooltipDataModel;)Lin/swiggy/android/mndutils/datamodel/ToolTipTargetData;", 0), this.d2.getInStock());
            this.U1 = toolTipTargetDataA;
            if (toolTipTargetDataA != null) {
                WeakReference weakReference = this.y1;
                in.swiggy.android.listingkit.handlers.c cVar = weakReference != null ? (in.swiggy.android.listingkit.handlers.c) weakReference.get() : null;
                if (cVar != null) {
                    cVar.I2(new in.swiggy.android.instamart_tooltip_kit.a(toolTipTargetDataA), this);
                }
            }
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        this.c2 = true;
        super.f(z);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        OpenItemV3Component openItemV3Component = view instanceof OpenItemV3Component ? (OpenItemV3Component) view : null;
        if (openItemV3Component == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(openItemV3Component.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final String h() {
        return this.Z.getItem().getUniqueItemId();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final boolean h1() {
        return this.x1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        if (!this.X1) {
            ((in.swiggy.android.widget.instamart.item.kit.helpers.d) this.u.get()).d(this.d2, this.H, Integer.valueOf(this.f74183i.f74366c));
            this.X1 = true;
        }
        this.a2 = this.q.b;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void k1(View view) {
        this.Z.setVariantsWishlistMap(((in.swiggy.android.widget.instamart.item.kit.helpers.d) this.u.get()).a().n);
        super.k1(view);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final boolean l1() {
        OpenCollectionVariant openCollectionVariant;
        int i2 = g1.f74210a[this.C0.ordinal()];
        if (i2 != 1) {
            openCollectionVariant = i2 != 2 ? OpenCollectionVariant.PATHWAYS : OpenCollectionVariant.SPLIT_CARD;
        } else {
            openCollectionVariant = OpenCollectionVariant.SEARCH;
        }
        return openCollectionVariant == OpenCollectionVariant.SEARCH || openCollectionVariant == OpenCollectionVariant.SPLIT_CARD;
    }

    public final int l2(int i2) {
        return com.facebook.appevents.j.O(T0().f74126d.getValue("enable_increase_ygti_size_for_smaller_devices"), true) ? Math.max(i2, T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_98dp)) : i2;
    }

    /* JADX WARN: Code duplicated, block: B:213:0x0486  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [in.swiggy.android.instamart_base.product.Variation] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [in.swiggy.dls.im.componentkit.items.g0] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r49v0, types: [in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1] */
    /* JADX WARN: Type inference failed for: r9v39, types: [in.swiggy.android.instamart_base.product.Variation] */
    /* JADX WARN: Type inference failed for: r9v41, types: [in.swiggy.android.instamart_base.product.Variation] */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    public final in.swiggy.dls.im.componentkit.items.n0 n2() {
        in.swiggy.dls.im.componentkit.items.s sVar;
        boolean z;
        boolean z2;
        Variation variation;
        String str;
        List list;
        ?? g0Var;
        String str2;
        String shortDescription;
        List<OfferCallout> offerCallout;
        OfferCallout offerCallout2;
        Variation variation2;
        Price price;
        Offer offer;
        List<OfferHighlights> offerHighlights;
        Variation variation3;
        String quantityPrimaryDescription;
        QATagType qATagType;
        String quantityPrimaryDescription2;
        HealthTag healthTag;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.Y1;
        if (n0Var != null) {
            return n0Var;
        }
        Variation variation4 = this.s;
        InstamartProduct instamartProduct = this.d2;
        if (variation4 == null) {
            if (!in.swiggy.android.dagger.n0.A(instamartProduct)) {
                Iterator it = instamartProduct.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation4 = instamartProduct.getVariations().get(0);
                        break;
                    }
                    Variation variation5 = (Variation) it.next();
                    if (variation5.isListingVariant()) {
                        variation4 = variation5;
                        break;
                    }
                }
            } else {
                variation4 = null;
            }
        }
        c cVar = this.u;
        ((in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get()).g(variation4, null);
        String strF = in.swiggy.android.instamart.utils.b.f(variation4);
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(T0().f74128f, this.p0, Integer.valueOf(T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_open_collection_width)), Integer.valueOf(T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_open_collection_height)), false, false, 1010);
        boolean zO = com.facebook.appevents.j.O(T0().f74126d.getValue("enable_quick_pdp_image_optimization"), false);
        Lazy lazy = this.T1;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, aVarA, zO ? (in.swiggy.android.dls.imageloading.g) lazy.getF87262a() : in.swiggy.android.commonsui.utils.dls.i.c(T0().f74129g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        in.swiggy.dls.im.componentkit.items.n0 n0VarF1 = super.F1();
        in.swiggy.dls.im.componentkit.items.w wVarV0 = V0(variation4);
        if (variation4 == null || (healthTag = variation4.getHealthTag()) == null) {
            sVar = null;
        } else {
            List<String> labels = healthTag.getLabels();
            String textColor = healthTag.getTextColor();
            in.swiggy.android.commons.utils.contextservice.c cVar2 = T0().b;
            Lazy lazy2 = this.C1;
            sVar = new in.swiggy.dls.im.componentkit.items.s(labels, textColor, in.swiggy.android.commons.utils.contextservice.c.l(cVar2, ((Number) lazy2.getF87262a()).intValue(), ((Number) lazy2.getF87262a()).intValue(), healthTag.getIcon(), BusinessLine.Instamart, 48), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a(), healthTag.getBackgroundColor());
        }
        String brand = instamartProduct.getBrand();
        boolean z3 = instamartProduct.getVariations().size() > 1;
        in.swiggy.android.dls.addbutton.g gVarQ0 = Q0(K1());
        IFeatureFlags iFeatureFlags = T0().f74126d;
        iFeatureFlags.getClass();
        in.swiggy.android.dls.addbutton.g gVarA = in.swiggy.android.dls.addbutton.g.a(gVarQ0, null, 0, Intrinsics.e(iFeatureFlags.getValue("add_to_cart_button_3x2_srp"), "green") ? AddItemButtonV2Variant.PRIMARY_BACKGROUND : AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, 261119);
        int i2 = g1.f74210a[this.C0.ordinal()];
        OpenCollectionVariant openCollectionVariant = i2 != 1 ? i2 != 2 ? OpenCollectionVariant.PATHWAYS : OpenCollectionVariant.SPLIT_CARD : OpenCollectionVariant.SEARCH;
        Variation variation6 = this.s;
        IMProductWithAnalytics iMProductWithAnalytics = this.Z;
        if (variation6 == null) {
            InstamartProduct item = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item)) {
                Iterator it2 = item.getVariations().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        variation6 = item.getVariations().get(0);
                        break;
                    }
                    Variation variation7 = (Variation) it2.next();
                    if (variation7.isListingVariant()) {
                        variation6 = variation7;
                        break;
                    }
                }
            } else {
                variation6 = null;
            }
        }
        boolean z4 = instamartProduct.isAvailable() && instamartProduct.getInStock();
        List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
        if (!(variations instanceof Collection) || !variations.isEmpty()) {
            Iterator it3 = variations.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                }
                List<String> attributeTags = ((Variation) it3.next()).getAttributeTags();
                if (attributeTags != null && (!attributeTags.isEmpty())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List<Variation> variations2 = iMProductWithAnalytics.getItem().getVariations();
        if (!(variations2 instanceof Collection) || !variations2.isEmpty()) {
            Iterator it4 = variations2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z2 = false;
                    break;
                }
                List<String> aiAttributeTags = ((Variation) it4.next()).getAiAttributeTags();
                if (aiAttributeTags != null && (!aiAttributeTags.isEmpty())) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z5 = instamartProduct.getShowQuantity() || !(z || z2);
        ArrayList arrayList = new ArrayList();
        String str3 = "";
        if (z5) {
            if (variation6 == null || (quantityPrimaryDescription2 = variation6.getQuantityPrimaryDescription()) == null) {
                quantityPrimaryDescription2 = "";
            }
            arrayList.add(new in.swiggy.dls.im.componentkit.items.t0(quantityPrimaryDescription2, (instamartProduct.getVariations().size() <= 1 || !z4) ? QATagType.SINGLE_QUANTITY : QATagType.MULTIPLE_QUANTITY));
        }
        if (z2) {
            Iterator it5 = iMProductWithAnalytics.getItem().getVariations().iterator();
            while (it5.hasNext()) {
                List<String> aiAttributeTags2 = ((Variation) it5.next()).getAiAttributeTags();
                if (aiAttributeTags2 != null) {
                    Iterator it6 = aiAttributeTags2.iterator();
                    while (it6.hasNext()) {
                        arrayList.add(new in.swiggy.dls.im.componentkit.items.t0((String) it6.next(), QATagType.ATTRIBUTES));
                    }
                }
            }
        } else if (z) {
            Iterator it7 = iMProductWithAnalytics.getItem().getVariations().iterator();
            while (it7.hasNext()) {
                List<String> attributeTags2 = ((Variation) it7.next()).getAttributeTags();
                if (attributeTags2 != null) {
                    Iterator it8 = attributeTags2.iterator();
                    while (it8.hasNext()) {
                        arrayList.add(new in.swiggy.dls.im.componentkit.items.t0((String) it8.next(), QATagType.ATTRIBUTES));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            CollectionsKt.s0(new in.swiggy.android.feature.address.a(24), CollectionsKt.E0(CollectionsKt.H0(arrayList)));
            break;
        }
        Iterator it9 = arrayList.iterator();
        do {
            if (!it9.hasNext()) {
                CollectionsKt.s0(new in.swiggy.android.feature.address.a(24), CollectionsKt.E0(CollectionsKt.H0(arrayList)));
                break;
            }
            qATagType = ((in.swiggy.dls.im.componentkit.items.t0) it9.next()).b;
            if (qATagType == QATagType.SINGLE_QUANTITY) {
                break;
            }
        } while (qATagType != QATagType.MULTIPLE_QUANTITY);
        in.swiggy.dls.im.componentkit.items.s0 s0Var = new in.swiggy.dls.im.componentkit.items.s0(p2(arrayList), new f1(this, 0), z4, z2);
        String str4 = (variation4 == null || (quantityPrimaryDescription = variation4.getQuantityPrimaryDescription()) == null) ? "" : quantityPrimaryDescription;
        boolean zH = ((in.swiggy.android.commons.utils.contextservice.b) T0().b).H();
        in.swiggy.dls.im.componentkit.models.k kVarC = ((in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get()).c();
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0VarF1.N;
        in.swiggy.dls.im.componentkit.items.a0 a0VarA = a0Var != null ? in.swiggy.dls.im.componentkit.items.a0.a(a0Var, false, true, null, 2015) : null;
        Variation variation8 = this.s;
        if (variation8 == null) {
            InstamartProduct item2 = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item2)) {
                Iterator it10 = item2.getVariations().iterator();
                do {
                    if (!it10.hasNext()) {
                        variation3 = item2.getVariations().get(0);
                        break;
                    }
                    variation3 = (Variation) it10.next();
                } while (!variation3.isListingVariant());
            } else {
                variation3 = null;
            }
            variation8 = variation3;
        }
        if (variation8 == null || (price = variation8.getPrice()) == null || (offer = price.getOffer()) == null || (offerHighlights = offer.getOfferHighlights()) == null) {
            variation = variation4;
            str = null;
            list = EmptyList.f87280a;
        } else {
            List<OfferHighlights> list2 = offerHighlights;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (OfferHighlights offerHighlights2 : list2) {
                arrayList2.add(new in.swiggy.dls.im.componentkit.items.o(12, in.swiggy.android.dlsutils.e.c(offerHighlights2.getTextColor(), "text_color_high_emphasis"), (TextStyleV2) null, offerHighlights2.getText()));
                variation4 = variation4;
            }
            variation = variation4;
            str = null;
            list = arrayList2;
        }
        List list3 = list;
        Variation variation9 = this.s;
        ?? r2 = variation9;
        if (variation9 == null) {
            InstamartProduct item3 = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item3)) {
                Iterator it11 = item3.getVariations().iterator();
                do {
                    if (!it11.hasNext()) {
                        variation2 = item3.getVariations().get(0);
                        break;
                    }
                    variation2 = (Variation) it11.next();
                } while (!variation2.isListingVariant());
            } else {
                variation2 = str;
            }
            r2 = variation2;
        }
        if (r2 == 0 || (offerCallout = r2.getOfferCallout()) == null || (offerCallout2 = (OfferCallout) CollectionsKt.firstOrNull(offerCallout)) == null) {
            g0Var = str;
        } else {
            String text = offerCallout2.getText();
            String subText = offerCallout2.getSubText();
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(offerCallout2.getTextColor(), "text_color_high_emphasis");
            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(offerCallout2.getSubTextColor(), "text_color_high_emphasis");
            Cta cta = offerCallout2.getCta();
            g0Var = new in.swiggy.dls.im.componentkit.items.g0(text, subText, textColorC, null, textColorC2, null, cta != null ? cta.getLink() : str, new e1(this, 1), 32552);
        }
        int iL2 = l2(this.F);
        if (wVarV0 == null || (str2 = wVarV0.f84187g) == null) {
            str2 = n0VarF1.a0;
        } else {
            if (StringsKt.T(str2)) {
                str2 = str;
            }
            if (str2 == null) {
                str2 = n0VarF1.a0;
            }
        }
        String str5 = str2;
        if (variation == null || (shortDescription = variation.getShortDescription()) == null || StringsKt.T(shortDescription)) {
            shortDescription = str;
        }
        if (this.b2 == null) {
            this.b2 = Boolean.valueOf(shortDescription != null);
        }
        if (Intrinsics.e(this.b2, Boolean.FALSE)) {
            str3 = str;
        } else if (shortDescription != null) {
            str3 = shortDescription;
        }
        in.swiggy.dls.im.componentkit.items.n0 n0VarA = in.swiggy.dls.im.componentkit.items.n0.a(n0VarF1, eVar, null, null, null, null, brand, str4, iL2, gVarA, new e1(this, 0), null, str3, z3, new f1(this, 1), openCollectionVariant, null, s0Var, a0VarA, this.c1, zH, null, kVarC, list3, g0Var, this.e1, str5, this.g1, false, null, null, sVar, wVarV0, null, false, null, null, -470172194, -1215206801, 15);
        this.Y1 = n0VarA;
        return n0VarA;
    }

    public List p2(List list) {
        return list;
    }

    public View.OnClickListener q2() {
        return new v(this, 2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public void z0() {
        Function1 function1;
        if (this.U1 != null) {
            ((in.swiggy.android.instamart_tooltip_kit.q1) this.A1.getF87262a()).b(false);
            if (!in.swiggy.android.instamart_tooltip_kit.u.f54445e || (function1 = this.P) == null) {
                return;
            }
            function1.invoke(in.swiggy.android.widget.instamart.item.kit.d.f74369a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, boolean z, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, boolean z2, boolean z3, boolean z4, boolean z5, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, int i4) {
        in.swiggy.android.widget.grid.meals.view.di.a aVar4;
        boolean z6 = (i4 & 2097152) != 0 ? false : z;
        if ((i4 & 8388608) != 0) {
            aVar4 = in.swiggy.dls.im.componentkit.items.x.f84194e;
        } else {
            aVar4 = in.swiggy.dls.im.componentkit.items.y.f84199e;
        }
        this(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, yVar, kVar2, z6, false, aVar4, cVar2, function3, observableInt, z2, z3, z4, z5, aVar3);
    }
}
