package in.swiggy.address.formV2;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddressFormActivityV2 f27856a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AddressFormActivityV2 f27857c;

    public i(AddressFormActivityV2 addressFormActivityV2, kotlin.jvm.internal.f fVar, AddressFormActivityV2 addressFormActivityV3) {
        this.f27856a = addressFormActivityV2;
        this.b = fVar;
        this.f27857c = addressFormActivityV3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.dagger.k kVar = this.f27857c.f27803m;
        if (kVar != null) {
            return new ViewModelProvider(this.f27856a, new in.swiggy.android.mvvm.utils.i(kVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
