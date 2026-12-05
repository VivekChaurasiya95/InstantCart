package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.model.LiteModeConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f42877a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f42878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f42879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mndutils.b f42880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f42881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f42882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f42883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f42884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42886k;

    public l1(q qVar, MediatorLiveData mediatorLiveData) {
        qVar.getClass();
        mediatorLiveData.getClass();
        this.f42877a = qVar;
        this.b = mediatorLiveData;
    }

    public final in.swiggy.android.mndutils.b a() {
        in.swiggy.android.mndutils.b bVar = this.f42880e;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("connectionQualityService");
        throw null;
    }

    public final LiteModeConfig b() {
        if (!in.swiggy.android.dish.dishviewmodels.s.H(this.f42877a)) {
            return null;
        }
        in.swiggy.android.mvvm.services.k kVar = this.f42883h;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String string = kVar.getString(in.swiggy.android.commonapp.m.dineout_lite_title);
        in.swiggy.android.mvvm.services.k kVar2 = this.f42883h;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String string2 = kVar2.getString(in.swiggy.android.commonapp.m.dineout_lite_subtitle);
        in.swiggy.android.mvvm.services.k kVar3 = this.f42883h;
        if (kVar3 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String string3 = kVar3.getString(in.swiggy.android.commonapp.m.dineout_lite_primary_button_text);
        in.swiggy.android.mvvm.services.k kVar4 = this.f42883h;
        if (kVar4 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        return new LiteModeConfig(string, string2, string3, kVar4.getString(in.swiggy.android.commonapp.m.dineout_lite_secondary_button_text), new LiteModeUseCase$getLiteModeConfig$1(0, this, l1.class, "onDineoutCrossClick", "onDineoutCrossClick()V", 0), in.swiggy.android.commonapp.g.dineout_lite_mode, new LiteModeUseCase$getLiteModeConfig$2(0, this, l1.class, "onDineoutPrimaryButtonClick", "onDineoutPrimaryButtonClick()V", 0), new LiteModeUseCase$getLiteModeConfig$3(0, this, l1.class, "onDineOutSecondaryButtonClick", "onDineOutSecondaryButtonClick()V", 0));
    }

    public final in.swiggy.android.analytics.interfaces.a c() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f42885j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void d() {
        q qVar = this.f42877a;
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) && a().b() && !this.f42886k) {
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f42879d;
            if (bVar == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            if (((in.swiggy.android.discovery.datamanager.c) bVar).q()) {
                return;
            }
            this.f42886k = true;
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = this.f42879d;
            if (bVar2 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            String str = ((in.swiggy.android.discovery.datamanager.c) bVar2).s("dineoutLiteEnabled") ? "true" : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("network_Strength", a().a().name())));
            string.getClass();
            c().a(c().f(9999, qVar.s(), "low-network-detection", string, JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("lite_eligible", str)))));
        }
    }
}
