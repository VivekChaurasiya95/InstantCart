package in.swiggy.android.dish.customisation.viewmodels;

import androidx.camera.camera2.internal.d2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements in.swiggy.android.commons.utils.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43496a;
    public final /* synthetic */ w b;

    public /* synthetic */ v(w wVar, int i2) {
        this.f43496a = i2;
        this.b = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:205:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x0144  */
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    /* JADX WARN: Code duplicated, block: B:49:0x0171  */
    /* JADX WARN: Code duplicated, block: B:50:0x0179  */
    /* JADX WARN: Code duplicated, block: B:52:0x0185  */
    /* JADX WARN: Code duplicated, block: B:53:0x019c  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0206  */
    /* JADX WARN: Code duplicated, block: B:84:0x0216  */
    /* JADX WARN: Code duplicated, block: B:89:0x0239  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        String str;
        String str2;
        ArrayList arrayList;
        boolean z;
        MenuItemInCart menuItemInCart;
        String str3;
        String str4;
        String str5;
        String str6;
        String string;
        in.swiggy.android.customisationsheets.utils.b bVar;
        int i2 = this.f43496a;
        boolean z2 = false;
        w wVar = this.b;
        switch (i2) {
            case 0:
                wVar.Z3();
                break;
            case 1:
                LinkedHashMap linkedHashMap = wVar.f43498g;
                ObservableArrayList observableArrayList = wVar.r;
                if (observableArrayList.isEmpty() || linkedHashMap.get(observableArrayList.get(0)) == null) {
                    if (observableArrayList.isEmpty() || !(observableArrayList.get(0) instanceof h0)) {
                        str = "";
                        str2 = str;
                    } else {
                        str = ((h0) observableArrayList.get(0)).n.mName;
                        str2 = ((h0) observableArrayList.get(0)).n.mId;
                    }
                    String str7 = wVar.f43503l.mName;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "dish-name", str7);
                    if (str2 == null) {
                        str2 = "";
                    }
                    String strM = androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(strK, "customisation-group-id", str2), "customisation-group-name", str != null ? str : "");
                    in.swiggy.android.analytics.interfaces.a aVar = wVar.Q;
                    String str8 = wVar.f43503l.mId;
                    String str9 = wVar.f43500i.mId;
                    aVar.getClass();
                    str8.getClass();
                    str9.getClass();
                    aVar.a(aVar.q("menu", "impression-customisation-filter-error", str8, str9, strM == null ? "{}" : strM));
                    wVar.e2(wVar.O.getString(in.swiggy.android.dish.j.select_variant_error));
                    break;
                } else {
                    ObservableField observableField = wVar.q;
                    ArrayList arrayList2 = wVar.n;
                    boolean zIsEmpty = observableArrayList.isEmpty();
                    ObservableField observableField2 = wVar.o;
                    if (zIsEmpty) {
                        observableField2.f(null);
                        observableField.f(null);
                    } else {
                        observableField2.f((i0) linkedHashMap.get((h0) observableArrayList.get(0)));
                        observableField.f(((h0) observableArrayList.get(0)).n.mName);
                    }
                    int i3 = wVar.s.b;
                    if (i3 <= 0 || i3 >= arrayList2.size()) {
                        arrayList = arrayList2;
                        wVar.d4();
                        wVar.g4(null);
                    } else {
                        for (int i4 = i3; i4 < arrayList2.size(); i4++) {
                            h0 h0Var = (h0) arrayList2.get(i4);
                            i0 i0Var = (i0) linkedHashMap.get(h0Var);
                            if (i0Var != null) {
                                i0Var.f43450g.f(false);
                            }
                            linkedHashMap.remove(h0Var);
                            h0Var.o.clear();
                        }
                        h0 h0Var2 = (h0) arrayList2.get(i3);
                        ObservableArrayList observableArrayList2 = h0Var2.o;
                        String strY3 = wVar.Y3();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList3.addAll(androidx.camera.core.impl.utils.executor.i.u(strY3, wVar.f43503l.mVariantsV2.a()));
                        if (arrayList3.size() > 0) {
                            if (((i0) observableField2.b).f43449f.mDependentVariation == null) {
                                StringBuilder sb = new StringBuilder("variant: ");
                                sb.append(((i0) observableField2.b).f43449f.toString());
                                sb.append("\n menuItem: ");
                                MenuItem menuItem = wVar.f43503l;
                                menuItem.getClass();
                                sb.append(kotlin.jvm.internal.m.t().c(menuItem));
                                sb.append("\n restaurant: ");
                                sb.append(wVar.f43500i.toString());
                                in.swiggy.android.commons.utils.w.e("in.swiggy.android.dish.customisation.viewmodels.w", sb.toString());
                            }
                            String strB = ((i0) observableField2.b).f43449f.mDependentVariation.b();
                            boolean z3 = wVar.s.b + 1 == arrayList2.size();
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                String str10 = (String) it.next();
                                if (wVar.f43499h == null) {
                                    wVar.f43499h = new HashMap();
                                    Iterator<VariantGroup> it2 = wVar.f43503l.mVariantsV2.mVariantGroups.iterator();
                                    while (it2.hasNext()) {
                                        VariantGroup next = it2.next();
                                        Iterator<Variation> it3 = next.mVariations.iterator();
                                        while (it3.hasNext()) {
                                            ArrayList arrayList5 = arrayList2;
                                            Variation next2 = it3.next();
                                            Iterator<Variation> it4 = it3;
                                            HashMap map = wVar.f43499h;
                                            Iterator<VariantGroup> it5 = it2;
                                            StringBuilder sb2 = new StringBuilder();
                                            Iterator it6 = it;
                                            sb2.append(next.mId);
                                            sb2.append("&");
                                            sb2.append(next2.mId);
                                            String string2 = sb2.toString();
                                            boolean z4 = wVar.M;
                                            VariantGroup variantGroup = next;
                                            boolean zD0 = com.payu.otpparser.d.d0(wVar.R);
                                            Restaurant restaurant = wVar.f43500i;
                                            map.put(string2, new i0(next2, z4, zD0, false, restaurant != null ? restaurant.dishStyle : null, wVar.S, wVar.R));
                                            it3 = it4;
                                            arrayList2 = arrayList5;
                                            it2 = it5;
                                            it = it6;
                                            next = variantGroup;
                                        }
                                    }
                                }
                                ArrayList arrayList6 = arrayList2;
                                Iterator it7 = it;
                                i0 i0Var2 = (i0) wVar.f43499h.get(str10);
                                if (!wVar.N || MenuItem.VEG.equals(i0Var2.f43449f.e())) {
                                    if (i0Var2 != null) {
                                        wVar.e4(h0Var2, i0Var2, z3, strY3);
                                        arrayList4.add(i0Var2);
                                    }
                                    if (strB.equals(str10) && i0Var2.f43451h.b) {
                                        wVar.n2(h0Var2, i0Var2);
                                    }
                                }
                                arrayList2 = arrayList6;
                                it = it7;
                            }
                        }
                        arrayList = arrayList2;
                        if (wVar.M) {
                            Collections.sort(arrayList4, new d2(27));
                            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                if (!((i0) arrayList4.get(i5)).f43451h.b) {
                                    arrayList4.add(i5, new in.swiggy.android.menucommons.viewmodel.e(wVar.O.getString(in.swiggy.android.dish.j.unavailable_at_the_moment), true, false, TextColor.COLOR_HIGHLIGHT));
                                }
                            }
                        }
                        observableArrayList2.addAll(arrayList4);
                        if (wVar.f43502k && wVar.a4()) {
                            wVar.c4(h0Var2);
                        }
                        wVar.g4(h0Var2);
                        if (i3 == arrayList.size() - 1 && linkedHashMap.get(h0Var2) != null) {
                            wVar.d4();
                        }
                    }
                    if (wVar.s.b <= arrayList.size()) {
                        ObservableInt observableInt = wVar.s;
                        z = true;
                        observableInt.f(observableInt.b + 1);
                    } else {
                        z = true;
                    }
                    wVar.U3(13);
                    wVar.U3(214);
                    wVar.t.f(z);
                    if (observableField2.b != null) {
                        wVar.p.f("previous selected variant is " + ((i0) observableField2.b).f43449f.mName + ". Double tap to change");
                    }
                    if (wVar.f43502k && wVar.a4()) {
                        wVar.b4();
                        break;
                    }
                }
                break;
            default:
                ObservableInt observableInt2 = wVar.y;
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2 = wVar.T;
                ObservableInt observableInt3 = wVar.G;
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList3 = wVar.f43504m;
                for (in.swiggy.android.mvvm.base.a aVar3 : observableArrayList3) {
                    if (aVar3 instanceof d) {
                        d dVar = (d) aVar3;
                        AddonGroup addonGroup = dVar.r;
                        boolean zW3 = dVar.W3();
                        if (zW3) {
                            observableInt2.f(observableArrayList3.indexOf(dVar));
                            observableInt2.b();
                            aVar2.G(String.format(wVar.O.getString(in.swiggy.android.dish.j.category_min_addons_error), Integer.valueOf(addonGroup.mMinAddons), addonGroup.mName));
                            if (addonGroup.mMinAddons > dVar.x) {
                                String str11 = wVar.f43503l.mName;
                                String str12 = addonGroup.mId;
                                String str13 = addonGroup.mName;
                                if (str11 == null) {
                                    str11 = "";
                                }
                                String strK2 = androidx.camera.core.impl.utils.executor.i.k("{}", "dish-name", str11);
                                if (str12 == null) {
                                    str12 = "";
                                }
                                String strM2 = androidx.camera.core.impl.utils.executor.i.m(strK2, "customisation-group-id", str12);
                                if (str13 == null) {
                                    str13 = "";
                                }
                                String strM3 = androidx.camera.core.impl.utils.executor.i.m(strM2, "customisation-group-name", str13);
                                in.swiggy.android.analytics.interfaces.a aVar4 = wVar.Q;
                                String str14 = wVar.f43503l.mId;
                                String str15 = wVar.f43500i.mId;
                                aVar4.getClass();
                                str14.getClass();
                                str15.getClass();
                                aVar4.a(aVar4.q("menu", "impression-customisation-filter-error", str14, str15, strM3 == null ? "{}" : strM3));
                            }
                            z2 = zW3;
                            if (!z2) {
                                if (!wVar.f43502k && wVar.f43501j != null) {
                                    String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(wVar.W3(), wVar.f43503l.mId, wVar.X3());
                                    int iM0 = wVar.J.getCart().m0(wVar.f43501j);
                                    if (wVar.H) {
                                        observableInt3.f(iM0);
                                    }
                                    if (!wVar.f43501j.i().equals(strA) || iM0 != observableInt3.b) {
                                        m0 m0VarA = m0.a(wVar.J.getCart().o(), 0L);
                                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar5 = wVar.T;
                                        MenuItem menuItem2 = wVar.f43503l;
                                        MenuItemInCart menuItemInCart2 = wVar.f43501j;
                                        aVar5.H(menuItem2, 0, menuItemInCart2.mAddons, menuItemInCart2.mVariants, menuItemInCart2.n(), null);
                                        if (wVar.J.getCart().isEmpty()) {
                                            wVar.J.getCart().h(m0VarA);
                                        }
                                        wVar.T.H(wVar.f43503l, observableInt3.b, wVar.W3(), wVar.X3(), wVar.f43501j.n(), wVar.f43500i);
                                    }
                                } else if (wVar.L) {
                                    menuItemInCart = new MenuItemInCart();
                                    menuItemInCart.v(wVar.f43503l);
                                    menuItemInCart.y(wVar.W3());
                                    menuItemInCart.z(wVar.X3());
                                    menuItemInCart.w("");
                                    if (!wVar.J.getCart().J(wVar.f43503l)) {
                                        aVar2.E(wVar.f43503l, wVar.f43500i, menuItemInCart);
                                    } else if (!wVar.J.getCart().d0(menuItemInCart)) {
                                        wVar.T.H(wVar.f43503l, 1, wVar.W3(), wVar.X3(), "", wVar.f43500i);
                                    }
                                } else {
                                    wVar.T.H(wVar.f43503l, wVar.H ? 1 : observableInt3.b, wVar.W3(), wVar.X3(), "", wVar.f43500i);
                                }
                                aVar2.y();
                                in.swiggy.android.analytics.interfaces.a aVar6 = wVar.Q;
                                str3 = wVar.E;
                                if (str3 == null && !str3.isEmpty()) {
                                    String str16 = wVar.E;
                                    str16.getClass();
                                    if (str16.equals("modular-cart")) {
                                        str5 = "modular-cart";
                                    } else if (str16.equals("isp-explore-similar-carts-page")) {
                                        str5 = "isp-explore-similar-carts-page";
                                    } else {
                                        str4 = wVar.E;
                                    }
                                    if (wVar.f43501j != null) {
                                        str6 = "click-customization-update-item";
                                    } else {
                                        str6 = "click-customization-add-item";
                                    }
                                    String str17 = str6;
                                    String str18 = wVar.f43503l.mId;
                                    string = "-";
                                    if (Objects.equals(wVar.E, "isp-explore-similar-carts-page") || Objects.equals(wVar.E, "modular-cart")) {
                                        try {
                                            String str19 = wVar.F;
                                            String str20 = str19 != null ? str19 : "";
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str20);
                                            string = JSONObjectInstrumentation.toString(jSONObject);
                                            break;
                                        } catch (JSONException unused) {
                                        }
                                    }
                                    wVar.Q.d(aVar6.f(9999, str5, str17, str18, string));
                                    bVar = wVar.U;
                                    if (bVar != null) {
                                        bVar.a();
                                    }
                                } else {
                                    str4 = "customization";
                                }
                                str5 = str4;
                                if (wVar.f43501j != null) {
                                    str6 = "click-customization-update-item";
                                } else {
                                    str6 = "click-customization-add-item";
                                }
                                String str110 = str6;
                                String str111 = wVar.f43503l.mId;
                                string = "-";
                                if (Objects.equals(wVar.E, "isp-explore-similar-carts-page")) {
                                    String str112 = wVar.F;
                                    if (str112 != null) {
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str20);
                                    string = JSONObjectInstrumentation.toString(jSONObject2);
                                } else {
                                    String str113 = wVar.F;
                                    if (str113 != null) {
                                    }
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str20);
                                    string = JSONObjectInstrumentation.toString(jSONObject3);
                                }
                                wVar.Q.d(aVar6.f(9999, str5, str110, str111, string));
                                bVar = wVar.U;
                                if (bVar != null) {
                                    bVar.a();
                                }
                            }
                        } else {
                            z2 = zW3;
                        }
                        break;
                    }
                }
                if (!z2) {
                    if (!wVar.f43502k) {
                        if (wVar.L) {
                            menuItemInCart = new MenuItemInCart();
                            menuItemInCart.v(wVar.f43503l);
                            menuItemInCart.y(wVar.W3());
                            menuItemInCart.z(wVar.X3());
                            menuItemInCart.w("");
                            if (!wVar.J.getCart().J(wVar.f43503l)) {
                                aVar2.E(wVar.f43503l, wVar.f43500i, menuItemInCart);
                            } else if (!wVar.J.getCart().d0(menuItemInCart)) {
                                wVar.T.H(wVar.f43503l, 1, wVar.W3(), wVar.X3(), "", wVar.f43500i);
                            }
                        } else {
                            wVar.T.H(wVar.f43503l, wVar.H ? 1 : observableInt3.b, wVar.W3(), wVar.X3(), "", wVar.f43500i);
                        }
                    } else if (wVar.L) {
                        menuItemInCart = new MenuItemInCart();
                        menuItemInCart.v(wVar.f43503l);
                        menuItemInCart.y(wVar.W3());
                        menuItemInCart.z(wVar.X3());
                        menuItemInCart.w("");
                        if (!wVar.J.getCart().J(wVar.f43503l)) {
                            aVar2.E(wVar.f43503l, wVar.f43500i, menuItemInCart);
                        } else if (!wVar.J.getCart().d0(menuItemInCart)) {
                            wVar.T.H(wVar.f43503l, 1, wVar.W3(), wVar.X3(), "", wVar.f43500i);
                        }
                    } else {
                        wVar.T.H(wVar.f43503l, wVar.H ? 1 : observableInt3.b, wVar.W3(), wVar.X3(), "", wVar.f43500i);
                    }
                    aVar2.y();
                    in.swiggy.android.analytics.interfaces.a aVar7 = wVar.Q;
                    str3 = wVar.E;
                    if (str3 == null) {
                        str4 = "customization";
                        str5 = str4;
                    } else {
                        str4 = "customization";
                        str5 = str4;
                    }
                    if (wVar.f43501j != null) {
                        str6 = "click-customization-update-item";
                    } else {
                        str6 = "click-customization-add-item";
                    }
                    String str114 = str6;
                    String str115 = wVar.f43503l.mId;
                    string = "-";
                    if (Objects.equals(wVar.E, "isp-explore-similar-carts-page")) {
                        String str116 = wVar.F;
                        if (str116 != null) {
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str20);
                        string = JSONObjectInstrumentation.toString(jSONObject4);
                    } else {
                        String str117 = wVar.F;
                        if (str117 != null) {
                        }
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str20);
                        string = JSONObjectInstrumentation.toString(jSONObject5);
                    }
                    wVar.Q.d(aVar7.f(9999, str5, str114, str115, string));
                    bVar = wVar.U;
                    if (bVar != null) {
                        bVar.a();
                    }
                }
                break;
        }
    }
}
