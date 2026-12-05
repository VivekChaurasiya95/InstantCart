package in.swiggy.android.widget_item_dinersone_restaurant_kit;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.listingkit.interfaces.k;
import io.reactivex.j;
import io.reactivex.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f79358a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c f79359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f79360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f79361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f79362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r1 f79363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f79364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.android.schedulers.e f79365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f79366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f79367k;

    public d(ObservableBoolean observableBoolean, String str, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, io.reactivex.internal.disposables.a aVar3, r1 r1Var) {
        observableBoolean.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.f79358a = observableBoolean;
        this.b = str;
        this.f79359c = cVar;
        this.f79360d = aVar;
        this.f79361e = kVar;
        this.f79362f = aVar3;
        this.f79363g = r1Var;
        this.f79364h = d.class.getName();
        this.f79365i = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.f79366j = sVar;
        this.f79367k = 2;
    }

    public final void a() {
        in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar = this.f79359c;
        io.reactivex.subjects.b bVar = cVar.f58723f;
        s sVar = this.f79366j;
        j jVarSubscribeOn = bVar.subscribeOn(sVar);
        io.reactivex.android.schedulers.e eVar = this.f79365i;
        j jVarObserveOn = jVarSubscribeOn.observeOn(eVar);
        int i2 = 0;
        in.swiggy.android.widget.rdg.compose.factory.b bVar2 = new in.swiggy.android.widget.rdg.compose.factory.b(27, new b(this, i2));
        int i3 = 1;
        io.reactivex.disposables.b bVarSubscribe = jVarObserveOn.subscribe(bVar2, new in.swiggy.android.widget.rdg.compose.factory.b(28, new b(this, i3)));
        io.reactivex.internal.disposables.a aVar = this.f79362f;
        aVar.b(bVarSubscribe);
        aVar.b(cVar.f58721d.subscribeOn(sVar).observeOn(eVar).subscribe(new in.swiggy.android.widget.rdg.compose.factory.b(29, new b(this, 2)), new c(new b(this, 3), i2)));
        j jVarOfType = in.swiggy.android.commons.rxjava.d.f31917a.ofType(in.swiggy.android.apputils.models.d.class);
        jVarOfType.getClass();
        aVar.b(jVarOfType.subscribe(new c(new b(this, 4), i3)));
        r1 r1Var = this.f79363g;
        if (r1Var != null) {
            r1Var.o(null, this.f79358a.b);
        }
    }

    public final void b() {
        String str = this.b;
        if (str != null) {
            boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f79360d).T();
            in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar = this.f79359c;
            ObservableBoolean observableBoolean = this.f79358a;
            if (zT) {
                observableBoolean.f(!observableBoolean.b);
                in.swiggy.android.tejas.commons.feature.dineout.favourite.a aVar = new in.swiggy.android.tejas.commons.feature.dineout.favourite.a(observableBoolean.b, str, this.f79367k);
                cVar.getClass();
                cVar.f58722e.invoke(aVar);
                return;
            }
            cVar.getClass();
            cVar.f58724g = str;
            observableBoolean.b();
            k.v(this.f79361e, "login", null, null, 6);
        }
    }

    public final void c(in.swiggy.android.apputils.models.d dVar) {
        dVar.getClass();
        if (Intrinsics.e(dVar.f30364a, this.b)) {
            boolean z = dVar.b;
            ObservableBoolean observableBoolean = this.f79358a;
            boolean z2 = observableBoolean.b;
            if (z != z2) {
                observableBoolean.f(!z2);
                r1 r1Var = this.f79363g;
                if (r1Var != null) {
                    r1Var.o(null, observableBoolean.b);
                }
            }
        }
    }
}
