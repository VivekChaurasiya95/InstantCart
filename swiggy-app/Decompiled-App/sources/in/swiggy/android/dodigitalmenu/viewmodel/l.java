package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.mvvm.aarch.a {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mndutils.m f46436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.plugin.dinersCart.i f46437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.lda.d f46438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f46439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f46440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f46441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f46442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RestaurantMenuConfig f46443k;

    public l(in.swiggy.android.mndutils.m mVar, in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar, in.swiggy.android.dodigitalmenu.lda.d dVar) {
        iVar.getClass();
        this.f46436d = mVar;
        this.f46437e = iVar;
        this.f46438f = dVar;
        this.f46440h = new ObservableBoolean(true);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f46441i = mutableLiveData;
        this.f46442j = mutableLiveData;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.c(), null, new DoDigitalMenuActivityViewModel$observeLegalDrinkingAgeConsentDecisions$1(this, null), 2);
    }

    public static final void R3(l lVar, String str, RestaurantMenuConfig restaurantMenuConfig) {
        String strName;
        DigitalMenuVersion digitalMenuVersion;
        in.swiggy.android.analytics.newrelic.b bVar = lVar.f46439g;
        if (bVar == null) {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str);
        if (restaurantMenuConfig == null || (digitalMenuVersion = restaurantMenuConfig.f65271a) == null || (strName = digitalMenuVersion.name()) == null) {
            strName = "";
        }
        bVar.a("dm_menu_version_open", kotlin.collections.p0.i(pair, new Pair("menu_version", strName)));
    }

    public final MutableLiveData S3() {
        return this.f46442j;
    }

    public final in.swiggy.android.dodigitalmenu.lda.d T3() {
        return this.f46438f;
    }

    public final RestaurantMenuConfig U3() {
        return this.f46443k;
    }

    public final void V3(String str) {
        str.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.c(), null, new DoDigitalMenuActivityViewModel$loadMenuConfig$1(this, str, null), 2);
    }

    public final void W3(String str, String str2) {
        str.getClass();
        str2.getClass();
        in.swiggy.android.dodigitalmenu.lda.d dVar = this.f46438f;
        dVar.getClass();
        str.getClass();
        str2.getClass();
        dVar.u = str;
        dVar.v = str2;
    }
}
