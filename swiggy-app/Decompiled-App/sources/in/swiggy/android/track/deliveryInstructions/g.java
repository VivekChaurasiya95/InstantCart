package in.swiggy.android.track.deliveryInstructions;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DeliveryInstructionsFragment f66298a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DeliveryInstructionsFragment f66299c;

    public g(DeliveryInstructionsFragment deliveryInstructionsFragment, kotlin.jvm.internal.f fVar, DeliveryInstructionsFragment deliveryInstructionsFragment2) {
        this.f66298a = deliveryInstructionsFragment;
        this.b = fVar;
        this.f66299c = deliveryInstructionsFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.bureau.backendconfig.di.c cVar = this.f66299c.Q;
        if (cVar != null) {
            return new ViewModelProvider(this.f66298a, new i(cVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
