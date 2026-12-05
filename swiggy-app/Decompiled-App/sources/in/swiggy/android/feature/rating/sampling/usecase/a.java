package in.swiggy.android.feature.rating.sampling.usecase;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.clusterwidget.datamodel.g;
import in.swiggy.android.clusterwidget.k;
import in.swiggy.android.discovery.pageviewmodels.d;
import in.swiggy.android.discovery.pageviewmodels.x;
import in.swiggy.android.discovery.usecases.a2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f49944h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f49945a;
    public final ObservableArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f49946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f49947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f49948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f49949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f49950g;

    public a(dagger.a aVar, ObservableArrayList observableArrayList, d0 d0Var, x xVar, d dVar, d dVar2, d dVar3) {
        observableArrayList.getClass();
        d0Var.getClass();
        this.f49945a = aVar;
        this.b = observableArrayList;
        this.f49946c = d0Var;
        this.f49947d = xVar;
        this.f49948e = dVar;
        this.f49949f = dVar2;
        this.f49950g = dVar3;
    }

    public final void a() {
        Object next;
        String strA1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.b) {
            if (obj instanceof k) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((k) next).a1() == null);
        k kVar = (k) next;
        if (kVar == null || (strA1 = kVar.a1()) == null) {
            return;
        }
        kVar.N.f(new g("Getting you the latest samples", "", new in.swiggy.android.blpathways.d(24)));
        kVar.L.f(true);
        kVar.M.f(false);
        ((a2) this.f49945a.get()).b(this.f49946c, strA1, new in.swiggy.android.dls.span.d(9, this, kVar));
    }
}
