package in.swiggy.android.partialcart;

import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static final boolean a(a aVar, d dVar, ArrayList arrayList) {
        a aVar2 = dVar.f61667e;
        if (Intrinsics.e(aVar, aVar2)) {
            return true;
        }
        if (aVar2.b.length() > 0 || aVar2.f61656c.length() > 0 || !aVar.f61655a.equals(dVar.f61664a)) {
            return false;
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).f61667e.equals(aVar)) {
                return false;
            }
        }
        return true;
    }

    public static String b(List list) {
        if (list == null) {
            list = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.oldapi.models.cart.f fVar : list) {
            String groupId = fVar.getGroupId();
            String string = groupId != null ? StringsKt.u0(groupId).toString() : null;
            if (string == null) {
                string = "";
            }
            String choiceId = fVar.getChoiceId();
            String string2 = choiceId != null ? StringsKt.u0(choiceId).toString() : null;
            String str = string2 != null ? string2 : "";
            String strM = (string.length() == 0 && str.length() == 0) ? null : defpackage.w.m(string, ":", str);
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        return CollectionsKt.b0(CollectionsKt.r0(arrayList), ",", null, null, null, 62);
    }

    public static b c(in.swiggy.android.tejas.oldapi.models.cart.b0 b0Var, ICartServiceProvider iCartServiceProvider, in.swiggy.android.repositories.cart.interfaces.f fVar) {
        b0Var.getClass();
        iCartServiceProvider.getClass();
        fVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List childCarts = b0Var.getChildCarts();
        if (childCarts == null) {
            childCarts = EmptyList.f87280a;
        }
        in.swiggy.android.compose.search.result.filters.v vVar = new in.swiggy.android.compose.search.result.filters.v(iCartServiceProvider, childCarts, linkedHashSet, linkedHashMap, ref$ObjectRef, 13);
        in.swiggy.android.menupage.utils.cart.k kVar = (in.swiggy.android.menupage.utils.cart.k) fVar;
        kVar.f56776k.incrementAndGet();
        try {
            vVar.invoke();
            return new b((String) ref$ObjectRef.f87429a, linkedHashMap);
        } finally {
            kVar.l();
        }
    }

    public static boolean d(MroCartEntry mroCartEntry) {
        boolean z;
        MenuItem menuItemM;
        String str;
        boolean z2;
        MenuItem menuItemM2;
        String str2;
        ArrayList arrayListB = mroCartEntry.getCart().B();
        if (!(arrayListB instanceof Collection) || !arrayListB.isEmpty()) {
            Iterator it = arrayListB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                MenuItemInCart menuItemInCart = (MenuItemInCart) it.next();
                String string = (menuItemInCart == null || (menuItemM = menuItemInCart.m()) == null || (str = menuItemM.mId) == null) ? null : StringsKt.u0(str).toString();
                if (string == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ArrayList arrayListI = mroCartEntry.getCart().I();
        if ((arrayListI instanceof Collection) && arrayListI.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = arrayListI.iterator();
        loop0: while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            ComboItemInCart comboItemInCart = (ComboItemInCart) it2.next();
            Iterable comboItems = comboItemInCart != null ? comboItemInCart.getComboItems() : null;
            if (comboItems == null) {
                comboItems = EmptyList.f87280a;
            }
            Iterable<MenuItemInCart> iterable = comboItems;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (MenuItemInCart menuItemInCart2 : iterable) {
                    String string2 = (menuItemInCart2 == null || (menuItemM2 = menuItemInCart2.m()) == null || (str2 = menuItemM2.mId) == null) ? null : StringsKt.u0(str2).toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (string2.length() > 0) {
                        z2 = true;
                        break loop0;
                    }
                }
            }
        }
        return z || z2;
    }

    public static a e(MenuItemInCart menuItemInCart) {
        String strB0;
        String str;
        String str2;
        String str3;
        MenuItem menuItemM = menuItemInCart.m();
        String string = (menuItemM == null || (str3 = menuItemM.mId) == null) ? null : StringsKt.u0(str3).toString();
        String strB1 = "";
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        HashMap<String, List<Addon>> map = menuItemInCart.mAddons;
        if (map == null) {
            strB0 = "";
        } else {
            Set<Map.Entry<String, List<Addon>>> setEntrySet = map.entrySet();
            setEntrySet.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                entry.getClass();
                String str4 = (String) entry.getKey();
                List list = (List) entry.getValue();
                String string2 = str4 != null ? StringsKt.u0(str4).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (!(list instanceof List)) {
                    list = null;
                }
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    Addon addon = obj instanceof Addon ? (Addon) obj : null;
                    String string3 = (addon == null || (str = addon.mId) == null) ? null : StringsKt.u0(str).toString();
                    if (string3 == null) {
                        string3 = "";
                    }
                    String strM = (string2.length() == 0 && string3.length() == 0) ? null : defpackage.w.m(string2, ":", string3);
                    if (strM != null) {
                        arrayList2.add(strM);
                    }
                }
                f0.u(arrayList2, arrayList);
            }
            strB0 = CollectionsKt.b0(CollectionsKt.r0(arrayList), ",", null, null, null, 62);
        }
        Map<String, Variation> map2 = menuItemInCart.mVariants;
        if (map2 != null) {
            Set<Map.Entry<String, Variation>> setEntrySet2 = map2.entrySet();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it2 = setEntrySet2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                String str5 = (String) entry2.getKey();
                Variation variation = (Variation) entry2.getValue();
                String string4 = str5 != null ? StringsKt.u0(str5).toString() : null;
                if (string4 == null) {
                    string4 = "";
                }
                if (variation == null) {
                    variation = null;
                }
                String string5 = (variation == null || (str2 = variation.mId) == null) ? null : StringsKt.u0(str2).toString();
                if (string5 == null) {
                    string5 = "";
                }
                String strM2 = (string4.length() == 0 && string5.length() == 0) ? null : defpackage.w.m(string4, ":", string5);
                if (strM2 != null) {
                    arrayList3.add(strM2);
                }
            }
            strB1 = CollectionsKt.b0(CollectionsKt.r0(arrayList3), ",", null, null, null, 62);
        }
        return new a(string, strB0, strB1);
    }

    public static a f(String str, EmptyList emptyList) {
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        return new a(string, b(emptyList), h(null));
    }

    public static boolean g(MroCartEntry mroCartEntry, String str) {
        if (str.length() == 0) {
            return false;
        }
        if (Intrinsics.e(StringsKt.u0(mroCartEntry.getContext().getRestaurantId()).toString(), str)) {
            return true;
        }
        String strG0 = mroCartEntry.getCart().g0();
        return Intrinsics.e(strG0 != null ? StringsKt.u0(strG0).toString() : null, str);
    }

    public static String h(List list) {
        if (list == null) {
            list = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.oldapi.models.cart.g gVar : list) {
            String groupId = gVar.getGroupId();
            String string = groupId != null ? StringsKt.u0(groupId).toString() : null;
            if (string == null) {
                string = "";
            }
            String variationId = gVar.getVariationId();
            String string2 = variationId != null ? StringsKt.u0(variationId).toString() : null;
            String str = string2 != null ? string2 : "";
            String strM = (string.length() == 0 && str.length() == 0) ? null : defpackage.w.m(string, ":", str);
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        return CollectionsKt.b0(CollectionsKt.r0(arrayList), ",", null, null, null, 62);
    }
}
