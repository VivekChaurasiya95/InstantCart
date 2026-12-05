package in.swiggy.android.feature.address.dormantNudges;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.w;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f47637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f47639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f47640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f47641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f47642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f47643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Address f47644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f47645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.button.c f47646m;
    public final in.swiggy.android.dls.button.c n;
    public final Icon o;
    public final String p;
    public final String q;
    public final c r;
    public final c s;

    /* JADX WARN: Type inference failed for: r10v17, types: [in.swiggy.android.feature.address.dormantNudges.c] */
    /* JADX WARN: Type inference failed for: r10v18, types: [in.swiggy.android.feature.address.dormantNudges.c] */
    public d(a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar3, k kVar, in.swiggy.android.swiggylocation.base.a aVar4) {
        Address address;
        Object next;
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        aVar3.getClass();
        kVar.getClass();
        aVar4.getClass();
        this.f47637d = aVar;
        this.f47638e = aVar2;
        this.f47639f = aVar4;
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.f47640g = mutableLiveData;
        this.f47641h = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.f47642i = mutableLiveData2;
        this.f47643j = mutableLiveData2;
        q qVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        String str = qVar instanceof l ? ((l) qVar).f84868a : null;
        if (str != null) {
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).p();
            listP.getClass();
            Iterator it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), str));
            address = (Address) next;
        } else {
            address = null;
        }
        this.f47644k = address;
        this.f47645l = "cta-bg-dormant-nudge";
        this.f47646m = new in.swiggy.android.dls.button.c(ButtonType.Primary, kVar.getString(w.dormant_nudge_continue_cta), null, null, true, null, 224);
        this.n = new in.swiggy.android.dls.button.c(ButtonType.Secondary, kVar.getString(w.dormant_nudge_change_cta), null, null, true, null, 224);
        in.swiggy.android.swiggylocation.base.a aVar5 = this.f47639f;
        final int i2 = 1;
        this.o = address == null ? in.swiggy.android.swiggylocation.base.a.a(aVar5, null, 1) : in.swiggy.android.swiggylocation.base.a.b(aVar5, address, null, 2);
        String annotationString = address != null ? address.getAnnotationString() : null;
        this.p = (annotationString == null || annotationString.length() == 0) ? "" : annotationString;
        this.q = address != null ? address.J() : "";
        final int i3 = 0;
        this.r = new Function0(this) { // from class: in.swiggy.android.feature.address.dormantNudges.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        dVar.f47640g.setValue(Boolean.TRUE);
                        break;
                    default:
                        dVar.f47645l = "cta-continue-same-address-dormant";
                        dVar.f47642i.setValue(Boolean.TRUE);
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.s = new Function0(this) { // from class: in.swiggy.android.feature.address.dormantNudges.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        dVar.f47640g.setValue(Boolean.TRUE);
                        break;
                    default:
                        dVar.f47645l = "cta-continue-same-address-dormant";
                        dVar.f47642i.setValue(Boolean.TRUE);
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public final MutableLiveData R3() {
        return this.f47643j;
    }

    public final MutableLiveData S3() {
        return this.f47641h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T3() {
        String id;
        Address address = this.f47644k;
        if (address == null || (id = address.getId()) == null) {
            return;
        }
        a aVar = this.f47637d;
        aVar.getClass();
        aVar.c("dormant_address_nudge_timestamps", id);
        String str = Intrinsics.e((Boolean) this.f47641h.getValue(), Boolean.TRUE) ? "select-another-address" : this.f47645l;
        String id2 = address.getId();
        if (id2 == null) {
            id2 = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f47638e;
        aVar2.d(aVar2.t("dormant-address-nudge-hc", str, id2, 9999));
    }

    public final void U3() {
        String id;
        Address address = this.f47644k;
        if (address == null || (id = address.getId()) == null) {
            id = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f47638e;
        aVar.a(aVar.t("dormant-address-nudge-hc", "dormant-address-nudge", id, 9999));
    }
}
