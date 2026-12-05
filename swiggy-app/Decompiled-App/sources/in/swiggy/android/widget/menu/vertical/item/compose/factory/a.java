package in.swiggy.android.widget.menu.vertical.item.compose.factory;

import com.moengage.richnotification.internal.b;
import in.swiggy.android.mxn.grid.viewmodels.itemcollection.d;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.compose.kit.b0;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.menu.vertical.item.compose.c;
import in.swiggy.android.widget.menu.vertical.item.compose.kit.MenuVerticalItemDietaryType;
import in.swiggy.android.widget.menu.vertical.item.compose.kit.e;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75849a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75850c;

    public a(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        b2Var.getClass();
        str.getClass();
        this.f75849a = aVar;
        this.b = b2Var;
        this.f75850c = str;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bb  */
    public final h0 a(MenuItemV2Entity menuItemV2Entity, String str, String str2, boolean z, String str3, String str4, String str5, int i2, h hVar) {
        MenuVerticalItemDietaryType menuVerticalItemDietaryType;
        str4.getClass();
        MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
        boolean z2 = menuItemV2Entity.getData().getRestaurant().q() && menuItem.mIsInStock;
        String str6 = "menu_vertical_item_" + menuItem.mId + "_" + i2;
        String str7 = (str == null || StringsKt.T(str)) ? null : str;
        String str8 = (str2 == null || StringsKt.T(str2)) ? null : str2;
        String str9 = menuItem.mName;
        if (str9 == null) {
            str9 = "";
        }
        String str10 = str9;
        String strF = menuItem.u() ? menuItem.f() : menuItem.h();
        String strH = menuItem.u() ? menuItem.h() : null;
        String strR = menuItem.r();
        if (strR == null) {
            menuVerticalItemDietaryType = MenuVerticalItemDietaryType.NONE;
        } else {
            int iHashCode = strR.hashCode();
            if (iHashCode != -1986526805) {
                if (iHashCode != 68581) {
                    if (iHashCode == 84856 && strR.equals(MenuItem.VEG)) {
                        menuVerticalItemDietaryType = MenuVerticalItemDietaryType.VEG;
                    } else {
                        menuVerticalItemDietaryType = MenuVerticalItemDietaryType.NONE;
                    }
                } else if (strR.equals(MenuItem.EGG)) {
                    menuVerticalItemDietaryType = MenuVerticalItemDietaryType.EGG;
                } else {
                    menuVerticalItemDietaryType = MenuVerticalItemDietaryType.NONE;
                }
            } else if (strR.equals(MenuItem.NON_VEG)) {
                menuVerticalItemDietaryType = MenuVerticalItemDietaryType.NON_VEG;
            } else {
                menuVerticalItemDietaryType = MenuVerticalItemDietaryType.NONE;
            }
        }
        MenuVerticalItemDietaryType menuVerticalItemDietaryType2 = menuVerticalItemDietaryType;
        String str11 = menuItem.mImagePath;
        String str12 = (str11 == null || StringsKt.T(str11)) ? null : str11;
        String strB0 = CollectionsKt.b0(x.v(new String[]{menuItem.offerHeader, menuItem.offerSubHeader}), " ", null, null, null, 62);
        String str13 = !StringsKt.T(strB0) ? strB0 : null;
        String ratingText = menuItem.dishPersonalisationMarker.getRatingText();
        c cVar = new c(new e(str6, str7, str8, str10, strF, strH, menuVerticalItemDietaryType2, str12, str13, (ratingText == null || StringsKt.T(ratingText)) ? null : ratingText, z2, !z2 ? menuItem.m() : null, menuItem.y(), z), new d(this, menuItemV2Entity, str3, i2, hVar, 2), new b(this, menuItemV2Entity, i2, hVar, 9));
        MenuVerticalItemSlotFactory$toItemSlot$1 menuVerticalItemSlotFactory$toItemSlot$1 = new MenuVerticalItemSlotFactory$toItemSlot$1(1, cVar, c.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
        MenuVerticalItemSlotFactory$toItemSlot$2 menuVerticalItemSlotFactory$toItemSlot$2 = new MenuVerticalItemSlotFactory$toItemSlot$2(0, cVar, c.class, "onImpression", "onImpression()V", 0);
        ListBuilder listBuilderB = z.b();
        String str14 = menuItem.mId;
        if (str14 == null || StringsKt.T(str14)) {
            str14 = null;
        }
        listBuilderB.add(new b0(str14, 4, y0.e(str5)));
        if (i2 == 1) {
            String str15 = !StringsKt.T(str4) ? str4 : null;
            if (str15 != null) {
                listBuilderB.add(new b0(str15, 6, (Set) null));
            }
            if (str5 != null) {
                listBuilderB.add(new b0((String) null, 5, x0.b(str5)));
            }
        }
        return new h0(cVar.f75848d, menuVerticalItemSlotFactory$toItemSlot$1, menuVerticalItemSlotFactory$toItemSlot$2, null, null, null, false, null, null, null, null, z.a(listBuilderB), null, null, null, null, 63480);
    }
}
