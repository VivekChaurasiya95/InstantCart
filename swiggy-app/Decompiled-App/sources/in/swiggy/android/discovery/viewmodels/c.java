package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.filters_kit.FilterUiType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43248a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f43248a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.searchresults.shimmer.a aVar;
        String value;
        int i2 = this.f43248a;
        boolean z = false;
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.a aVar2 = eVar.y2;
                if (aVar2 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar2);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 1:
                if (eVar.o2 != BusinessLine.Instamart || eVar.p2 == FilterUiType.New) {
                    return eVar.L2 ? new ObservableInt(eVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_8dp)) : new ObservableInt(eVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                }
                return new ObservableInt(eVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case 2:
                in.swiggy.android.smart_filters.j jVar = eVar.o;
                if (jVar != null && (aVar = jVar.q) != null) {
                    aVar.invoke();
                }
                eVar.p2();
                eVar.q2();
                return Unit.f87273a;
            case 3:
                IFeatureFlags iFeatureFlagsR0 = eVar.R0();
                String value2 = iFeatureFlagsR0.getValue("filters_and_badges_enhancements");
                if (value2 != null && com.facebook.appevents.j.O(value2, false) && (value = iFeatureFlagsR0.getValue("android_filters_and_badges_enhancements_enabled")) != null && com.facebook.appevents.j.O(value, false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                eVar.D = null;
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = eVar.l2;
                if (bVar != null) {
                    eVar.R = 0;
                    in.swiggy.android.listingkit.handlers.a aVar3 = eVar.r2;
                    if (aVar3 != null) {
                        aVar3.Q0(bVar);
                    }
                }
                return Unit.f87273a;
        }
    }
}
