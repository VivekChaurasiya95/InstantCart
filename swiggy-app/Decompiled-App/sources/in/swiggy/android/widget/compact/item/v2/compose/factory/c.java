package in.swiggy.android.widget.compact.item.v2.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.camera2.internal.f2;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2DietaryClassification;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2OfferKind;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2RatingGradientDirection;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2RatingLayout;
import in.swiggy.android.widget.rig.compose.factory.t;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import kotlin.text.w;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f69751a;
    public final in.swiggy.android.web.intentChooser.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f69752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f69753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imshoppinglist.databinding.f f69754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f69756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f69757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MenuItemV2Entity f69758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f69759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.reactivex.disposables.b f69760k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LambdaSubscriber f69761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f69762m;

    /* JADX WARN: Code duplicated, block: B:104:0x022a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0271  */
    /* JADX WARN: Code duplicated, block: B:112:0x028a  */
    /* JADX WARN: Code duplicated, block: B:113:0x028d  */
    /* JADX WARN: Code duplicated, block: B:119:0x029a  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:124:0x02be  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:138:0x031e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0324  */
    /* JADX WARN: Code duplicated, block: B:144:0x032b  */
    /* JADX WARN: Code duplicated, block: B:146:0x032f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0331  */
    /* JADX WARN: Code duplicated, block: B:150:0x0337  */
    /* JADX WARN: Code duplicated, block: B:151:0x033a  */
    /* JADX WARN: Code duplicated, block: B:154:0x033f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0370  */
    /* JADX WARN: Code duplicated, block: B:164:0x0387  */
    /* JADX WARN: Code duplicated, block: B:165:0x038a  */
    /* JADX WARN: Code duplicated, block: B:167:0x038e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0397  */
    /* JADX WARN: Code duplicated, block: B:170:0x039b  */
    /* JADX WARN: Code duplicated, block: B:173:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:188:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:190:0x03de  */
    /* JADX WARN: Code duplicated, block: B:191:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:194:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:195:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:198:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:199:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:203:0x040a  */
    /* JADX WARN: Code duplicated, block: B:205:0x040e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0415  */
    /* JADX WARN: Code duplicated, block: B:211:0x0420  */
    /* JADX WARN: Code duplicated, block: B:212:0x0423  */
    /* JADX WARN: Code duplicated, block: B:214:0x0427  */
    /* JADX WARN: Code duplicated, block: B:221:0x043f  */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0156  */
    /* JADX WARN: Code duplicated, block: B:55:0x0176  */
    /* JADX WARN: Code duplicated, block: B:56:0x0179  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:62:0x0186  */
    /* JADX WARN: Code duplicated, block: B:64:0x018a  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:69:0x019b  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Code duplicated, block: B:94:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f4  */
    public c(h hVar, f2 f2Var, in.swiggy.android.web.intentChooser.b bVar, j jVar, in.swiggy.android.dls.titleBar.delegate.f fVar, in.swiggy.android.imshoppinglist.databinding.f fVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mxn_common.helpers.b bVar2) {
        String strValueOf;
        boolean z;
        String strD;
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA;
        in.swiggy.android.widget.compact.item.v2.compose.kit.f fVar3;
        boolean zC0;
        RestaurantItemNudge restaurantItemNudgeM;
        in.swiggy.android.widget.compact.item.v2.compose.kit.g gVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        in.swiggy.android.dls.imageloading.h hVarB;
        CompactItemV2DietaryClassification compactItemV2DietaryClassification;
        String str6;
        CompactItemV2RatingLayout compactItemV2RatingLayout;
        String str7;
        String str8;
        CompactItemV2OfferKind compactItemV2OfferKind;
        boolean z2;
        boolean z3;
        ListBuilder listBuilderB;
        int i2;
        String string;
        String strD2;
        String strM;
        String strA;
        String str9;
        String strD3;
        String str10;
        in.swiggy.dls.componentkit.menuitem.rating.d dVar;
        in.swiggy.dls.componentkit.menuitem.rating.b bVar3;
        List list;
        GradientDrawable.Orientation orientation;
        int i3;
        CompactItemV2RatingGradientDirection compactItemV2RatingGradientDirection;
        Integer num;
        Integer num2;
        Integer num3;
        in.swiggy.android.widget.compact.item.v2.compose.kit.i iVar;
        in.swiggy.android.widget.compact.item.v2.compose.kit.i iVar2;
        in.swiggy.dls.componentkit.menuitem.rating.a aVar2;
        String str11;
        boolean z4;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar2;
        String str12 = hVar.f69769a;
        Restaurant restaurant = hVar.f69770c;
        Map map = hVar.f69777j;
        aVar.getClass();
        this.f69751a = hVar;
        this.b = bVar;
        this.f69752c = jVar;
        this.f69753d = fVar;
        this.f69754e = fVar2;
        this.f69755f = aVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(0);
        this.f69756g = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.f69757h = q0VarA2;
        ListingMenuItem listingMenuItem = hVar.b;
        RestaurantEntity restaurantEntity = new RestaurantEntity(listingMenuItem.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
        restaurantEntity.setContextMetadata(hVar.f69778k);
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, null, null, null, null, 96, null);
        String str13 = listingMenuItem.getMenuItem().mId;
        String str14 = "";
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str13 == null ? "" : str13, listingMenuItem.getMenuItem().menuScrollConfig, restaurantEntity.getCta(), new in.swiggy.android.menucommons.generator.b(), restaurantEntity, map != null ? new HashMap(map) : null));
        this.f69758i = menuItemV2Entity;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        e0 e0VarD2 = kotlinx.coroutines.flow.i.d(q0VarA2);
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) f2Var.b;
        AppType appType = hVar.q;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        String strM2 = menuItem.mIsInStock ? null : menuItem.m();
        boolean z5 = restaurant.q() && (strM2 == null || strM2.length() == 0);
        boolean zU = menuItem.u();
        String strF = zU ? menuItem.f() : menuItem.h();
        String strH = zU ? menuItem.h() : null;
        String str15 = menuItem.rating;
        if (str15 == null) {
            strValueOf = null;
        } else {
            str15 = str15.length() <= 0 ? null : str15;
            if (str15 != null) {
                Float fG = w.g(str15);
                strValueOf = String.valueOf(fG != null ? fG.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else {
                strValueOf = null;
            }
        }
        if (strValueOf != null) {
            z = true;
            String str16 = menuItem.ratingCountV2;
            if (str16 != null && str16.length() != 0) {
                str12 = str12;
                strD = kVar.d(n.compact_item_v2_rating_count, menuItem.ratingCountV2);
            }
            int i4 = n.compact_item_v2_rating_count;
            AppTypeRatingConfig.Companion.getClass();
            String str17 = strD;
            eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, i4, in.swiggy.android.menucommons.utils.a.a(appType));
            if (eVarA != null) {
                float f2 = eVarA.f81141a;
                dVar = eVarA.f81150k;
                String str18 = eVarA.f81142c;
                TextColor textColor = eVarA.f81143d;
                TextColor textColor2 = eVarA.f81144e;
                TextColor textColor3 = eVarA.f81145f;
                bVar3 = eVarA.f81146g;
                if (bVar3 != null) {
                    list = bVar3.f81133a;
                } else {
                    list = null;
                }
                List list2 = list == null ? EmptyList.f87280a : list;
                if (bVar3 != null) {
                    orientation = bVar3.b;
                } else {
                    orientation = null;
                }
                if (orientation == null) {
                    i3 = -1;
                } else {
                    i3 = i.f69781a[orientation.ordinal()];
                }
                switch (i3) {
                    case -1:
                    case 8:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT;
                        break;
                    case 0:
                    default:
                        p.j();
                        throw null;
                    case 1:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.TOP_TO_BOTTOM;
                        break;
                    case 2:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT;
                        break;
                    case 3:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.RIGHT_TO_LEFT;
                        break;
                    case 4:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT;
                        break;
                    case 5:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.BOTTOM_TO_TOP;
                        break;
                    case 6:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT;
                        break;
                    case 7:
                        compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.LEFT_TO_RIGHT;
                        break;
                }
                CompactItemV2RatingGradientDirection compactItemV2RatingGradientDirection2 = compactItemV2RatingGradientDirection;
                Integer num4 = eVarA.f81147h;
                TextStyleV2 textStyleV2 = eVarA.f81148i;
                TextStyleV2 textStyleV3 = eVarA.f81149j;
                if (dVar != null) {
                    num = dVar.f81137a;
                } else {
                    num = null;
                }
                int I = f2Var.I(num != null ? num.intValue() : in.swiggy.dls.componentkit.e.rating_v2_card_height);
                if (dVar != null) {
                    num2 = dVar.b;
                } else {
                    num2 = null;
                }
                int I2 = f2Var.I(num2 != null ? num2.intValue() : in.swiggy.android.dls.h.spacing_small);
                if (dVar != null) {
                    num3 = dVar.f81138c;
                } else {
                    num3 = null;
                }
                int I3 = f2Var.I(num3 != null ? num3.intValue() : in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
                if (dVar != null || (cVar2 = dVar.f81139d) == null) {
                    iVar = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4, 0);
                } else {
                    iVar = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(cVar2.f81134a), f2Var.I(cVar2.f81135c), f2Var.I(cVar2.b), f2Var.I(cVar2.f81136d));
                }
                if (dVar != null || (cVar = dVar.f81140e) == null) {
                    iVar2 = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(in.swiggy.android.dls.h.spacing_xxx_small), 0, 0, 14, 0);
                } else {
                    iVar2 = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(cVar.f81134a), f2Var.I(cVar.f81135c), f2Var.I(cVar.b), f2Var.I(cVar.f81136d));
                }
                boolean z6 = eVarA.f81152m;
                aVar2 = eVarA.f81151l;
                if (aVar2 != null) {
                    str11 = aVar2.f81131c;
                } else {
                    str11 = null;
                }
                if (str11 != null || str11.length() == 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                fVar3 = new in.swiggy.android.widget.compact.item.v2.compose.kit.f(f2, str18, textColor, textColor2, textColor3, list2, compactItemV2RatingGradientDirection2, num4, textStyleV2, textStyleV3, I, I2, I3, iVar, iVar2, z6, !z4);
            } else {
                str14 = "";
                strF = strF;
                fVar3 = null;
            }
            zC0 = h0.c0(listingMenuItem.getMenuItem(), restaurant);
            restaurantItemNudgeM = restaurant.m();
            if (zC0) {
                boolean zBooleanValue = ((Boolean) e0VarD2.f87960a.getValue()).booleanValue();
                String strJ = menuItem.j();
                if (restaurantItemNudgeM != null) {
                    strA = restaurantItemNudgeM.getLockedMessage();
                } else {
                    strA = null;
                }
                if (strA == null) {
                    str9 = str14;
                } else {
                    str9 = strA;
                }
                if (restaurantItemNudgeM != null) {
                    strD3 = restaurantItemNudgeM.getUnlockedMessage();
                } else {
                    strD3 = null;
                }
                if (strD3 == null) {
                    str10 = str14;
                } else {
                    str10 = strD3;
                }
                in.swiggy.dls.componentkit.srp.d dVarA = h0.A(strJ, str9, str10, zBooleanValue, hVar.p, false);
                gVar = new in.swiggy.android.widget.compact.item.v2.compose.kit.g(dVarA.b, dVarA.f82100c, dVarA.f82101d, dVarA.f82099a, dVarA.f82102e, dVarA.f82103f, dVarA.f82104g, hVar.p);
            } else {
                gVar = null;
            }
            str = menuItem.mId;
            if (str == null) {
                str2 = str12;
            } else {
                str = StringsKt.T(str) ? null : str;
                if (str != null) {
                    str2 = str;
                } else {
                    str2 = str12;
                }
            }
            str3 = menuItem.mName;
            if (str3 == null) {
                str4 = str14;
            } else {
                str4 = str3;
            }
            str5 = menuItem.mImagePath;
            str5 = str5 == null ? str14 : str5;
            String str19 = str2;
            if (!x.x(str5, "http://", false) || x.x(str5, "https://", false)) {
                hVarB = (in.swiggy.android.commonapp.search.compose.result.filters.i) f2Var.f1071f;
            } else {
                hVarB = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) f2Var.f1070e, false, null, null, false, false, 511);
            }
            String str20 = str4;
            in.swiggy.android.widget.compact.item.v2.compose.kit.h hVar2 = new in.swiggy.android.widget.compact.item.v2.compose.kit.h(str5, new in.swiggy.android.dls.imageloading.a(hVarB, new a0(f2Var, 8)), str3);
            if (menuItem.mIsVeg) {
                compactItemV2DietaryClassification = CompactItemV2DietaryClassification.VEG;
            } else {
                compactItemV2DietaryClassification = CompactItemV2DietaryClassification.NON_VEG;
            }
            if (map != null) {
                str6 = (String) map.get("tab_name");
            } else {
                str6 = null;
            }
            boolean zEquals = (str6 == null ? str14 : str6).equals("Dishes");
            if (appType == AppType.Swiggy) {
                compactItemV2RatingLayout = CompactItemV2RatingLayout.GRADIENT;
            } else {
                compactItemV2RatingLayout = CompactItemV2RatingLayout.NORMAL;
            }
            CompactItemV2RatingLayout compactItemV2RatingLayout2 = compactItemV2RatingLayout;
            str7 = menuItem.imageOverlayText;
            if (str7 != null || str7.length() <= 0) {
                str8 = null;
            } else {
                str8 = str7;
            }
            String str21 = menuItem.offerHeader;
            String str22 = menuItem.offerSubHeader;
            if (menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH) {
                compactItemV2OfferKind = CompactItemV2OfferKind.DEAL_RUSH;
            } else {
                compactItemV2OfferKind = CompactItemV2OfferKind.STANDARD;
            }
            if (menuItem.y()) {
                strM = menuItem.m();
                strM.getClass();
                if (StringsKt.T(strM)) {
                    z2 = z;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(appType) == ThemeType.POP) {
                z3 = z;
            } else {
                z3 = false;
            }
            boolean z7 = hVar.n;
            listBuilderB = z.b();
            if (menuItem.mIsVeg) {
                i2 = in.swiggy.dls.componentkit.l.dls_ck_dietary_veg;
            } else {
                i2 = in.swiggy.dls.componentkit.l.dls_ck_dietary_non_veg;
            }
            string = kVar.getString(i2);
            string = string.length() <= 0 ? null : string;
            if (string != null) {
                listBuilderB.add(string);
            }
            String str23 = menuItem.mName;
            listBuilderB.add(str23 == null ? str14 : str23);
            if (strF.length() > 0) {
                strD2 = strF;
            } else {
                strD2 = null;
            }
            if (strD2 != null) {
                if (strH != null && !StringsKt.T(strH)) {
                    strD2 = kVar.d(in.swiggy.dls.componentkit.l.dls_ck_price_comparison, strH, strD2);
                }
                listBuilderB.add(strD2);
            }
            if (!z5) {
                listBuilderB.add(kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_currently_unavailable));
            }
            this.f69759j = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.compact.item.v2.compose.kit.j(str12, str19, str20, hVar2, compactItemV2DietaryClassification, strF, strH, zEquals, strValueOf, str17, fVar3, compactItemV2RatingLayout2, str8, str21, str22, compactItemV2OfferKind, gVar, e0VarD2, z5, strM2, z2, z3, z7, e0VarD, CollectionsKt.b0(z.a(listBuilderB), ", ", null, null, null, 62))));
        }
        z = true;
        strD = null;
        int i5 = n.compact_item_v2_rating_count;
        AppTypeRatingConfig.Companion.getClass();
        String str110 = strD;
        eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, i5, in.swiggy.android.menucommons.utils.a.a(appType));
        if (eVarA != null) {
            float f3 = eVarA.f81141a;
            dVar = eVarA.f81150k;
            String str111 = eVarA.f81142c;
            TextColor textColor4 = eVarA.f81143d;
            TextColor textColor5 = eVarA.f81144e;
            TextColor textColor6 = eVarA.f81145f;
            bVar3 = eVarA.f81146g;
            if (bVar3 != null) {
                list = bVar3.f81133a;
            } else {
                list = null;
            }
            List list3 = list == null ? EmptyList.f87280a : list;
            if (bVar3 != null) {
                orientation = bVar3.b;
            } else {
                orientation = null;
            }
            if (orientation == null) {
                i3 = -1;
            } else {
                i3 = i.f69781a[orientation.ordinal()];
            }
            switch (i3) {
                case -1:
                case 8:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT;
                    break;
                case 0:
                default:
                    p.j();
                    throw null;
                case 1:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.TOP_TO_BOTTOM;
                    break;
                case 2:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT;
                    break;
                case 3:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.RIGHT_TO_LEFT;
                    break;
                case 4:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT;
                    break;
                case 5:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.BOTTOM_TO_TOP;
                    break;
                case 6:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT;
                    break;
                case 7:
                    compactItemV2RatingGradientDirection = CompactItemV2RatingGradientDirection.LEFT_TO_RIGHT;
                    break;
            }
            CompactItemV2RatingGradientDirection compactItemV2RatingGradientDirection3 = compactItemV2RatingGradientDirection;
            Integer num5 = eVarA.f81147h;
            TextStyleV2 textStyleV4 = eVarA.f81148i;
            TextStyleV2 textStyleV5 = eVarA.f81149j;
            if (dVar != null) {
                num = dVar.f81137a;
            } else {
                num = null;
            }
            int I4 = f2Var.I(num != null ? num.intValue() : in.swiggy.dls.componentkit.e.rating_v2_card_height);
            if (dVar != null) {
                num2 = dVar.b;
            } else {
                num2 = null;
            }
            int I5 = f2Var.I(num2 != null ? num2.intValue() : in.swiggy.android.dls.h.spacing_small);
            if (dVar != null) {
                num3 = dVar.f81138c;
            } else {
                num3 = null;
            }
            int I6 = f2Var.I(num3 != null ? num3.intValue() : in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
            if (dVar != null) {
                iVar = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4, 0);
            } else {
                iVar = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), f2Var.I(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4, 0);
            }
            if (dVar != null) {
                iVar2 = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(in.swiggy.android.dls.h.spacing_xxx_small), 0, 0, 14, 0);
            } else {
                iVar2 = new in.swiggy.android.widget.compact.item.v2.compose.kit.i(f2Var.I(in.swiggy.android.dls.h.spacing_xxx_small), 0, 0, 14, 0);
            }
            boolean z8 = eVarA.f81152m;
            aVar2 = eVarA.f81151l;
            if (aVar2 != null) {
                str11 = aVar2.f81131c;
            } else {
                str11 = null;
            }
            if (str11 != null) {
                z4 = z;
            } else {
                z4 = z;
            }
            fVar3 = new in.swiggy.android.widget.compact.item.v2.compose.kit.f(f3, str111, textColor4, textColor5, textColor6, list3, compactItemV2RatingGradientDirection3, num5, textStyleV4, textStyleV5, I4, I5, I6, iVar, iVar2, z8, !z4);
        } else {
            str14 = "";
            strF = strF;
            fVar3 = null;
        }
        zC0 = h0.c0(listingMenuItem.getMenuItem(), restaurant);
        restaurantItemNudgeM = restaurant.m();
        if (zC0) {
            boolean zBooleanValue2 = ((Boolean) e0VarD2.f87960a.getValue()).booleanValue();
            String strJ2 = menuItem.j();
            if (restaurantItemNudgeM != null) {
                strA = restaurantItemNudgeM.getLockedMessage();
            } else {
                strA = null;
            }
            if (strA == null) {
                str9 = str14;
            } else {
                str9 = strA;
            }
            if (restaurantItemNudgeM != null) {
                strD3 = restaurantItemNudgeM.getUnlockedMessage();
            } else {
                strD3 = null;
            }
            if (strD3 == null) {
                str10 = str14;
            } else {
                str10 = strD3;
            }
            in.swiggy.dls.componentkit.srp.d dVarA2 = h0.A(strJ2, str9, str10, zBooleanValue2, hVar.p, false);
            gVar = new in.swiggy.android.widget.compact.item.v2.compose.kit.g(dVarA2.b, dVarA2.f82100c, dVarA2.f82101d, dVarA2.f82099a, dVarA2.f82102e, dVarA2.f82103f, dVarA2.f82104g, hVar.p);
        } else {
            gVar = null;
        }
        str = menuItem.mId;
        if (str == null) {
            str2 = str12;
        } else {
            if (StringsKt.T(str)) {
            }
            if (str != null) {
                str2 = str;
            } else {
                str2 = str12;
            }
        }
        str3 = menuItem.mName;
        if (str3 == null) {
            str4 = str14;
        } else {
            str4 = str3;
        }
        str5 = menuItem.mImagePath;
        if (str5 == null) {
        }
        String str112 = str2;
        if (x.x(str5, "http://", false)) {
            hVarB = (in.swiggy.android.commonapp.search.compose.result.filters.i) f2Var.f1071f;
        } else {
            hVarB = (in.swiggy.android.commonapp.search.compose.result.filters.i) f2Var.f1071f;
        }
        String str24 = str4;
        in.swiggy.android.widget.compact.item.v2.compose.kit.h hVar3 = new in.swiggy.android.widget.compact.item.v2.compose.kit.h(str5, new in.swiggy.android.dls.imageloading.a(hVarB, new a0(f2Var, 8)), str3);
        if (menuItem.mIsVeg) {
            compactItemV2DietaryClassification = CompactItemV2DietaryClassification.VEG;
        } else {
            compactItemV2DietaryClassification = CompactItemV2DietaryClassification.NON_VEG;
        }
        if (map != null) {
            str6 = (String) map.get("tab_name");
        } else {
            str6 = null;
        }
        boolean zEquals2 = (str6 == null ? str14 : str6).equals("Dishes");
        if (appType == AppType.Swiggy) {
            compactItemV2RatingLayout = CompactItemV2RatingLayout.GRADIENT;
        } else {
            compactItemV2RatingLayout = CompactItemV2RatingLayout.NORMAL;
        }
        CompactItemV2RatingLayout compactItemV2RatingLayout3 = compactItemV2RatingLayout;
        str7 = menuItem.imageOverlayText;
        if (str7 != null) {
            str8 = null;
        } else {
            str8 = null;
        }
        String str25 = menuItem.offerHeader;
        String str26 = menuItem.offerSubHeader;
        if (menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH) {
            compactItemV2OfferKind = CompactItemV2OfferKind.DEAL_RUSH;
        } else {
            compactItemV2OfferKind = CompactItemV2OfferKind.STANDARD;
        }
        if (menuItem.y()) {
            strM = menuItem.m();
            strM.getClass();
            if (StringsKt.T(strM)) {
                z2 = z;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(appType) == ThemeType.POP) {
            z3 = z;
        } else {
            z3 = false;
        }
        boolean z9 = hVar.n;
        listBuilderB = z.b();
        if (menuItem.mIsVeg) {
            i2 = in.swiggy.dls.componentkit.l.dls_ck_dietary_veg;
        } else {
            i2 = in.swiggy.dls.componentkit.l.dls_ck_dietary_non_veg;
        }
        string = kVar.getString(i2);
        if (string.length() <= 0) {
        }
        if (string != null) {
            listBuilderB.add(string);
        }
        String str27 = menuItem.mName;
        listBuilderB.add(str27 == null ? str14 : str27);
        if (strF.length() > 0) {
            strD2 = strF;
        } else {
            strD2 = null;
        }
        if (strD2 != null) {
            if (strH != null) {
                strD2 = kVar.d(in.swiggy.dls.componentkit.l.dls_ck_price_comparison, strH, strD2);
            }
            listBuilderB.add(strD2);
        }
        if (!z5) {
            listBuilderB.add(kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_currently_unavailable));
        }
        this.f69759j = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.compact.item.v2.compose.kit.j(str12, str112, str24, hVar3, compactItemV2DietaryClassification, strF, strH, zEquals2, strValueOf, str110, fVar3, compactItemV2RatingLayout3, str8, str25, str26, compactItemV2OfferKind, gVar, e0VarD2, z5, strM2, z2, z3, z9, e0VarD, CollectionsKt.b0(z.a(listBuilderB), ", ", null, null, null, 62))));
    }

    public final void a() {
        h hVar = this.f69751a;
        AnalyticsData analyticsData = hVar.f69771d;
        b(analyticsData != null ? analyticsData.getPosition() : null, "click-item-add");
        MenuItem menuItem = hVar.b.getMenuItem();
        Restaurant restaurant = hVar.f69770c;
        menuItem.getClass();
        restaurant.getClass();
        ((in.swiggy.android.listingkit.interfaces.x) this.b.f68557c).j(menuItem, restaurant, MenuItem.NON_VEG);
    }

    public final void b(Integer num, String str) {
        String value;
        h hVar = this.f69751a;
        AnalyticsData analyticsData = hVar.f69771d;
        LinkedHashMap linkedHashMap = null;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "";
        }
        String str2 = value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strH = this.f69753d.h(hVar, "direct");
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        String strK = hVar.b.getMenuItem().k();
        strK.getClass();
        String strValueOf = String.valueOf(this.f69754e.T(hVar));
        strValueOf.getClass();
        if (extraData != null) {
            linkedHashMap = new LinkedHashMap(extraData);
            linkedHashMap.put("extra_offer_price", strK);
            linkedHashMap.put("is_extra_offer_unlocked", strValueOf);
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f69755f.s(screenName, str, str2, iIntValue, strH, linkedHashMap);
        cVarS.getClass();
        this.f69755f.d(cVarS);
    }

    public final void c() {
        boolean zT = this.f69754e.T(this.f69751a);
        q0 q0Var = this.f69757h;
        if (((Boolean) q0Var.getValue()).booleanValue() != zT) {
            com.airbnb.lottie.compose.a.B(zT, q0Var, null);
        }
    }

    public final void d(boolean z) {
        t tVar;
        String string;
        Object failure;
        q0 q0Var = this.f69756g;
        int iIntValue = ((Number) q0Var.getValue()).intValue();
        h hVar = this.f69751a;
        ListingMenuItem listingMenuItem = hVar.b;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        Restaurant restaurant = hVar.f69770c;
        menuItem.getClass();
        int iC0 = this.b.f(restaurant).getCart().c0(menuItem);
        if (iIntValue != iC0) {
            MenuItem menuItem2 = listingMenuItem.getMenuItem();
            j jVar = this.f69752c;
            in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) jVar.f69783c;
            menuItem2.getClass();
            if (iIntValue != iC0) {
                if (iIntValue < iC0 && iC0 == 1) {
                    string = kVar.getString(n.compact_item_v2_added_short);
                } else if (iIntValue < iC0) {
                    string = kVar.d(n.compact_item_v2_added_description, menuItem2.mName, Integer.valueOf(iC0));
                } else {
                    string = iC0 == 0 ? kVar.getString(n.compact_item_v2_removed_short) : kVar.d(n.compact_item_v2_removed_description, menuItem2.mName, Integer.valueOf(iC0));
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) jVar.b;
                try {
                    kotlin.k kVar2 = Result.b;
                    failure = in.swiggy.android.widget.rxcards.viewmodels.rig.c.class;
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = j.class;
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M((Class) failure, string);
            }
        }
        Integer numValueOf = Integer.valueOf(iC0);
        q0Var.getClass();
        q0Var.l(null, numValueOf);
        if (!z || iC0 <= 0 || (tVar = hVar.r.f69768c) == null) {
            return;
        }
        in.swiggy.android.analytics.attribution.b bVar = hVar.f69772e;
        if (bVar != null) {
            this.f69755f.k(bVar);
        }
        int i2 = tVar.f77577a;
        MenuItemV2Entity menuItemV2Entity = this.f69758i;
        switch (i2) {
            case 0:
                menuItemV2Entity.getClass();
                tVar.b.Q0(menuItemV2Entity);
                break;
            default:
                menuItemV2Entity.getClass();
                tVar.b.Q0(menuItemV2Entity);
                break;
        }
    }
}
