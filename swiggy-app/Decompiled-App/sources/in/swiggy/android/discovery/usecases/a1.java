package in.swiggy.android.discovery.usecases;

import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.imPdp.viewmodels.PdpContentItems;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.reels.fragment.ReelsFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends androidx.databinding.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42766a;
    public final Object b;

    public a1(in.swiggy.android.mvvm.recyclerview.adapter.c cVar) {
        this.f42766a = 4;
        this.b = new WeakReference(cVar);
    }

    @Override // androidx.databinding.p
    public final void d(androidx.databinding.q qVar) {
        int i2 = this.f42766a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                qVar.getClass();
                ((com.mixpanel.android.util.b) obj).f23836a = true;
                break;
            case 1:
                break;
            case 2:
                ((ObservableArrayList) qVar).getClass();
                int i3 = PdpContentItems.f52825e;
                ((PdpContentItems) obj).d();
                break;
            case 3:
                break;
            case 4:
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) ((WeakReference) obj).get();
                if (cVar != null) {
                    try {
                        int i4 = cVar.f57899j;
                        int size = qVar.size();
                        if (i4 == 0 && size > 0) {
                            cVar.k(0, size);
                        } else if (i4 <= 0 || size != 0) {
                            cVar.j(0, Math.min(i4, size));
                            if (size > i4) {
                                cVar.k(i4, size - i4);
                            } else if (i4 > size) {
                                cVar.l(size, i4 - size);
                            }
                        } else {
                            cVar.l(0, i4);
                        }
                        if (size == 0) {
                            cVar.w((byte) 1);
                        }
                        cVar.f57899j = size;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e2);
                        return;
                    }
                }
                break;
            case 5:
                org.jose4j.jwa.e.b((org.jose4j.jwa.e) obj);
                break;
            default:
                ((ReelsFragment) obj).D1();
                break;
        }
    }

    @Override // androidx.databinding.p
    public final void e(androidx.databinding.q qVar, int i2, int i3) {
        int i4 = this.f42766a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                qVar.getClass();
                ((com.mixpanel.android.util.b) obj).f23836a = true;
                break;
            case 1:
                break;
            case 2:
                ObservableArrayList observableArrayList = (ObservableArrayList) qVar;
                observableArrayList.getClass();
                PdpContentItems pdpContentItems = (PdpContentItems) obj;
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = i2 + i5;
                    pdpContentItems.set(i6 + 1, observableArrayList.get(i6));
                }
                break;
            case 3:
                break;
            case 4:
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) ((WeakReference) obj).get();
                if (cVar != null) {
                    try {
                        cVar.j(i2, i3);
                        int size = qVar.size();
                        if (size == 0) {
                            cVar.w((byte) 1);
                        }
                        cVar.f57899j = size;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e2);
                        return;
                    }
                }
                break;
            case 5:
                org.jose4j.jwa.e.b((org.jose4j.jwa.e) obj);
                break;
            default:
                ((ReelsFragment) obj).D1();
                break;
        }
    }

    @Override // androidx.databinding.p
    public final void f(androidx.databinding.q qVar, int i2, int i3) {
        View view;
        int i4 = this.f42766a;
        int i5 = 0;
        Object obj = this.b;
        switch (i4) {
            case 0:
                qVar.getClass();
                ((com.mixpanel.android.util.b) obj).f23836a = true;
                break;
            case 1:
                MiniMxnFragment miniMxnFragment = (MiniMxnFragment) obj;
                int i6 = MiniMxnFragment.f2;
                if (in.swiggy.android.discovery.viewmodels.l.z(miniMxnFragment.getResources().getConfiguration().smallestScreenWidthDp) && (view = miniMxnFragment.getView()) != null) {
                    view.post(new in.swiggy.android.imOverlay.ui.b(miniMxnFragment, i5));
                }
                break;
            case 2:
                ObservableArrayList observableArrayList = (ObservableArrayList) qVar;
                observableArrayList.getClass();
                ((PdpContentItems) obj).addAll(i2 + 1, observableArrayList.subList(i2, i3 + i2));
                break;
            case 3:
                final ImReelsFragment imReelsFragment = (ImReelsFragment) obj;
                if (imReelsFragment.getView() != null) {
                    Collection collectionSubList = ((in.swiggy.android.instamartcommons.imReels.fragment.k) imReelsFragment.u1()).B.subList(imReelsFragment.V1, ((in.swiggy.android.instamartcommons.imReels.fragment.k) imReelsFragment.u1()).B.size());
                    collectionSubList.getClass();
                    imReelsFragment.V1 = ((in.swiggy.android.instamartcommons.imReels.fragment.k) imReelsFragment.u1()).B.size();
                    in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get();
                    dVar.getClass();
                    dVar.u.addAll(collectionSubList);
                    in.swiggy.android.instamartcommons.imReels.adapter.c cVarC1 = imReelsFragment.C1();
                    List listE0 = CollectionsKt.E0(((in.swiggy.android.instamartcommons.imReels.fragment.k) imReelsFragment.u1()).B);
                    cVarC1.getClass();
                    listE0.getClass();
                    cVarC1.n = listE0;
                    List list = listE0;
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((in.swiggy.android.instamartcommons.imReels.model.a) it.next()).f55177a);
                    }
                    Set setI0 = CollectionsKt.I0(arrayList);
                    cVarC1.f55130j.keySet().retainAll(setI0);
                    cVarC1.f55129i.keySet().retainAll(setI0);
                    cVarC1.f55133m.b(cVarC1.x(), null);
                    ((ViewPager2) imReelsFragment.Y1.getF87262a()).post(new Runnable() { // from class: in.swiggy.android.instamartcommons.imReels.fragment.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            ImReelsFragment imReelsFragment2 = imReelsFragment;
                            ((k) imReelsFragment2.u1()).K.f(((ViewPager2) imReelsFragment2.Y1.getF87262a()).getCurrentItem() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                    });
                    if (!imReelsFragment.U1 && !((in.swiggy.android.instamartcommons.imReels.fragment.k) imReelsFragment.u1()).B.isEmpty()) {
                        imReelsFragment.U1 = true;
                        in.swiggy.android.instamartcommons.imReels.player.d dVar2 = (in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get();
                        ArrayList arrayList2 = dVar2.u;
                        if (!arrayList2.isEmpty()) {
                            dVar2.c(0, false);
                            if (arrayList2.size() > 1) {
                                dVar2.c(1, false);
                            }
                        }
                        in.swiggy.android.instamartcommons.imReels.player.d dVar3 = (in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get();
                        dVar3.c(0, ((in.swiggy.android.instamartcommons.imReels.fragment.k) imReelsFragment.u1()).G);
                        dVar3.c(1, false);
                        dVar3.d(-1);
                        dVar3.d(2);
                    } else if (imReelsFragment.U1) {
                        ((in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get()).c(imReelsFragment.C1().f55128h + 1, false);
                    }
                    break;
                }
                break;
            case 4:
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) ((WeakReference) obj).get();
                if (cVar != null) {
                    try {
                        cVar.k(i2, i3);
                        int size = qVar.size();
                        if (size == 0) {
                            cVar.w((byte) 1);
                        }
                        cVar.f57899j = size;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e2);
                        return;
                    }
                }
                break;
            case 5:
                org.jose4j.jwa.e.b((org.jose4j.jwa.e) obj);
                break;
            default:
                ((ReelsFragment) obj).D1();
                break;
        }
    }

    @Override // androidx.databinding.p
    public final void g(int i2, androidx.databinding.q qVar) {
        int i3 = this.f42766a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                qVar.getClass();
                ((com.mixpanel.android.util.b) obj).f23836a = true;
                break;
            case 1:
                break;
            case 2:
                ((ObservableArrayList) qVar).getClass();
                int i4 = PdpContentItems.f52825e;
                ((PdpContentItems) obj).d();
                break;
            case 3:
                break;
            case 4:
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) ((WeakReference) obj).get();
                if (cVar != null) {
                    try {
                        cVar.f11568a.c(i2, 0);
                        int size = qVar.size();
                        if (size == 0) {
                            cVar.w((byte) 1);
                        }
                        cVar.f57899j = size;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e2);
                        return;
                    }
                }
                break;
            case 5:
                org.jose4j.jwa.e.b((org.jose4j.jwa.e) obj);
                break;
            default:
                ((ReelsFragment) obj).D1();
                break;
        }
    }

    @Override // androidx.databinding.p
    public final void h(androidx.databinding.q qVar, int i2, int i3) {
        int i4 = this.f42766a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                qVar.getClass();
                ((com.mixpanel.android.util.b) obj).f23836a = true;
                break;
            case 1:
                break;
            case 2:
                ((ObservableArrayList) qVar).getClass();
                PdpContentItems pdpContentItems = (PdpContentItems) obj;
                for (int i5 = 0; i5 < i3; i5++) {
                    pdpContentItems.remove(i2 + 1);
                }
                break;
            case 3:
                break;
            case 4:
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) ((WeakReference) obj).get();
                if (cVar != null) {
                    try {
                        cVar.l(i2, i3);
                        int size = qVar.size();
                        if (size == 0) {
                            cVar.w((byte) 1);
                        }
                        cVar.f57899j = size;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("BindingAdapter", e2);
                        return;
                    }
                }
                break;
            case 5:
                org.jose4j.jwa.e.b((org.jose4j.jwa.e) obj);
                break;
            default:
                ((ReelsFragment) obj).D1();
                break;
        }
    }

    public /* synthetic */ a1(Object obj, int i2) {
        this.f42766a = i2;
        this.b = obj;
    }

    private final void i(androidx.databinding.q qVar) {
    }

    private final void k(int i2, androidx.databinding.q qVar) {
    }

    private final void j(androidx.databinding.q qVar, int i2, int i3) {
    }

    private final void l(androidx.databinding.q qVar, int i2, int i3) {
    }
}
