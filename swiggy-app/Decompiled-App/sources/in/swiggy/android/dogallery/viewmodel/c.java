package in.swiggy.android.dogallery.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.tejas.commons.error.s;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dobookinglist.usecases.a f47146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f47147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.doutils.viewmodels.a f47148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f47149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d0 f47150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.b f47151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.discovery.services.d f47152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f47153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.doutils.factories.a f47154l;
    public u1 v;
    public boolean w;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f47155m = new ObservableField("");
    public final ObservableField n = new ObservableField("");
    public final ObservableBoolean o = new ObservableBoolean(false);
    public final in.swiggy.android.doutils.viewmodels.b p = new in.swiggy.android.doutils.viewmodels.b();
    public final ObservableBoolean q = new ObservableBoolean(false);
    public final ObservableBoolean r = new ObservableBoolean(false);
    public String s = "";
    public String t = "";
    public String u = "";
    public final MutableLiveData x = new MutableLiveData();
    public final MutableLiveData y = new MutableLiveData();
    public final ObservableBoolean z = new ObservableBoolean(false);

    public c(in.swiggy.android.dobookinglist.usecases.a aVar) {
        this.f47146d = aVar;
    }

    public final BusinessLine R3() {
        return x.q(this.u, "events", true) ? BusinessLine.Events : BusinessLine.Dineout;
    }

    public final LinkedHashMap S3() {
        return p0.i(new Pair("screen_name", "DO-Gallery"), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.s), new Pair("eventId", this.t), new Pair("subPage", this.u));
    }

    public final void T3() {
        this.r.f(false);
        this.q.f(true);
        u1 u1Var = this.v;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.v = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(f.c()), null, new DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1(null, this), 2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    public final void U3(s sVar, String str, LinkedHashMap linkedHashMap) {
        in.swiggy.android.logging.error.a aVar = new in.swiggy.android.logging.error.a("DO-Gallery", "mReferrer", null);
        int i2 = 1;
        boolean z = R3() != BusinessLine.Events;
        if (z) {
            BusinessLine businessLineR3 = R3();
            d0 d0Var = this.f47150h;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (in.swiggy.android.menu.header.s.w(d0Var.e(businessLineR3, null, "DO-Gallery"))) {
                in.swiggy.android.doutils.viewmodels.a aVar2 = this.f47148f;
                if (aVar2 == null) {
                    Intrinsics.l("dineoutErrorViewModel");
                    throw null;
                }
                aVar2.s.f(-1);
            }
            in.swiggy.android.doutils.viewmodels.a aVar3 = this.f47148f;
            if (aVar3 == null) {
                Intrinsics.l("dineoutErrorViewModel");
                throw null;
            }
            aVar3.f47371f = new b(this, i2);
        } else {
            in.swiggy.android.doutils.factories.a aVar4 = this.f47154l;
            if (aVar4 != null) {
                aVar4.b(sVar, aVar);
            }
        }
        in.swiggy.android.doutils.viewmodels.b bVar = this.p;
        if (z) {
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f47147e;
            if (cVar == null) {
                Intrinsics.l("mContextService");
                throw null;
            }
            if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
                bVar.R3();
            } else {
                d0 d0Var2 = this.f47150h;
                if (d0Var2 == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                bVar.T3(d0Var2.i(), new b(this, 2));
            }
        } else {
            bVar.R3();
        }
        this.o.f(true);
        this.r.f(false);
        in.swiggy.android.analytics.newrelic.b bVar2 = this.f47149g;
        if (bVar2 != null) {
            bVar2.a(str, linkedHashMap);
        } else {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.f47148f;
        if (aVar == null) {
            Intrinsics.l("dineoutErrorViewModel");
            throw null;
        }
        in.swiggy.android.doutils.factories.a aVar2 = new in.swiggy.android.doutils.factories.a(aVar, new b(this, 0), "DO-Gallery");
        this.f47154l = aVar2;
        dagger.b bVar = this.f47151i;
        if (bVar == null) {
            Intrinsics.l("dineoutScenesErrorViewModelFactoryMembersInjector");
            throw null;
        }
        bVar.injectMembers(aVar2);
        if (R3() == BusinessLine.Events) {
            this.z.f(true);
        }
        in.swiggy.android.perfmetrics.b bVar2 = h.f62120a;
        h.b(new g("-", "DO-Gallery"));
        T3();
    }
}
