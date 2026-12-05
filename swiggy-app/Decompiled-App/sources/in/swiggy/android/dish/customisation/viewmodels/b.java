package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements in.swiggy.android.mvvm.recyclerview.adapter.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43399a;
    public final /* synthetic */ m b;

    public /* synthetic */ b(m mVar, int i2) {
        this.f43399a = i2;
        this.b = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0161  */
    @Override // in.swiggy.android.mvvm.recyclerview.adapter.d
    public final void a(int i2, Object obj) {
        int i3 = this.f43399a;
        int i4 = 0;
        m mVar = this.b;
        switch (i3) {
            case 0:
                d dVar = (d) mVar;
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                in.swiggy.android.mvvm.services.k kVar = dVar.G;
                ObservableBoolean observableBoolean = dVar.f43409j;
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = dVar.u;
                AddonGroup addonGroup = dVar.r;
                ObservableArrayList observableArrayList2 = dVar.s;
                c cVar = dVar.f43408i;
                ObservableArrayList observableArrayList3 = dVar.t;
                if (aVar instanceof e) {
                    e eVar = (e) aVar;
                    ObservableBoolean observableBoolean2 = eVar.f43415g;
                    if (eVar.f43416h.b) {
                        boolean z = observableBoolean2.b;
                        boolean z2 = dVar.y;
                        if (!z) {
                            if (z2) {
                                for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                                    if (aVar2 instanceof e) {
                                        e eVar2 = (e) aVar2;
                                        eVar2.f43415g.f(false);
                                        cVar.c0(dVar, eVar2);
                                        observableArrayList3.remove(eVar2);
                                    }
                                }
                                observableBoolean2.f(true);
                                dVar.Z3();
                                cVar.T1(dVar, eVar);
                                observableArrayList3.add(eVar);
                            } else if (addonGroup.mMaxAddons == -1 || observableArrayList3.size() < addonGroup.mMaxAddons) {
                                if (addonGroup.mMaxFreeAddons > 0) {
                                    Iterator<T> it = observableArrayList3.iterator();
                                    while (it.hasNext()) {
                                        if (((e) it.next()).f43414f.c()) {
                                            i4++;
                                        }
                                    }
                                    if (i4 < addonGroup.mMaxFreeAddons || !eVar.f43414f.c()) {
                                        observableArrayList3.add(eVar);
                                        dVar.U3(ModuleDescriptor.MODULE_VERSION);
                                        observableBoolean2.f(true);
                                        dVar.Z3();
                                        if (cVar != null) {
                                            cVar.T1(dVar, eVar);
                                        }
                                    } else if (cVar != null) {
                                        if (observableBoolean.b) {
                                            dVar.c4(kVar.getString(in.swiggy.android.dish.j.category_max_free_addon_breached), true);
                                        } else {
                                            cVar.e2(kVar.getString(in.swiggy.android.dish.j.category_max_free_addon_breached));
                                        }
                                    }
                                } else {
                                    observableArrayList3.add(eVar);
                                    dVar.U3(ModuleDescriptor.MODULE_VERSION);
                                    observableBoolean2.f(true);
                                    dVar.Z3();
                                    if (cVar != null) {
                                        cVar.T1(dVar, eVar);
                                    }
                                }
                            } else if (cVar != null) {
                                if (observableBoolean.b) {
                                    dVar.c4(kVar.getString(in.swiggy.android.dish.j.category_max_addon_breached_for_menu_customization), true);
                                } else {
                                    cVar.e2(kVar.getString(in.swiggy.android.dish.j.category_max_addon_breached));
                                }
                            }
                            dVar.b4();
                        } else if (!z2 || addonGroup.mMinAddons != 1) {
                            observableArrayList3.remove(eVar);
                            dVar.Z3();
                            dVar.U3(ModuleDescriptor.MODULE_VERSION);
                            observableBoolean2.f(false);
                            if (cVar != null) {
                                cVar.c0(dVar, eVar);
                            }
                            dVar.b4();
                        }
                    }
                } else if (aVar instanceof t) {
                    if (observableArrayList2.get(observableArrayList2.size() - 1) instanceof u) {
                        observableArrayList2.remove(observableArrayList2.size() - 1);
                        i4 = 1;
                    }
                    observableArrayList2.remove(aVar);
                    for (int i5 = 5; i5 < observableArrayList.size(); i5++) {
                        observableArrayList2.add((in.swiggy.android.mvvm.base.a) observableArrayList.get(i5));
                    }
                    if (i4 != 0) {
                        observableArrayList2.add(new u());
                    }
                }
                break;
            default:
                h0 h0Var = (h0) mVar;
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                ObservableArrayList observableArrayList4 = h0Var.p;
                g0 g0Var = h0Var.f43443i;
                ObservableArrayList observableArrayList5 = h0Var.o;
                if (aVar3 instanceof i0) {
                    i0 i0Var = (i0) aVar3;
                    if (i0Var.f43451h.b) {
                        ObservableBoolean observableBoolean3 = i0Var.f43450g;
                        if (!observableBoolean3.b) {
                            observableBoolean3.f(true);
                            if (g0Var != null) {
                                g0Var.n2(h0Var, i0Var);
                            }
                        }
                    }
                } else if (aVar3 instanceof t) {
                    if (observableArrayList5.get(observableArrayList5.size() - 1) instanceof u) {
                        observableArrayList5.remove(observableArrayList5.size() - 1);
                        i4 = 1;
                    }
                    observableArrayList5.remove(aVar3);
                    for (int i6 = 99; i6 < observableArrayList4.size(); i6++) {
                        observableArrayList5.add((in.swiggy.android.mvvm.base.a) observableArrayList4.get(i6));
                    }
                    if (g0Var != null) {
                        g0Var.P0(h0Var);
                    }
                    if (i4 != 0) {
                        observableArrayList5.add(new u());
                    }
                }
                break;
        }
    }
}
