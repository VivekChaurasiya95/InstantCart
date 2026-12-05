package in.swiggy.android.commonapp.search.compose.result.overlays;

import android.app.Application;
import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchresults.n f31609a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f31611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f31612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f31613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.databinding.b f31614g;

    public a(in.swiggy.android.searchresults.n nVar, SharedPreferences sharedPreferences, Application application, in.swiggy.android.commons.utils.contextservice.c cVar) {
        nVar.getClass();
        sharedPreferences.getClass();
        application.getClass();
        cVar.getClass();
        this.f31609a = nVar;
        this.b = new in.swiggy.android.dls.imageloading.a(new in.swiggy.android.commonapp.search.compose.result.filters.i(2), new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, application, cVar).a(BucketKey$BucketKeyValue.AGGRESSIVE, Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_up_12dp)));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(a());
        this.f31611d = q0VarA;
        this.f31612e = kotlinx.coroutines.flow.i.d(q0VarA);
        List listJ = a0.j(nVar.f64076g, nVar.f64075f, nVar.f64074e);
        this.f31613f = listJ;
        this.f31614g = new androidx.databinding.b(this, 3);
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            ((androidx.databinding.n) it.next()).z(this.f31614g);
        }
    }

    public final in.swiggy.android.compose.search.result.overlays.f a() {
        in.swiggy.android.searchresults.n nVar = this.f31609a;
        boolean z = nVar.f64076g.b;
        String str = (String) nVar.f64075f.b;
        if (str == null) {
            str = "";
        }
        String str2 = (String) nVar.f64074e.b;
        return new in.swiggy.android.compose.search.result.overlays.f(this.b, str, str2 != null ? str2 : "", z);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31610c) {
            return;
        }
        this.f31610c = true;
        Iterator it = this.f31613f.iterator();
        while (it.hasNext()) {
            ((androidx.databinding.n) it.next()).y3(this.f31614g);
        }
        q0 q0Var = this.f31611d;
        in.swiggy.android.compose.search.result.overlays.f fVar = (in.swiggy.android.compose.search.result.overlays.f) q0Var.getValue();
        String str = fVar.b;
        String str2 = fVar.f37033c;
        in.swiggy.android.dls.imageloading.a aVar = fVar.f37034d;
        str.getClass();
        str2.getClass();
        in.swiggy.android.compose.search.result.overlays.f fVar2 = new in.swiggy.android.compose.search.result.overlays.f(aVar, str, str2, false);
        q0Var.getClass();
        q0Var.l(null, fVar2);
    }

    public final void d(p pVar) {
        if (this.f31610c) {
            return;
        }
        if (pVar == null) {
            pVar = null;
        }
        if (pVar != null) {
            this.f31609a.e(pVar.f31664a);
        }
    }

    public final void e(int i2, String str) {
        str.getClass();
        if (this.f31610c) {
            return;
        }
        int iHashCode = str.hashCode();
        in.swiggy.android.searchresults.n nVar = this.f31609a;
        if (iHashCode == -1910162254) {
            if (str.equals(VoucherItemKt.DINEOUT)) {
                nVar.f64081l = i2;
            }
        } else if (iHashCode == -1287375043) {
            if (str.equals(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                nVar.f64079j = i2;
            }
        } else if (iHashCode == 2098586 && str.equals(in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
            nVar.f64080k = i2;
        }
    }
}
