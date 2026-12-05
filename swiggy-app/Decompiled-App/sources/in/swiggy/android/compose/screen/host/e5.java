package in.swiggy.android.compose.screen.host;

import com.google.android.gms.maps.model.LatLng;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.widget.list.paging.WidgetListLoadSource;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f34843a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f34844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.reverseGeocode.a f34845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f34846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f34847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f34848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34851j;

    public e5(kotlinx.coroutines.d0 d0Var, boolean z, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.swiggylocation.base.a aVar2, in.swiggy.android.swiggylocation.reverseGeocode.a aVar3, in.swiggy.android.mvvm.services.k kVar) {
        d0Var.getClass();
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        kVar.getClass();
        this.f34843a = bVar;
        this.b = aVar;
        this.f34844c = aVar2;
        this.f34845d = aVar3;
        this.f34846e = kVar;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new f5(z, z ? kVar.getString(in.swiggy.android.compose.landing.collection.c.landing_collection_locating) : "", "", "", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_filled_20dp)));
        this.f34847f = q0VarA;
        this.f34848g = kotlinx.coroutines.flow.i.d(q0VarA);
        if (z) {
            kotlinx.coroutines.n.w(d0Var, null, null, new LandingCollectionAddressHeaderCoordinator$1(this, d0Var, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object a(e5 e5Var, kotlinx.coroutines.d0 d0Var, ContinuationImpl continuationImpl) {
        LandingCollectionAddressHeaderCoordinator$updateAddressContent$1 landingCollectionAddressHeaderCoordinator$updateAddressContent$1;
        Address address;
        in.swiggy.android.dls.icon.compose.b bVar;
        String str;
        String str2;
        Object next;
        Object failure;
        in.swiggy.android.swiggylocation.base.a aVar = e5Var.f34844c;
        in.swiggy.android.repositories.interfaces.a aVar2 = e5Var.b;
        in.swiggy.koordinates.compass.core.b bVar2 = e5Var.f34843a;
        if (continuationImpl instanceof LandingCollectionAddressHeaderCoordinator$updateAddressContent$1) {
            landingCollectionAddressHeaderCoordinator$updateAddressContent$1 = (LandingCollectionAddressHeaderCoordinator$updateAddressContent$1) continuationImpl;
            int i2 = landingCollectionAddressHeaderCoordinator$updateAddressContent$1.f33972d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingCollectionAddressHeaderCoordinator$updateAddressContent$1.f33972d = i2 - Integer.MIN_VALUE;
            } else {
                landingCollectionAddressHeaderCoordinator$updateAddressContent$1 = new LandingCollectionAddressHeaderCoordinator$updateAddressContent$1(e5Var, continuationImpl);
            }
        } else {
            landingCollectionAddressHeaderCoordinator$updateAddressContent$1 = new LandingCollectionAddressHeaderCoordinator$updateAddressContent$1(e5Var, continuationImpl);
        }
        Object objF = landingCollectionAddressHeaderCoordinator$updateAddressContent$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingCollectionAddressHeaderCoordinator$updateAddressContent$1.f33972d;
        if (i3 == 0) {
            kotlin.l.b(objF);
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar2;
            List listP = fVar.p();
            listP.getClass();
            in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar2, listP, aVar);
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).b;
            in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
            if (lVar == null || (str2 = lVar.f84868a) == null) {
                address = null;
            } else {
                List listP2 = fVar.p();
                listP2.getClass();
                Iterator it = listP2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((Address) next).getId(), str2));
                address = (Address) next;
            }
            in.swiggy.android.dls.icon.compose.b bVarF = address != null ? ((in.swiggy.address.utils.c) aVar).f(address, AddressIconSize.size20, false) : new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_filled_20dp);
            String str3 = aVarM != null ? aVarM.f64732a : null;
            if (str3 != null && !StringsKt.T(str3)) {
                String str4 = aVarM != null ? aVarM.f64732a : null;
                if (str4 == null) {
                    str4 = "";
                }
                str = aVarM != null ? aVarM.f64733c : null;
                e5Var.c(str4, str != null ? str : "", bVarF);
                return Unit.f87273a;
            }
            try {
                kotlin.k kVar = Result.b;
                try {
                    in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a;
                    in.swiggy.android.swiggylocation.reverseGeocode.a aVar3 = e5Var.f34845d;
                    LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
                    landingCollectionAddressHeaderCoordinator$updateAddressContent$1.f33970a = bVarF;
                    landingCollectionAddressHeaderCoordinator$updateAddressContent$1.f33972d = 1;
                    objF = aVar3.f(latLng, d0Var, landingCollectionAddressHeaderCoordinator$updateAddressContent$1);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    bVar = bVarF;
                } catch (Throwable th) {
                    th = th;
                    bVar = bVarF;
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar = landingCollectionAddressHeaderCoordinator$updateAddressContent$1.f33970a;
            try {
                kotlin.l.b(objF);
            } catch (Throwable th3) {
                th = th3;
                kotlin.k kVar3 = Result.b;
                failure = new Result.Failure(th);
            }
        }
        failure = (in.swiggy.koordinates.core.c) objF;
        kotlin.k kVar4 = Result.b;
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        in.swiggy.koordinates.core.c cVar = (in.swiggy.koordinates.core.c) failure;
        String str5 = cVar != null ? cVar.f85048c : null;
        if (str5 == null) {
            str5 = "";
        }
        str = cVar != null ? cVar.f85049d : null;
        e5Var.c(str5, str != null ? str : "", bVar);
        return Unit.f87273a;
    }

    public final void b(WidgetListLoadSource widgetListLoadSource) {
        kotlinx.coroutines.flow.q0 q0Var;
        Object value;
        widgetListLoadSource.getClass();
        if (widgetListLoadSource != WidgetListLoadSource.LoadMore && this.f34850i && this.f34851j) {
            this.f34850i = false;
            this.f34851j = false;
            do {
                q0Var = this.f34847f;
                value = q0Var.getValue();
            } while (!q0Var.j(value, f5.a((f5) value, true, null, null, null, null, 30)));
        }
    }

    public final void c(String str, String str2, in.swiggy.android.dls.icon.compose.b bVar) {
        if (StringsKt.T(str)) {
            str = null;
        }
        in.swiggy.android.mvvm.services.k kVar = this.f34846e;
        if (str == null) {
            str = kVar.getString(in.swiggy.android.compose.landing.collection.c.landing_collection_locating);
        }
        String str3 = str;
        StringBuilder sb = new StringBuilder();
        sb.append(kVar.getString(in.swiggy.android.compose.landing.collection.c.landing_collection_selected_address));
        sb.append(SafeJsonPrimitive.NULL_CHAR);
        sb.append(str3);
        String str4 = StringsKt.T(str2) ? null : str2;
        if (str4 != null) {
            sb.append(", ");
            sb.append(str4);
        }
        String string = sb.toString();
        while (true) {
            kotlinx.coroutines.flow.q0 q0Var = this.f34847f;
            Object value = q0Var.getValue();
            String str5 = str2;
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
            if (q0Var.j(value, f5.a((f5) value, false, str3, str5, string, bVar2, 1))) {
                return;
            }
            str2 = str5;
            bVar = bVar2;
        }
    }
}
