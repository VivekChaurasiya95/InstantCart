package in.swiggy.android.dish.customisation.viewmodels;

import android.content.SharedPreferences;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import androidx.camera.camera2.internal.d2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.GroupVariation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class p extends in.swiggy.android.commonsui.ui.base.a implements c, g0, a0 {
    public ObservableBoolean A;
    public ObservableInt B;
    public n C;
    public String D;
    public String E;
    public ICartService F;
    public boolean N;
    public in.swiggy.android.mvvm.services.k Q;
    public in.swiggy.android.analytics.interfaces.a R;
    public in.swiggy.android.commons.utils.contextservice.c S;
    public SharedPreferences T;
    public in.swiggy.android.apputils.f U;
    public IFeatureFlags V;
    public in.swiggy.android.differentialapps.b X;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f43487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f43488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Restaurant f43489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MenuItemInCart f43490k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f43492m;
    public boolean n;
    public MenuItem q;
    public ObservableArrayList r;
    public ObservableBoolean y;
    public b0 z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f43485f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f43486g = new LinkedHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f43491l = false;
    public boolean o = false;
    public final ObservableInt p = new ObservableInt(-1);
    public final ObservableDouble s = new ObservableDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    public final ObservableField t = new ObservableField();
    public final ObservableField u = new ObservableField();
    public final ObservableBoolean v = new ObservableBoolean(false);
    public final ObservableBoolean w = new ObservableBoolean(false);
    public final ObservableInt x = new ObservableInt(-1);
    public final ObservableField G = new ObservableField("");
    public final ObservableInt H = new ObservableInt(1);
    public final ObservableDouble I = new ObservableDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    public final ObservableBoolean J = new ObservableBoolean(false);
    public final ObservableField K = new ObservableField();
    public final ObservableBoolean L = new ObservableBoolean(true);
    public final ObservableBoolean M = new ObservableBoolean(false);
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a O = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(17);
    public boolean P = true;
    public boolean W = true;

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void E1() {
        MenuItemInCart menuItemInCartV;
        if (this.f43492m || (menuItemInCartV = this.f43490k) == null) {
            menuItemInCartV = this.F.getCart().v(this.q);
        }
        this.O.H(this.q, 1, menuItemInCartV.mAddons, menuItemInCartV.mVariants, menuItemInCartV.n(), this.f43489j);
        this.O.y();
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void H() {
        this.y.f(true);
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.g0
    public final void P0(h0 h0Var) {
        X3(this.q.mVariants.mExclusions);
        for (Map.Entry entry : this.f43486g.entrySet()) {
            if (!((h0) entry.getKey()).equals(h0Var)) {
                Y3((h0) entry.getKey(), (i0) entry.getValue(), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x005f A[SYNTHETIC] */
    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void T1(d dVar, e eVar) {
        Iterator it;
        int i2;
        Iterator it2;
        int i3;
        int i4 = this.q.mMaxAddons;
        LinkedHashMap linkedHashMap = this.f43485f;
        if (i4 > 0) {
            Iterator it3 = linkedHashMap.values().iterator();
            int size = 0;
            while (it3.hasNext()) {
                size += ((List) it3.next()).size();
            }
            if (size >= this.q.mMaxAddons) {
                e2(this.Q.getString(in.swiggy.android.dish.j.item_max_addon_breached));
                eVar.f43415g.f(false);
                dVar.a4(eVar);
            } else if (this.q.mMaxFreeAddons > 0) {
                it = linkedHashMap.values().iterator();
                i2 = 0;
                while (it.hasNext()) {
                    it2 = ((List) it.next()).iterator();
                    i3 = 0;
                    while (it2.hasNext()) {
                        if (((e) it2.next()).f43414f.c()) {
                            i3++;
                        }
                    }
                    i2 += i3;
                }
                if (i2 >= this.q.mMaxFreeAddons) {
                    e2(this.Q.getString(in.swiggy.android.dish.j.item_max_free_addon_breached));
                    eVar.f43415g.f(false);
                    dVar.a4(eVar);
                } else {
                    if (linkedHashMap.containsKey(dVar)) {
                        ((List) linkedHashMap.get(dVar)).add(eVar);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(eVar);
                        linkedHashMap.put(dVar, arrayList);
                    }
                    ObservableDouble observableDouble = this.s;
                    observableDouble.e(eVar.f43414f.a() + observableDouble.b);
                    ObservableDouble observableDouble2 = this.I;
                    observableDouble2.e(eVar.f43414f.a() + observableDouble2.b);
                    ObservableInt observableInt = this.B;
                    observableInt.f(observableInt.b + 1);
                    U3(113);
                }
            } else {
                if (linkedHashMap.containsKey(dVar)) {
                    ((List) linkedHashMap.get(dVar)).add(eVar);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(eVar);
                    linkedHashMap.put(dVar, arrayList2);
                }
                ObservableDouble observableDouble3 = this.s;
                observableDouble3.e(eVar.f43414f.a() + observableDouble3.b);
                ObservableDouble observableDouble4 = this.I;
                observableDouble4.e(eVar.f43414f.a() + observableDouble4.b);
                ObservableInt observableInt2 = this.B;
                observableInt2.f(observableInt2.b + 1);
                U3(113);
            }
        } else if (this.q.mMaxFreeAddons > 0) {
            it = linkedHashMap.values().iterator();
            i2 = 0;
            while (it.hasNext()) {
                it2 = ((List) it.next()).iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    if (((e) it2.next()).f43414f.c()) {
                        i3++;
                    }
                }
                i2 += i3;
            }
            if (i2 >= this.q.mMaxFreeAddons) {
                e2(this.Q.getString(in.swiggy.android.dish.j.item_max_free_addon_breached));
                eVar.f43415g.f(false);
                dVar.a4(eVar);
            } else {
                if (linkedHashMap.containsKey(dVar)) {
                    ((List) linkedHashMap.get(dVar)).add(eVar);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(eVar);
                    linkedHashMap.put(dVar, arrayList3);
                }
                ObservableDouble observableDouble5 = this.s;
                observableDouble5.e(eVar.f43414f.a() + observableDouble5.b);
                ObservableDouble observableDouble6 = this.I;
                observableDouble6.e(eVar.f43414f.a() + observableDouble6.b);
                ObservableInt observableInt3 = this.B;
                observableInt3.f(observableInt3.b + 1);
                U3(113);
            }
        } else {
            if (linkedHashMap.containsKey(dVar)) {
                ((List) linkedHashMap.get(dVar)).add(eVar);
            } else {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(eVar);
                linkedHashMap.put(dVar, arrayList4);
            }
            ObservableDouble observableDouble7 = this.s;
            observableDouble7.e(eVar.f43414f.a() + observableDouble7.b);
            ObservableDouble observableDouble8 = this.I;
            observableDouble8.e(eVar.f43414f.a() + observableDouble8.b);
            ObservableInt observableInt4 = this.B;
            observableInt4.f(observableInt4.b + 1);
            U3(113);
        }
        Z3();
    }

    public final HashMap V3() {
        LinkedHashMap linkedHashMap = this.f43485f;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                arrayList.add(((e) it.next()).f43414f);
            }
            map.put(((d) entry.getKey()).r.mId, arrayList);
        }
        return map;
    }

    public final HashMap W3() {
        LinkedHashMap linkedHashMap = this.f43486g;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            map.put(((h0) entry.getKey()).n.mId, ((i0) entry.getValue()).f43449f);
        }
        return map;
    }

    public final void X3(List list) {
        h0 h0Var;
        this.f43488i = new ArrayList();
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<GroupVariation> list2 = (List) it.next();
            ArrayList arrayList = new ArrayList();
            for (GroupVariation groupVariation : list2) {
                String str = groupVariation.mGroupId;
                Iterator<T> it2 = this.r.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        h0Var = null;
                        break;
                    }
                    m mVar = (m) it2.next();
                    if (mVar instanceof h0) {
                        h0Var = (h0) mVar;
                        if (h0Var.n.mId.equals(str)) {
                            break;
                        }
                    }
                }
                i0 i0VarW3 = h0Var != null ? h0Var.W3(groupVariation.mVariationId) : null;
                if (h0Var != null && i0VarW3 != null) {
                    arrayList.add(new o(h0Var, i0VarW3));
                }
            }
            if (!arrayList.isEmpty()) {
                this.f43488i.add(arrayList);
            }
        }
    }

    public final void Y3(h0 h0Var, i0 i0Var, i0 i0Var2) {
        o oVar = new o(h0Var, i0Var);
        o oVar2 = i0Var2 != null ? new o(h0Var, i0Var2) : null;
        ArrayList arrayList = this.f43488i;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (List<o> list : this.f43488i) {
            if (list.size() > 1 && (list.contains(oVar) || list.contains(oVar2))) {
                o oVar3 = null;
                int i2 = 0;
                for (o oVar4 : list) {
                    ObservableBoolean observableBoolean = oVar4.b.f43451h;
                    if (!observableBoolean.b) {
                        observableBoolean.f(true);
                    }
                    if (oVar2 != null && oVar4.equals(oVar2)) {
                        oVar4.f43484c = false;
                    } else if (oVar4.equals(oVar)) {
                        oVar4.f43484c = true;
                    }
                    if (!oVar4.f43484c) {
                        i2++;
                        oVar3 = oVar4;
                    }
                }
                if (i2 == 1) {
                    oVar3.b.f43451h.f(false);
                }
            }
        }
    }

    public void Z3() {
        boolean z = this.f43492m;
        ObservableField observableField = this.K;
        ObservableDouble observableDouble = this.s;
        ObservableDouble observableDouble2 = this.I;
        ObservableInt observableInt = this.H;
        if (!z || this.f43490k == null) {
            boolean zBooleanValue = this.q.isStrikeThrough.booleanValue();
            double d2 = observableDouble.b;
            double d3 = observableInt.b;
            double d4 = d2 * d3;
            boolean z2 = zBooleanValue & (d4 < observableDouble2.b * d3);
            in.swiggy.android.mvvm.services.k kVar = this.Q;
            if (!z2) {
                observableField.f(SpannableString.valueOf(kVar.d(in.swiggy.android.dish.j.add_item_text, in.swiggy.android.dish.dishviewmodels.s.q(d4))));
                return;
            }
            String strD = kVar.d(in.swiggy.android.dish.j.add_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b)) + " " + in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)));
            String strQ = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b));
            SpannableString spannableString = new SpannableString(strD);
            if (!TextUtils.isEmpty(strQ)) {
                int iIndexOf = strD.indexOf(strQ);
                spannableString.setSpan(new StrikethroughSpan(), iIndexOf, strQ.length() + iIndexOf, 17);
                in.swiggy.android.mvvm.services.k kVar2 = this.Q;
                in.swiggy.android.differentialapps.b bVar = this.X;
                kVar2.getClass();
                bVar.getClass();
                spannableString.setSpan(new ForegroundColorSpan(kVar2.t(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.getColorAttr(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), iIndexOf, strQ.length() + iIndexOf, 18);
            }
            observableField.f(spannableString);
            return;
        }
        boolean zBooleanValue2 = this.q.isStrikeThrough.booleanValue();
        double d5 = observableDouble.b;
        double d6 = observableInt.b;
        double d7 = d5 * d6;
        boolean z3 = zBooleanValue2 & (d7 < observableDouble2.b * d6);
        in.swiggy.android.mvvm.services.k kVar3 = this.Q;
        if (!z3) {
            observableField.f(SpannableString.valueOf(kVar3.d(in.swiggy.android.dish.j.update_item_text, in.swiggy.android.dish.dishviewmodels.s.q(d7))));
            return;
        }
        String strD2 = kVar3.d(in.swiggy.android.dish.j.update_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b)) + " " + in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)));
        String strQ2 = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b));
        SpannableString spannableString2 = new SpannableString(strD2);
        if (!TextUtils.isEmpty(strQ2)) {
            int iIndexOf2 = strD2.indexOf(strQ2);
            spannableString2.setSpan(new StrikethroughSpan(), iIndexOf2, strQ2.length() + iIndexOf2, 17);
            in.swiggy.android.mvvm.services.k kVar4 = this.Q;
            in.swiggy.android.differentialapps.b bVar2 = this.X;
            kVar4.getClass();
            bVar2.getClass();
            spannableString2.setSpan(new ForegroundColorSpan(kVar4.t(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.getColorAttr(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), iIndexOf2, strQ2.length() + iIndexOf2, 18);
        }
        observableField.f(spannableString2);
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void c0(d dVar, e eVar) {
        LinkedHashMap linkedHashMap = this.f43485f;
        if (linkedHashMap.containsKey(dVar) && ((List) linkedHashMap.get(dVar)).contains(eVar)) {
            ((List) linkedHashMap.get(dVar)).remove(eVar);
            ObservableDouble observableDouble = this.s;
            observableDouble.e(observableDouble.b - eVar.f43414f.a());
            ObservableDouble observableDouble2 = this.I;
            observableDouble2.e(observableDouble2.b - eVar.f43414f.a());
            ObservableInt observableInt = this.B;
            observableInt.f(observableInt.b - 1);
            U3(113);
            Z3();
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void e2(String str) {
        this.O.G(str);
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0358  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v36, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        ?? r15;
        ?? r8;
        ?? J;
        boolean z;
        boolean z2;
        h0 h0Var;
        h0 h0Var2;
        boolean z3;
        d dVar;
        i0 i0Var;
        IFeatureFlags iFeatureFlags = this.V;
        iFeatureFlags.getClass();
        ObservableBoolean observableBoolean = this.L;
        observableBoolean.getClass();
        String value = iFeatureFlags.getValue("single_step_item_customization_v2");
        if (value == null) {
            value = "true";
        }
        boolean z4 = false;
        boolean z5 = true;
        if (com.facebook.appevents.j.O(value, false)) {
            String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
            if (value2 == null) {
                value2 = "test";
            }
            observableBoolean.f(!value2.equals("control"));
        } else {
            observableBoolean.f(false);
        }
        this.C = new n(this);
        this.r = new ObservableArrayList();
        this.w.f(!(this.F instanceof in.swiggy.android.customisationsheets.cart.b));
        boolean zEquals = "true".equals(this.V.getValue("customisation_unavailable_title") != null ? this.V.getValue("customisation_unavailable_title") : "true");
        MenuItem menuItem = this.q;
        if (menuItem == null || !menuItem.y()) {
            r15 = 1;
        } else {
            this.G.f(this.q.mName);
            if (this.q.w()) {
                MenuItemInCart menuItemInCart = this.f43490k;
                Map<String, Variation> map = menuItemInCart != null ? menuItemInCart.mVariants : null;
                z2 = true;
                h0Var = null;
                for (VariantGroup variantGroup : this.q.mVariants.mVariantGroups) {
                    boolean z6 = zEquals;
                    in.swiggy.android.mvvm.services.k kVar = this.Q;
                    boolean z7 = this.o;
                    boolean zD0 = com.payu.otpparser.d.d0(this.V);
                    Boolean boolValueOf = Boolean.valueOf(observableBoolean.b);
                    Restaurant restaurant = this.f43489j;
                    h0Var = new h0(variantGroup, this, 0, kVar, z6, z7, zD0, map, boolValueOf, restaurant != null ? restaurant.dishStyle : null, this.X, this.V);
                    this.r.add(h0Var);
                    if (!observableBoolean.b) {
                        i0Var = null;
                        break;
                    }
                    Iterator it = h0Var.p.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i0Var = null;
                            break;
                        }
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                        if (aVar != null && (aVar instanceof i0)) {
                            i0Var = (i0) aVar;
                            Variation variation = i0Var.f43449f;
                            if (variation.getIsPreSelected() && variation.mIsEnabled && variation.getIsAvailable()) {
                                break;
                            }
                        }
                    }
                    if (i0Var == null) {
                        h0Var.Z3();
                    } else if (this.f43486g.get(h0Var) != i0Var) {
                        new b(h0Var, 1).a(0, i0Var);
                        this.M.f(true);
                    }
                    if (z2) {
                        h0Var.f43480h.f(true);
                        z2 = false;
                    }
                    if (map != null && map.containsKey(variantGroup.mId)) {
                        new b(h0Var, 1).a(0, h0Var.W3(map.get(variantGroup.mId).mId));
                    }
                    zEquals = z6;
                }
                z = zEquals;
                X3(this.q.mVariants.mExclusions);
            } else {
                z = zEquals;
                z2 = true;
                h0Var = null;
            }
            if (this.q.t()) {
                MenuItemInCart menuItemInCart2 = this.f43490k;
                HashMap<String, List<Addon>> map2 = menuItemInCart2 != null ? menuItemInCart2.mAddons : null;
                dVar = null;
                for (AddonGroup addonGroup : this.q.mAddonGroups) {
                    h0 h0Var3 = h0Var;
                    in.swiggy.android.mvvm.services.k kVar2 = this.Q;
                    boolean z8 = z;
                    boolean z9 = this.o;
                    boolean zD1 = com.payu.otpparser.d.d0(this.V);
                    boolean z10 = observableBoolean.b;
                    in.swiggy.android.analytics.interfaces.a aVar2 = this.R;
                    String str = this.D;
                    Restaurant restaurant2 = this.f43489j;
                    d dVar2 = new d(addonGroup, this, kVar2, z8, z9, zD1, map2, z10, aVar2, str, restaurant2 != null ? restaurant2.dishStyle : null, this.X, this.V);
                    z = z8;
                    if (observableBoolean.b) {
                        if (this.f43492m) {
                            if (!this.P) {
                                dVar2.Y3();
                            }
                        } else if (!this.f43491l) {
                            dVar2.Y3();
                        }
                    }
                    ObservableArrayList observableArrayList = dVar2.s;
                    if (!observableArrayList.isEmpty()) {
                        this.r.add(dVar2);
                    }
                    if (z2) {
                        dVar2.f43480h.f(true);
                        z2 = false;
                    }
                    if (map2 != null && map2.containsKey(addonGroup.mId)) {
                        Iterator<Addon> it2 = map2.get(addonGroup.mId).iterator();
                        while (it2.hasNext()) {
                            new b(dVar2, 0).a(0, dVar2.V3(it2.next().mId));
                        }
                    }
                    if (this.f43492m && observableBoolean.b) {
                        Collections.sort(observableArrayList, new d2(26));
                    }
                    dVar = dVar2;
                    z5 = true;
                    h0Var = h0Var3;
                    z4 = false;
                }
                h0Var2 = h0Var;
                boolean z11 = z4;
                z3 = z5;
                this.P = z11;
            } else {
                h0Var2 = h0Var;
                z3 = true;
                dVar = null;
            }
            if (dVar != null) {
                dVar.v = Boolean.TRUE;
            } else {
                h0 h0Var4 = h0Var2;
                if (h0Var4 != null) {
                    h0Var4.f43445k = Boolean.TRUE;
                }
            }
            MenuItemInCart menuItemInCart3 = this.f43490k;
            r15 = z3;
            if (menuItemInCart3 != null) {
                if (menuItemInCart3.s()) {
                    double dQ = this.f43490k.q();
                    double dA0 = in.swiggy.android.dish.dishviewmodels.s.a0(this.f43490k.k());
                    String strQ = in.swiggy.android.dish.dishviewmodels.s.q(dQ);
                    SpannableString spannableString = new SpannableString(defpackage.w.m(strQ, "  ", in.swiggy.android.dish.dishviewmodels.s.q(dA0)));
                    spannableString.setSpan(new StrikethroughSpan(), 0, strQ.length(), 18);
                    spannableString.setSpan(new ForegroundColorSpan(this.Q.a(in.swiggy.android.commonsui.ui.f.blackGrape50)), 0, strQ.length(), 18);
                    spannableString.setSpan(new AbsoluteSizeSpan(this.Q.n(in.swiggy.android.commonsui.ui.g.font_size_12sp)), 0, strQ.length(), 18);
                    this.u.f(new SpannableString(spannableString));
                    this.v.f(z3);
                    r15 = z3;
                } else {
                    this.t.f(in.swiggy.android.dish.dishviewmodels.s.q(in.swiggy.android.dish.dishviewmodels.s.a0(this.f43490k.k())));
                    r15 = z3;
                }
            }
        }
        if (this.r.isEmpty()) {
            r8 = 0;
        } else {
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            m mVar = (m) this.r.get(0);
            this.f43487h = mVar;
            mVar.f43478f.f(r15);
            if (this.r.size() > 2) {
                ObservableArrayList observableArrayList2 = this.r;
                m mVar2 = (m) observableArrayList2.get(observableArrayList2.size() - r15);
                if (mVar2 != null) {
                    if (mVar2 instanceof d) {
                        ((d) mVar2).s.add(new u());
                    } else if (mVar2 instanceof h0) {
                        ((h0) mVar2).o.add(new u());
                    }
                }
            }
        }
        boolean z12 = this.n;
        ?? r1 = this.y;
        if (z12) {
            r1.f(r15);
        } else {
            ?? r9 = r8;
            if (!this.f43492m) {
                r9 = r8;
                if (this.q != null) {
                    boolean z13 = this.U.b.b;
                    ICartService iCartService = this.F;
                    if (!z13) {
                        J = iCartService.getCart().J(this.q);
                    } else if (iCartService.getDineoutCart() == null) {
                        J = r8 == true ? 1 : 0;
                    } else if (((in.swiggy.android.docart.cart.a) this.F.getDineoutCart()).e(this.q) > 0) {
                        J = r15;
                    } else {
                        J = r8 == true ? 1 : 0;
                    }
                    if (J != 0) {
                        this.z = new b0(this.q, this.F, this, this.R);
                        r8 = r15;
                    }
                    b0 b0Var = this.z;
                    r9 = r8;
                    if (b0Var != null) {
                        b0Var.init();
                        r9 = r8;
                    }
                }
            }
            r1.f(r9 ^ 1);
        }
        Z3();
    }

    public final String j() {
        String str = this.D;
        if (str == null) {
            return "customization";
        }
        if (this.L.b && str != null) {
            return str.equals("MenuFragmentV4") ? "menu" : this.D;
        }
        str.getClass();
        String str2 = "modular-cart";
        if (!str.equals("modular-cart")) {
            str2 = "isp-explore-similar-carts-page";
            if (!str.equals("isp-explore-similar-carts-page")) {
                return "customization";
            }
        }
        return str2;
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.g0
    public final void n2(h0 h0Var, i0 i0Var) {
        i0 i0Var2;
        LinkedHashMap linkedHashMap = this.f43486g;
        boolean zContainsKey = linkedHashMap.containsKey(h0Var);
        ObservableDouble observableDouble = this.I;
        ObservableDouble observableDouble2 = this.s;
        if (zContainsKey) {
            i0Var2 = (i0) linkedHashMap.get(h0Var);
            if (i0Var2 != null) {
                Variation variation = i0Var2.f43449f;
                i0Var2.f43450g.f(false);
                observableDouble2.e(observableDouble2.b - (variation.mPrice / 100.0d));
                observableDouble.e(observableDouble.b - (variation.mPrice / 100.0d));
                ObservableInt observableInt = this.B;
                observableInt.f(observableInt.b - 1);
            }
            linkedHashMap.remove(h0Var);
        } else {
            i0Var2 = null;
        }
        linkedHashMap.put(h0Var, i0Var);
        ObservableInt observableInt2 = this.B;
        observableInt2.f(observableInt2.b + 1);
        observableDouble2.e((i0Var.f43449f.mPrice / 100.0d) + observableDouble2.b);
        observableDouble.e((i0Var.f43449f.mPrice / 100.0d) + observableDouble.b);
        U3(113);
        Y3(h0Var, i0Var, i0Var2);
        Z3();
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void z0() {
        MenuItem menuItem = this.q;
        this.O.H(menuItem, 1, null, menuItem.d(), "", this.f43489j);
        this.O.y();
    }
}
