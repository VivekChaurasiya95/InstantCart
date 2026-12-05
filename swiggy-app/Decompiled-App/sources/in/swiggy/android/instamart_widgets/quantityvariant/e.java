package in.swiggy.android.instamart_widgets.quantityvariant;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.DisplayStyle;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.f;
import in.swiggy.android.tejas.commons.feature.g;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.o0;
import in.swiggy.dls.im.componentkit.items.p0;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a, n {
    public final int A;
    public final ObservableField B;
    public final int C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final float I;
    public final float J;
    public final ObservableField K;
    public final ObservableBoolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f54871a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f54872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f54874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets_kit.multivariant.c f54875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f54876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.food.feature.offers.bottomsheet.a f54877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f54878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.dls.imageloading.e f54879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f54880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f54881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f54882m;
    public final ObservableField n;
    public final boolean o;
    public final ObservableField p;
    public final int q;
    public final int r;
    public final Integer s;
    public final ObservableField t;
    public final int u;
    public final boolean v;
    public final int w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    /* JADX WARN: Code duplicated, block: B:85:0x0149  */
    public e(g gVar, DisplayStyle displayStyle, j jVar, i iVar, boolean z, boolean z2, k kVar, in.swiggy.android.instamart_widgets_kit.multivariant.c cVar, boolean z3, in.swiggy.android.food.feature.offers.bottomsheet.a aVar) {
        f price;
        in.swiggy.android.tejas.commons.feature.b offerPrice;
        String units;
        int i2;
        o0 o0Var;
        in.swiggy.android.tejas.commons.feature.d offerApplied;
        String listingDescription;
        f price2;
        SalePrice salePrice;
        in.swiggy.android.tejas.commons.feature.b mrp;
        in.swiggy.android.tejas.commons.feature.b mrp2;
        in.swiggy.android.tejas.commons.feature.b mrp3;
        String units2;
        gVar.getClass();
        displayStyle.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f54871a = gVar;
        this.b = jVar;
        this.f54872c = iVar;
        this.f54873d = z2;
        this.f54874e = kVar;
        this.f54875f = cVar;
        this.f54876g = z3;
        this.f54877h = aVar;
        this.f54878i = new ObservableBoolean(false);
        f price3 = gVar.getPrice();
        String strConcat = ((price3 != null ? price3.getFlashSalePriceDetails() : null) != null || (price = gVar.getPrice()) == null || (offerPrice = price.getOfferPrice()) == null || (units = offerPrice.getUnits()) == null) ? "" : "₹".concat(units);
        this.f54880k = strConcat;
        f price4 = gVar.getPrice();
        String strConcat2 = (price4 == null || (mrp3 = price4.getMrp()) == null || (units2 = mrp3.getUnits()) == null) ? "" : "₹".concat(units2);
        this.f54881l = strConcat2;
        InventoryStatus inventoryStatus = gVar.getInventoryStatus();
        InventoryStatus inventoryStatus2 = InventoryStatus.INVENTORY_STATUS_IN_STOCK;
        this.f54882m = inventoryStatus == inventoryStatus2 ? 1.0f : 0.5f;
        this.n = new ObservableField(Float.valueOf(gVar.getInventoryStatus() == inventoryStatus2 ? 1.0f : 0.5f));
        f price5 = gVar.getPrice();
        if ((price5 != null ? price5.getMrp() : null) != null) {
            f price6 = gVar.getPrice();
            String units3 = (price6 == null || (mrp2 = price6.getMrp()) == null) ? null : mrp2.getUnits();
            if (units3 != null && units3.length() != 0) {
                f price7 = gVar.getPrice();
                if (!Intrinsics.e((price7 == null || (mrp = price7.getMrp()) == null) ? null : mrp.getUnits(), "0")) {
                    strConcat.equals(strConcat2);
                }
            }
        }
        boolean z4 = true;
        this.o = gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_SOLD_OUT;
        this.p = new ObservableField(Integer.valueOf(in.swiggy.android.instamart_widgets.d.multivariant_unselected));
        String imageUri = gVar.getImageUri();
        this.q = (imageUri == null || imageUri.length() == 0 || displayStyle == DisplayStyle.DISPLAY_STYLE_WITH_TEXT_AND_PRICE) ? 8 : 0;
        f price8 = gVar.getPrice();
        if ((price8 != null ? price8.getMaxSaverPrice() : null) != null) {
            i2 = 0;
        } else {
            f price9 = gVar.getPrice();
            if ((price9 != null ? price9.getFlashSalePriceDetails() : null) != null) {
                i2 = 0;
            } else {
                i2 = cVar.f55035a ? 4 : 8;
            }
        }
        this.r = i2;
        Integer numValueOf = (i2 != 8 || (price2 = gVar.getPrice()) == null || (salePrice = price2.getSalePrice()) == null) ? null : Integer.valueOf((int) salePrice.getOfferPrice());
        this.s = numValueOf;
        if (numValueOf != null) {
            o0Var = new o0(numValueOf, gVar.getInventoryStatus() == inventoryStatus2, 2);
        } else {
            o0Var = p0.f83954a;
        }
        this.t = new ObservableField(o0Var);
        this.u = numValueOf != null ? 0 : cVar.b ? 4 : 8;
        f price10 = gVar.getPrice();
        this.v = (price10 != null ? price10.getFlashSalePriceDetails() : null) != null;
        f price11 = gVar.getPrice();
        int i3 = ((price11 == null || (offerApplied = price11.getOfferApplied()) == null || (listingDescription = offerApplied.getListingDescription()) == null) ? 0 : listingDescription.length()) > 0 ? 0 : cVar.f55036c ? 4 : 8;
        this.w = i3;
        this.x = new ObservableField(Integer.valueOf(i3));
        OfferHighlights offerHighlightsB = b();
        this.y = new ObservableField(offerHighlightsB != null ? offerHighlightsB.getText() : null);
        OfferHighlights offerHighlightsB2 = b();
        this.z = new ObservableField(in.swiggy.android.dlsutils.e.c(offerHighlightsB2 != null ? offerHighlightsB2.getTextColor() : null, "text_color_high_emphasis"));
        this.A = (i2 != 8 || cVar.b) ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_130dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_120dp);
        this.B = new ObservableField(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_96dp)));
        String subtext = gVar.getSubtext();
        if (subtext != null && !StringsKt.T(subtext)) {
            z4 = false;
        }
        this.C = !z4 ? 0 : cVar.f55038e ? 4 : 8;
        this.D = new ObservableField("");
        this.E = new ObservableField(Boolean.FALSE);
        this.F = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.G = new ObservableField(Boolean.valueOf(cVar.f55037d));
        this.H = new ObservableField(Float.valueOf(1.0f));
        this.I = 0.6f;
        this.J = 1.0f;
        this.K = new ObservableField();
        this.L = new ObservableBoolean(z);
    }

    public final a0 a() {
        MaxSaverPrice maxSaverPrice;
        FlashSalePrice flashSalePriceDetails;
        in.swiggy.android.tejas.commons.feature.d offerApplied;
        String listingDescription;
        g gVar = this.f54871a;
        f price = gVar.getPrice();
        if (price != null && (flashSalePriceDetails = price.getFlashSalePriceDetails()) != null) {
            int flashSalePrice = (int) flashSalePriceDetails.getFlashSalePrice();
            f price2 = gVar.getPrice();
            String str = (price2 == null || (offerApplied = price2.getOfferApplied()) == null || (listingDescription = offerApplied.getListingDescription()) == null) ? "" : listingDescription;
            boolean z = gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_IN_STOCK;
            String flashSaleEndTime = flashSalePriceDetails.getFlashSaleEndTime();
            return new a0(flashSalePrice, 0, str, false, z, false, flashSaleEndTime == null ? "" : flashSaleEndTime, null, flashSalePriceDetails.getNonFlashSaleUnitLevelPrice(), 576);
        }
        f price3 = gVar.getPrice();
        if (price3 == null || (maxSaverPrice = price3.getMaxSaverPrice()) == null) {
            return new a0(0, 0, "", false, true, false, null, null, null, 2016);
        }
        int price4 = maxSaverPrice.getPrice();
        int mov = maxSaverPrice.getMov();
        String discount = maxSaverPrice.getDiscount();
        if (discount == null) {
            discount = "";
        }
        return new a0(price4, mov, discount, this.L.b, gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_IN_STOCK, false, null, null, maxSaverPrice.getPricePerUnit(), 960);
    }

    public final OfferHighlights b() {
        List<OfferHighlights> offerHighlights;
        f price = this.f54871a.getPrice();
        if (price != null) {
            SalePrice salePrice = price.getSalePrice();
            if (salePrice == null || (offerHighlights = salePrice.getOfferHighlights()) == null) {
                in.swiggy.android.tejas.commons.feature.d offerApplied = price.getOfferApplied();
                offerHighlights = offerApplied != null ? offerApplied.getOfferHighlights() : null;
            }
            if (offerHighlights != null) {
                return (OfferHighlights) CollectionsKt.firstOrNull(offerHighlights);
            }
        }
        return null;
    }

    public final boolean c() {
        if (!this.L.b) {
            return false;
        }
        f price = this.f54871a.getPrice();
        return (price != null ? price.getMaxSaverPrice() : null) != null;
    }

    public final void d() {
        String text;
        a0 a0VarA = a();
        if (this.f54873d || c()) {
            text = a0VarA.f83751c;
        } else {
            OfferHighlights offerHighlightsB = b();
            text = offerHighlightsB != null ? offerHighlightsB.getText() : null;
        }
        ObservableField observableField = this.x;
        if (text == null || StringsKt.T(text)) {
            observableField.f(Integer.valueOf(this.f54875f.f55036c ? 4 : 8));
        } else {
            observableField.f(0);
            this.y.f(text);
        }
    }

    public final void e() {
        String unitLevelPrice;
        SalePrice salePrice;
        a0 a0VarA = a();
        if (this.f54873d || c()) {
            unitLevelPrice = a0VarA.f83759k;
        } else {
            g gVar = this.f54871a;
            f price = gVar.getPrice();
            unitLevelPrice = null;
            if ((price != null ? price.getSalePrice() : null) != null) {
                f price2 = gVar.getPrice();
                if (price2 != null && (salePrice = price2.getSalePrice()) != null) {
                    unitLevelPrice = salePrice.getUnitLevelPrice();
                }
            } else {
                f price3 = gVar.getPrice();
                if (price3 != null) {
                    unitLevelPrice = price3.getUnitLevelPrice();
                }
            }
        }
        ObservableField observableField = this.E;
        if (unitLevelPrice == null || StringsKt.T(unitLevelPrice) || !this.f54876g) {
            observableField.f(Boolean.FALSE);
            return;
        }
        observableField.f(Boolean.TRUE);
        this.H.f(Float.valueOf(c() ? this.I : this.J));
        this.F.f(c() ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.D.f(this.f54874e.d(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, unitLevelPrice));
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        this.L.f(z);
        e();
        d();
        g();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final void g() {
        TextColor textColor;
        if (this.L.b) {
            f price = this.f54871a.getPrice();
            if ((price != null ? price.getMaxSaverPrice() : null) != null) {
                textColor = TextColor.TEXT_COLOR_DISABLED;
            } else if (this.s != null) {
                textColor = TextColor.TEXT_COLOR_DISABLED;
            } else {
                textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            }
        } else if (this.s != null) {
            textColor = TextColor.TEXT_COLOR_DISABLED;
        } else {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        this.K.f(textColor);
    }

    public final void h() {
        boolean z = this.f54878i.b;
        ObservableField observableField = this.n;
        ObservableField observableField2 = this.p;
        if (z) {
            observableField2.f(Integer.valueOf(in.swiggy.android.instamart_widgets.d.multivariant_selected));
            observableField.f(Float.valueOf(1.0f));
            return;
        }
        g gVar = this.f54871a;
        observableField2.f(Integer.valueOf(d.f54870a[gVar.getInventoryStatus().ordinal()] == 1 ? in.swiggy.android.instamart_widgets.d.multivariant_oos_dash_background : in.swiggy.android.instamart_widgets.d.multivariant_unselected));
        InventoryStatus inventoryStatus = gVar.getInventoryStatus();
        InventoryStatus inventoryStatus2 = InventoryStatus.INVENTORY_STATUS_IN_STOCK;
        observableField.f(Float.valueOf(inventoryStatus != inventoryStatus2 ? 0.5f : 1.0f));
        if (gVar.getInventoryStatus() == inventoryStatus2) {
            e();
        } else {
            this.H.f(Float.valueOf(0.5f));
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.dls.imageloading.e eVar;
        h();
        e();
        d();
        g();
        int iN = this.f54874e.n(in.swiggy.android.commonsui.ui.g.dimen_72dp);
        String imageUri = this.f54871a.getImageUri();
        if (imageUri != null) {
            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.b, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 1010);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
            eVar = new in.swiggy.android.dls.imageloading.e(imageUri, aVarA, i.c(this.f54872c, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, bucketKey$BucketKeyValue, false, 24));
        } else {
            eVar = null;
        }
        this.f54879j = eVar;
    }
}
