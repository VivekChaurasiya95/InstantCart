package in.swiggy.android.commonapp.databinding;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.EngagementStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w4 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31330a;
    public in.swiggy.android.feature.listing.reminderbanner.a b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31330a) {
            case 0:
                this.b.onClick();
                return null;
            default:
                in.swiggy.android.feature.listing.reminderbanner.a aVar = this.b;
                aVar.j4("Click_cross");
                in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar2 = aVar.v;
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar2.e();
                if (bVarE != null) {
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(aVar);
                    String strH = aVar2.h();
                    in.swiggy.android.tejas.feature.crosspollination.usecase.c cVar = aVar.F;
                    if (cVar == null) {
                        Intrinsics.l("updateEngagementUseCase");
                        throw null;
                    }
                    in.swiggy.android.utils.crosspollination.a.b(viewModelScope, strH, cVar, bVarE, EngagementStatus.Dismissed, in.swiggy.android.utils.crosspollination.a.a(aVar.a4()), null);
                }
                aVar.i4();
                return null;
        }
    }
}
