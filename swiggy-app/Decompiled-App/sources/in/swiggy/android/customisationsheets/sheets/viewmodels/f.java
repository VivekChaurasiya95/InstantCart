package in.swiggy.android.customisationsheets.sheets.viewmodels;

import androidx.compose.runtime.w2;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.composer.feature.customisationsheets.data.AddButtonClickType;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddButtonClickType f39241a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f39244e;

    public /* synthetic */ f(AddButtonClickType addButtonClickType, k kVar, int i2, int i3, boolean z) {
        this.f39241a = addButtonClickType;
        this.b = kVar;
        this.f39242c = i2;
        this.f39243d = i3;
        this.f39244e = z;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x019a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set setI0;
        MenuItemInCart menuItemInCart = (MenuItemInCart) obj;
        int iIntValue = 0;
        menuItemInCart.getClass();
        AddButtonClickType addButtonClickType = AddButtonClickType.ChangeQuantity;
        AddButtonClickType addButtonClickType2 = this.f39241a;
        k kVar = this.b;
        int i2 = this.f39242c;
        if (addButtonClickType2 == addButtonClickType) {
            ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) kVar.C.get(i2)).f37849c).setValue(Integer.valueOf(this.f39243d));
        } else {
            List listO3 = kVar.O3();
            LinkedHashMap linkedHashMap = kVar.y;
            ArrayList arrayList = kVar.C;
            if (listO3 != null && listO3.contains(menuItemInCart)) {
                String strI = menuItemInCart.i();
                if (strI != null) {
                    linkedHashMap.put(strI, menuItemInCart);
                }
                ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37849c).setValue(Integer.valueOf(menuItemInCart.p()));
                ObservableField observableField = ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37851e;
                IFeatureFlags iFeatureFlags = kVar.f39256d;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                observableField.f(com.payu.otpparser.d.d0(iFeatureFlags) ? m.Q(s.s(menuItemInCart.l())) : m.Q(s.q(menuItemInCart.l())));
            } else if (kVar.M3().b.b) {
                MenuItem menuItemM = menuItemInCart.m();
                String str = menuItemM != null ? menuItemM.mId : null;
                MenuItem menuItem = kVar.p;
                if (Intrinsics.e(str, menuItem != null ? menuItem.mId : null)) {
                    List<MenuItemInCart> listO4 = kVar.O3();
                    if (listO4 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = listO4.iterator();
                        while (it.hasNext()) {
                            String strI2 = ((MenuItemInCart) it.next()).i();
                            if (strI2 != null) {
                                arrayList2.add(strI2);
                            }
                        }
                        setI0 = CollectionsKt.I0(arrayList2);
                        if (setI0 == null) {
                            setI0 = EmptySet.f87282a;
                        }
                    } else {
                        setI0 = EmptySet.f87282a;
                    }
                    List list = listO4;
                    if (list == null || list.isEmpty()) {
                        ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37849c).setValue(Integer.valueOf(menuItemInCart.p()));
                    } else {
                        for (MenuItemInCart menuItemInCart2 : listO4) {
                            String strI3 = menuItemInCart2.i();
                            if (strI3 != null) {
                                linkedHashMap.put(strI3, menuItemInCart2);
                            }
                            Iterator it2 = arrayList.iterator();
                            int i3 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i3 = -1;
                                    break;
                                }
                                if (Intrinsics.e(((in.swiggy.android.composer.feature.customisationsheets.data.a) it2.next()).f37850d, menuItemInCart2.i())) {
                                    break;
                                }
                                i3++;
                            }
                            if (i3 >= 0) {
                                ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i3)).f37849c).setValue(Integer.valueOf(menuItemInCart2.p()));
                                ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i3)).f37851e.f(m.Q(s.s(menuItemInCart2.l())));
                            }
                        }
                    }
                    int i4 = 0;
                    for (Object obj2 : arrayList) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.composer.feature.customisationsheets.data.a aVar = (in.swiggy.android.composer.feature.customisationsheets.data.a) obj2;
                        if (!setI0.contains(aVar.f37850d)) {
                            ((w2) aVar.f37849c).setValue(0);
                        }
                        i4 = i5;
                    }
                } else {
                    ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37849c).setValue(0);
                }
            } else {
                ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37849c).setValue(0);
            }
        }
        if (i2 < kVar.v.size()) {
            T t = kVar.v.get(i2);
            c cVar = t instanceof c ? (c) t : null;
            if (cVar != null) {
                ObservableInt observableInt = cVar.q;
                in.swiggy.android.composer.feature.customisationsheets.data.a aVar2 = cVar.f39227a;
                observableInt.f(((Number) ((w2) aVar2.f37849c).getValue()).intValue());
                cVar.o = ((Number) ((w2) aVar2.f37849c).getValue()).intValue();
            }
        }
        kVar.A.dispose();
        kVar.L = false;
        if (this.f39244e) {
            kVar.J3();
            Iterator it3 = kVar.C.iterator();
            while (it3.hasNext()) {
                iIntValue += ((Number) ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) it3.next()).f37849c).getValue()).intValue();
            }
            if (iIntValue <= 0) {
                kVar.w.setValue(new l(in.swiggy.android.customisationsheets.utils.e.f39268a));
            }
        }
        return Unit.f87273a;
    }
}
