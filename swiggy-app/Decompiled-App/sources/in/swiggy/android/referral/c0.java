package in.swiggy.android.referral;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends ViewModel implements d {
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.referral.repository.a f62589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.referral.b f62590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SnapshotStateList f62591e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f62594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t f62595i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IFeatureFlags f62596j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b f62588a = new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62592f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f62593g = EmptyList.f87280a;

    public c0(in.swiggy.android.tejas.feature.referral.repository.a aVar, in.swiggy.android.tejas.feature.referral.b bVar, in.swiggy.android.commoninterfaces.d dVar) {
        this.b = new o(dVar);
        this.f62589c = aVar;
        this.f62590d = bVar;
    }

    public static void L3(c0 c0Var, in.swiggy.android.tejas.f fVar, List list, SnapshotStateList snapshotStateList, SnapshotStateList snapshotStateList2, h1 h1Var, boolean z, int i2) {
        SnapshotStateList snapshotStateList3 = (i2 & 4) != 0 ? new SnapshotStateList() : snapshotStateList;
        boolean z2 = (i2 & 32) == 0;
        boolean z3 = (i2 & 64) == 0 ? z : false;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.feature.referral.model.b bVar = (in.swiggy.android.tejas.feature.referral.model.b) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (bVar != null) {
                boolean z4 = z2;
                d.p2(c0Var, bVar, list, null, null, z4, new in.swiggy.android.composer.common.generictextfield.a(h1Var, z4, snapshotStateList2, c0Var, z3, snapshotStateList3), 12);
                return;
            }
            return;
        }
        boolean z5 = z2;
        if (!(fVar instanceof in.swiggy.android.tejas.g)) {
            androidx.work.impl.model.p.j();
        } else if (z5 && in.swiggy.android.composer.feature.referral.ui.e.L(snapshotStateList2, c0Var.f62592f).isEmpty()) {
            c0Var.Q3(h1Var);
        } else {
            h1Var.getClass();
            h1Var.setValue(in.swiggy.android.composer.feature.referral.data.h.f38225a);
        }
    }

    public final in.swiggy.android.mvvm.services.k J3() {
        in.swiggy.android.mvvm.services.k kVar = this.f62594h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("iResourcesService");
        throw null;
    }

    public final t K3() {
        t tVar = this.f62595i;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.l("referralSearchData");
        throw null;
    }

    public final void M3(int i2, String str, String str2, String str3) {
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        str2.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62588a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        String strB = in.swiggy.android.searchutils.c.b(in.swiggy.android.searchutils.c.c(i2, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "flow_type", str), "search_string", str2), "search_result"), "search_success", str3);
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("search-referral-landing", "search-result", "-", "-", strB)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void N3(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62588a;
        bVar.getClass();
        bVar.f39164a = aVar;
    }

    public final void O3() {
        List list = K3().f62659a;
        int i2 = K3().b;
        int i3 = K3().f62660c;
        int i4 = K3().f62661d;
        List list2 = K3().f62662e;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        List list3 = list2;
        list3.getClass();
        this.b.b(list, i2, i3, i4, list3, true);
        String str = K3().f62663f;
        if (str == null) {
            str = "";
        }
        o oVar = this.b;
        oVar.getClass();
        oVar.f62641h = str;
        oVar.f62642i = Integer.MAX_VALUE;
    }

    public final void P3(SnapshotStateList snapshotStateList, h1 h1Var, String str) {
        ArrayList arrayList;
        snapshotStateList.getClass();
        h1Var.getClass();
        str.getClass();
        o oVar = this.b;
        List list = oVar.f62636c;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                in.swiggy.android.composer.feature.referral.data.b bVar = (in.swiggy.android.composer.feature.referral.data.b) obj;
                bVar.getClass();
                if (StringsKt.K(bVar.f38145a, str, true) || StringsKt.K(bVar.b, str, true)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                h1Var.setValue(new in.swiggy.android.composer.feature.referral.data.e(new in.swiggy.android.composer.feature.referral.data.l(J3().getString(in.swiggy.android.composer.d.oh_no_contacts), J3().getString(in.swiggy.android.composer.d.no_contacts_msg), "")));
                M3(0, K3().f62667j, str, "query_error");
                return;
            }
            List listW0 = CollectionsKt.w0(CollectionsKt.t0(arrayList, snapshotStateList), 50);
            if (listW0.isEmpty()) {
                Object value = h1Var.getValue();
                in.swiggy.android.composer.feature.referral.data.h hVar = in.swiggy.android.composer.feature.referral.data.h.f38225a;
                if (Intrinsics.e(value, hVar)) {
                    return;
                }
                h1Var.setValue(hVar);
                return;
            }
            boolean z = arrayList.size() == listW0.size();
            h1Var.setValue(in.swiggy.android.composer.feature.referral.data.d.f38179a);
            List list2 = listW0;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.android.composer.feature.referral.data.b) it.next()).b);
            }
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(this.f62589c.b(new in.swiggy.android.tejas.feature.referral.model.c(oVar.f62641h, arrayList2)), new ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$1(this, h1Var, null), 1), new ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2(this, listW0, snapshotStateList, h1Var, z, null), 3), ViewModelKt.getViewModelScope(this));
            this.f62591e = snapshotStateList;
            this.f62592f = str;
        }
    }

    public final void Q3(h1 h1Var) {
        h1Var.getClass();
        h1Var.setValue(new in.swiggy.android.composer.feature.referral.data.f(new in.swiggy.android.composer.feature.referral.data.l(J3().getString(in.swiggy.android.commonsui.ui.n.misc_error_title), J3().getString(in.swiggy.android.commonsui.ui.n.dont_worry_message), J3().getString(in.swiggy.android.commonsui.ui.n.try_again))));
        M3(0, K3().f62667j, this.f62592f, "api_error");
    }

    @Override // in.swiggy.android.referral.d
    public final void h0(in.swiggy.android.tejas.feature.referral.model.b bVar, List list, Function0 function0, Function0 function1, boolean z, Function1 function2) {
        list.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.b.h0(bVar, list, function0, function1, z, function2);
    }
}
