package in.swiggy.android.dorestaurantdetail.viewmodels;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47266a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f47266a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47266a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.dls.a(String.valueOf(cVar.a2.b), String.valueOf(cVar.b2.b));
            case 1:
                return String.valueOf(cVar.a2.b);
            case 2:
                ObservableBoolean observableBoolean = cVar.X1;
                String str = cVar.c0;
                in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2 = cVar.Q;
                if (cVar2 == null) {
                    Intrinsics.l("dineoutFavouriteService");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.a aVarG4 = cVar.g4();
                in.swiggy.android.analytics.interfaces.a aVarE4 = cVar.e4();
                k kVar = cVar.R;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                io.reactivex.internal.disposables.a aVar = cVar.T;
                if (aVar != null) {
                    return new d(observableBoolean, str, cVar2, aVarG4, aVarE4, kVar, aVar, new r1(cVar.a2, cVar.b2, cVar.V3()));
                }
                Intrinsics.l("disposableContainer");
                throw null;
            default:
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) cVar.A1.b;
                if (aVar2 != null) {
                    return aVar2.w;
                }
                return null;
        }
    }
}
