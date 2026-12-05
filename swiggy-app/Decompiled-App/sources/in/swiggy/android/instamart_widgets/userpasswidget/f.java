package in.swiggy.android.instamart_widgets.userpasswidget;

import android.content.SharedPreferences;
import android.graphics.Color;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.a, in.swiggy.android.imCart.listeners.b, s, in.swiggy.android.instamart_widgets_kit.userpasswidget.a {
    public final int A;
    public final Lazy B;
    public final int C;
    public final Integer D;
    public final int E;
    public final TextColor F;
    public final TextColor G;
    public final TextColor H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final ObservableField R;
    public final ObservableInt S;
    public final ObservableInt T;
    public final ObservableField U;
    public final ObservableField V;
    public final ObservableField W;
    public final Lazy X;
    public final Lazy Y;
    public u1 Z;
    public boolean c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.userpass.a f54936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f54938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f54939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f54940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f54941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f54942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f54943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f54944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public y f54945m;
    public in.swiggy.android.analytics.interfaces.a n;
    public k o;
    public SharedPreferences p;
    public in.swiggy.android.listingkit.handlers.c q;
    public final Lazy r;
    public final Lazy s;
    public final InstamartProduct t;
    public final Variation u;
    public final String v;
    public final String w;
    public final boolean x;
    public final ThemeType y;
    public final int z;

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:103:0x0189  */
    /* JADX WARN: Code duplicated, block: B:104:0x018c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0192  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:111:0x019d  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:130:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da A[Catch: Exception -> 0x00f3, TryCatch #2 {Exception -> 0x00f3, blocks: (B:45:0x00ce, B:47:0x00d4, B:57:0x00ee, B:49:0x00da, B:51:0x00e0), top: B:132:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[Catch: Exception -> 0x00f3, TryCatch #2 {Exception -> 0x00f3, blocks: (B:45:0x00ce, B:47:0x00d4, B:57:0x00ee, B:49:0x00da, B:51:0x00e0), top: B:132:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110 A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:64:0x0102, B:66:0x010a, B:72:0x0117, B:68:0x0110), top: B:128:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0170  */
    /* JADX WARN: Code duplicated, block: B:96:0x0177  */
    /* JADX WARN: Code duplicated, block: B:99:0x0180  */
    public f(in.swiggy.android.tejas.im.userpass.a aVar, int i2, AnalyticsData analyticsData, Map map, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, int i3, int i4) {
        Integer numValueOf;
        Price price;
        double discounted;
        Integer numValueOf2;
        String strI;
        boolean z;
        ThemeType themeType;
        int color;
        int color2;
        int color3;
        BackgroundDetailsV2 backgroundDetailsV2B;
        String str;
        boolean z2;
        TextColor textColor;
        TextColor textColor2;
        TextColor textColor3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        String textColor4;
        BackgroundDetailsV2 backgroundDetailsV2B2;
        String iconColor;
        BackgroundDetailsV2 backgroundDetailsV2B3;
        BackgroundDetailsV2 backgroundDetailsV2B4;
        String backgroundColor;
        Price price2;
        SalePrice salePrice;
        Price price3;
        SalePrice salePrice2;
        List<Variation> variations;
        aVar.getClass();
        this.f54936d = aVar;
        this.f54937e = i2;
        this.f54938f = analyticsData;
        this.f54939g = map;
        this.f54940h = bVar;
        this.f54941i = function0;
        this.f54942j = i3;
        this.f54943k = i4;
        final char c2 = 1 == true ? 1 : 0;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i10 = c2;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i10) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation = fVar2.u;
                        String str2 = (variation == null || (images = variation.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation == null || (displayName = variation.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation != null ? variation.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation == null || variation.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation == null || (price6 = variation.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation != null && (price5 = variation.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation != null && (price4 = variation.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation2 = fVar.u;
                        return new ObservableInt(variation2 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation2.getItemId(), variation2.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        final int i10 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i11 = i10;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i11) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation = fVar2.u;
                        String str2 = (variation == null || (images = variation.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation == null || (displayName = variation.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation != null ? variation.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation == null || variation.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation == null || (price6 = variation.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation != null && (price5 = variation.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation != null && (price4 = variation.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation2 = fVar.u;
                        return new ObservableInt(variation2 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation2.getItemId(), variation2.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        IMProductWithAnalytics iMProductWithAnalyticsE = aVar.e();
        Integer numValueOf3 = null;
        InstamartProduct item = iMProductWithAnalyticsE != null ? iMProductWithAnalyticsE.getItem() : null;
        this.t = item;
        Variation variation = (item == null || (variations = item.getVariations()) == null) ? null : (Variation) CollectionsKt.firstOrNull(variations);
        this.u = variation;
        try {
            try {
                try {
                    if (variation == null || (price3 = variation.getPrice()) == null || (salePrice2 = price3.getSalePrice()) == null) {
                        if (variation == null || (price = variation.getPrice()) == null) {
                            numValueOf = null;
                        } else {
                            discounted = price.getDiscounted();
                        }
                        this.v = "₹" + numValueOf;
                        if (variation != null || (price2 = variation.getPrice()) == null || (salePrice = price2.getSalePrice()) == null) {
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf((int) salePrice.getOfferPrice());
                        }
                        if (numValueOf2 != null) {
                            strI = l.i((int) variation.getPrice().getDiscounted(), "₹");
                        } else {
                            strI = "";
                        }
                        this.w = strI;
                        final int i11 = 0;
                        z = aVar.k() == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT;
                        this.x = z;
                        if (z) {
                            themeType = ThemeType.INSTAMART_LIGHT;
                        } else {
                            themeType = ThemeType.INSTAMART_DARK;
                        }
                        this.y = themeType;
                        backgroundDetailsV2B3 = aVar.b();
                        if (backgroundDetailsV2B3 != null || (backgroundColor = backgroundDetailsV2B3.getColor()) == null) {
                            backgroundDetailsV2B4 = aVar.b();
                            if (backgroundDetailsV2B4 != null) {
                                backgroundColor = backgroundDetailsV2B4.getBackgroundColor();
                            } else {
                                backgroundColor = null;
                            }
                            if (backgroundColor == null) {
                                if (z) {
                                    backgroundColor = "#EAECFF";
                                } else {
                                    backgroundColor = "#263E9C";
                                }
                            }
                        }
                        color = Color.parseColor(backgroundColor);
                        this.z = color;
                        backgroundDetailsV2B2 = this.f54936d.b();
                        if (backgroundDetailsV2B2 != null || (iconColor = backgroundDetailsV2B2.getIconColor()) == null) {
                            if (this.x) {
                                iconColor = "#EAECFF";
                            } else {
                                iconColor = "#1C4BB3";
                            }
                        }
                        color2 = Color.parseColor(iconColor);
                        this.A = color2;
                        final int i12 = 3;
                        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i13 = i12;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i13) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        color3 = Color.parseColor(this.f54936d.h());
                        this.C = color3;
                        backgroundDetailsV2B = this.f54936d.b();
                        if (backgroundDetailsV2B != null && (textColor4 = backgroundDetailsV2B.getTextColor()) != null) {
                            textColor4 = textColor4.length() <= 0 ? null : textColor4;
                            if (textColor4 != null) {
                                try {
                                    numValueOf3 = Integer.valueOf(Color.parseColor(textColor4));
                                } catch (Exception unused) {
                                }
                            }
                        }
                        this.D = numValueOf3;
                        if (this.x) {
                            str = "#1A5C618A";
                        } else {
                            str = "#1AFFFFFF";
                        }
                        this.E = Color.parseColor(str);
                        z2 = this.x;
                        if (z2) {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        } else {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                        }
                        this.F = textColor;
                        if (z2) {
                            textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        } else {
                            textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        }
                        this.G = textColor2;
                        if (z2) {
                            textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                        } else {
                            textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                        }
                        this.H = textColor3;
                        i5 = this.f54943k;
                        if (i5 > 0) {
                            i6 = (int) (i5 * 0.13f);
                        } else {
                            i6 = 0;
                        }
                        this.I = i6;
                        if (i5 > 0) {
                            i7 = (int) (i5 * 0.010928961f);
                        } else {
                            i7 = 0;
                        }
                        this.J = i7;
                        if (i5 > 0) {
                            i8 = (int) (i5 * 0.032786883f);
                        } else {
                            i8 = 0;
                        }
                        this.K = i8;
                        if (i5 > 0) {
                            i9 = (int) (i5 * 0.043715846f);
                        } else {
                            i9 = 0;
                        }
                        this.L = i9;
                        final int i13 = 4;
                        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i14 = i13;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i14) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        final int i14 = 5;
                        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i15 = i14;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i15) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        final int i15 = 6;
                        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i16 = i15;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i16) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        final int i16 = 7;
                        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i17 = i16;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i17) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        final int i17 = 8;
                        this.Q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i18 = i17;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i18) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        this.R = new ObservableField(this.f54936d.j());
                        this.S = new ObservableInt(this.f54936d.m());
                        this.T = new ObservableInt(this.f54936d.l());
                        this.U = new ObservableField(this.f54936d.m() + RemoteSettings.FORWARD_SLASH_STRING + this.f54936d.l() + " times");
                        this.V = new ObservableField(this.v);
                        this.W = new ObservableField(this.w);
                        final int i18 = 9;
                        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i19 = i18;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i19) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
                            public final /* synthetic */ f b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                InstamartProduct instamartProduct;
                                String displayName;
                                Price price4;
                                Price price5;
                                SalePrice salePrice3;
                                Price price6;
                                List<String> images;
                                String image;
                                int i19 = i11;
                                Object objValueOf = null;
                                f fVar = this.b;
                                switch (i19) {
                                    case 0:
                                        f fVar2 = this.b;
                                        Variation variation2 = fVar2.u;
                                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                                        h hVar = (h) fVar2.r.getF87262a();
                                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                                            objValueOf = Double.valueOf(price4.getDiscounted());
                                        }
                                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                                    case 1:
                                        j jVar = fVar.f54944l;
                                        if (jVar != null) {
                                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                                        }
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    case 2:
                                        y yVar = fVar.f54945m;
                                        if (yVar == null) {
                                            Intrinsics.l("imCart");
                                            throw null;
                                        }
                                        k kVar = fVar.o;
                                        if (kVar == null) {
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        }
                                        SharedPreferences sharedPreferences = fVar.p;
                                        if (sharedPreferences != null) {
                                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                                        }
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    case 3:
                                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                                            return null;
                                        }
                                        if (image.length() <= 0) {
                                            image = null;
                                        }
                                        if (image != null) {
                                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                                        }
                                        return null;
                                    case 4:
                                        String strF = fVar.f54936d.f();
                                        if (strF.length() <= 0) {
                                            strF = null;
                                        }
                                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                                    case 5:
                                        String strF2 = fVar.f54936d.f();
                                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                                    case 6:
                                        return new ObservableField(fVar.f54936d.n());
                                    case 7:
                                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                                    case 8:
                                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                                        dVar.c();
                                        return dVar;
                                    default:
                                        Variation variation3 = fVar.u;
                                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                                }
                            }
                        });
                    }
                    discounted = salePrice2.getOfferPrice();
                    color3 = Color.parseColor(this.f54936d.h());
                } catch (Exception unused2) {
                    color3 = Color.parseColor("#7D68F7");
                }
                backgroundDetailsV2B3 = aVar.b();
                if (backgroundDetailsV2B3 != null) {
                    backgroundDetailsV2B4 = aVar.b();
                    if (backgroundDetailsV2B4 != null) {
                        backgroundColor = backgroundDetailsV2B4.getBackgroundColor();
                    } else {
                        backgroundColor = null;
                    }
                    if (backgroundColor == null) {
                        if (z) {
                            backgroundColor = "#EAECFF";
                        } else {
                            backgroundColor = "#263E9C";
                        }
                    }
                } else {
                    backgroundDetailsV2B4 = aVar.b();
                    if (backgroundDetailsV2B4 != null) {
                        backgroundColor = backgroundDetailsV2B4.getBackgroundColor();
                    } else {
                        backgroundColor = null;
                    }
                    if (backgroundColor == null) {
                        if (z) {
                            backgroundColor = "#EAECFF";
                        } else {
                            backgroundColor = "#263E9C";
                        }
                    }
                }
                color = Color.parseColor(backgroundColor);
            } catch (Exception unused3) {
                color = this.x ? Color.parseColor("#EAECFF") : Color.parseColor("#263E9C");
            }
            backgroundDetailsV2B2 = this.f54936d.b();
            if (backgroundDetailsV2B2 != null) {
                if (this.x) {
                    iconColor = "#EAECFF";
                } else {
                    iconColor = "#1C4BB3";
                }
            } else if (this.x) {
                iconColor = "#EAECFF";
            } else {
                iconColor = "#1C4BB3";
            }
            color2 = Color.parseColor(iconColor);
        } catch (Exception unused4) {
            color2 = this.x ? Color.parseColor("#EAECFF") : Color.parseColor("#1C4BB3");
        }
        numValueOf = Integer.valueOf((int) discounted);
        this.v = "₹" + numValueOf;
        if (variation != null) {
            numValueOf2 = null;
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            strI = l.i((int) variation.getPrice().getDiscounted(), "₹");
        } else {
            strI = "";
        }
        this.w = strI;
        final int i19 = 0;
        if (aVar.k() == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT) {
        }
        this.x = z;
        if (z) {
            themeType = ThemeType.INSTAMART_LIGHT;
        } else {
            themeType = ThemeType.INSTAMART_DARK;
        }
        this.y = themeType;
        this.z = color;
        this.A = color2;
        final int i110 = 3;
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i111 = i110;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i111) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        this.C = color3;
        backgroundDetailsV2B = this.f54936d.b();
        if (backgroundDetailsV2B != null) {
            if (textColor4.length() <= 0) {
            }
            if (textColor4 != null) {
                numValueOf3 = Integer.valueOf(Color.parseColor(textColor4));
            }
        }
        this.D = numValueOf3;
        if (this.x) {
            str = "#1A5C618A";
        } else {
            str = "#1AFFFFFF";
        }
        this.E = Color.parseColor(str);
        z2 = this.x;
        if (z2) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        } else {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        }
        this.F = textColor;
        if (z2) {
            textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        } else {
            textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        }
        this.G = textColor2;
        if (z2) {
            textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        } else {
            textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
        }
        this.H = textColor3;
        i5 = this.f54943k;
        if (i5 > 0) {
            i6 = (int) (i5 * 0.13f);
        } else {
            i6 = 0;
        }
        this.I = i6;
        if (i5 > 0) {
            i7 = (int) (i5 * 0.010928961f);
        } else {
            i7 = 0;
        }
        this.J = i7;
        if (i5 > 0) {
            i8 = (int) (i5 * 0.032786883f);
        } else {
            i8 = 0;
        }
        this.K = i8;
        if (i5 > 0) {
            i9 = (int) (i5 * 0.043715846f);
        } else {
            i9 = 0;
        }
        this.L = i9;
        final int i111 = 4;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i112 = i111;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i112) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        final int i112 = 5;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i113 = i112;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i113) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        final int i113 = 6;
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i114 = i113;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i114) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        final int i114 = 7;
        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i115 = i114;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i115) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        final int i115 = 8;
        this.Q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i116 = i115;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i116) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        this.R = new ObservableField(this.f54936d.j());
        this.S = new ObservableInt(this.f54936d.m());
        this.T = new ObservableInt(this.f54936d.l());
        this.U = new ObservableField(this.f54936d.m() + RemoteSettings.FORWARD_SLASH_STRING + this.f54936d.l() + " times");
        this.V = new ObservableField(this.v);
        this.W = new ObservableField(this.w);
        final int i116 = 9;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i117 = i116;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i117) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.userpasswidget.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InstamartProduct instamartProduct;
                String displayName;
                Price price4;
                Price price5;
                SalePrice salePrice3;
                Price price6;
                List<String> images;
                String image;
                int i117 = i19;
                Object objValueOf = null;
                f fVar = this.b;
                switch (i117) {
                    case 0:
                        f fVar2 = this.b;
                        Variation variation2 = fVar2.u;
                        String str2 = (variation2 == null || (images = variation2.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = ((variation2 == null || (displayName = variation2.getName()) == null) && ((instamartProduct = fVar2.t) == null || (displayName = instamartProduct.getDisplayName()) == null)) ? "" : displayName;
                        String quantityPrimaryDescription = variation2 != null ? variation2.getQuantityPrimaryDescription() : null;
                        String str4 = quantityPrimaryDescription == null ? "" : quantityPrimaryDescription;
                        boolean z3 = (variation2 == null || variation2.getInStock()) ? false : true;
                        h hVar = (h) fVar2.r.getF87262a();
                        Double dValueOf = (variation2 == null || (price6 = variation2.getPrice()) == null) ? null : Double.valueOf(price6.getActual());
                        if (variation2 != null && (price5 = variation2.getPrice()) != null && (salePrice3 = price5.getSalePrice()) != null) {
                            objValueOf = Double.valueOf(salePrice3.getOfferPrice());
                        } else if (variation2 != null && (price4 = variation2.getPrice()) != null) {
                            objValueOf = Double.valueOf(price4.getDiscounted());
                        }
                        return new in.swiggy.android.imCart.crouton.k(str2, hVar, str3, str4, !Intrinsics.e(dValueOf, objValueOf), z3, new in.swiggy.android.dls.addbutton.g(u.f43985c, new UserPassWidgetViewModel$buildAddButtonDataModel$1(0, fVar2, f.class, "incrementItem", "incrementItem()V", 0), new UserPassWidgetViewModel$buildAddButtonDataModel$2(0, fVar2, f.class, "decrementItem", "decrementItem()V", 0), new in.swiggy.android.instamart_base.product.a(25), null, fVar2.S3().b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_STROKE, fVar2.y, null, null, null, null, null, null, 258880), z3 ? 0.5f : 1.0f);
                    case 1:
                        j jVar = fVar.f54944l;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        y yVar = fVar.f54945m;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        k kVar = fVar.o;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 3:
                        BackgroundDetailsV2 backgroundDetailsV2B5 = fVar.f54936d.b();
                        if (backgroundDetailsV2B5 == null || (image = backgroundDetailsV2B5.getImage()) == null) {
                            return null;
                        }
                        if (image.length() <= 0) {
                            image = null;
                        }
                        if (image != null) {
                            return ((h) fVar.r.getF87262a()).b(0, 0, image);
                        }
                        return null;
                    case 4:
                        String strF = fVar.f54936d.f();
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        return new ObservableField(strF != null ? ((h) fVar.r.getF87262a()).b(0, 0, strF) : null);
                    case 5:
                        String strF2 = fVar.f54936d.f();
                        return new ObservableField(strF2.length() > 0 ? strF2 : null);
                    case 6:
                        return new ObservableField(fVar.f54936d.n());
                    case 7:
                        return ((in.swiggy.android.widget.multisizemxn.item.d) fVar.Q.getF87262a()).f75923i;
                    case 8:
                        in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                        in.swiggy.android.tejas.im.userpass.a aVar2 = fVar.f54936d;
                        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(cVar, aVar2.g(), null, aVar2.d(), null, null, null, 233);
                        dVar.c();
                        return dVar;
                    default:
                        Variation variation3 = fVar.u;
                        return new ObservableInt(variation3 != null ? ((in.swiggy.android.imCart.listeners.k) fVar.s.getF87262a()).W1(variation3.getItemId(), variation3.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
                }
            }
        });
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        return ((in.swiggy.android.imCart.listeners.k) this.s.getF87262a()).G(instamartProduct, false, false);
    }

    public final void R3(Variation variation, InstamartProduct instamartProduct) {
        String screenName;
        String productId = instamartProduct.getProductId();
        in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variation, instamartProduct.getProductId(), false, S3().b, null, null, instamartProduct.getParentProductId(), null, null, 218);
        AnalyticsData analyticsDataA = this.f54936d.a();
        if (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) {
            screenName = "store-menu-subscription-order-instamart";
        }
        o(new in.swiggy.android.imCart.operations.f(productId, lVarF, 0, screenName, false, false, null, true, false, null, 1908));
    }

    public final ObservableInt S3() {
        return (ObservableInt) this.X.getF87262a();
    }

    public final in.swiggy.android.imCart.crouton.k T3() {
        return (in.swiggy.android.imCart.crouton.k) this.Y.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    public final void U3() {
        ArrayList arrayList;
        String productId;
        String type;
        LinkedHashMap linkedHashMapV3 = V3(EventType.CLICK, null);
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.tejas.im.userpass.a aVar = this.f54936d;
        AnalyticsData analyticsDataA = aVar.a();
        String screenName = analyticsDataA != null ? analyticsDataA.getScreenName() : null;
        businessLine.getClass();
        if (linkedHashMapV3 != null) {
            HashMap map = new HashMap();
            map.putAll(linkedHashMapV3);
            if (screenName != null) {
                map.put("screenName", screenName);
            }
            ArrayList arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayListX.add(map);
            arrayList = arrayListX;
        } else {
            arrayList = null;
        }
        CTA ctaC = aVar.c();
        String link = ctaC != null ? ctaC.getLink() : null;
        if (link != null && link.length() != 0) {
            k kVar = this.o;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            if (ctaC == null || (type = ctaC.getType()) == null) {
                type = "deeplink";
            } else {
                if (type.length() <= 0) {
                    type = null;
                }
                if (type == null) {
                    type = "deeplink";
                }
            }
            k.q(kVar, type, ctaC != null ? ctaC.getLink() : null, null, arrayList, 4);
            return;
        }
        InstamartProduct instamartProduct = this.t;
        if (instamartProduct == null || (productId = instamartProduct.getProductId()) == null) {
            return;
        }
        String parentProductId = instamartProduct.getParentProductId();
        Variation variation = this.u;
        String spinId = variation != null ? variation.getSpinId() : null;
        HashMap mapE = p0.e(new Pair("INSTAMART_PRODUCT_ID", productId));
        if (parentProductId != null) {
            mapE.put("INSTAMART_PARENT_PRODUCT_ID", parentProductId);
        }
        if (spinId != null) {
            mapE.put("INSTAMART_SPIN_ID", spinId);
        }
        k kVar2 = this.o;
        if (kVar2 != null) {
            kVar2.h("OPEN_PDP", null, arrayList, mapE);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    public final LinkedHashMap V3(EventType eventType, String str) {
        String clickObjectName;
        AnalyticsData analyticsData;
        InstamartProduct item;
        IMProductWithAnalytics iMProductWithAnalyticsE;
        InstamartProduct item2;
        AnalyticsData analyticsData2;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        String str2;
        String strM;
        AnalyticsData analyticsData3 = this.f54938f;
        if (analyticsData3 == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData3 = analyticsData3.getExtraData();
        if (extraData3 != null) {
            linkedHashMap.putAll(extraData3);
        }
        Map<String, String> extraData4 = analyticsData3.getExtraData();
        if (extraData4 != null && (str2 = extraData4.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str2)) != null) {
            linkedHashMap.put("l1NodeVal", strM);
        }
        String strValueOf = (String) linkedHashMap.get("vposw");
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f54940h;
        if (strValueOf == null) {
            strValueOf = String.valueOf(bVar.f74366c + 1);
        }
        String str3 = strValueOf;
        linkedHashMap.put("vposw", str3);
        String str4 = (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS);
        if (str4 == null) {
            str4 = "1";
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str4);
        linkedHashMap.put("bl", "IM");
        in.swiggy.android.tejas.im.userpass.a aVar = this.f54936d;
        AnalyticsData analyticsDataA = aVar.a();
        if (analyticsDataA != null && (extraData2 = analyticsDataA.getExtraData()) != null) {
            linkedHashMap.putAll(extraData2);
        }
        if (str != null) {
            linkedHashMap.put("storeId", str);
        }
        if (analyticsData3.getImpressionObjectName() != null && eventType == EventType.IMPRESSION) {
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            in.swiggy.android.analytics.interfaces.a aVarK2 = k();
            String screenName = analyticsData3.getScreenName();
            String impressionObjectName = analyticsData3.getImpressionObjectName();
            String value = analyticsData3.getValue();
            if (value == null) {
                value = "-";
            }
            aVarK.a(aVarK2.s(screenName, impressionObjectName, value, this.f54937e, analyticsData3.getContext(), linkedHashMap));
        }
        if (analyticsData3.getClickObjectName() != null && eventType == EventType.CLICK) {
            in.swiggy.android.analytics.interfaces.a aVarK3 = k();
            in.swiggy.android.analytics.interfaces.a aVarK4 = k();
            String screenName2 = analyticsData3.getScreenName();
            String clickObjectName2 = analyticsData3.getClickObjectName();
            String value2 = analyticsData3.getValue();
            aVarK3.d(aVarK4.s(screenName2, clickObjectName2, value2 == null ? "-" : value2, this.f54937e, analyticsData3.getContext(), linkedHashMap));
            return linkedHashMap;
        }
        IMProductWithAnalytics iMProductWithAnalyticsE2 = aVar.e();
        if (iMProductWithAnalyticsE2 != null && (analyticsData2 = iMProductWithAnalyticsE2.getAnalyticsData()) != null && (extraData = analyticsData2.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        int i2 = bVar.f74366c;
        int i3 = bVar.b;
        int i4 = bVar.f74365a;
        GridItemOrdering gridItemOrdering = bVar.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMap, this.f54939g, businessLine, i2, i3, i4, gridItemOrdering, this.f54941i);
        InstamartProduct instamartProduct = this.t;
        if (instamartProduct != null) {
            com.google.android.play.core.splitinstall.l.h(linkedHashMap, instamartProduct);
        }
        IMProductWithAnalytics iMProductWithAnalyticsE3 = aVar.e();
        linkedHashMap.put("oos-flag", String.valueOf(iMProductWithAnalyticsE3 == null || (item = iMProductWithAnalyticsE3.getItem()) == null || !item.isAvailable() || (iMProductWithAnalyticsE = aVar.e()) == null || (item2 = iMProductWithAnalyticsE.getItem()) == null || !item2.getInStock()));
        int[] iArr = e.f54935a;
        int i5 = iArr[eventType.ordinal()];
        if (i5 == 1) {
            clickObjectName = "item-impression";
        } else if (i5 != 2) {
            clickObjectName = eventType.getObjName();
        } else {
            clickObjectName = analyticsData3.getClickObjectName();
            if (clickObjectName == null) {
                clickObjectName = "click-item";
            }
        }
        String str5 = clickObjectName;
        in.swiggy.android.analytics.interfaces.a aVarK5 = k();
        String screenName3 = analyticsData3.getScreenName();
        String value3 = analyticsData3.getValue();
        String str6 = value3 == null ? "-" : value3;
        IMProductWithAnalytics iMProductWithAnalyticsE4 = aVar.e();
        in.swiggy.android.analytics.gtm.c cVarI = aVarK5.i(screenName3, str5, str6, str3, (iMProductWithAnalyticsE4 == null || (analyticsData = iMProductWithAnalyticsE4.getAnalyticsData()) == null) ? null : analyticsData.getContext(), linkedHashMap);
        if (iArr[eventType.ordinal()] == 1) {
            k().a(cVarI);
            return null;
        }
        k().d(cVarI);
        return linkedHashMap;
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        V3(EventType.IMPRESSION, null);
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        if (z && ((in.swiggy.android.imCart.operations.d) iVar).f52416a) {
            this.Z = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1(null, this), 2);
            return;
        }
        Variation variation = this.u;
        if (variation == null) {
            return;
        }
        if (z) {
            S3().f(0);
            u1 u1Var = this.Z;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.Z = null;
            return;
        }
        if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            if (Intrinsics.e(eVar.b, variation.getItemId()) || Intrinsics.e(eVar.f52418c, variation.getSpinId())) {
                S3().f(S3().b - eVar.f52419d);
                return;
            }
            return;
        }
        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
            in.swiggy.android.imCart.data.l lVar = fVar.b;
            if (Intrinsics.e(lVar.f52274c.getItemId(), variation.getItemId()) || Intrinsics.e(lVar.f52274c.getSpinId(), variation.getSpinId())) {
                if (!fVar.f52425f) {
                    S3().f(S3().b + fVar.f52422c);
                    return;
                }
                u1 u1Var2 = this.Z;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                this.Z = null;
                S3().f(variation != null ? ((in.swiggy.android.imCart.listeners.k) this.s.getF87262a()).W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0);
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void o(i iVar) {
        ((in.swiggy.android.imCart.listeners.k) this.s.getF87262a()).o(iVar);
    }
}
