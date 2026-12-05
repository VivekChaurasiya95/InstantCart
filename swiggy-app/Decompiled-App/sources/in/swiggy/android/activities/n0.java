package in.swiggy.android.activities;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.q4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestAddressActivity f29859a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RequestAddressActivity f29860c;

    public n0(RequestAddressActivity requestAddressActivity, kotlin.jvm.internal.f fVar, RequestAddressActivity requestAddressActivity2) {
        this.f29859a = requestAddressActivity;
        this.b = fVar;
        this.f29860c = requestAddressActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q4 q4Var = this.f29860c.f29814m;
        if (q4Var != null) {
            return new ViewModelProvider(this.f29859a, new in.swiggy.android.mvvm.utils.i(q4Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
