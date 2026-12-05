package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeTagInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f34674a;
    public static final Regex b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f34675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Regex f34676d;

    static {
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        f34674a = new Regex("<(b|strong)(?:\\s[^>]*)?>(.*?)</\\1\\s*>", kotlin.collections.x.U(new RegexOption[]{regexOption, RegexOption.DOT_MATCHES_ALL}));
        b = new Regex("<br\\s*/?>", regexOption);
        f34675c = new Regex("<[^>]+>");
        f34676d = new Regex("\\s+");
    }

    public static final double a(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, MenuOfferNudge menuOfferNudge, boolean z) {
        if (menuOfferNudge.getMovComputationType() == MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL) {
            return aVar.w();
        }
        if (!e(menuOfferNudge)) {
            DiscountInfo discountInfo = menuOfferNudge.getDiscountInfo();
            if (!kotlin.text.x.q(discountInfo != null ? discountInfo.getDiscountType() : null, "BXGY", true)) {
                if (!z) {
                    return i(aVar);
                }
                double dI0 = aVar.i0() - aVar.m();
                return dI0 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : dI0;
            }
        }
        return i(aVar);
    }

    public static final ArrayList b(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        ArrayList arrayListS = CollectionsKt.S(aVar.B());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            if (hashSet.add(((MenuItemInCart) obj).m().mId)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final int c(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, MenuOfferNudge menuOfferNudge, Restaurant restaurant, boolean z) {
        int iY;
        String str;
        ArrayList arrayListB = b(aVar);
        if (arrayListB.isEmpty()) {
            return aVar.S();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (true) {
            iY = 0;
            zF = false;
            zF = false;
            zF = false;
            zF = false;
            zF = false;
            zF = false;
            boolean zF = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MenuItem menuItemM = ((MenuItemInCart) next).m();
            if (!menuItemM.z()) {
                if (e(menuOfferNudge)) {
                    zF = f(menuItemM);
                } else if (!f(menuItemM) && (str = menuItemM.nudgeType) != null && !StringsKt.T(str)) {
                    if (!z) {
                        zF = true;
                        break;
                    }
                    if (Intrinsics.e(menuItemM.nudgeType, menuOfferNudge.getType())) {
                        Iterable iterable = restaurant.nudgeBanners;
                        if (iterable == null) {
                            iterable = EmptyList.f87280a;
                        }
                        Iterable iterable2 = iterable;
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it2 = iterable2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.e(((MenuOfferNudge) it2.next()).getType(), menuItemM.nudgeType)) {
                                    zF = true;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (zF) {
                arrayList.add(next);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            iY += aVar.Y(((MenuItemInCart) it3.next()).m());
        }
        return iY;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:168:0x0352  */
    /* JADX WARN: Code duplicated, block: B:65:0x0154  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [in.swiggy.android.compose.screen.host.he] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    public static final n d(MenuOfferNudge menuOfferNudge, Restaurant restaurant, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, boolean z, boolean z2) {
        String strValueOf;
        double d2;
        Double dValueOf;
        boolean z3;
        n nVar;
        double d3;
        double dDoubleValue;
        Double maxValue;
        double d4;
        double dN;
        String unlockedMessage;
        MenuNudgeTagInfo nudgeTagInfo;
        ?? title;
        boolean zT;
        ?? r0;
        String strM;
        Restaurant restaurant2 = restaurant;
        menuOfferNudge.getClass();
        restaurant2.getClass();
        aVar.getClass();
        double minValue = menuOfferNudge.getMinValue();
        double d5 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        boolean z4 = minValue == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && menuOfferNudge.getMaxValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int iC = c(aVar, menuOfferNudge, restaurant2, z2);
        double dA = a(aVar, menuOfferNudge, z);
        boolean z5 = !z4 ? dA >= menuOfferNudge.getMaxValue() : iC >= menuOfferNudge.getMaxItemCount();
        if (z4) {
            int maxItemCount = menuOfferNudge.getMaxItemCount() - iC;
            if (maxItemCount < 0) {
                maxItemCount = 0;
            }
            strValueOf = String.valueOf(maxItemCount);
        } else {
            double maxValue2 = menuOfferNudge.getMaxValue() - dA;
            if (maxValue2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                maxValue2 = 0.0d;
            }
            strValueOf = String.valueOf((long) Math.ceil(maxValue2));
        }
        Iterable iterable = restaurant2.nudgeBanners;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.s.f(kotlin.sequences.s.m(kotlin.sequences.s.f(CollectionsKt.L(iterable), new a8(1)), new a8(2)), new eg(aVar, 11)));
        if (fVar.hasNext()) {
            double dDoubleValue2 = ((Number) fVar.next()).doubleValue();
            while (fVar.hasNext()) {
                dDoubleValue2 = Math.max(dDoubleValue2, ((Number) fVar.next()).doubleValue());
                d5 = d5;
            }
            d2 = d5;
            dValueOf = Double.valueOf(dDoubleValue2);
        } else {
            d2 = 0.0d;
            dValueOf = null;
        }
        double dDoubleValue3 = dValueOf != null ? dValueOf.doubleValue() : d2;
        if (!z5) {
            if (e(menuOfferNudge)) {
                ArrayList arrayListB = b(aVar);
                ArrayList<MenuItemInCart> arrayList = new ArrayList();
                for (Object obj : arrayListB) {
                    MenuItemInCart menuItemInCart = (MenuItemInCart) obj;
                    if (!menuItemInCart.m().z()) {
                        MenuItem menuItemM = menuItemInCart.m();
                        menuItemM.getClass();
                        if (f(menuItemM)) {
                            arrayList.add(obj);
                        }
                    }
                }
                double d6 = d2;
                for (MenuItemInCart menuItemInCart2 : arrayList) {
                    int iP = aVar.p(menuItemInCart2);
                    MenuItem menuItemM2 = menuItemInCart2.m();
                    if (menuItemM2.mFinalPrice == null || menuItemM2.e() <= d2) {
                        dN = d2;
                    } else {
                        dN = menuItemM2.n() - menuItemM2.e();
                        if (dN < d2) {
                            dN = d2;
                        }
                    }
                    d6 = (dN * ((double) iP)) + d6;
                    z5 = z5;
                }
                z3 = z5;
                d3 = d2;
                dDoubleValue = d6;
            } else {
                z3 = z5;
                n nVar2 = null;
                String unlockedMessage2 = menuOfferNudge.getUnlockedMessage();
                if (unlockedMessage2 == null) {
                    unlockedMessage2 = "";
                }
                if (StringsKt.K(unlockedMessage2, "<X>", false)) {
                    ArrayList arrayListB2 = b(aVar);
                    ArrayList<MenuItemInCart> arrayList2 = new ArrayList();
                    for (Object obj2 : arrayListB2) {
                        n nVar3 = nVar2;
                        MenuItem menuItemM3 = ((MenuItemInCart) obj2).m();
                        if (menuItemM3.z() || f(menuItemM3)) {
                            d4 = d2;
                        } else {
                            d4 = d2;
                            String str = menuItemM3.nudgeType;
                            if (str != null && !StringsKt.T(str)) {
                                if (!z2) {
                                    arrayList2.add(obj2);
                                    break;
                                }
                                if (Intrinsics.e(menuItemM3.nudgeType, menuOfferNudge.getType())) {
                                    Iterable iterable2 = restaurant2.nudgeBanners;
                                    if (iterable2 == null) {
                                        iterable2 = EmptyList.f87280a;
                                    }
                                    Iterable iterable3 = iterable2;
                                    if (!(iterable3 instanceof Collection) || !((Collection) iterable3).isEmpty()) {
                                        Iterator it = iterable3.iterator();
                                        while (it.hasNext()) {
                                            if (Intrinsics.e(((MenuOfferNudge) it.next()).getType(), menuItemM3.nudgeType)) {
                                                arrayList2.add(obj2);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        restaurant2 = restaurant;
                        nVar2 = nVar3;
                        d2 = d4;
                    }
                    nVar = nVar2;
                    d3 = d2;
                    ArrayList arrayList3 = new ArrayList();
                    for (MenuItemInCart menuItemInCart3 : arrayList2) {
                        int iP2 = aVar.p(menuItemInCart3);
                        double dL = iP2 > 0 ? menuItemInCart3.l() / ((double) iP2) : d3;
                        if (iP2 < 0) {
                            iP2 = 0;
                        }
                        ArrayList arrayList4 = new ArrayList(iP2);
                        for (int i2 = 0; i2 < iP2; i2++) {
                            arrayList4.add(Double.valueOf(dL));
                        }
                        kotlin.collections.f0.u(arrayList4, arrayList3);
                    }
                    List listR0 = CollectionsKt.r0(arrayList3);
                    int minItemCount = menuOfferNudge.getMinItemCount();
                    if (minItemCount < 0) {
                        minItemCount = 0;
                    }
                    dDoubleValue = CollectionsKt.u0(CollectionsKt.w0(listR0, minItemCount));
                } else {
                    nVar = null;
                    d3 = d2;
                    String unlockedMessage3 = menuOfferNudge.getUnlockedMessage();
                    if (unlockedMessage3 == null) {
                        unlockedMessage3 = "";
                    }
                    if (StringsKt.K(unlockedMessage3, "<discounted_amount>", false)) {
                        DiscountInfo discountInfo = menuOfferNudge.getDiscountInfo();
                        if (kotlin.text.x.q(discountInfo != null ? discountInfo.getDiscountType() : null, "percentage", true)) {
                            double dI0 = aVar.i0() - aVar.m();
                            if (dI0 < d3) {
                                dI0 = d3;
                            }
                            dDoubleValue = (dI0 * ((discountInfo == null || (maxValue = discountInfo.getMaxValue()) == null) ? d3 : maxValue.doubleValue())) / 100.0d;
                        } else {
                            dDoubleValue = d3;
                        }
                    } else {
                        dDoubleValue = d3;
                    }
                }
            }
            if (z3) {
                unlockedMessage = menuOfferNudge.getLockedMessage();
            } else {
                unlockedMessage = menuOfferNudge.getUnlockedMessage();
            }
            if (unlockedMessage != null) {
                String strT = kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(unlockedMessage, "<amount>", strValueOf, false), "<discounted_amount>", String.valueOf((long) Math.floor(dDoubleValue)), false), "<X>", in.swiggy.android.dish.dishviewmodels.s.q(dDoubleValue), false);
                nudgeTagInfo = menuOfferNudge.getNudgeTagInfo();
                if (nudgeTagInfo != null) {
                    title = nudgeTagInfo.getTitle();
                } else {
                    title = nVar;
                }
                if (title == 0) {
                    title = "";
                }
                he heVarH = h(kotlin.text.x.t(strT, "<TagInfo>", title, false));
                zT = StringsKt.T(heVarH.f35017a);
                r0 = heVarH;
                if (zT) {
                    r0 = nVar;
                }
                if (r0 != 0) {
                    strM = r0.f35017a;
                    if (!z3 && e(menuOfferNudge) && dDoubleValue > d3) {
                        strM = defpackage.w.m(strM, " Saving ", in.swiggy.android.dish.dishviewmodels.s.q(dDoubleValue));
                    }
                    return new n(CollectionsKt.b0(kotlin.collections.a0.j(menuOfferNudge.getCouponCode(), menuOfferNudge.getType(), Double.valueOf(menuOfferNudge.getMinValue()), Double.valueOf(menuOfferNudge.getMaxValue())), CLConstants.SALT_DELIMETER, null, null, null, 62), strM, menuOfferNudge.getLogo(), z3, menuOfferNudge, dDoubleValue3 + dDoubleValue, e(menuOfferNudge) ? "FinalPrice" : "", r0.b);
                }
            }
            return nVar;
        }
        z3 = z5;
        dDoubleValue = d2;
        d3 = dDoubleValue;
        nVar = null;
        if (z3) {
            unlockedMessage = menuOfferNudge.getLockedMessage();
        } else {
            unlockedMessage = menuOfferNudge.getUnlockedMessage();
        }
        if (unlockedMessage != null) {
            String strT2 = kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(unlockedMessage, "<amount>", strValueOf, false), "<discounted_amount>", String.valueOf((long) Math.floor(dDoubleValue)), false), "<X>", in.swiggy.android.dish.dishviewmodels.s.q(dDoubleValue), false);
            nudgeTagInfo = menuOfferNudge.getNudgeTagInfo();
            if (nudgeTagInfo != null) {
                title = nudgeTagInfo.getTitle();
            } else {
                title = nVar;
            }
            if (title == 0) {
                title = "";
            }
            he heVarH2 = h(kotlin.text.x.t(strT2, "<TagInfo>", title, false));
            zT = StringsKt.T(heVarH2.f35017a);
            r0 = heVarH2;
            if (zT) {
                r0 = nVar;
            }
            if (r0 != 0) {
                strM = r0.f35017a;
                if (!z3) {
                    strM = defpackage.w.m(strM, " Saving ", in.swiggy.android.dish.dishviewmodels.s.q(dDoubleValue));
                }
                return new n(CollectionsKt.b0(kotlin.collections.a0.j(menuOfferNudge.getCouponCode(), menuOfferNudge.getType(), Double.valueOf(menuOfferNudge.getMinValue()), Double.valueOf(menuOfferNudge.getMaxValue())), CLConstants.SALT_DELIMETER, null, null, null, 62), strM, menuOfferNudge.getLogo(), z3, menuOfferNudge, dDoubleValue3 + dDoubleValue, e(menuOfferNudge) ? "FinalPrice" : "", r0.b);
            }
        }
        return nVar;
    }

    public static final boolean e(MenuOfferNudge menuOfferNudge) {
        DiscountInfo discountInfo = menuOfferNudge.getDiscountInfo();
        String discountType = discountInfo != null ? discountInfo.getDiscountType() : null;
        boolean z = kotlin.text.x.q(discountType, "percentage", true) || kotlin.text.x.q(discountType, "flat", true);
        String couponCode = menuOfferNudge.getCouponCode();
        return kotlin.text.x.q(discountType, "FinalPrice", true) || (z && ((couponCode == null || StringsKt.T(couponCode)) && kotlin.text.x.q(menuOfferNudge.getType(), "sild", true)));
    }

    public static final boolean f(MenuItem menuItem) {
        return kotlin.text.x.q(menuItem.nudgeType, "FinalPrice", true) || kotlin.text.x.q(menuItem.nudgeType, "CouponlessSild", true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    public static final TextColor g(String str) {
        if (str == null) {
            str = "text_highest_emphasis";
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = "text_highest_emphasis";
            }
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public static final he h(String str) {
        IntRange intRangeK;
        List<String> listO = kotlin.sequences.s.o(kotlin.sequences.s.f(kotlin.sequences.s.l(Regex.c(f34674a, str), new a8(0)), MenuBottomNudgeControllerKt$parseSimpleHtml$emphasizedValues$2.b));
        String string = StringsKt.u0(f34676d.replace(f34675c.replace(b.replace(str, " "), ""), " ")).toString();
        ArrayList arrayList = new ArrayList();
        int length = 0;
        for (String str2 : listO) {
            int iP = StringsKt.P(length, string, str2, false);
            if (iP < 0) {
                intRangeK = null;
            } else {
                length = str2.length() + iP;
                intRangeK = kotlin.ranges.r.k(iP, length);
            }
            if (intRangeK != null) {
                arrayList.add(intRangeK);
            }
        }
        return new he(string, arrayList);
    }

    public static final double i(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        double dL = aVar.l() - aVar.P();
        return dL < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : dL;
    }
}
