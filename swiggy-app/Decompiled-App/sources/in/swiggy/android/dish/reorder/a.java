package in.swiggy.android.dish.reorder;

import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dish.model.d f43794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f43795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f43796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f43797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f43798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h1 f43799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f43801k;

    public a(in.swiggy.android.dish.model.d dVar) {
        ArrayList arrayList = new ArrayList();
        this.f43794d = dVar;
        this.f43795e = arrayList;
        this.f43801k = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 14));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f43800j) {
            return;
        }
        h1 h1Var = this.f43799i;
        if (h1Var == null) {
            Intrinsics.l("metaRestaurantData");
            throw null;
        }
        Restaurant restaurantA = h1Var.a();
        String str = restaurantA != null ? restaurantA.mId : null;
        in.swiggy.android.analytics.interfaces.a aVar = this.f43798h;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        if (str == null) {
            str = "-";
        }
        in.swiggy.android.analytics.gtm.c cVarG = aVar.g("menu", "impression-reorder-footer", str, "-");
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f43798h;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar2.a(cVarG);
        this.f43800j = true;
    }
}
