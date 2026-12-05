package in.swiggy.android.dash.tracking.map;

import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.discovery.services.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41322a;
    public final /* synthetic */ MapViewModel b;

    public /* synthetic */ c(MapViewModel mapViewModel, int i2) {
        this.f41322a = i2;
        this.b = mapViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f41322a;
        MapViewModel mapViewModel = this.b;
        switch (i2) {
            case 0:
                h hVar = mapViewModel.f41300f;
                List listG = mapViewModel.g(hVar.b, hVar.f41327c, hVar.f41328d);
                if (listG != null) {
                    mapViewModel.c(listG, new l(1, mapViewModel, null), new in.swiggy.android.composer.feature.voiceSearch.ui.f(4, null));
                }
                break;
            default:
                h hVar2 = mapViewModel.f41300f;
                com.google.android.gms.maps.model.e eVar = hVar2.f41332h;
                if (eVar != null) {
                    b0.p(eVar, hVar2.f41327c, 4);
                }
                break;
        }
        return Unit.f87273a;
    }
}
