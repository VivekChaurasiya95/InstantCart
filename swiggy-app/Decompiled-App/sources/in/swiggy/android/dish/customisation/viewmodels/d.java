package in.swiggy.android.dish.customisation.viewmodels;

import android.animation.ValueAnimator;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends m {
    public final ObservableBoolean A;
    public final ValueAnimator B;
    public final ObservableField C;
    public final ObservableBoolean D;
    public final in.swiggy.android.analytics.interfaces.a E;
    public final String F;
    public final in.swiggy.android.mvvm.services.k G;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f43408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f43409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f43410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f43411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f43412m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public final ObservableField q;
    public final AddonGroup r;
    public final ObservableArrayList s;
    public final ObservableArrayList t;
    public final ObservableArrayList u;
    public Boolean v;
    public String w;
    public final int x;
    public final boolean y;
    public final ObservableBoolean z;

    public d(AddonGroup addonGroup, c cVar, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2, boolean z3, HashMap map, boolean z4, in.swiggy.android.analytics.interfaces.a aVar, String str, DishStyle dishStyle, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        List<Addon> list;
        Iterator<Addon> it;
        in.swiggy.android.menucommons.viewmodel.e eVar;
        ObservableBoolean observableBoolean = new ObservableBoolean(true);
        this.f43409j = observableBoolean;
        this.f43410k = new ObservableBoolean(false);
        this.f43411l = new ObservableBoolean(false);
        this.f43412m = new ObservableBoolean(false);
        this.n = new ObservableField("");
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField();
        this.q = new ObservableField();
        this.s = new ObservableArrayList();
        this.t = new ObservableArrayList();
        this.u = new ObservableArrayList();
        this.v = Boolean.FALSE;
        this.w = null;
        this.x = 0;
        this.y = false;
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.C = new ObservableField();
        this.D = new ObservableBoolean(false);
        this.E = aVar;
        this.F = str;
        observableBoolean.f(z4);
        this.r = addonGroup;
        this.f43408i = cVar;
        this.G = kVar;
        this.y = observableBoolean.b && addonGroup.mMaxAddons == 1;
        if (addonGroup != null && (list = addonGroup.mChoices) != null) {
            int size = list.size();
            for (Addon addon : addonGroup.mChoices) {
                if (z2 && !MenuItem.VEG.equals(addon.b()) && !X3(map, addon)) {
                    size--;
                }
            }
            this.x = size;
            int i2 = 0;
            int i3 = -1;
            for (Addon addon2 : this.r.mChoices) {
                if ((!z2 || MenuItem.VEG.equals(addon2.b()) || X3(map, addon2)) && i3 == -1) {
                    i3 = i2;
                }
                i2++;
            }
            Iterator<Addon> it2 = this.r.mChoices.iterator();
            boolean z5 = false;
            int i4 = 0;
            boolean z6 = false;
            while (it2.hasNext()) {
                Addon next = it2.next();
                if (!z2 || MenuItem.VEG.equals(next.b()) || X3(map, next)) {
                    e eVar2 = new e(next, z, z3, this.y, this.f43409j.b, dishStyle, bVar, iFeatureFlags);
                    ObservableBoolean observableBoolean2 = eVar2.f43416h;
                    Addon addon3 = eVar2.f43414f;
                    boolean z7 = eVar2.s;
                    ObservableBoolean observableBoolean3 = eVar2.f43419k;
                    if (z7) {
                        observableBoolean3.f(addon3.mPrice != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && observableBoolean2.b);
                    } else {
                        observableBoolean3.f(addon3.mPrice != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    }
                    boolean z8 = eVar2.t;
                    ObservableField observableField = eVar2.f43418j;
                    if (z8) {
                        observableField.f(kotlin.jvm.internal.m.Q("+ ".concat(in.swiggy.android.dish.dishviewmodels.s.z(addon3.mPrice / 100.0d))));
                    } else {
                        observableField.f(kotlin.jvm.internal.m.Q("+ ".concat(in.swiggy.android.dish.dishviewmodels.s.y(addon3.mPrice / 100.0d))));
                    }
                    if (z5) {
                        it = it2;
                    } else {
                        ObservableArrayList observableArrayList = this.u;
                        ObservableArrayList observableArrayList2 = this.s;
                        if (observableBoolean2.b) {
                            it = it2;
                            eVar = null;
                        } else {
                            it = it2;
                            eVar = new in.swiggy.android.menucommons.viewmodel.e(this.G.getString(in.swiggy.android.dish.j.unavailable_at_the_moment), true, i4 == 0, TextColor.COLOR_HIGHLIGHT);
                            if (i4 < 5) {
                                this.x = observableArrayList2.size();
                                if (z) {
                                    observableArrayList2.add(eVar);
                                }
                            } else {
                                this.x = observableArrayList.size();
                                if (z) {
                                    observableArrayList.add(eVar);
                                }
                            }
                        }
                        if (eVar != null) {
                            z5 = true;
                        }
                    }
                    this.u.add(eVar2);
                    if (i4 < 5) {
                        this.s.add((in.swiggy.android.mvvm.base.a) this.u.get(i4));
                        i4++;
                    } else if (!z6) {
                        this.s.add(new t(size - 5));
                        z6 = true;
                    }
                    it2 = it;
                }
            }
        }
        if (this.f43409j.b) {
            b4();
        }
    }

    public final e V3(String str) {
        for (in.swiggy.android.mvvm.base.a aVar : this.u) {
            if (aVar instanceof e) {
                e eVar = (e) aVar;
                if (eVar.f43414f.mId.equals(str)) {
                    return eVar;
                }
            }
        }
        return null;
    }

    public final boolean W3() {
        AddonGroup addonGroup = this.r;
        return addonGroup.mMinAddons > 0 && this.t.size() < addonGroup.mMinAddons;
    }

    public final boolean X3(Map map, Addon addon) {
        boolean z = false;
        if (map != null) {
            AddonGroup addonGroup = this.r;
            if (map.get(addonGroup.mId) != null) {
                Iterator it = ((List) map.get(addonGroup.mId)).iterator();
                while (it.hasNext()) {
                    if (((Addon) it.next()).mId.equals(addon.mId)) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final void Y3() {
        int i2;
        boolean z;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.u;
        Iterator<T> it = observableArrayList.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                z = false;
                break;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar instanceof e) {
                Addon addon = ((e) aVar).f43414f;
                if (addon.isPreSelected && addon.mIsInStock && addon.mIsEnabled) {
                    z = true;
                    break;
                }
            }
        }
        if (z && z) {
            for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                if (aVar2 instanceof e) {
                    e eVar = (e) aVar2;
                    Addon addon2 = eVar.f43414f;
                    boolean z2 = addon2.isPreSelected;
                    ObservableArrayList observableArrayList2 = this.t;
                    if (z2 && addon2.mIsInStock && addon2.mIsEnabled) {
                        if (!observableArrayList2.contains(eVar)) {
                            new b(this, i2).a(0, eVar);
                            this.D.f(true);
                        }
                    } else if (observableArrayList2.contains(eVar)) {
                        new b(this, i2).a(0, eVar);
                    }
                }
            }
        }
    }

    public final void Z3() {
        this.C.f("");
        this.z.f(false);
        this.B.cancel();
        this.A.f(false);
    }

    public final void a4(e eVar) {
        this.t.remove(eVar);
        U3(ModuleDescriptor.MODULE_VERSION);
    }

    public final void b4() {
        boolean z = this.f43409j.b;
        ObservableField observableField = this.q;
        ObservableField observableField2 = this.p;
        ObservableBoolean observableBoolean = this.f43412m;
        ObservableField observableField3 = this.n;
        if (!z) {
            observableBoolean.f(false);
            observableField3.f("");
            observableField2.f(null);
            observableField.f(null);
            return;
        }
        AddonGroup addonGroup = this.r;
        int i2 = 0;
        for (Addon addon : addonGroup.mChoices) {
            if (addon.mIsInStock && addon.mIsEnabled) {
                i2++;
            }
        }
        if (i2 >= 4) {
            int i3 = addonGroup.mMaxAddons;
            if (i3 >= i2 || i3 == -1) {
                boolean zIsEmpty = this.t.isEmpty();
                in.swiggy.android.mvvm.services.k kVar = this.G;
                observableField3.f(zIsEmpty ? kVar.getString(in.swiggy.android.dish.j.select_all) : kVar.getString(in.swiggy.android.dish.j.clear_all));
                boolean zEquals = ((String) observableField3.b).equals(kVar.getString(in.swiggy.android.dish.j.clear_all));
                ObservableBoolean observableBoolean2 = this.o;
                if (zEquals) {
                    observableBoolean2.f(true);
                } else {
                    observableBoolean2.f(false);
                }
                observableBoolean.f(true);
                String str = (String) observableField3.b;
                observableField2.f(kVar.d(in.swiggy.android.dish.j.a11y_addon_group_selectall_clearall, str != null ? str : "", addonGroup.mName));
                observableField.f(observableBoolean2.b ? kVar.getString(in.swiggy.android.dish.j.a11y_clear_all_options_action) : kVar.getString(in.swiggy.android.dish.j.a11y_select_all_options_action));
            }
        }
    }

    public final void c4(String str, boolean z) {
        this.z.f(true);
        this.C.f(str);
        ObservableBoolean observableBoolean = this.A;
        observableBoolean.f(true);
        observableBoolean.b();
        if (z) {
            ValueAnimator valueAnimator = this.B;
            valueAnimator.setDuration(8000L);
            valueAnimator.addListener(new androidx.camera.view.n(this, 5));
            valueAnimator.start();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
