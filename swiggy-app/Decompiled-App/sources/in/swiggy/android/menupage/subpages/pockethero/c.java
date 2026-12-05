package in.swiggy.android.menupage.subpages.pockethero;

import androidx.lifecycle.ViewModel;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PocketHeroMenuHeaderPopUp f56654a;
    public String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f56655c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.b f56656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f56657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f56658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f56659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f56660h;

    public final in.swiggy.android.commons.utils.contextservice.c J3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f56657e;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final void K3(String str) {
        try {
            if (this.f56660h) {
                return;
            }
            in.swiggy.android.analytics.interfaces.a aVar = this.f56659g;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(0, "menu", "click_benefit_popup", this.b, in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair("category", "POCKETHERO"), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.b), new Pair("auto_show", this.f56655c))));
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f56659g;
            if (aVar2 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            aVar2.d(cVarF);
            this.f56660h = true;
        } catch (Exception e2) {
            w.l("PocketHeroOfferPopUpFragment", e2);
        }
    }
}
