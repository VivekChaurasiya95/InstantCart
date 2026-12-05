package in.swiggy.android.activities;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddressActivityV5 f29837a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AddressActivityV5 f29838c;

    public e(AddressActivityV5 addressActivityV5, kotlin.jvm.internal.f fVar, AddressActivityV5 addressActivityV6) {
        this.f29837a = addressActivityV5;
        this.b = fVar;
        this.f29838c = addressActivityV6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.bureau.backendconfig.di.c cVar = this.f29838c.f29748l;
        if (cVar != null) {
            return new ViewModelProvider(this.f29837a, new in.swiggy.android.mvvm.utils.i(cVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
