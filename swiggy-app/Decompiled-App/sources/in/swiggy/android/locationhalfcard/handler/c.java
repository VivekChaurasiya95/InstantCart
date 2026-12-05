package in.swiggy.android.locationhalfcard.handler;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import androidx.transition.h;
import com.facebook.appevents.codeless.i;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.discovery.category.p;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.navigation.p1;
import in.swiggy.android.mndutils.navigation.v0;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.koordinates.core.e;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public final boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f55504a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f55505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f55506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f55507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f55508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f55509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f55510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f55511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MediatorLiveData f55512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f55513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f55514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IFeatureFlags f55515m;
    public final in.swiggy.android.splashcommon.b n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public e u;
    public LocationHalfCardAction v;
    public final Lazy w;
    public final a x;
    public final Lazy y;
    public final Lazy z;

    public c(q qVar, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.koordinates.compass.core.b bVar, d dVar, in.swiggy.android.repositories.interfaces.a aVar, ObservableField observableField, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.overlay.handler.b bVar3, MediatorLiveData mediatorLiveData, String str, in.swiggy.android.feature.address.dormantNudges.a aVar2, f0 f0Var, IFeatureFlags iFeatureFlags, in.swiggy.android.splashcommon.b bVar4, in.swiggy.android.commoninterfaces.d dVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5) {
        qVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        aVar.getClass();
        observableField.getClass();
        bVar2.getClass();
        bVar3.getClass();
        mediatorLiveData.getClass();
        aVar2.getClass();
        f0Var.getClass();
        bVar4.getClass();
        this.f55504a = qVar;
        this.b = cVar;
        this.f55505c = sharedPreferences;
        this.f55506d = bVar;
        this.f55507e = dVar;
        this.f55508f = aVar;
        this.f55509g = observableField;
        this.f55510h = bVar2;
        this.f55511i = bVar3;
        this.f55512j = mediatorLiveData;
        this.f55513k = str;
        this.f55514l = aVar2;
        this.f55515m = iFeatureFlags;
        this.n = bVar4;
        this.r = true;
        this.w = LazyKt.lazy(new a(this, 0));
        this.x = new a(this, 1);
        this.y = LazyKt.lazy(new a(this, 2));
        Lazy lazy = LazyKt.lazy(new a(this, 3));
        this.z = lazy;
        boolean z = n.f42264a;
        p pVar = (p) lazy.getF87262a();
        this.A = n.d(f0Var, j.O(pVar != null ? pVar.getIsEnabled() : null, false), sharedPreferences, iFeatureFlags);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public final void a() {
        boolean z;
        if ((!this.p || this.q) && this.r) {
            if (!((in.swiggy.android.commons.utils.contextservice.b) this.b).J() || c() || i.f15996a) {
                this.q = true;
                return;
            }
            this.u = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f55506d).f85010f.getValue()).f84864a;
            d dVar = this.f55507e;
            in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
            in.swiggy.android.overlay.handler.b bVar = this.f55511i;
            if (iVar != null) {
                if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c) {
                    LinkedList linkedListE = ((f) this.f55508f).E();
                    linkedListE.getClass();
                    if (linkedListE.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                boolean z2 = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f;
                if ((z2 || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) || z) && !dVar.f33062f) {
                    if (!((Boolean) this.w.getF87262a()).booleanValue() || z2) {
                        e(iVar);
                    } else if (bVar.e()) {
                        OverlayType overlayType = OverlayType.LOCATION_HALF_CARD_V4;
                        bVar.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(bVar.c(overlayType), z.c(1), overlayType, (Function0) new b(this, iVar, 1), (Function0) new a(this, 5), false, (String) null, 224)), false);
                    } else {
                        d(iVar, this.x);
                    }
                }
            }
            ObservableField observableField = this.f55509g;
            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
            Nudge nudgeC = iVar2 != null ? iVar2.c() : null;
            if (iVar == null || (!(iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) && !(iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d))) {
                if (nudgeC == null) {
                    boolean z3 = this.n.f64514f;
                    in.swiggy.android.feature.address.dormantNudges.a aVar = this.f55514l;
                    if (!aVar.f47633d && !z3) {
                        aVar.f47633d = true;
                        in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                        if (iVar3 != null) {
                            bVar.getClass();
                            iVar3.A();
                        }
                    }
                } else {
                    in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                    if (iVar4 != null) {
                        bVar.getClass();
                        h.I(iVar4, nudgeC);
                    }
                }
            }
            this.q = false;
        }
    }

    public final boolean b() {
        e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f55506d).f85010f.getValue()).f84864a;
        e eVar2 = this.u;
        if (!Intrinsics.b(eVar2 != null ? Double.valueOf(eVar2.f85061a) : null, eVar.f85061a)) {
            return false;
        }
        e eVar3 = this.u;
        return Intrinsics.b(eVar3 != null ? Double.valueOf(eVar3.b) : null, eVar.b);
    }

    public final boolean c() {
        return Boolean.valueOf(this.f55505c.getBoolean("launched_from_deeplink", false)).booleanValue();
    }

    public final void d(in.swiggy.koordinates.addressDefaulting.models.i iVar, a aVar) {
        iVar.getClass();
        aVar.getClass();
        b bVar = new b(this, iVar, 2);
        i.f15996a = true;
        this.s = true;
        this.f55512j.setValue(new l(new v0(aVar, bVar, null)));
    }

    public final void e(in.swiggy.koordinates.addressDefaulting.models.i iVar) {
        boolean z = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f;
        boolean z2 = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c;
        if (((f) this.f55508f).G) {
            return;
        }
        if (((Boolean) this.w.getF87262a()).booleanValue() && !z && !z2) {
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f55506d).f85010f.getValue()).b;
            this.f55512j.setValue(new l(new p1(this.f55504a.c())));
            return;
        }
        this.t = true;
        b bVar = new b(this, iVar, 0);
        a aVar = new a(this, 4);
        in.swiggy.android.overlay.handler.b bVar2 = this.f55511i;
        if (!bVar2.e()) {
            bVar.invoke();
        } else {
            OverlayType overlayType = OverlayType.LOCATION_HALF_CARD;
            bVar2.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(bVar2.c(overlayType), z.c(1), overlayType, (Function0) new in.swiggy.android.instamart_widgets.pdp.infocard.d(bVar, 12), (Function0) new in.swiggy.android.instamart_widgets.pdp.infocard.d(aVar, 11), false, (String) null, 224)), false);
        }
    }
}
