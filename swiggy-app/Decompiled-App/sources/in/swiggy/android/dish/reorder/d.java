package in.swiggy.android.dish.reorder;

import android.text.Spanned;
import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dish.dishviewmodels.x;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.listingkit.interfaces.n;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.MenuItemOfferCategory;
import in.swiggy.dls.componentkit.menuitem.g0;
import in.swiggy.dls.componentkit.menuitem.j;
import in.swiggy.dls.componentkit.menuitem.o;
import in.swiggy.dls.componentkit.menuitem.q;
import in.swiggy.dls.componentkit.menuitem.r;
import in.swiggy.dls.componentkit.menuitem.s;
import in.swiggy.dls.componentkit.menuitem.u;
import in.swiggy.dls.componentkit.menuitem.v;
import in.swiggy.dls.componentkit.menuitem.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class d extends c0 implements n {
    public final MenuItemV2Entity o3;
    public final io.reactivex.internal.disposables.a p3;
    public final AnalyticsData q3;
    public final int r3;
    public final ObservableBoolean s3;
    public String t3;
    public j u3;
    public j v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MenuItemV2Entity menuItemV2Entity, io.reactivex.internal.disposables.a aVar, AnalyticsData analyticsData, int i2, String str, d0 d0Var) {
        super(menuItemV2Entity, d0Var, analyticsData, null, aVar, false, null, 232);
        aVar.getClass();
        this.o3 = menuItemV2Entity;
        this.p3 = aVar;
        this.q3 = analyticsData;
        this.r3 = i2;
        this.s3 = new ObservableBoolean(true);
        this.A.f(true);
        this.t3 = str;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
    }

    public final boolean D4() {
        PriceComparisonComms priceComparisonComms;
        ArrayList data;
        return com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.M.a()).a()) && (priceComparisonComms = this.f43692j.priceComparisonComms) != null && (data = priceComparisonComms.getData()) != null && (data.isEmpty() ^ true);
    }

    public void E4() {
        Spanned spanned;
        v vVar;
        int i2;
        int i3;
        in.swiggy.android.dls.a aVar;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        v vVar2;
        String textColor;
        TextStyleV2 textStyleV2L1;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B1;
        String text;
        String str;
        boolean z = this.z;
        d0 d0Var = this.M;
        h aVar2 = (d4() || c4()) ? new in.swiggy.dls.componentkit.menuitem.a(new x(27, this), new x(26, this), new MenuV4ReorderViewModel$setDataModel$actionBtn$1(0, this, d.class, "goToCart", "goToCart()V", 0), z ? d0Var.f43522a.d().getString(in.swiggy.android.commonsui.ui.n.customization_available) : "", (ThemeType) null, (AddItemButtonV2Variant) null, 112) : new in.swiggy.dls.componentkit.menuitem.b(this.s);
        MenuItem menuItem = this.f43692j;
        String str2 = menuItem.mDescription;
        boolean z2 = str2 == null || str2.length() == 0;
        String str3 = menuItem.mImagePath;
        String str4 = (str3 == null || str3.length() == 0) ? null : menuItem.mImagePath;
        ArrayList arrayList = new ArrayList();
        if (menuItem.isBestSeller.booleanValue()) {
            arrayList.add(new r(d0Var.f43522a.d().f(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller)));
        }
        if (g4().a()) {
            int i4 = menuItem.itemLevelDiscount;
            arrayList.add(new r(i4 != 1 ? i4 != 3 ? d0Var.f43522a.d().f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : d0Var.f43522a.d().f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : d0Var.f43522a.d().f(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1)));
        }
        if (menuItem.isBolt.booleanValue() && (str = menuItem.boltImageId) != null && str.length() != 0 && arrayList.size() < 2) {
            String str5 = menuItem.boltImageId;
            str5.getClass();
            arrayList.add(new s(new in.swiggy.android.dls.imageloading.e(str5, in.swiggy.android.commonsui.utils.dls.j.b(d0Var.c(), false, null, null, true, false, in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), i.c(d0Var.b(), 0, true, BucketKey$BucketKeyValue.PASSIVE, false, 25))));
        }
        in.swiggy.android.dish.dishviewmodels.v vVar3 = d0Var.f43522a;
        in.swiggy.android.dish.dishviewmodels.v vVar4 = d0Var.f43522a;
        String strB = ((in.swiggy.android.repositories.saveablecontexts.h) vVar3.f()).b("item_dish_rating", "unfilled");
        z zVar = i4().f56161d ? new z(i4().b, i4().f56162e, strB.equals("filled") || strB.equals("unfilled"), ((in.swiggy.android.repositories.saveablecontexts.h) vVar4.f()).b("item_dish_rating", "unfilled").equals("filled"), null, null, 0, null, null, null, 0, 4080) : null;
        String string = vVar4.e().getString("item_details_message", "More Details");
        o oVar = !z2 ? new o(string != null ? string : "More Details") : null;
        String str6 = menuItem.mName;
        str6.getClass();
        Spanned spanned2 = h4().f43657h;
        DietaryClassification dietaryClassification = Intrinsics.e(menuItem.r(), MenuItem.VEG) ? DietaryClassification.VEG : DietaryClassification.NON_VEG;
        Spanned spanned3 = h4().f43657h;
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, vVar4.d(), in.swiggy.android.dishkit.d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        MenuItemOfferCategory menuItemOfferCategoryF = in.swiggy.android.accounts.utils.b.F(menuItem.offerCategory);
        String str7 = menuItem.offerHeader;
        String str8 = menuItem.offerSubHeader;
        if (D4()) {
            PriceComparisonComms priceComparisonComms = menuItem.priceComparisonComms;
            if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
                spanned = spanned2;
                vVar2 = null;
            } else {
                ArrayList data = priceComparisonComms.getData();
                ArrayList arrayList2 = new ArrayList(b0.q(data, 10));
                Iterator it = data.iterator();
                while (it.hasNext()) {
                    PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) it.next();
                    String assetType = priceComparisonCommsItem.getAssetType();
                    String str9 = assetType == null ? "" : assetType;
                    Iterator it2 = it;
                    Spanned spanned4 = spanned2;
                    boolean zK = StringsKt.K(str9, "LOTTIE", true);
                    PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                    PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                    String assetId = priceComparisonCommsItem.getAssetId();
                    String str10 = assetId == null ? "" : assetId;
                    PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                    String str11 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                    int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                    if (headerStyling == null || (textColor = headerStyling.getTextColor()) == null) {
                        textColor = "";
                    }
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                    if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    }
                    arrayList2.add(new u(str10, zK, str11, textSize, textColorC, textStyleV2L1, headerStyling != null ? headerStyling.getMaxLines() : 1, false));
                    it = it2;
                    spanned2 = spanned4;
                }
                spanned = spanned2;
                vVar2 = new v(arrayList2, priceComparisonComms.getIsAnimationEnabled() && arrayList2.size() >= 2);
            }
            vVar = vVar2;
        } else {
            str6 = str6;
            spanned = spanned2;
            vVar = null;
        }
        if (D4()) {
            Lazy lazy = f0.f30325a;
            i2 = f0.a(d0Var.d()).f30322a;
        } else {
            i2 = 0;
        }
        q qVar = new q(str6, spanned, dietaryClassification, spanned3, null, null, null, null, eVarA, null, menuItemOfferCategoryF, str7, str8, vVar, i2, 3568);
        in.swiggy.android.dls.imageloading.d dVar2 = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(d0Var.c(), false, null, null, false, false, 511), i.c(d0Var.b(), 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
        String str12 = h4().f43660k;
        int i5 = this.x.b;
        in.swiggy.android.dls.a aVar3 = new in.swiggy.android.dls.a("", "");
        boolean z3 = (d4() || c4()) ? false : true;
        if (menuItem.newSpecialCategoryTags.isEmpty()) {
            i3 = i5;
            aVar = aVar3;
            dVar = null;
        } else {
            List<MenuSpecialItemCategoryTags> list = menuItem.newSpecialCategoryTags;
            list.getClass();
            List<MenuSpecialItemCategoryTags> list2 = list;
            ArrayList arrayList3 = new ArrayList(b0.q(list2, 10));
            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list2) {
                String text2 = menuSpecialItemCategoryTags.getText();
                int i6 = i5;
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "text_color_high_emphasis");
                LabelFont font = menuSpecialItemCategoryTags.getFont();
                in.swiggy.android.dls.a aVar4 = aVar3;
                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                arrayList3.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC2, textStyleV2L0, text2));
                i5 = i6;
                aVar3 = aVar4;
            }
            i3 = i5;
            aVar = aVar3;
            dVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList3);
        }
        List<DishImageBadge> list3 = menuItem.imageBadges;
        list3.getClass();
        in.swiggy.dls.componentkit.menuitem.n nVarJ4 = j4(list3);
        in.swiggy.android.dls.imageloading.d dVar3 = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(d0Var.c(), (d4() || c4()) ? false : true, null, null, false, false, 510), i.c(d0Var.b(), 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
        boolean parentHasTags = this.o3.getData().getParentHasTags();
        if (d0Var.f43533m == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        final int i7 = 0;
        final int i8 = 1;
        j jVar = new j(qVar, str4, dVar2, str12, arrayList, Integer.valueOf(i3), zVar, oVar, new Function0(this) { // from class: in.swiggy.android.dish.reorder.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Function1 function1L2;
                Function1 function1L3;
                int i9 = i7;
                d dVar4 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.dishkit.interfaces.a aVar5 = dVar4.M.f43528h;
                        if (aVar5 != null && (function1L2 = aVar5.L2()) != null) {
                            function1L2.invoke(dVar4.L);
                        }
                        break;
                    default:
                        in.swiggy.android.dishkit.interfaces.a aVar6 = dVar4.M.f43528h;
                        if (aVar6 != null && (function1L3 = aVar6.L2()) != null) {
                            function1L3.invoke(dVar4.L);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, aVar2, aVar, new Function0(this) { // from class: in.swiggy.android.dish.reorder.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Function1 function1L2;
                Function1 function1L3;
                int i9 = i8;
                d dVar4 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.dishkit.interfaces.a aVar5 = dVar4.M.f43528h;
                        if (aVar5 != null && (function1L2 = aVar5.L2()) != null) {
                            function1L2.invoke(dVar4.L);
                        }
                        break;
                    default:
                        in.swiggy.android.dishkit.interfaces.a aVar6 = dVar4.M.f43528h;
                        if (aVar6 != null && (function1L3 = aVar6.L2()) != null) {
                            function1L3.invoke(dVar4.L);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, Boolean.valueOf(z3), g0.f81058a, null, null, dVar, nVarJ4, parentHasTags, dVar3, null, null, new in.swiggy.android.dinersone.ui.scenes.a(this, 20), ThemeType.DEFAULT, new MenuV4ReorderViewModel$setDataModel$2(1, (l1) this.n3.getF87262a(), l1.class, "onToolTipTargetsLocked", "onToolTipTargetsLocked(Ljava/util/List;)V", 0), 39845888);
        this.v3 = jVar;
        this.u3 = jVar;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final String T3() {
        return this.t3;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final void Z3(String str) {
        this.t3 = str;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        if (D4()) {
            this.s3.f(false);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        if (D4()) {
            this.s3.f(i2 > 90);
        }
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        E4();
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.listingkit.interfaces.a
    public AnalyticsData l() {
        return this.q3;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public void n() throws JSONException {
        Map<String, String> mapC;
        String context;
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL == null || (mapC = analyticsDataL.getExtraData()) == null) {
            mapC = p0.c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapC);
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.M.a()).a())) {
            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, this.f43692j.priceComparisonComms);
        }
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        AnalyticsData analyticsDataL2 = l();
        String screenName = analyticsDataL2 != null ? analyticsDataL2.getScreenName() : null;
        String str = this.o3.getData().getMenuItem().mId;
        AnalyticsData analyticsDataL3 = l();
        if (analyticsDataL3 == null || (context = analyticsDataL3.getContext()) == null) {
            context = "{}";
        }
        k().a(aVarK.s(screenName, "impression-item", str, this.r3, U3(context), linkedHashMap));
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0
    public io.reactivex.internal.disposables.a n4() {
        return this.p3;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.M.f43528h = null;
    }
}
