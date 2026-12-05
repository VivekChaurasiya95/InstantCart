package in.swiggy.android.dash.databinding;

import in.swiggy.android.dash.tracking.map.MapViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40782a;
    public in.swiggy.android.dash.tracking.f b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f40782a) {
            case 0:
                MapViewModel mapViewModel = this.b.C;
                in.swiggy.android.dash.tracking.map.h hVar = mapViewModel.f41300f;
                List listG = mapViewModel.g(hVar.b, hVar.f41327c, hVar.f41328d);
                if (listG != null) {
                    mapViewModel.c(listG, new in.swiggy.android.dash.tracking.cards.viewmodels.l(1, mapViewModel, null), new in.swiggy.android.composer.feature.voiceSearch.ui.f(4, null));
                }
                break;
            default:
                in.swiggy.android.dash.tracking.f fVar = this.b;
                fVar.A.a(null);
                in.swiggy.android.analytics.interfaces.a aVar = fVar.B;
                aVar.d(aVar.t("ExpandedMapScreen", "close", "-", 9999));
                break;
        }
        return null;
    }
}
