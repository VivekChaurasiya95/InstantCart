package in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery;

import in.swiggy.android.listingkit.interfaces.k;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a f59856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f59858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59860h;

    public a(in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, String str, boolean z) {
        aVar2.getClass();
        kVar.getClass();
        str.getClass();
        this.f59856d = aVar;
        this.f59857e = aVar2;
        this.f59858f = kVar;
        this.f59859g = str;
        this.f59860h = z;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        HashMap mapP = androidx.compose.ui.unit.a.p("bl", "IM");
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a aVar = this.f59856d;
        Map<String, String> extraData = aVar.f59865d.getExtraData();
        if (extraData != null) {
            mapP.putAll(extraData);
        }
        String context = aVar.f59865d.getContext();
        if (context == null) {
            context = "";
        }
        this.f59857e.a(this.f59857e.s(this.f59859g, "obd-comms-impression", "-", 9999, context, mapP));
    }
}
