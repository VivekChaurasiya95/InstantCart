package in.swiggy.android.feature.print.viewmodels;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.feature.print.interfaces.a, in.swiggy.android.imCart.listeners.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.print.model.j f49801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f49803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.j f49804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f49805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.print.b f49806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.feature.print.c f49807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f49808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f49809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f49810m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;

    public h(in.swiggy.android.feature.print.model.j jVar, in.swiggy.android.mvvm.services.k kVar, final in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.imCart.y yVar, in.swiggy.android.imCart.listeners.j jVar2, int i2) {
        jVar.getClass();
        kVar.getClass();
        cVar.getClass();
        yVar.getClass();
        this.f49801d = jVar;
        this.f49802e = kVar;
        this.f49803f = yVar;
        this.f49804g = jVar2;
        this.f49805h = i2;
        this.f49808k = new ObservableField(jVar.f49741a.f());
        final int i3 = 0;
        this.f49809l = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.feature.print.viewmodels.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                double d2;
                int i4 = i3;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar;
                switch (i4) {
                    case 0:
                        d2 = ((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d()) * 0.5d;
                        break;
                    default:
                        d2 = ((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d()) * 0.5d * 1.39d;
                        break;
                }
                return Integer.valueOf((int) d2);
            }
        });
        final int i4 = 1;
        this.f49810m = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.feature.print.viewmodels.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                double d2;
                int i5 = i4;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar;
                switch (i5) {
                    case 0:
                        d2 = ((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d()) * 0.5d;
                        break;
                    default:
                        d2 = ((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d()) * 0.5d * 1.39d;
                        break;
                }
                return Integer.valueOf((int) d2);
            }
        });
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField("");
        this.p = new ObservableBoolean(true);
        this.q = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        return this.f49804g.G(instamartProduct, false, false);
    }

    public final void R3(boolean z, Collection collection) {
        in.swiggy.android.imCart.data.l lVar;
        List list;
        Object next;
        collection.getClass();
        in.swiggy.android.feature.print.model.j jVar = this.f49801d;
        in.swiggy.android.tejas.print.data.i iVar = jVar.f49741a;
        String strB = iVar.d().b();
        String strB2 = iVar.b();
        String strD = iVar.d().d();
        in.swiggy.android.tejas.print.data.i iVar2 = jVar.f49741a;
        String strB3 = iVar2.b();
        e0 cart = this.f49803f.getCart();
        in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
        if (c0Var == null || (list = c0Var.f52017a.b) == null) {
            lVar = null;
        } else {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) next).f52274c.getItemId(), strB3));
            lVar = (in.swiggy.android.imCart.data.l) next;
        }
        this.f49804g.o(new in.swiggy.android.imCart.operations.e(strB, strB2, lVar != null ? lVar.b : 0, 16, strD, null));
        if (!collection.isEmpty() && z) {
            in.swiggy.android.feature.print.b bVar = this.f49806i;
            if (bVar == null) {
                Intrinsics.l("printActionsImpl");
                throw null;
            }
            String strD2 = this.f49802e.d(in.swiggy.android.print.v.file_name_success_deletion, iVar2.c());
            strD2.getClass();
            in.swiggy.android.feature.print.f fVar = bVar.f49713d;
            if (fVar != null) {
                Lazy lazy = fVar.f49724d;
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = fVar.b;
                if (eVar != null) {
                    eVar.b();
                }
                if (((in.swiggy.android.print.databinding.c) lazy.getF87262a()).f10142e.getContext() != null) {
                    try {
                        View view = ((in.swiggy.android.print.databinding.c) lazy.getF87262a()).f10142e;
                        view.getClass();
                        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(strD2, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 5000L, false, (in.swiggy.android.dls.a) null, 86);
                        in.swiggy.android.mvvm.services.k kVar = fVar.f49723c;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        fVar.b = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar, null, kVar.s(in.swiggy.android.commonsui.ui.g.dimen_100dp), false, 20);
                        in.swiggy.dls.componentkit.snackbar.helpers.e eVar2 = fVar.b;
                        if (eVar2 != null) {
                            eVar2.c();
                        }
                    } catch (Throwable th) {
                        in.swiggy.dls.componentkit.snackbar.helpers.e eVar3 = fVar.b;
                        if (eVar3 != null) {
                            eVar3.b();
                        }
                        in.swiggy.android.commons.utils.w.h("PrintPreviewFragmentBindingService", th.getMessage());
                    }
                }
            }
        }
        if (collection.isEmpty()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DocPreviewItemViewModel$handleImCartOnDeleteRequest$2(this, null), 3);
        }
    }

    public final void S3() {
        int i2 = in.swiggy.android.print.v.yes_delete_affirmation;
        in.swiggy.android.mvvm.services.k kVar = this.f49802e;
        String string = kVar.getString(i2);
        String string2 = kVar.getString(in.swiggy.android.print.v.cancel);
        int i3 = in.swiggy.android.print.v.delete_with_name;
        in.swiggy.android.feature.print.model.j jVar = this.f49801d;
        String strD = kVar.d(i3, jVar.f49741a.c());
        in.swiggy.android.feature.print.c cVar = this.f49807j;
        if (cVar == null) {
            Intrinsics.l("previewAndControllerDataManager");
            throw null;
        }
        LinkedHashMap linkedHashMap = cVar.f49719f;
        ArrayList arrayList = new ArrayList();
        Collection<in.swiggy.android.tejas.feature.print.a> collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        for (in.swiggy.android.tejas.feature.print.a aVar : collectionValues) {
            if (!Intrinsics.e(aVar.b(), jVar.f49741a.b())) {
                arrayList.add(aVar);
            }
        }
        in.swiggy.android.feature.print.b bVar = this.f49806i;
        if (bVar == null) {
            Intrinsics.l("printActionsImpl");
            throw null;
        }
        bVar.e(strD, kVar.getString(in.swiggy.android.print.v.deletion_warning_msg), string, string2, new androidx.activity.compose.c((Object) bVar, string, strD, (Object) arrayList, (Object) this, 8), new f(bVar, string2, strD, 0));
        in.swiggy.android.feature.print.b.d(bVar, EventType.IMPRESSION, "store-menu-print-customize-instamart", "impression-delete-reconfirm", null, 24);
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void i1(in.swiggy.android.feature.print.model.k kVar) {
        in.swiggy.android.feature.print.model.j jVar;
        Object next;
        kVar.getClass();
        Iterator it = kVar.b.iterator();
        do {
            boolean zHasNext = it.hasNext();
            jVar = this.f49801d;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.feature.print.model.j) next).f49741a.b(), jVar.f49741a.b()));
        in.swiggy.android.feature.print.model.j jVar2 = (in.swiggy.android.feature.print.model.j) next;
        if (jVar2 != null) {
            in.swiggy.android.tejas.print.data.i iVar = jVar2.f49741a;
            in.swiggy.android.feature.print.c cVar = this.f49807j;
            if (cVar == null) {
                Intrinsics.l("previewAndControllerDataManager");
                throw null;
            }
            int size = cVar.f49719f.size();
            int i2 = in.swiggy.android.print.v.dot_separated_strings;
            int i3 = in.swiggy.android.print.v.document_index;
            Object[] objArr = {Integer.valueOf(this.f49805h + 1), Integer.valueOf(size)};
            in.swiggy.android.mvvm.services.k kVar2 = this.f49802e;
            this.o.f(kVar2.d(i2, kVar2.d(i3, objArr), kVar2.j(in.swiggy.android.print.u.page_count, iVar.e())));
            this.f49808k.f(iVar.f());
            Iterator it2 = jVar2.b.iterator();
            while (it2.hasNext()) {
                x1(jVar.f49741a.b(), (in.swiggy.android.feature.print.model.i) it2.next());
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void o(in.swiggy.android.imCart.operations.i iVar) {
        throw null;
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void x1(String str, in.swiggy.android.feature.print.model.i iVar) {
        str.getClass();
        iVar.getClass();
        if (Intrinsics.e(this.f49801d.f49741a.d().a(), str)) {
            if (iVar instanceof in.swiggy.android.feature.print.model.e) {
                this.n.f(Intrinsics.e(((in.swiggy.android.feature.print.model.e) iVar).f49737a, "PRINT_COLOR_BLACK_AND_WHITE"));
            } else if (iVar instanceof in.swiggy.android.feature.print.model.d) {
                this.p.f(Intrinsics.e(((in.swiggy.android.feature.print.model.d) iVar).f49736a, "ORIENTATION_PORTRAIT"));
            } else if (iVar instanceof in.swiggy.android.feature.print.model.g) {
                S3();
            }
        }
    }
}
