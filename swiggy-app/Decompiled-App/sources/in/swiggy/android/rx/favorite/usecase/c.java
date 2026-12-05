package in.swiggy.android.rx.favorite.usecase;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.reorder.p;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.oldapi.network.requests.o;
import in.swiggy.android.widget.restaurant.commons.services.i;
import io.reactivex.android.schedulers.e;
import io.reactivex.j;
import io.reactivex.s;
import io.reactivex.schedulers.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f62959a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f62960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f62961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f62962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f62963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f62964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r1 f62965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f62966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f62967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f62968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f62969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f62970m;

    public c(ObservableBoolean observableBoolean, String str, i iVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, io.reactivex.internal.disposables.a aVar3, r1 r1Var, p pVar, Function0 function0, String str2, int i2) {
        pVar = (i2 & 256) != 0 ? null : pVar;
        str2 = (i2 & 1024) != 0 ? null : str2;
        observableBoolean.getClass();
        str.getClass();
        iVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.f62959a = observableBoolean;
        this.b = str;
        this.f62960c = iVar;
        this.f62961d = aVar;
        this.f62962e = aVar2;
        this.f62963f = kVar;
        this.f62964g = aVar3;
        this.f62965h = r1Var;
        this.f62966i = pVar;
        this.f62967j = function0;
        this.f62968k = str2;
        this.f62969l = io.reactivex.android.schedulers.b.a();
        s sVar = f.f86927c;
        sVar.getClass();
        this.f62970m = sVar;
    }

    public final void a() {
        i iVar = this.f62960c;
        io.reactivex.subjects.b bVar = iVar.f77250j;
        s sVar = this.f62970m;
        j jVarSubscribeOn = bVar.subscribeOn(sVar);
        e eVar = this.f62969l;
        io.reactivex.disposables.b bVarSubscribe = jVarSubscribeOn.observeOn(eVar).subscribe(new in.swiggy.android.payment.services.eligibility.a(new b(this, 0), 24), new in.swiggy.android.payment.services.eligibility.a(new in.swiggy.android.referral.c(2), 25));
        io.reactivex.internal.disposables.a aVar = this.f62964g;
        aVar.b(bVarSubscribe);
        aVar.b(iVar.f77246f.subscribeOn(sVar).observeOn(eVar).subscribe(new in.swiggy.android.payment.services.eligibility.a(new b(this, 1), 26), new in.swiggy.android.payment.services.eligibility.a(new in.swiggy.android.referral.c(3), 27)));
        boolean z = this.f62959a.b;
        this.f62965h.o(this.f62968k, z);
    }

    public final void b() {
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f62961d).T();
        i iVar = this.f62960c;
        String str = this.b;
        ObservableBoolean observableBoolean = this.f62959a;
        if (!zT) {
            iVar.getClass();
            str.getClass();
            iVar.f77252l = str;
            observableBoolean.b();
            k.v(this.f62963f, "login", null, null, 6);
            return;
        }
        observableBoolean.f(!observableBoolean.b);
        p pVar = this.f62966i;
        if (pVar != null) {
            pVar.b(str, observableBoolean.b);
        }
        this.f62965h.o(null, observableBoolean.b);
        this.f62962e.d((in.swiggy.android.analytics.gtm.c) this.f62967j.invoke());
        o oVar = new o(observableBoolean.b, str);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    public final void c(in.swiggy.android.apputils.models.d dVar) {
        dVar.getClass();
        String str = dVar.f30364a;
        String str2 = this.b;
        if (Intrinsics.e(str, str2)) {
            boolean z = dVar.b;
            ObservableBoolean observableBoolean = this.f62959a;
            boolean z2 = observableBoolean.b;
            if (z != z2) {
                observableBoolean.f(!z2);
                p pVar = this.f62966i;
                if (pVar != null) {
                    pVar.b(str2, observableBoolean.b);
                }
                this.f62965h.o(null, observableBoolean.b);
            }
        }
    }
}
