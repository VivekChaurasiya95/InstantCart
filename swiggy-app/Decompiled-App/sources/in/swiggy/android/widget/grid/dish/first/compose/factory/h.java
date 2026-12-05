package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.graphics.drawable.GradientDrawable;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.swiggy.assure.v1.x0;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstMenuTagLocalAsset;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.r, in.swiggy.android.listingkit.interfaces.c {
    public final String A;
    public final String B;
    public final Integer C;
    public final Integer D;
    public final String E;
    public boolean F;
    public final String G;
    public final String H;
    public final String I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f71951a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f71953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f71955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f71956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f71957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f71958i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.dish.compose.kit.u f71959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.a f71960k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b2 f71961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71962m;
    public final t0 n;
    public final Map o;
    public final MenuItem p;
    public final Restaurant q;
    public final q0 r;
    public final kotlinx.coroutines.flow.e0 s;
    public boolean t;
    public boolean u;
    public final String v;
    public final Integer w;
    public final String x;
    public final String y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:149:0x0254  */
    /* JADX WARN: Code duplicated, block: B:151:0x0259  */
    /* JADX WARN: Code duplicated, block: B:153:0x025c  */
    /* JADX WARN: Code duplicated, block: B:160:0x026e  */
    /* JADX WARN: Code duplicated, block: B:178:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:181:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:214:0x033a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0370  */
    /* JADX WARN: Code duplicated, block: B:249:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:268:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:284:0x042f  */
    /* JADX WARN: Code duplicated, block: B:286:0x0433  */
    /* JADX WARN: Code duplicated, block: B:296:0x045a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    public h(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Integer num, boolean z, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar4, float f2, in.swiggy.android.dls.imageloading.a aVar5, a aVar6, in.swiggy.android.accounts.fragmentservices.impl.e eVar, boolean z2, Function1 function1, in.swiggy.android.widget.dish.compose.kit.u uVar, in.swiggy.android.dish.impl.a aVar7, b2 b2Var, String str, float f3, t0 t0Var, Map map, boolean z3) {
        GridDishFirstDietaryType gridDishFirstDietaryType;
        String str2;
        String strD;
        String str3;
        String str4;
        List list;
        int i2;
        in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar;
        in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar2;
        in.swiggy.android.widget.grid.dish.first.compose.kit.s sVar3;
        RibbonData ribbonData;
        boolean z4;
        Boolean bool;
        Boolean bool2;
        String str5;
        float fFloatValue;
        in.swiggy.android.widget.grid.dish.first.compose.kit.o oVar;
        String strConcat;
        in.swiggy.android.widget.grid.dish.first.compose.kit.u uVar2;
        in.swiggy.android.widget.grid.dish.first.compose.kit.u uVar3;
        String text;
        boolean z5;
        String strM;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        LinearGradientWithOrientation bgGradient;
        GradientDrawable.Orientation gradientDirection;
        LinearGradientWithOrientation bgGradient2;
        aVar4.getClass();
        function1.getClass();
        this.f71951a = aVar;
        this.b = num;
        this.f71952c = z;
        this.f71953d = analyticsData;
        this.f71954e = aVar4;
        this.f71955f = f2;
        this.f71956g = aVar6;
        this.f71957h = eVar;
        this.f71958i = function1;
        this.f71959j = uVar;
        this.f71960k = aVar7;
        this.f71961l = b2Var;
        this.f71962m = str;
        this.n = t0Var;
        this.o = map;
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        this.p = menuItem;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.q = restaurant;
        this.r = kotlinx.coroutines.flow.i.a(Integer.valueOf(eVar.N(aVar)));
        String str6 = restaurant.mId;
        String str7 = "";
        str6 = str6 == null ? "" : str6;
        String str8 = menuItem.mId;
        String strM2 = defpackage.w.m(str6, "_", str8 == null ? "" : str8);
        String str9 = menuItem.mName;
        String str10 = str9 == null ? "" : str9;
        String strF = menuItem.u() ? menuItem.f() : menuItem.h();
        String strH = menuItem.u() ? menuItem.h() : null;
        String strR = menuItem.r();
        if (strR == null) {
            gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
        } else {
            int iHashCode = strR.hashCode();
            if (iHashCode != -1986526805) {
                if (iHashCode != 68581) {
                    if (iHashCode == 84856 && strR.equals(MenuItem.VEG)) {
                        gridDishFirstDietaryType = GridDishFirstDietaryType.VEG;
                    } else {
                        gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                    }
                } else if (strR.equals(MenuItem.EGG)) {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.EGG;
                } else {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                }
            } else if (strR.equals(MenuItem.NON_VEG)) {
                gridDishFirstDietaryType = GridDishFirstDietaryType.NON_VEG;
            } else {
                gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
            }
        }
        GridDishFirstDietaryType gridDishFirstDietaryType2 = gridDishFirstDietaryType;
        String str11 = menuItem.mImagePath;
        String str12 = (str11 == null || StringsKt.T(str11)) ? null : str11;
        String str13 = menuItem.rating;
        if (str13 == null || (fG = kotlin.text.w.g(str13)) == null) {
            str2 = null;
        } else {
            Float fG = fG.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : fG;
            if (fG != null) {
                NumberFormat numberInstance = NumberFormat.getNumberInstance();
                numberInstance.getClass();
                str2 = numberInstance.format(fG);
            } else {
                str2 = null;
            }
        }
        String str14 = menuItem.ratingCountV2;
        if (str14 == null) {
            strD = null;
        } else {
            str14 = StringsKt.T(str14) ? null : str14;
            if (str14 != null) {
                strD = defpackage.w.D("(", str14, ")");
            } else {
                strD = null;
            }
        }
        RatingsPresentationConfig ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
        List colors = (ratingsPresentationConfig == null || (bgGradient2 = ratingsPresentationConfig.getBgGradient()) == null) ? null : bgGradient2.getColors();
        List list2 = colors == null ? EmptyList.f87280a : colors;
        RatingsPresentationConfig ratingsPresentationConfig2 = menuItem.ratingsPresentationConfig;
        GradientDrawable.Orientation orientation = (ratingsPresentationConfig2 == null || (bgGradient = ratingsPresentationConfig2.getBgGradient()) == null || (gradientDirection = bgGradient.getGradientDirection()) == null) ? GradientDrawable.Orientation.TOP_BOTTOM : gradientDirection;
        RatingsPresentationConfig ratingsPresentationConfig3 = menuItem.ratingsPresentationConfig;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig3 != null ? ratingsPresentationConfig3.getRatingIconColor() : null, "color_positive");
        RatingsPresentationConfig ratingsPresentationConfig4 = menuItem.ratingsPresentationConfig;
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig4 != null ? ratingsPresentationConfig4.getRatingTextColor() : null, "text_color_high_emphasis");
        RatingsPresentationConfig ratingsPresentationConfig5 = menuItem.ratingsPresentationConfig;
        TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig5 != null ? ratingsPresentationConfig5.getRatingCountTextColor() : null, "text_color_high_emphasis");
        boolean z6 = menuItem.ratingsPresentationConfig != null;
        String str15 = restaurant.mName;
        String str16 = (str15 == null || StringsKt.T(str15) || aVar.getHideRestaurantDetails()) ? null : str15;
        if (z2) {
            Iterable iterable = menuItem.newSpecialCategoryTags;
            List listW0 = CollectionsKt.w0(iterable == null ? EmptyList.f87280a : iterable, 2);
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listW0, 10));
            Iterator it = listW0.iterator();
            while (it.hasNext()) {
                MenuSpecialItemCategoryTags menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) it.next();
                String text2 = menuSpecialItemCategoryTags.getText();
                String str17 = strM2;
                String str18 = str7;
                String str19 = text2 == null ? str18 : text2;
                Iterator it2 = it;
                TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                LabelFont font = menuSpecialItemCategoryTags.getFont();
                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                arrayList.add(new in.swiggy.android.widget.grid.dish.first.compose.kit.t(textColorC4, textStyleV2L0, str19));
                str7 = str18;
                strM2 = str17;
                it = it2;
            }
            str3 = strM2;
            str4 = str7;
            list = arrayList;
        } else {
            str3 = strM2;
            str4 = "";
            list = EmptyList.f87280a;
        }
        List list3 = list;
        if (z3) {
            sVar3 = null;
        } else {
            List list4 = menuItem.itemOverlayTags;
            DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list4 == null ? EmptyList.f87280a : list4);
            if (dishImageBadge == null || (imageId = dishImageBadge.getImageId()) == null) {
                i2 = menuItem.itemLevelDiscount;
                if (i2 != 1) {
                    if (i2 != 3) {
                        ribbonData = menuItem.ribbonData;
                        if (ribbonData == null && (str5 = ribbonData.mText) != null && str5.equalsIgnoreCase("bestseller")) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        bool = menuItem.isBestSeller;
                        bool2 = Boolean.TRUE;
                        if (!Intrinsics.e(bool, bool2) || z4) {
                            sVar2 = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(null, GridDishFirstMenuTagLocalAsset.BESTSELLER, 1);
                        } else {
                            String str20 = menuItem.boltImageId;
                            if (str20 != null) {
                                str20 = (!Intrinsics.e(menuItem.isBolt, bool2) || StringsKt.T(str20)) ? null : str20;
                                if (str20 != null) {
                                    sVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(str20, null, 2);
                                }
                            }
                            sVar3 = null;
                        }
                    } else {
                        sVar2 = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(null, GridDishFirstMenuTagLocalAsset.B2G1, 1);
                    }
                    sVar3 = sVar2;
                } else {
                    sVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(null, GridDishFirstMenuTagLocalAsset.B1G1, 1);
                }
                sVar3 = sVar;
            } else {
                String imageId = StringsKt.T(imageId) ? null : imageId;
                if (imageId != null) {
                    sVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(imageId, null, 2);
                } else {
                    i2 = menuItem.itemLevelDiscount;
                    if (i2 != 1) {
                        if (i2 != 3) {
                            ribbonData = menuItem.ribbonData;
                            if (ribbonData == null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            bool = menuItem.isBestSeller;
                            bool2 = Boolean.TRUE;
                            if (Intrinsics.e(bool, bool2)) {
                            }
                            sVar2 = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(null, GridDishFirstMenuTagLocalAsset.BESTSELLER, 1);
                        } else {
                            sVar2 = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(null, GridDishFirstMenuTagLocalAsset.B2G1, 1);
                        }
                        sVar3 = sVar2;
                    } else {
                        sVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.s(null, GridDishFirstMenuTagLocalAsset.B1G1, 1);
                    }
                }
                sVar3 = sVar;
            }
        }
        if (z3) {
            oVar = null;
        } else {
            List list5 = menuItem.imageBadges;
            DishImageBadge dishImageBadge2 = (DishImageBadge) CollectionsKt.firstOrNull(list5 == null ? EmptyList.f87280a : list5);
            if (dishImageBadge2 == null) {
                oVar = null;
            } else {
                dishImageBadge2 = StringsKt.T(dishImageBadge2.getImageId()) ? null : dishImageBadge2;
                if (dishImageBadge2 != null) {
                    String imageId2 = dishImageBadge2.getImageId();
                    float width = dishImageBadge2.getSize().getWidth();
                    Float fValueOf = width <= r9 ? null : Float.valueOf(width);
                    float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 0.3f;
                    float height = dishImageBadge2.getSize().getHeight();
                    Float fValueOf2 = height <= r9 ? null : Float.valueOf(height);
                    float fFloatValue3 = fValueOf2 != null ? fValueOf2.floatValue() : 1.0f;
                    Padding padding = dishImageBadge2.getPadding();
                    float fFloatValue4 = 8.0f;
                    if (padding != null) {
                        float top = padding.getTop();
                        Float fValueOf3 = top <= 0 ? null : Float.valueOf(top);
                        if (fValueOf3 != null) {
                            fFloatValue = fValueOf3.floatValue();
                        } else {
                            fFloatValue = 8.0f;
                        }
                    } else {
                        fFloatValue = 8.0f;
                    }
                    Padding padding2 = dishImageBadge2.getPadding();
                    if (padding2 != null) {
                        float right = padding2.getRight();
                        Float fValueOf4 = right > r9 ? Float.valueOf(right) : null;
                        if (fValueOf4 != null) {
                            fFloatValue4 = fValueOf4.floatValue();
                        }
                    }
                    oVar = new in.swiggy.android.widget.grid.dish.first.compose.kit.o(imageId2, fFloatValue2, fFloatValue3, fFloatValue, fFloatValue4);
                } else {
                    oVar = null;
                }
            }
        }
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = in.swiggy.android.dish.dishviewmodels.h0.x(restaurant);
        if (aggregatedDiscountInfoV3X != null) {
            String header = aggregatedDiscountInfoV3X.getHeader();
            if (header == null) {
                strConcat = null;
                uVar2 = null;
            } else {
                header = StringsKt.T(header) ? null : header;
                if (header != null) {
                    String strK = x0.k(header);
                    if (restaurant.q()) {
                        String subHeader = aggregatedDiscountInfoV3X.getSubHeader();
                        String strK2 = subHeader != null ? x0.k(subHeader) : null;
                        if (aggregatedDiscountInfoV3X.getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE) {
                            strConcat = null;
                            uVar3 = new in.swiggy.android.widget.grid.dish.first.compose.kit.u(strK, strK2 == null ? str4 : strK2, null, 4);
                        } else {
                            strConcat = null;
                            uVar3 = new in.swiggy.android.widget.grid.dish.first.compose.kit.u(null, strK, strK2, 1);
                        }
                        uVar2 = uVar3;
                    } else {
                        strConcat = null;
                        uVar2 = null;
                    }
                } else {
                    strConcat = null;
                    uVar2 = null;
                }
            }
        } else {
            strConcat = null;
            uVar2 = null;
        }
        boolean z7 = restaurant.isPromoted;
        String strO = restaurant.o();
        String str21 = (strO == null || StringsKt.T(strO) || aVar.getHideRestaurantDetails()) ? strConcat : strO;
        boolean zG = g();
        boolean z8 = !g();
        AddButtonConfiguration addButtonConfiguration = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration != null && (text = addButtonConfiguration.getText()) != null) {
            text = StringsKt.T(text) ? strConcat : text;
            text = text == null ? "ADD" : text;
        }
        String str22 = text;
        String str23 = (!g() || (strM = menuItem.m()) == null || StringsKt.T(strM)) ? strConcat : strM;
        float f4 = this.f71955f;
        kotlinx.coroutines.flow.e0 e0VarD = kotlinx.coroutines.flow.i.d(this.r);
        String str24 = menuItem.contentDescription;
        if (str24 == null) {
            String str25 = menuItem.mName;
            strConcat = (str25 == null ? str4 : str25).concat(" Dish");
        } else {
            strConcat = StringsKt.T(str24) ? strConcat : str24;
            if (strConcat == null) {
                String str26 = menuItem.mName;
                strConcat = (str26 == null ? str4 : str26).concat(" Dish");
            }
        }
        String str27 = strConcat;
        AddButtonConfiguration addButtonConfiguration2 = aVar.getMenuItem().getAddButtonConfiguration();
        if (addButtonConfiguration2 != null) {
            Integer icon = addButtonConfiguration2.getIcon();
            int i3 = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE.f27073a;
            if (icon != null && icon.intValue() == i3) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        this.s = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.grid.dish.first.compose.kit.b(str3, aVar2, aVar3, aVar5, new in.swiggy.android.widget.grid.dish.first.compose.kit.a(str10, f3, strF, strH, gridDishFirstDietaryType2, str12, str2, strD, list2, orientation, textColorC, textColorC2, textColorC3, z6, str16, str21, false, false, list3, sVar3, oVar, uVar2, z7, zG, z8, str22, str23, (p0) e0VarD, f4, str27, z5, this.o, 3244072, 0))));
        this.v = this.f71953d.getScreenName();
        this.w = this.f71953d.getPosition();
        this.x = this.f71953d.getClickObjectName();
        this.y = this.f71953d.getValue();
        this.z = this.f71953d.getContext();
        this.A = this.f71953d.getAttributionContext();
        this.B = this.q.mId;
        this.C = this.b;
        this.D = this.f71953d.getPosition();
        this.E = "restaurant";
        this.G = this.f71953d.getImpressionObjectName();
        this.H = this.f71953d.getValue();
        this.I = this.f71953d.getContext();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return this.C;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.A;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.x;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.F;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.H;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.G;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.E;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.D;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.s;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String link;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.d.f72147a);
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71951a;
        a aVar2 = this.f71956g;
        if (zEquals || bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.g.f72162a)) {
            aVar2.f();
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            List comboItems = aVar.getComboItems();
            if (comboItems == null || comboItems.isEmpty() || menuComboEntity == null) {
                this.f71958i.invoke(new n0(this.p, this.q, aVar2.b(false), new e(this, 0), aVar, this.f71959j));
                return;
            } else {
                this.f71960k.d(menuComboEntity);
                return;
            }
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.j.f72187a);
        b2 b2Var = this.f71961l;
        if (zEquals2) {
            aVar2.j();
            if (this.f71952c) {
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.y(this, aVar, this.f71953d);
            }
            CTA redirectionCta = aVar.getRedirectionCta();
            if (redirectionCta == null || (link = redirectionCta.getLink()) == null) {
                return;
            }
            if (StringsKt.T(link)) {
                link = null;
            }
            if (link == null || b2Var == null) {
                return;
            }
            b2Var.f69854a.a(new n1(link));
            return;
        }
        boolean zEquals3 = bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.c.f72134a);
        String str = this.f71962m;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71957h;
        q0 q0Var = this.r;
        if (zEquals3) {
            in.swiggy.android.accounts.fragmentservices.impl.e.a(eVar, aVar, q0Var, new e(this, 2), new e(this, 3), str, false, this.f71958i, null, 96);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.f.f72159a)) {
            aVar2.e();
            eVar.j(aVar, q0Var, new e(this, 4), str, false, this.f71958i);
        } else {
            if (!bVar.equals(in.swiggy.android.widget.grid.dish.first.compose.kit.e.f72154a) || b2Var == null) {
                return;
            }
            b2Var.f69854a.a(new h1("web_cart", null, kotlin.collections.p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility")), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
        }
    }

    public final boolean g() {
        return (this.q.q() && this.p.mIsInStock) ? false : true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.w;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        f fVar = new f(this, 0);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.f71957h;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f71951a;
        in.swiggy.android.accounts.fragmentservices.impl.e.I(eVar, aVar, this.r, null, fVar, 4);
        eVar.G(aVar, new e(this, 1));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.F = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f71954e;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        this.f71956g.g();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.B;
    }
}
