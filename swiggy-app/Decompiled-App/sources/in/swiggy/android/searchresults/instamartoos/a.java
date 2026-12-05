package in.swiggy.android.searchresults.instamartoos;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import dagger.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart.repository.g;
import in.swiggy.android.listingkit.handlers.c;
import in.swiggy.android.mxn.grid.nativemxn.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f64058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f64059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f64060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f64061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f64062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f64063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mxn.instamart.pdp.a f64064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f64065l = new ObservableField("");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f64066m = new ArrayList();
    public ArrayList n;
    public HashMap o;
    public ArrayList p;

    public final in.swiggy.android.analytics.gtm.c R3(String str, ArrayList arrayList, HashMap map) {
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        if (arrayList != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        }
        g gVar = this.f64058e;
        if (gVar == null) {
            Intrinsics.l("searchDataRepository");
            throw null;
        }
        String str2 = gVar.a().f53999a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        in.swiggy.android.analytics.interfaces.a aVar = this.f64057d;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarL = aVar.l("store-menu-search-instamart", str, str3, "-", linkedHashMap);
        cVarL.getClass();
        return cVarL;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(i2);
        in.swiggy.android.mxn.instamart.pdp.a aVar2 = this.f64064k;
        if (aVar2 != null) {
            aVar2.j();
        }
        if (z) {
            in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
            dagger.a aVar4 = this.f64062i;
            if (aVar4 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((b) aVar4.get()).injectMembers(aVar3);
            aVar3.h(observableInt, new ObservableInt(), iArr, i2, aVar, observableInt2, z2);
            this.f64064k = aVar3;
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar5 = new in.swiggy.android.mxn.instamart.pdp.a(this.f64066m);
        dagger.a aVar6 = this.f64062i;
        if (aVar6 == null) {
            Intrinsics.l("imPdpRendererMembersInjector");
            throw null;
        }
        ((b) aVar6.get()).injectMembers(aVar5);
        in.swiggy.android.mxn.instamart.pdp.a.i(aVar5, observableInt, new ObservableInt(), iArr, i2, aVar, null, 192);
        this.f64064k = aVar5;
    }
}
