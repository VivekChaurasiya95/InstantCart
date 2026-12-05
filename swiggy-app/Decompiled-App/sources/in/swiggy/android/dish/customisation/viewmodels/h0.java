package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g0 f43443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.base.a f43444j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f43446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f43447m;
    public final VariantGroup n;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final ObservableBoolean s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f43445k = Boolean.FALSE;
    public final ObservableArrayList o = new ObservableArrayList();
    public final ObservableArrayList p = new ObservableArrayList();

    /* JADX WARN: Code duplicated, block: B:73:0x018c  */
    public h0(VariantGroup variantGroup, g0 g0Var, int i2, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2, boolean z3, Map map, Boolean bool, DishStyle dishStyle, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        List<Variation> list;
        boolean z4;
        in.swiggy.android.menucommons.viewmodel.e eVar;
        Map map2 = map;
        boolean z5 = false;
        this.f43446l = 0;
        boolean z6 = true;
        ObservableBoolean observableBoolean = new ObservableBoolean(true);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
        this.s = new ObservableBoolean(false);
        this.n = variantGroup;
        this.f43443i = g0Var;
        observableBoolean.f(bool.booleanValue());
        this.f43447m = kVar;
        if (variantGroup == null || (list = variantGroup.mVariations) == null) {
            return;
        }
        int size = list.size();
        for (Variation variation : variantGroup.mVariations) {
            if (z2 && !MenuItem.VEG.equals(variation.e()) && !Y3(map2, variation)) {
                size--;
            }
        }
        this.f43446l = size;
        int i3 = 0;
        int i4 = -1;
        for (Variation variation2 : this.n.mVariations) {
            if ((!z2 || MenuItem.VEG.equals(variation2.e()) || Y3(map2, variation2)) && i4 == -1) {
                i4 = i3;
            }
            i3++;
        }
        Iterator<Variation> it = this.n.mVariations.iterator();
        boolean z7 = false;
        int i5 = 0;
        boolean z8 = false;
        while (it.hasNext()) {
            Variation next = it.next();
            if (!z2 || MenuItem.VEG.equals(next.e()) || Y3(map2, next)) {
                i0 i0Var = new i0(next, z, z3, bool.booleanValue(), dishStyle, bVar, iFeatureFlags);
                ObservableBoolean observableBoolean2 = i0Var.f43451h;
                ObservableBoolean observableBoolean3 = i0Var.f43452i;
                if (i2 == z6) {
                    observableBoolean3.f(z5);
                    z4 = z7;
                } else {
                    observableBoolean3.f(z6);
                    boolean z9 = i0Var.o ? observableBoolean2.b : z6;
                    Variation variation3 = i0Var.f43449f;
                    z4 = z7;
                    observableBoolean3.f(variation3.mPrice != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && z9);
                    boolean z10 = i0Var.q;
                    ObservableField observableField = i0Var.f43453j;
                    if (z10) {
                        observableField.f(kotlin.jvm.internal.m.Q("+ ".concat(in.swiggy.android.dish.dishviewmodels.s.z(variation3.mPrice / 100.0d))));
                    } else {
                        observableField.f(kotlin.jvm.internal.m.Q("+ ".concat(variation3.a())));
                    }
                }
                if (z4) {
                    z7 = z4;
                } else {
                    ObservableArrayList observableArrayList = this.p;
                    ObservableArrayList observableArrayList2 = this.o;
                    if (observableBoolean2.b) {
                        eVar = null;
                    } else {
                        eVar = new in.swiggy.android.menucommons.viewmodel.e(this.f43447m.getString(in.swiggy.android.dish.j.unavailable_at_the_moment), true, i5 == 0, TextColor.COLOR_HIGHLIGHT);
                        if (i5 < 99) {
                            this.f43446l = observableArrayList2.size();
                            if (z) {
                                observableArrayList2.add(eVar);
                            }
                        } else {
                            this.f43446l = observableArrayList.size();
                            if (z) {
                                observableArrayList.add(eVar);
                            }
                        }
                    }
                    if (eVar != null) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                }
                this.p.add(i0Var);
                if (i5 < 99) {
                    this.o.add((in.swiggy.android.mvvm.base.a) this.p.get(i5));
                    if (next.mIsDefault && next.mIsInStock) {
                        i0 i0VarV3 = V3();
                        if (!bool.booleanValue() || i0VarV3 == null) {
                            this.f43444j = (in.swiggy.android.mvvm.base.a) this.p.get(i5);
                        } else {
                            this.s.f(true);
                            this.f43444j = i0VarV3;
                        }
                    }
                    i5++;
                } else if (!z8) {
                    this.o.add(new t(size - 99));
                    z8 = true;
                }
                it = it;
                map2 = map;
                z5 = false;
                z6 = true;
            }
        }
        if (this.f43444j != null || this.p.isEmpty()) {
            return;
        }
        i0 i0VarV4 = V3();
        if (bool.booleanValue() && i0VarV4 != null) {
            this.s.f(true);
            this.f43444j = i0VarV4;
            return;
        }
        for (in.swiggy.android.mvvm.base.a aVar : this.p) {
            if (((i0) aVar).f43451h.b) {
                this.f43444j = aVar;
                return;
            }
        }
    }

    public final i0 V3() {
        for (in.swiggy.android.mvvm.base.a aVar : this.p) {
            if (aVar instanceof i0) {
                i0 i0Var = (i0) aVar;
                Variation variation = i0Var.f43449f;
                if (variation.getIsPreSelected() && variation.mIsInStock) {
                    return i0Var;
                }
            }
        }
        return null;
    }

    public final i0 W3(String str) {
        for (in.swiggy.android.mvvm.base.a aVar : this.p) {
            if (aVar instanceof i0) {
                i0 i0Var = (i0) aVar;
                if (i0Var.f43449f.mId.equals(str)) {
                    return i0Var;
                }
            }
        }
        return null;
    }

    public final i0 X3(String str) {
        for (in.swiggy.android.mvvm.base.a aVar : this.o) {
            if (aVar instanceof i0) {
                i0 i0Var = (i0) aVar;
                if (i0Var.f43449f.mId.equals(str)) {
                    return i0Var;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0017  */
    public final boolean Y3(Map map, Variation variation) {
        String str;
        if (map != null) {
            VariantGroup variantGroup = this.n;
            if (map.get(variantGroup.mId) != null) {
                str = ((Variation) map.get(variantGroup.mId)).mId;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        return str != null && str.equals(variation.mId);
    }

    public final void Z3() {
        in.swiggy.android.mvvm.base.a aVar = this.f43444j;
        if (aVar != null) {
            new b(this, 1).a(0, aVar);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
