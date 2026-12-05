package in.swiggy.android.imCart.customisation.viewModel;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.imCart.o0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.interfaces.u;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.imCart.listeners.b, u, in.swiggy.android.imCart.listeners.a {
    public final String A;
    public final String B;
    public final boolean C;
    public final boolean D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final String I;
    public final boolean J;
    public final ObservableBoolean K;
    public final ObservableField L;
    public final TextStyleV2 M;
    public final TextStyleV2 N;
    public final boolean O;
    public int P;
    public final ObservableBoolean Q;
    public final ObservableField R;
    public final boolean S;
    public final ObservableBoolean T;
    public final ObservableBoolean U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52191a;
    public final Variation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f52193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f52194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f52197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f52198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f52199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f52200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f52201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Badge f52202m;
    public final ArrayList n;
    public final HashMap o;
    public final String p;
    public final Function1 q;
    public final boolean r;
    public final String s;
    public final boolean t;
    public boolean u;
    public final ObservableBoolean v;
    public final String w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public final ObservableBoolean z;

    /* JADX WARN: Code duplicated, block: B:30:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x026b  */
    public e(String str, Variation variation, String str2, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.mvvm.services.k kVar, k kVar2, int i2, in.swiggy.android.analytics.interfaces.a aVar, String str3, int i3, AnalyticsData analyticsData, boolean z, List list, Boolean bool, String str4, Badge badge, ArrayList arrayList, HashMap map, String str5, Function1 function1, boolean z2, String str6, boolean z3) {
        boolean z4;
        Pair pair;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        String strN;
        FlashSalePrice flashSalePrice;
        Object next;
        l lVar;
        l lVar2;
        Variation variation2;
        Object next2;
        String offerId;
        List<String> couponLessOffers;
        str.getClass();
        variation.getClass();
        str2.getClass();
        hVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        list.getClass();
        this.f52191a = str;
        this.b = variation;
        this.f52192c = str2;
        this.f52193d = hVar;
        this.f52194e = kVar2;
        this.f52195f = aVar;
        this.f52196g = str3;
        this.f52197h = i3;
        this.f52198i = analyticsData;
        this.f52199j = list;
        this.f52200k = bool;
        this.f52201l = str4;
        this.f52202m = badge;
        this.n = arrayList;
        this.o = map;
        this.p = str5;
        this.q = function1;
        this.r = z2;
        this.s = str6;
        this.t = z3;
        boolean z5 = false;
        this.v = new ObservableBoolean(false);
        this.w = in.swiggy.android.instamart.utils.b.f(variation);
        String strC = in.swiggy.android.instamart.utils.b.c(g());
        this.x = new ObservableField(strC);
        this.y = new ObservableBoolean(StringsKt.T(strC) ^ true);
        List<String> couponLessOffers2 = variation.getCouponLessOffers();
        if (couponLessOffers2 == null || couponLessOffers2.isEmpty() || z) {
            z4 = false;
        } else {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it.next();
                    offerId = ((in.swiggy.android.instamart_base.store.data.e) next2).getOfferId();
                    couponLessOffers = variation.getCouponLessOffers();
                }
            } while (!Intrinsics.e(offerId, couponLessOffers != null ? (String) CollectionsKt.U(couponLessOffers) : null));
            in.swiggy.android.instamart_base.store.data.e eVar = (in.swiggy.android.instamart_base.store.data.e) next2;
            if (Intrinsics.e(eVar != null ? eVar.getDiscountOnType() : null, "DELIVERY")) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        this.z = new ObservableBoolean(z4);
        List listC0 = StringsKt.c0(this.b.getQuantityPrimaryDescription(), new String[]{" x "}, false, 2);
        int size = listC0.size();
        if (size == 0) {
            pair = new Pair("", "");
        } else if (size != 1) {
            pair = size != 2 ? new Pair(this.b.getQuantityPrimaryDescription(), "") : new Pair(listC0.get(0), w.j(listC0.get(1), "x "));
        } else {
            pair = new Pair(listC0.get(0), "");
        }
        this.A = (String) pair.f87263a;
        String str7 = (String) pair.b;
        this.B = str7;
        this.C = !StringsKt.T(str7);
        this.D = this.b.isSuperSaver();
        this.E = new ObservableField(0);
        ObservableField observableField = new ObservableField(h());
        this.F = observableField;
        this.G = new ObservableField();
        this.H = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        String strI = androidx.camera.camera2.internal.l.i((int) this.b.getPrice().getActual(), "₹");
        this.I = strI;
        this.J = !Intrinsics.e(observableField.b, strI);
        this.K = new ObservableBoolean(!StringsKt.T(this.b.getPrice().getPricePerUnit()));
        this.L = new ObservableField(i());
        double actual = this.b.getPrice().getActual();
        if (actual > 9999.0d) {
            textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
        } else {
            textStyleV2 = actual > 999.0d ? TextStyleV2.BODY2_NEUTRAL_REGULAR : TextStyleV2.BODY1_NEUTRAL_REGULAR;
        }
        this.M = textStyleV2;
        double actual2 = this.b.getPrice().getActual();
        if (actual2 > 9999.0d) {
            textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        } else {
            textStyleV3 = actual2 > 999.0d ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD;
        }
        this.N = textStyleV3;
        this.O = !this.b.getInStock();
        this.P = i2;
        Variation variation3 = this.b;
        e0 cart = this.f52194e.getCart();
        cart.getClass();
        if (variation3 != null) {
            strN = in.swiggy.android.dodineoutwidgets.di.a.n(variation3);
            if (strN == null) {
                c0 c0Var = cart instanceof c0 ? (c0) cart : null;
                if (c0Var == null) {
                    lVar = null;
                } else {
                    Iterator it2 = c0Var.f52017a.b.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        lVar2 = (l) next;
                        if (Intrinsics.e(lVar2.f52274c.getItemId(), variation3.getItemId())) {
                            break;
                        }
                    } while (!Intrinsics.e(lVar2.f52274c.getSpinId(), variation3.getSpinId()));
                    lVar = (l) next;
                }
                if (lVar == null || (variation2 = lVar.f52274c) == null) {
                    strN = null;
                } else {
                    strN = in.swiggy.android.dodineoutwidgets.di.a.n(variation2);
                }
            }
        } else {
            strN = null;
        }
        this.Q = new ObservableBoolean((i2 < 1 || strN == null || StringsKt.T(strN)) ? false : true);
        this.R = new ObservableField(j());
        this.S = this.b.getPrice().getFlashSalePrice() != null;
        Variation variation4 = this.b;
        k kVar3 = this.f52194e;
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        kVar3.getClass();
        itemType.getClass();
        boolean z6 = (variation4 == null || (flashSalePrice = variation4.getPrice().getFlashSalePrice()) == null || kVar3.W1(variation4.getItemId(), variation4.getSpinId(), itemType) > flashSalePrice.getRedemptionUnits()) ? false : true;
        this.T = new ObservableBoolean(z6);
        if (!z6) {
            double actual3 = this.b.getPrice().getActual();
            FlashSalePrice flashSalePrice2 = this.b.getPrice().getFlashSalePrice();
            if (!Intrinsics.a(actual3, flashSalePrice2 != null ? Double.valueOf(flashSalePrice2.getNonFlashSalePrice()) : null)) {
                z5 = true;
            }
        }
        this.U = new ObservableBoolean(z5);
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        if (this.u) {
            return;
        }
        this.u = true;
        k(EventType.IMPRESSION);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        return this.f52194e.G(instamartProduct, false, false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    public final String b() {
        Variation variation = this.b;
        boolean zT = StringsKt.T(variation.getPrice().getPricePerUnit());
        this.K.f(!zT);
        return !zT ? w.k("₹", variation.getPrice().getPricePerUnit()) : variation.getPrice().getPricePerUnit();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    public final String g() {
        Variation variation = this.b;
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        if (flashSalePrice != null) {
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            k kVar = this.f52194e;
            kVar.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
            if (flashSalePrice2 == null || kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) > flashSalePrice2.getRedemptionUnits()) {
                return flashSalePrice.getListingDescription();
            }
        }
        return variation.getPrice().getOffer().getDescription();
    }

    public final String h() {
        return androidx.camera.camera2.internal.l.i((int) in.swiggy.android.imCart.utils.a.d(this.b, this.f52194e), "₹");
    }

    public abstract String i();

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    public final in.swiggy.android.dls.addbutton.g j() {
        boolean z;
        boolean z2;
        final int i2 = 0;
        final int i3 = 1;
        in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.u.f43985c, new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.c
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        if (eVar.P == 0) {
                            eVar.k(EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR);
                        } else {
                            eVar.k(EventType.CLICK_INCR);
                        }
                        String str = eVar.f52192c;
                        Variation variation = eVar.b;
                        l lVarF = in.swiggy.android.imCart.utils.a.f(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : eVar.f52191a, ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null), eVar.f52192c, false, 0, null, null, eVar.s, null, null, 222);
                        Boolean bool = eVar.f52200k;
                        eVar.f52194e.o(new in.swiggy.android.imCart.operations.f(str, lVarF, 0, null, bool != null ? bool.booleanValue() : false, false, eVar.p, true, false, null, 1836));
                        break;
                    default:
                        eVar.k(EventType.CLICK_DEC);
                        String str2 = eVar.f52192c;
                        Variation variation2 = eVar.b;
                        eVar.f52194e.o(new in.swiggy.android.imCart.operations.e(str2, variation2.getItemId(), 0, 8, variation2.getSpinId(), eVar.p));
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.c
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        if (eVar.P == 0) {
                            eVar.k(EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR);
                        } else {
                            eVar.k(EventType.CLICK_INCR);
                        }
                        String str = eVar.f52192c;
                        Variation variation = eVar.b;
                        l lVarF = in.swiggy.android.imCart.utils.a.f(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : eVar.f52191a, ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null), eVar.f52192c, false, 0, null, null, eVar.s, null, null, 222);
                        Boolean bool = eVar.f52200k;
                        eVar.f52194e.o(new in.swiggy.android.imCart.operations.f(str, lVarF, 0, null, bool != null ? bool.booleanValue() : false, false, eVar.p, true, false, null, 1836));
                        break;
                    default:
                        eVar.k(EventType.CLICK_DEC);
                        String str2 = eVar.f52192c;
                        Variation variation2 = eVar.b;
                        eVar.f52194e.o(new in.swiggy.android.imCart.operations.e(str2, variation2.getItemId(), 0, 8, variation2.getSpinId(), eVar.p));
                        break;
                }
                return Unit.f87273a;
            }
        }, new in.swiggy.android.food.pmm.g(22), null, this.P, null, ItemEmphasis.LOW, this.f52202m != null ? new in.swiggy.android.dls.addbutton.a(new in.swiggy.android.dls.addbutton.b(o0.handpicked_instamart_primary_thumbs_up), null) : null, AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT_V2, null, null, null, null, null, null, null, 260416);
        Variation variation = this.b;
        if (variation.getPrice().getFlashSalePrice() == null && !this.r) {
            return gVar;
        }
        if (this.S) {
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            k kVar = this.f52194e;
            kVar.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
            boolean z3 = flashSalePrice != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) <= flashSalePrice.getRedemptionUnits();
            ObservableBoolean observableBoolean = this.T;
            observableBoolean.f(z3);
            if (observableBoolean.b) {
                z2 = false;
            } else {
                double actual = variation.getPrice().getActual();
                FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
                if (Intrinsics.a(actual, flashSalePrice2 != null ? Double.valueOf(flashSalePrice2.getNonFlashSalePrice()) : null)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            this.U.f(z2);
        }
        this.F.f(h());
        this.G.f(SpannableString.valueOf(h()));
        this.E.f(0);
        String strG = g();
        strG.getClass();
        n nVarB = new Regex("(\\d+)%\\s*(.*)").b(strG);
        if (nVarB != null) {
            z = true;
            strG = w.m((String) ((u0) nVarB.a()).get(1), "%\n", (String) ((u0) nVarB.a()).get(2));
        } else {
            z = true;
        }
        ObservableField observableField = this.x;
        observableField.f(strG);
        String str = (String) observableField.b;
        this.y.f((str == null || (StringsKt.T(str) ^ z) != z) ? false : z);
        this.L.f(i());
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0151  */
    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX WARN: Code duplicated, block: B:65:0x0181  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0186  */
    /* JADX WARN: Code duplicated, block: B:69:0x0188  */
    /* JADX WARN: Code duplicated, block: B:72:0x019d  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a1  */
    public final void k(EventType eventType) {
        String objName;
        String str;
        String context;
        String str2;
        String str3;
        String str4;
        String str5;
        in.swiggy.android.analytics.gtm.c cVarS;
        int i2;
        in.swiggy.android.analytics.interfaces.a aVar;
        String context2;
        Map<String, String> extraData;
        Variation variation = this.b;
        Pair pair = new Pair("storeId", variation.getStoreId());
        Pair pair2 = new Pair("variantId", variation.getItemId());
        int i3 = this.f52197h + 1;
        Pair pair3 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i3));
        Pair pair4 = new Pair("hc", "true");
        Pair pair5 = new Pair("bl", "IM");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, pair3, pair4, pair5, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(this.n)));
        HashMap map = this.o;
        if (map != null) {
            linkedHashMapI.putAll(map);
        }
        AnalyticsData analyticsData = this.f52198i;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMapI.putAll(extraData);
        }
        String str6 = (String) ((BaseIMVariantSelectionVM$addItems$1$1) this.q).invoke(variation.getStoreId());
        if (str6 != null) {
            linkedHashMapI.put("storeIDflag", str6);
        }
        linkedHashMapI.put("msUnlocked", String.valueOf(((f) this).v.b));
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        k kVar = this.f52194e;
        kVar.getClass();
        itemType.getClass();
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        linkedHashMapI.put("flashSale", String.valueOf(flashSalePrice != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) < flashSalePrice.getRedemptionUnits()));
        InstamartProductRating instamartProductRating = variation.getInstamartProductRating();
        linkedHashMapI.put("itemRating", String.valueOf(instamartProductRating != null ? instamartProductRating.getItemRating() : null));
        InstamartProductRating instamartProductRating2 = variation.getInstamartProductRating();
        linkedHashMapI.put("itemRatingCount", String.valueOf(instamartProductRating2 != null ? instamartProductRating2.getItemRatingCount() : null));
        String str7 = this.f52201l;
        if (str7 != null && str7.length() != 0) {
            linkedHashMapI.put("searchString", str7);
        }
        linkedHashMapI.put("ai_search", String.valueOf(this.t));
        int i4 = d.f52190a[eventType.ordinal()];
        try {
            if (i4 == 1 || i4 == 2) {
                objName = eventType.getObjName();
            } else {
                if (i4 == 3) {
                    if (analyticsData == null || (objName = analyticsData.getClickObjectName()) == null) {
                        str = "-";
                    }
                    if (analyticsData != null || (context = analyticsData.getContext()) == null) {
                        context = "{}";
                    }
                    String itemId = variation.getItemId();
                    itemId.getClass();
                    JSONObject jSONObject = new JSONObject(context);
                    jSONObject.put("itemId", itemId);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    str2 = string;
                    if (this.r) {
                        linkedHashMapI.put("bl", "GIFTING");
                    }
                    str3 = this.f52196g;
                    if (str3 == null) {
                        str4 = "-";
                    } else {
                        str4 = str3;
                    }
                    if (str7 == null) {
                        str5 = "-";
                    } else {
                        str5 = str7;
                    }
                    cVarS = this.f52195f.s(str4, str, str5, i3, str2, linkedHashMapI);
                    i2 = d.f52190a[eventType.ordinal()];
                    aVar = this.f52195f;
                    if (i2 == 1) {
                        aVar.a(cVarS);
                    } else {
                        aVar.d(cVarS);
                    }
                }
                objName = (analyticsData == null || (context2 = analyticsData.getContext()) == null || !StringsKt.K(context2, "adTrackingId", false)) ? eventType.getObjName() : androidx.camera.camera2.internal.l.o(eventType.getObjName(), "-ad");
            }
            JSONObject jSONObject2 = new JSONObject(context);
            jSONObject2.put("itemId", itemId);
            String string2 = JSONObjectInstrumentation.toString(jSONObject2);
            string2.getClass();
            str2 = string2;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("CartEventUtils", e2);
            str2 = context;
        }
        str = objName;
        if (analyticsData != null) {
            context = "{}";
        } else {
            context = "{}";
        }
        String itemId2 = variation.getItemId();
        itemId2.getClass();
        if (this.r) {
            linkedHashMapI.put("bl", "GIFTING");
        }
        str3 = this.f52196g;
        if (str3 == null) {
            str4 = "-";
        } else {
            str4 = str3;
        }
        if (str7 == null) {
            str5 = "-";
        } else {
            str5 = str7;
        }
        cVarS = this.f52195f.s(str4, str, str5, i3, str2, linkedHashMapI);
        i2 = d.f52190a[eventType.ordinal()];
        aVar = this.f52195f;
        if (i2 == 1) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        Object next;
        l lVar;
        l lVar2;
        Variation variation;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        k kVar = this.f52194e;
        boolean z2 = false;
        if (z) {
            this.P = 0;
        } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            int i2 = this.P;
            int i3 = ((in.swiggy.android.imCart.operations.e) iVar).f52419d;
            this.P = i2 <= i3 ? 0 : i2 - i3;
        } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            l lVar3 = ((in.swiggy.android.imCart.operations.f) iVar).b;
            Variation variation2 = lVar3.f52274c;
            Variation variation3 = lVar3.f52274c;
            this.P = kVar.W1(variation2.getItemId(), variation3.getSpinId(), variation3.getStealDealInfo() != null ? ItemType.STEAL_DEAL : ItemType.SPIN_COLLECTION_ITEM);
        }
        int i4 = this.P;
        e0 cart = kVar.getCart();
        cart.getClass();
        Variation variation4 = this.b;
        String strN = null;
        if (variation4 != null) {
            String strN2 = in.swiggy.android.dodineoutwidgets.di.a.n(variation4);
            if (strN2 == null) {
                c0 c0Var = cart instanceof c0 ? (c0) cart : null;
                if (c0Var == null) {
                    lVar = null;
                } else {
                    Iterator it = c0Var.f52017a.b.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        lVar2 = (l) next;
                        if (Intrinsics.e(lVar2.f52274c.getItemId(), variation4.getItemId())) {
                            break;
                        }
                    } while (!Intrinsics.e(lVar2.f52274c.getSpinId(), variation4.getSpinId()));
                    lVar = (l) next;
                }
                if (lVar != null && (variation = lVar.f52274c) != null) {
                    strN = in.swiggy.android.dodineoutwidgets.di.a.n(variation);
                }
            } else {
                strN = strN2;
            }
        }
        if (i4 >= 1 && strN != null && !StringsKt.T(strN)) {
            z2 = true;
        }
        this.Q.f(z2);
        this.R.f(j());
    }
}
