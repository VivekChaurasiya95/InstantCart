package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.app.ActivityManager;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.EmiInfo;
import in.swiggy.android.instamart_base.product.EmiTag;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.ViewStyling;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public class w1 extends d implements DefaultLifecycleObserver, in.swiggy.android.widget.instamart.item.kit.g {
    public final IMProductWithAnalytics D;
    public final AnalyticsData E;
    public final int F;
    public final in.swiggy.android.analytics.interfaces.a G;
    public final String H;
    public final Map I;
    public final BusinessLine J;
    public Function0 K;
    public final Function1 L;
    public final in.swiggy.android.widget.instamart.item.kit.model.a M;
    public final in.swiggy.android.commonsui.exoplayerpool.c N;
    public final boolean O;
    public final Function1 P;
    public boolean Q;
    public boolean R;
    public i0 S;
    public final Lazy T;
    public final ObservableField U;
    public final u1 V;
    public final v1 W;
    public in.swiggy.dls.im.componentkit.items.z X;
    public in.swiggy.dls.im.componentkit.items.q0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, Function1 function2, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, ItemCollectionCard.ViewType viewType, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.imCart.g0 g0Var, boolean z, boolean z2, Function1 function3, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function4, ObservableInt observableInt, boolean z3, boolean z4, in.swiggy.android.widget.instamart.item.dependencies.a aVar3) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, viewType, map, aVar, bVar, function0, kVar2, g0Var, function4, observableInt, z2, z3, z4, aVar3);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        viewType.getClass();
        cVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.D = iMProductWithAnalytics;
        this.E = analyticsData;
        this.F = i3;
        this.G = aVar;
        this.H = str;
        this.I = map;
        this.J = businessLine;
        this.K = function0;
        this.L = function2;
        this.M = aVar2;
        this.N = cVar;
        this.O = z;
        this.P = function3;
        this.T = LazyKt.lazy(new f(this, 7));
        this.U = new ObservableField();
        this.V = new u1(this);
        this.W = new v1(this);
    }

    public static TextColor R1(String str) {
        if (str != null) {
            return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public void B1() {
        b2().f(F1());
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public void E1(in.swiggy.android.imCart.operations.i iVar) {
        Object next;
        Object next2;
        Variation variation;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        IMProductWithAnalytics iMProductWithAnalytics = this.D;
        Variation variation2 = null;
        if (z) {
            InstamartProduct instamartProductN1 = N1();
            if (!in.swiggy.android.dagger.n0.A(instamartProductN1)) {
                Iterator<T> it = instamartProductN1.getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        variation2 = instamartProductN1.getVariations().get(0);
                        break;
                    }
                    variation2 = (Variation) it.next();
                } while (!variation2.isListingVariant());
            }
            if (variation2 != null) {
                this.s = variation2;
                iMProductWithAnalytics.setFrontSpinId(variation2.getSpinId());
                return;
            }
            return;
        }
        if (!(iVar instanceof in.swiggy.android.imCart.operations.e)) {
            if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                Iterator<T> it2 = N1().getVariations().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.e(((Variation) next).getItemId(), ((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId()));
                Variation variation3 = (Variation) next;
                if (variation3 == null) {
                    InstamartProduct instamartProductN2 = N1();
                    if (!in.swiggy.android.dagger.n0.A(instamartProductN2)) {
                        Iterator<T> it3 = instamartProductN2.getVariations().iterator();
                        do {
                            if (!it3.hasNext()) {
                                variation2 = instamartProductN2.getVariations().get(0);
                                break;
                            }
                            variation2 = (Variation) it3.next();
                        } while (!variation2.isListingVariant());
                    }
                    variation3 = variation2;
                }
                if (variation3 != null) {
                    this.s = variation3;
                    iMProductWithAnalytics.setFrontSpinId(variation3.getSpinId());
                    return;
                }
                return;
            }
            return;
        }
        in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
        String str = eVar.b;
        String str2 = eVar.f52418c;
        ItemType itemTypeX0 = X0();
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        if (kVar.W1(str, str2, itemTypeX0) == 0) {
            Pair pair = (Pair) CollectionsKt.firstOrNull(kVar.B0(eVar.f52417a));
            Iterator<T> it4 = N1().getVariations().iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                variation = (Variation) next2;
                if (Intrinsics.e(variation.getItemId(), pair != null ? (String) pair.f87263a : null)) {
                    break;
                }
            } while (!Intrinsics.e(variation.getSpinId(), pair != null ? (String) pair.b : null));
            Variation variation4 = (Variation) next2;
            if (variation4 == null) {
                InstamartProduct instamartProductN3 = N1();
                if (!in.swiggy.android.dagger.n0.A(instamartProductN3)) {
                    Iterator<T> it5 = instamartProductN3.getVariations().iterator();
                    do {
                        if (!it5.hasNext()) {
                            variation2 = instamartProductN3.getVariations().get(0);
                            break;
                        }
                        variation2 = (Variation) it5.next();
                    } while (!variation2.isListingVariant());
                }
                variation4 = variation2;
            }
            if (variation4 != null) {
                this.s = variation4;
                iMProductWithAnalytics.setFrontSpinId(variation4.getSpinId());
            }
        }
    }

    public in.swiggy.dls.im.componentkit.items.n0 F1() {
        in.swiggy.dls.im.componentkit.items.v0 v0Var;
        VariantSla sla;
        in.swiggy.dls.im.componentkit.items.y0 y0VarT;
        Price price;
        SlotInfo slotInfo;
        String availabilityMessage;
        SlotInfo slotInfo2;
        String shortDescription;
        RxTag rxTag;
        Variation variation = this.s;
        int i2 = 0;
        if (variation == null) {
            InstamartProduct instamartProductN1 = N1();
            if (!in.swiggy.android.dagger.n0.A(instamartProductN1)) {
                Iterator<T> it = instamartProductN1.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation = instamartProductN1.getVariations().get(0);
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
        Variation variation3 = variation;
        String strF = in.swiggy.android.instamart.utils.b.f(variation3);
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(T0().f74128f, this.J, null, null, false, false, 1022);
        in.swiggy.android.commonsui.utils.dls.i iVar = T0().f74129g;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, aVarA, in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, bucketKey$BucketKeyValue, J1(), 8));
        in.swiggy.android.widget.instamart.item.kit.model.a aVar = this.M;
        in.swiggy.dls.im.componentkit.items.x0 x0Var = aVar != null ? new in.swiggy.dls.im.componentkit.items.x0(aVar.f74437a, aVar.b, aVar.f74439d, aVar.f74438c, aVar.f74441f) : null;
        if (variation3 == null || (rxTag = variation3.getRxTag()) == null) {
            v0Var = null;
        } else {
            String description = rxTag.getDescription();
            String icon = rxTag.getIcon();
            if (icon == null) {
                icon = "";
            }
            v0Var = new in.swiggy.dls.im.componentkit.items.v0(description, icon, in.swiggy.android.commonsui.utils.dls.j.a(T0().f74128f, this.J, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(T0().f74129g, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, bucketKey$BucketKeyValue, false, 24));
        }
        this.D.setFrontSpinId(variation3 != null ? variation3.getSpinId() : null);
        Variation variation4 = this.s;
        if (variation4 == null) {
            InstamartProduct instamartProductN2 = N1();
            if (!in.swiggy.android.dagger.n0.A(instamartProductN2)) {
                Iterator<T> it2 = instamartProductN2.getVariations().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        variation4 = instamartProductN2.getVariations().get(0);
                        break;
                    }
                    Variation variation5 = (Variation) it2.next();
                    if (variation5.isListingVariant()) {
                        variation4 = variation5;
                        break;
                    }
                }
            } else {
                variation4 = null;
            }
        }
        if (variation4 == null || (sla = variation4.getSla()) == null || StringsKt.T(sla.getValue()) || StringsKt.T(sla.getUnit())) {
            y0VarT = null;
        } else {
            String strM = defpackage.w.m(sla.getValue(), " ", sla.getUnit());
            String backgroundColor = sla.getBackgroundColor();
            String textColor = sla.getTextColor();
            String icon2 = sla.getIcon();
            in.swiggy.android.instamart_base.store.i iVar2 = new in.swiggy.android.instamart_base.store.i(strM, backgroundColor, textColor, true, icon2 == null ? "" : icon2);
            String value = T0().f74126d.getValue("sold_out_text");
            if (value == null) {
                value = "Sold Out!";
            }
            y0VarT = in.swiggy.android.widgetlist.menufooter.di.a.T(iVar2, true, value, a2(T0().f74126d), T0().f74128f, T0().f74129g, BusinessLine.Instamart);
        }
        HashMap mapS1 = s1();
        List listP1 = P1(variation3, this.V, this.W);
        int i3 = 1;
        String strS1 = S1(y0VarT != null);
        String displayName = N1().getDisplayName();
        String strD = in.swiggy.android.instamart.utils.b.d(variation3);
        String strD2 = d2(variation3);
        String strG = variation3 != null ? in.swiggy.android.instamart.utils.b.g(variation3) : null;
        String strU0 = variation3 != null ? U0(variation3) : null;
        boolean z = N1().isAvailable() && N1().getInStock();
        ArrayList arrayListL1 = L1();
        in.swiggy.android.dls.addbutton.g gVarQ0 = Q0(K1());
        OpenCollectionItemViewModel$asDataModel$1$4 openCollectionItemViewModel$asDataModel$1$4 = new OpenCollectionItemViewModel$asDataModel$1$4(2, this, w1.class, "playHandpickedShimmer", "playHandpickedShimmer(Landroidx/viewbinding/ViewBinding;Lin/swiggy/dls/im/componentkit/items/ItemBadgeType;)V", 0);
        OpenCollectionItemViewModel$asDataModel$1$5 openCollectionItemViewModel$asDataModel$1$5 = new OpenCollectionItemViewModel$asDataModel$1$5(1, this, w1.class, "onToolTipTargetsLocked", "onToolTipTargetsLocked(Ljava/util/List;)V", 0);
        String str = (variation3 == null || (shortDescription = variation3.getShortDescription()) == null) ? "" : shortDescription;
        boolean zIsRxRequired = variation3 != null ? variation3.isRxRequired() : false;
        boolean zIsAvailable = (variation3 == null || (slotInfo2 = variation3.getSlotInfo()) == null) ? false : slotInfo2.isAvailable();
        String str2 = (variation3 == null || (slotInfo = variation3.getSlotInfo()) == null || (availabilityMessage = slotInfo.getAvailabilityMessage()) == null) ? "" : availabilityMessage;
        boolean z2 = N1().getVariations().size() > 1;
        in.swiggy.dls.im.componentkit.items.a0 a0VarA1 = a1(variation3);
        boolean zM1 = m1(variation3);
        in.swiggy.dls.im.componentkit.items.productRating.b bVarD1 = d1(in.swiggy.android.instamart.utils.b.e(N1()));
        in.swiggy.dls.im.componentkit.items.k kVarM1 = M1(variation3);
        String pricePerUnit = (variation3 == null || (price = variation3.getPrice()) == null) ? null : price.getPricePerUnit();
        String quantityLeftText = variation3 != null ? variation3.getQuantityLeftText() : null;
        ((in.swiggy.android.commons.utils.contextservice.b) T0().f74128f.f32598a).getClass();
        return new in.swiggy.dls.im.componentkit.items.n0(eVar, mapS1, null, null, listP1, strS1, x0Var, displayName, strU0, strG, strD, strD2, z, arrayListL1, this.F, 0, in.swiggy.android.commons.utils.imageutil.g.o ? 1.4f : 1.0f, gVarQ0, new r1(this, i2), openCollectionItemViewModel$asDataModel$1$4, openCollectionItemViewModel$asDataModel$1$5, new r1(this, i3), y0VarT, true, null, str, z2, null, null, zIsRxRequired, false, v0Var, zIsAvailable, str2, null, a0VarA1, zM1, this.O, false, bVarD1, null, kVarM1, null, null, false, pricePerUnit, null, null, quantityLeftText, false, null, i1(), false, null, null, 1912635404, -270609167, 14);
    }

    public final boolean J1() {
        try {
            boolean zO = com.facebook.appevents.j.O(T0().f74126d.getValue("enable_cross_fade_animation"), false);
            Context context = ((in.swiggy.android.commons.utils.contextservice.b) T0().b).f31949a;
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            boolean z = memoryInfo.totalMem / FileUtils.ONE_GB >= 7;
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return zO && (z && (displayMetrics.widthPixels * displayMetrics.heightPixels >= 2073600));
        } catch (Exception unused) {
        }
    }

    public in.swiggy.android.dls.addbutton.w K1() {
        return in.swiggy.android.dls.addbutton.u.f43985c;
    }

    public final ArrayList L1() {
        ViewStyling style;
        ViewStyling style2;
        String creativeId;
        ArrayList arrayList = new ArrayList();
        for (Badge badge : N1().getBadges()) {
            Icon icon = badge.getIcon();
            in.swiggy.android.dls.imageloading.e eVar = (icon == null || (creativeId = icon.getCreativeId()) == null) ? null : new in.swiggy.android.dls.imageloading.e(creativeId, in.swiggy.android.commonsui.utils.dls.j.a(T0().f74128f, this.J, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(T0().f74129g, 0, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
            String text = badge.getText();
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(badge.getTextColor(), "text_color_highest_emphasis_inverse");
            String backgroundColor = badge.getBackgroundColor();
            ItemBadgeType itemBadgeTypeV = in.swiggy.android.dish.dishviewmodels.h0.v(badge.getBadgeType());
            Icon icon2 = badge.getIcon();
            float height = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float width = (icon2 == null || (style2 = icon2.getStyle()) == null) ? 0.0f : style2.getWidth();
            Icon icon3 = badge.getIcon();
            if (icon3 != null && (style = icon3.getStyle()) != null) {
                height = style.getHeight();
            }
            arrayList.add(new in.swiggy.dls.im.componentkit.items.u(text, textColorC, backgroundColor, itemBadgeTypeV, eVar, width, height));
        }
        return arrayList;
    }

    public in.swiggy.dls.im.componentkit.items.k M1(Variation variation) {
        EmiInfo emiInfo;
        if (variation == null || (emiInfo = variation.getEmiInfo()) == null) {
            return null;
        }
        EmiTag emiTag = emiInfo.getEmiTag();
        String text = emiTag != null ? emiTag.getText() : null;
        EmiTag emiTag2 = emiInfo.getEmiTag();
        TextColor textColorR1 = R1(emiTag2 != null ? emiTag2.getTextColor() : null);
        e eVar = new e(emiInfo, 6);
        EmiTag emiTag3 = emiInfo.getEmiTag();
        String subText = emiTag3 != null ? emiTag3.getSubText() : null;
        EmiTag emiTag4 = emiInfo.getEmiTag();
        TextColor textColorR2 = R1(emiTag4 != null ? emiTag4.getSubTextColor() : null);
        Cta cta = emiInfo.getCta();
        return new in.swiggy.dls.im.componentkit.items.k(text, textColorR1, eVar, subText, textColorR2, cta != null ? cta.getLink() : null, new r1(this, 3));
    }

    public InstamartProduct N1() {
        return this.D.getItem();
    }

    public final List P1(Variation variation, u1 u1Var, v1 v1Var) {
        List<String> images;
        in.swiggy.dls.im.componentkit.items.f0 d0Var;
        in.swiggy.dls.im.componentkit.items.f0 e0Var;
        i0 i0Var;
        in.swiggy.android.perfkit.mediapolicy.c cVarA;
        u1Var.getClass();
        v1Var.getClass();
        List<MediaItem> mediaItems = variation != null ? variation.getMediaItems() : null;
        if (mediaItems == null) {
            mediaItems = EmptyList.f87280a;
        }
        boolean z = true;
        if (h2() && (i0Var = this.S) != null && (cVarA = i0Var.a(MediaIntent.AUTOMATIC)) != null) {
            z = cVarA.f61921a;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : mediaItems) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            MediaItem mediaItem = (MediaItem) obj;
            int type = mediaItem.getType();
            int i4 = 2;
            if (type != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_VIDEO.INSTANCE.f26880a) {
                if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a) {
                    String id = mediaItem.getId();
                    if (!StringsKt.T(id)) {
                        d0Var = new in.swiggy.dls.im.componentkit.items.d0(id, null, s1(), 2);
                        e0Var = d0Var;
                    }
                }
                e0Var = null;
            } else if (z) {
                e0Var = new in.swiggy.dls.im.componentkit.items.e0(mediaItem.getId(), new in.swiggy.android.widget.entity.masthead.compose.i(i4, mediaItem, this), new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.s1
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        Context context = (Context) obj2;
                        String str = (String) obj3;
                        String str2 = (String) obj4;
                        context.getClass();
                        str.getClass();
                        str2.getClass();
                        return VideoPlayerUtil.INSTANCE.providesMediaSource(context, this.f74323a.T0().f74131i, str, str2);
                    }
                }, mediaItem.getThumbnailId(), u1Var, v1Var, new in.swiggy.android.widget.grid.dish.first.compose.e0(15, this, mediaItem), new r1(this, i4), false);
            } else {
                MediaItem mediaItem2 = mediaItems.get(i2);
                MediaItem mediaItem3 = (MediaItem) CollectionsKt.W(i3, mediaItems);
                if (mediaItem3 == null || StringsKt.T(mediaItem2.getThumbnailId()) || mediaItem3.getType() != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a || !Intrinsics.e(mediaItem3.getId(), mediaItem2.getThumbnailId())) {
                    String thumbnailId = mediaItem.getThumbnailId();
                    if (!StringsKt.T(thumbnailId)) {
                        d0Var = new in.swiggy.dls.im.componentkit.items.d0(thumbnailId, null, s1(), 2);
                        e0Var = d0Var;
                    }
                }
                e0Var = null;
            }
            if (e0Var != null) {
                arrayList.add(e0Var);
            }
            i2 = i3;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        if (variation == null || (images = variation.getImages()) == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : images) {
            if (!StringsKt.T((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new in.swiggy.dls.im.componentkit.items.d0((String) it.next(), null, null, 6));
        }
        return arrayList3;
    }

    public String S1(boolean z) {
        return !z ? N1().getBrand() : "";
    }

    public final AnalyticsData T1(CKToolTipType cKToolTipType) {
        Pair pair;
        String value;
        cKToolTipType.getClass();
        int i2 = t1.f74325a[cKToolTipType.ordinal()];
        if (i2 == 1) {
            pair = new Pair("impression-gourmet-popup", "click-gourmet-popup");
        } else if (i2 == 2) {
            pair = new Pair("impression-handpicked-popup", "click-handpicked-popup");
        } else if (i2 == 3) {
            pair = new Pair("impression-maxxsaver-popup", "click-maxxsaver-popup");
        } else if (i2 != 4) {
            pair = i2 != 5 ? new Pair("impression-handpicked-popup", "click-handpicked-popup") : new Pair("impression-switch-info", "click-switch-info");
        } else {
            pair = new Pair("impression-dealrush-popup", "click-dealrush-popup");
        }
        String str = (String) pair.f87263a;
        String str2 = (String) pair.b;
        AnalyticsData analyticsData = this.E;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        String str3 = value;
        String strF = T0().f74133k.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        return new AnalyticsData(this.H, str3, null, str, str2, null, null, kotlin.collections.p0.e(new Pair("storeId", strF), new Pair("bl", "IM")), 100, null);
    }

    public final String U1(CKToolTipType cKToolTipType) {
        cKToolTipType.getClass();
        int i2 = t1.f74325a[cKToolTipType.ordinal()];
        Lazy lazy = this.T;
        if (i2 == 1) {
            return ((InstamartToolTipUrls) lazy.getF87262a()).b;
        }
        if (i2 == 2) {
            return ((InstamartToolTipUrls) lazy.getF87262a()).f57095a;
        }
        if (i2 != 3) {
            return i2 != 4 ? "" : ((InstamartToolTipUrls) lazy.getF87262a()).f57097d;
        }
        return ((InstamartToolTipUrls) lazy.getF87262a()).f57096c;
    }

    public final ArrayList Z1() {
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function0 = this.K;
        ArrayList arrayList = null;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(this.f74183i.f74366c + 1));
        String str = this.x;
        if (str == null) {
            str = "";
        }
        HashMap mapE = kotlin.collections.p0.e(pair, new Pair("searchString", str));
        businessLine.getClass();
        if (businessLine == BusinessLine.Instamart) {
            HashMap map = new HashMap();
            map.putAll(mapE);
            String str2 = this.H;
            if (str2 != null) {
                map.put("screenName", str2);
            }
            arrayList = new ArrayList();
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            in.swiggy.android.dagger.n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayList.add(map);
        }
        return arrayList;
    }

    public String a2(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("unavailable_sla_text");
        return value == null ? "Currently unavailable" : value;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final void b0(boolean z) {
        this.Q = z;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.dls.im.componentkit.items.z b1() {
        return this.X;
    }

    public ObservableField b2() {
        return this.U;
    }

    public final String d2(Variation variation) {
        return variation != null ? androidx.camera.camera2.internal.l.i((int) in.swiggy.android.imCart.utils.a.d(variation, this.f74179e), "₹") : "";
    }

    public void e2(List list) {
        list.getClass();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public List f1(View view) {
        view.getClass();
        return EmptyList.f87280a;
    }

    public boolean h2() {
        return false;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.init();
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(this);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.android.commonsui.exoplayerpool.c k3() {
        return this.N;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(com.google.android.exoplayer2.r rVar) {
        in.swiggy.dls.im.componentkit.items.q0 q0Var = this.Y;
        if (q0Var != null) {
            q0Var.onPlayerAvailable(rVar);
        }
        if (this.Y == null) {
            releasePlayer();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public void onRelease() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        this.K = null;
        super.onRelease();
        releasePlayer();
        this.X = null;
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.removeObserver(this);
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        in.swiggy.dls.im.componentkit.items.q0 q0Var = this.Y;
        if (q0Var != null) {
            q0Var.releasePlayer();
        }
        V1();
    }

    public /* synthetic */ w1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, Function1 function2, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, ItemCollectionCard.ViewType viewType, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function3, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, int i4) {
        this(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, function2, aVar2, (i4 & 131072) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION.INSTANCE : viewType, cVar, yVar, false, false, null, kVar2, function3, observableInt, z, z2, aVar3);
    }
}
