package in.swiggy.android.docart.cart;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuAddon;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuVariant;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.repositories.cart.interfaces.cart.b {
    public int b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f45493a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient io.reactivex.processors.c f45494c = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient HashMap f45495d = new HashMap();

    public static ArrayList a(MenuItemInCart menuItemInCart) {
        menuItemInCart.getClass();
        ArrayList arrayList = new ArrayList();
        HashMap<String, List<Addon>> map = menuItemInCart.mAddons;
        if (map != null) {
            for (Map.Entry<String, List<Addon>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<Addon> value = entry.getValue();
                value.getClass();
                for (Addon addon : value) {
                    String str = addon.mId;
                    if (str == null) {
                        str = "";
                    }
                    key.getClass();
                    arrayList.add(new DigitalMenuAddon(str, key, addon.mName));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:2: B:27:0x0069->B:51:?, LOOP_END, SYNTHETIC] */
    public static ArrayList b(MenuItem menuItem, MenuItemInCart menuItemInCart) {
        VariantsV2 variantsV2Q;
        List<VariantGroup> list;
        String str;
        List<VariantGroup> list2;
        Object next;
        menuItemInCart.getClass();
        ArrayList arrayList = new ArrayList();
        Map<String, Variation> map = menuItemInCart.mVariants;
        if (map != null) {
            for (Map.Entry<String, Variation> entry : map.entrySet()) {
                String key = entry.getKey();
                Variation value = entry.getValue();
                Variants variants = menuItem.mVariants;
                VariantGroup variantGroup = null;
                Object obj = null;
                variantGroup = null;
                if (variants == null || (list2 = variants.mVariantGroups) == null) {
                    variantsV2Q = menuItem.q();
                    if (variantsV2Q != null && (list = variantsV2Q.mVariantGroups) != null) {
                        for (Object obj2 : list) {
                            if (Intrinsics.e(((VariantGroup) obj2).mName, key)) {
                                obj = obj2;
                                break;
                            }
                        }
                        variantGroup = (VariantGroup) obj;
                    }
                } else {
                    Iterator<T> it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.e(((VariantGroup) next).mName, key));
                    VariantGroup variantGroup2 = (VariantGroup) next;
                    if (variantGroup2 == null) {
                        variantsV2Q = menuItem.q();
                        if (variantsV2Q != null) {
                            while (r3.hasNext()) {
                                if (Intrinsics.e(((VariantGroup) obj2).mName, key)) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            variantGroup = (VariantGroup) obj;
                        }
                    } else {
                        variantGroup = variantGroup2;
                    }
                }
                if (variantGroup != null && (str = variantGroup.mId) != null) {
                    key = str;
                }
                key.getClass();
                String str2 = value.mId;
                if (str2 == null) {
                    str2 = "";
                }
                arrayList.add(new DigitalMenuVariant(key, str2, value.mName));
            }
        }
        return arrayList;
    }

    public static String c(ArrayList arrayList, ArrayList arrayList2, String str) {
        ArrayList arrayList3;
        Gson gson = new Gson();
        Pair pair = new Pair("menu_item_id", str);
        ArrayList arrayList4 = null;
        if (arrayList != null) {
            arrayList3 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                DigitalMenuAddon digitalMenuAddon = (DigitalMenuAddon) it.next();
                arrayList3.add(p0.g(new Pair("choice_id", digitalMenuAddon.getChoiceId()), new Pair(FirebaseAnalytics.Param.GROUP_ID, digitalMenuAddon.getGroupId())));
            }
        } else {
            arrayList3 = null;
        }
        Pair pair2 = new Pair("addons", arrayList3);
        if (arrayList2 != null) {
            arrayList4 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                DigitalMenuVariant digitalMenuVariant = (DigitalMenuVariant) it2.next();
                arrayList4.add(p0.g(new Pair("variation_id", digitalMenuVariant.getVariationId()), new Pair(FirebaseAnalytics.Param.GROUP_ID, digitalMenuVariant.getGroupId())));
            }
        }
        String json = GsonInstrumentation.toJson(gson, p0.g(pair, pair2, new Pair("variants", arrayList4)));
        int length = json.length();
        int iCharAt = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iCharAt = ((iCharAt << 5) - iCharAt) + json.charAt(i2);
        }
        String string = Integer.toString(Math.abs(iCharAt), CharsKt.checkRadix(16));
        string.getClass();
        return string;
    }

    public static void g(a aVar, String str) {
        MenuItem menuItem = (MenuItem) aVar.f45495d.get(str);
        if (menuItem == null) {
            menuItem = new MenuItem();
            menuItem.mId = str;
        }
        Collection collectionValues = aVar.f45493a.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics.e(((DigitalMenuCartItem) obj).getMenuItemId(), str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((DigitalMenuCartItem) it.next()).getQuantity();
        }
        aVar.f(menuItem, Integer.valueOf(quantity));
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    public final List d(MenuItem menuItem) {
        String specialInstructions;
        Pair pair;
        List<VariantGroup> list;
        Object next;
        Variation variationA;
        List<VariantGroup> list2;
        Object next2;
        Variation variationA2;
        menuItem.getClass();
        String str = menuItem.mId;
        if (str == null) {
            return EmptyList.f87280a;
        }
        Collection collectionValues = this.f45493a.values();
        collectionValues.getClass();
        ArrayList<DigitalMenuCartItem> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics.e(((DigitalMenuCartItem) obj).getMenuItemId(), str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return EmptyList.f87280a;
        }
        String str2 = menuItem.mId;
        if (str2 != null) {
            this.f45495d.put(str2, menuItem);
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (DigitalMenuCartItem digitalMenuCartItem : arrayList) {
            digitalMenuCartItem.getClass();
            HashMap map = new HashMap();
            for (DigitalMenuAddon digitalMenuAddon : digitalMenuCartItem.getAddons()) {
                Addon addonC = menuItem.C(digitalMenuAddon.getGroupId(), digitalMenuAddon.getChoiceId());
                if (addonC != null) {
                    String groupId = digitalMenuAddon.getGroupId();
                    Object obj2 = map.get(groupId);
                    Object obj3 = obj2;
                    if (obj2 == null) {
                        ArrayList arrayList3 = new ArrayList();
                        map.put(groupId, arrayList3);
                        obj3 = arrayList3;
                    }
                    ((List) obj3).add(addonC);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<DigitalMenuVariant> it = digitalMenuCartItem.getVariants().iterator();
            while (true) {
                pair = null;
                pair = null;
                pair = null;
                Pair pair2 = null;
                if (!it.hasNext()) {
                    break;
                }
                DigitalMenuVariant next3 = it.next();
                String groupId2 = next3.getGroupId();
                String variationId = next3.getVariationId();
                Variants variants = menuItem.mVariants;
                if (variants == null || (list2 = variants.mVariantGroups) == null) {
                    pair = null;
                } else {
                    Iterator<T> it2 = list2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.e(((VariantGroup) next2).mId, groupId2));
                    VariantGroup variantGroup = (VariantGroup) next2;
                    if (variantGroup == null || (variationA2 = variantGroup.a(variationId)) == null) {
                        pair = null;
                    } else {
                        pair = new Pair(variantGroup, variationA2);
                    }
                }
                if (pair != null) {
                    pair2 = pair;
                } else {
                    VariantsV2 variantsV2Q = menuItem.q();
                    if (variantsV2Q != null && (list = variantsV2Q.mVariantGroups) != null) {
                        Iterator<T> it3 = list.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (!Intrinsics.e(((VariantGroup) next).mId, groupId2));
                        VariantGroup variantGroup2 = (VariantGroup) next;
                        if (variantGroup2 != null && (variationA = variantGroup2.a(variationId)) != null) {
                            pair2 = new Pair(variantGroup2, variationA);
                        }
                    }
                }
                if (pair2 != null) {
                    VariantGroup variantGroup3 = (VariantGroup) pair2.f87263a;
                    Variation variation = (Variation) pair2.b;
                    String groupId3 = variantGroup3.mName;
                    if (groupId3 == null) {
                        groupId3 = next3.getGroupId();
                    }
                    linkedHashMap.put(groupId3, variation);
                }
            }
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.x(digitalMenuCartItem.getQuantity());
            menuItemInCart.y(map);
            menuItemInCart.z(linkedHashMap);
            Instructions instructions = digitalMenuCartItem.getInstructions();
            if (instructions != null && (specialInstructions = instructions.getSpecialInstructions()) != null) {
                String str3 = specialInstructions.length() != 0 ? specialInstructions : null;
                if (str3 != null) {
                    menuItemInCart.w(str3);
                }
            }
            arrayList2.add(menuItemInCart);
        }
        return arrayList2;
    }

    public final int e(MenuItem menuItem) {
        menuItem.getClass();
        String str = menuItem.mId;
        int quantity = 0;
        if (str == null) {
            return 0;
        }
        Collection collectionValues = this.f45493a.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics.e(((DigitalMenuCartItem) obj).getMenuItemId(), str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            quantity += ((DigitalMenuCartItem) it.next()).getQuantity();
        }
        return quantity;
    }

    public final void f(MenuItem menuItem, Integer num) {
        if (menuItem.mId == null) {
            return;
        }
        int iIntValue = num != null ? num.intValue() : e(menuItem);
        MenuItemInCart menuItemInCart = new MenuItemInCart();
        menuItemInCart.v(menuItem);
        menuItemInCart.x(iIntValue);
        this.f45494c.onNext(menuItemInCart);
    }

    public final void h(String str) {
        str.getClass();
        DigitalMenuCartItem digitalMenuCartItem = (DigitalMenuCartItem) this.f45493a.remove(str);
        if (digitalMenuCartItem != null) {
            j();
            g(this, digitalMenuCartItem.getMenuItemId());
        }
    }

    public final void i(DigitalMenuCartItem digitalMenuCartItem, MenuItem menuItem) {
        this.f45493a.put(digitalMenuCartItem.getMenuItemUuid(), digitalMenuCartItem);
        j();
        if (menuItem == null) {
            g(this, digitalMenuCartItem.getMenuItemId());
            return;
        }
        String str = menuItem.mId;
        if (str != null) {
            this.f45495d.put(str, menuItem);
        }
        f(menuItem, null);
    }

    public final void j() {
        Collection collectionValues = this.f45493a.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((DigitalMenuCartItem) it.next()).getQuantity();
        }
        this.b = quantity;
    }
}
