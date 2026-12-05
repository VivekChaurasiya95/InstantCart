package in.swiggy.android.feature.vegmode;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VegPopupSelectionFragment f50630a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VegPopupSelectionFragment f50631c;

    public v(VegPopupSelectionFragment vegPopupSelectionFragment, kotlin.jvm.internal.f fVar, VegPopupSelectionFragment vegPopupSelectionFragment2) {
        this.f50630a = vegPopupSelectionFragment;
        this.b = fVar;
        this.f50631c = vegPopupSelectionFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f50631c.P;
        if (aVar != null) {
            return new ViewModelProvider(this.f50630a, new in.swiggy.android.mvvm.utils.i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
