package in.swiggy.android.dish.pdp.viewmodels;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dish.dishviewmodels.t;
import in.swiggy.android.dls.addbutton.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.BadgeViewTypeVariant;
import in.swiggy.dls.componentkit.menuitem.n;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43760a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f43760a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0353  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MenuItem menuItem;
        String context;
        String screenName;
        List<DishImageBadge> list;
        String str;
        String str2;
        String strM;
        String str3;
        int i2 = this.f43760a;
        boolean z = false;
        String string = "";
        n nVar = null;
        numValueOf = null;
        Integer numValueOf = null;
        nVar = null;
        h hVar = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) hVar.q2.getF87262a()).booleanValue() && (menuItem = hVar.f43766g) != null && menuItem.enableWidgetBadges && Intrinsics.e(menuItem.dishType, "DINEOUT_DIGITAL_ITEM")) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                MenuItem menuItem2 = hVar.f43766g;
                if (menuItem2 == null || !((Boolean) hVar.r2.getF87262a()).booleanValue()) {
                    return null;
                }
                List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list2 = menuItem2.widgetBadges;
                list2.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.g gVar = (in.swiggy.android.mxn.feature.dynamicwidget.g) hVar.u.getF87262a();
                in.swiggy.android.analytics.interfaces.a aVarC4 = hVar.c4();
                AnalyticsData analyticsData = hVar.X;
                String str4 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "menu" : screenName;
                AnalyticsData analyticsData2 = hVar.X;
                String str5 = (analyticsData2 == null || (context = analyticsData2.getContext()) == null) ? "" : context;
                gVar.getClass();
                return new in.swiggy.android.dish.badge.f(list2, gVar, aVarC4, str4, str5);
            case 2:
                i iVar = hVar.p;
                if (iVar != null) {
                    return i.c(iVar, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27);
                }
                Intrinsics.l("dlsImageLoader");
                throw null;
            case 3:
                in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.c((in.swiggy.android.dls.imageloading.h) hVar.w.getF87262a(), (in.swiggy.android.dls.imageloading.g) hVar.v.getF87262a());
                if (!((Boolean) hVar.r2.getF87262a()).booleanValue()) {
                    AppType appTypeS3 = hVar.S3();
                    MenuItem menuItem3 = hVar.f43766g;
                    appTypeS3.getClass();
                    if (in.swiggy.android.dish.utils.b.f43848a[appTypeS3.ordinal()] == 1) {
                        if (menuItem3 != null) {
                            list = menuItem3.itemOverlayTags;
                        } else {
                            list = null;
                        }
                    } else if (menuItem3 != null) {
                        list = menuItem3.imageBadges;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    list.getClass();
                    if (!list.isEmpty() && ((DishImageBadge) CollectionsKt.U(list)).getImageId().length() != 0) {
                        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.U(list);
                        Padding padding = dishImageBadge.getPadding();
                        nVar = new n(dishImageBadge.getImageId(), dishImageBadge.getSize().getWidth(), dishImageBadge.getSize().getHeight(), padding != null ? new l(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null);
                    }
                    cVar.a(nVar, BadgeViewTypeVariant.Pdp);
                }
                return cVar;
            case 4:
                return Float.valueOf(hVar.Z3().n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
            case 5:
                in.swiggy.android.commons.utils.contextservice.c cVarU3 = hVar.U3();
                MenuItem menuItem4 = hVar.f43766g;
                String str6 = menuItem4 != null ? menuItem4.mImagePath : null;
                if (menuItem4 != null && (!menuItem4.mIsInStock) && (str = menuItem4.outOfStockImageId) != null && str.length() != 0) {
                    z = true;
                }
                return in.swiggy.android.commons.utils.contextservice.c.h(cVarU3, str6, z, hVar.w2);
            case 6:
                int i3 = hVar.f43764e.b;
                if (980 <= i3 && i3 < 1001) {
                    i3 = 1000;
                }
                int i4 = i3;
                int i5 = (int) (((double) i4) / 1.519d);
                in.swiggy.android.commons.utils.contextservice.c cVarU4 = hVar.U3();
                MenuItem menuItem5 = hVar.f43766g;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVarU4).z(i5, i4, menuItem5 != null ? menuItem5.mImagePath : null, (menuItem5 == null || !(menuItem5.mIsInStock ^ true) || (str2 = menuItem5.outOfStockImageId) == null || str2.length() == 0) ? false : true, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarU4).r() : null, hVar.w2, false, false);
            case 7:
                MenuItem menuItem6 = hVar.f43766g;
                Boolean boolValueOf = menuItem6 != null ? Boolean.valueOf(menuItem6.y()) : null;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(boolValueOf, bool)) {
                    MenuItem menuItem7 = hVar.f43766g;
                    if (Intrinsics.e((menuItem7 == null || (strM = menuItem7.m()) == null) ? null : Boolean.valueOf(StringsKt.T(strM)), bool)) {
                        string = hVar.Z3().getString(in.swiggy.android.commonsui.ui.n.customization_available);
                    }
                }
                String str7 = string;
                e eVar = new e(hVar, 17);
                e eVar2 = new e(hVar, 18);
                int i6 = hVar.K.b;
                q qVar = q.f43981c;
                ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) hVar.R3()).a());
                AddButtonConfiguration addButtonConfiguration = hVar.f43768i;
                String text = addButtonConfiguration != null ? addButtonConfiguration.getText() : null;
                AddButtonConfiguration addButtonConfiguration2 = hVar.f43768i;
                Integer icon = addButtonConfiguration2 != null ? addButtonConfiguration2.getIcon() : null;
                AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT add_button_icon_quick_checkout = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE;
                Integer numValueOf2 = (icon != null && icon.intValue() == add_button_icon_quick_checkout.f27073a) ? Integer.valueOf(in.swiggy.android.dls.i.dls_ic_chevron_right_12dp) : null;
                AddButtonConfiguration addButtonConfiguration3 = hVar.f43768i;
                Integer icon2 = addButtonConfiguration3 != null ? addButtonConfiguration3.getIcon() : null;
                int i7 = add_button_icon_quick_checkout.f27073a;
                if (icon2 != null && icon2.intValue() == i7) {
                    numValueOf = Integer.valueOf(hVar.Z3().n(in.swiggy.android.dls.h.spacing_xx_small));
                }
                return new in.swiggy.android.dls.addbutton.g(qVar, eVar, eVar2, null, str7, i6, null, null, null, null, themeTypeU, text, numValueOf2, numValueOf, null, null, null, 231360);
            case 8:
                j jVar = hVar.q;
                if (jVar != null) {
                    return j.b(jVar, false, null, null, false, false, 511);
                }
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            case 9:
                in.swiggy.android.dish.badge.d dVar = hVar.t;
                if (dVar == null) {
                    Intrinsics.l("dynamicWidgetBadgeProviderFactory");
                    throw null;
                }
                i iVar2 = hVar.p;
                if (iVar2 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVarC5 = hVar.c4();
                k kVar = hVar.s;
                if (kVar != null) {
                    return dVar.a(iVar2, aVarC5, kVar, hVar.W3());
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 10:
                MenuItem menuItem8 = hVar.f43766g;
                if (!com.facebook.appevents.j.C(menuItem8 != null ? Boolean.valueOf(menuItem8.mIsInStock) : null)) {
                    return "";
                }
                MenuItem menuItem9 = hVar.f43766g;
                if (menuItem9 != null) {
                    return menuItem9.m();
                }
                return null;
            case 11:
                Restaurant restaurant = hVar.f43767h;
                if (restaurant != null) {
                    return Boolean.valueOf(restaurant.q());
                }
                return null;
            case 12:
                MenuItem menuItem10 = hVar.f43766g;
                return (menuItem10 == null || (str3 = menuItem10.mDescription) == null) ? "" : str3;
            case 13:
                MenuItem menuItem11 = hVar.f43766g;
                String strA = menuItem11 != null ? menuItem11.a() : null;
                if (strA == null || strA.length() == 0) {
                    return "";
                }
                in.swiggy.android.mvvm.services.k kVarZ3 = hVar.Z3();
                int i8 = in.swiggy.android.dish.j.allergen_info;
                MenuItem menuItem12 = hVar.f43766g;
                return kVarZ3.d(i8, menuItem12 != null ? menuItem12.a() : null);
            case 14:
                return r1.b((in.swiggy.android.dependencyconfig.d) hVar.R3());
            case 15:
                return ((in.swiggy.android.dependencyconfig.d) hVar.R3()).a();
            case 16:
                AppType appTypeS4 = hVar.S3();
                appTypeS4.getClass();
                if (in.swiggy.android.dish.utils.b.f43848a[appTypeS4.ordinal()] == 1) {
                    return new in.swiggy.android.widget.restaurant.commons.model.a(TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.commonsui.ui.g.dimen_1dp, Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_0dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_4dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_14dp));
                }
                return null;
            case 17:
                int i9 = hVar.K.b;
                Lazy lazy = hVar.a2;
                if (i9 == 0) {
                    ((t) lazy.getF87262a()).a();
                } else {
                    ((t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 18:
                ((t) hVar.a2.getF87262a()).b();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                AppType appTypeS5 = hVar.S3();
                appTypeS5.getClass();
                return in.swiggy.android.dish.utils.b.f43848a[appTypeS5.ordinal()] == 1 ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            case 20:
                AppType appTypeS6 = hVar.S3();
                appTypeS6.getClass();
                return in.swiggy.android.dish.utils.b.f43848a[appTypeS6.ordinal()] == 1 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            case 21:
                AppType appTypeS7 = hVar.S3();
                appTypeS7.getClass();
                return in.swiggy.android.dish.utils.b.f43848a[appTypeS7.ordinal()] == 1 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            case 22:
                AppType appTypeS8 = hVar.S3();
                appTypeS8.getClass();
                return in.swiggy.android.dish.utils.b.f43848a[appTypeS8.ordinal()] == 1 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            case 23:
                return new t(hVar, 2);
            case 24:
                AnalyticsData analyticsData3 = hVar.X;
                if (!Intrinsics.e(analyticsData3 != null ? analyticsData3.getScreenName() : null, "menu")) {
                    AnalyticsData analyticsData4 = hVar.X;
                    if (!Intrinsics.e(analyticsData4 != null ? analyticsData4.getScreenName() : null, "explore")) {
                        AnalyticsData analyticsData5 = hVar.X;
                        if (Intrinsics.e(analyticsData5 != null ? analyticsData5.getScreenName() : null, "menu-search")) {
                            if (com.payu.otpparser.d.d0(hVar.W3())) {
                                z = true;
                            }
                        }
                    } else if (com.payu.otpparser.d.d0(hVar.W3())) {
                        z = true;
                    }
                } else if (com.payu.otpparser.d.d0(hVar.W3())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return Boolean.valueOf(com.facebook.appevents.j.O(hVar.W3().getValue("consumer_android_badges_framework_enabled"), true));
        }
    }
}
