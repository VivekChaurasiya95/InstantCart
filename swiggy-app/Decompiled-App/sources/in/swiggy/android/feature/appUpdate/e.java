package in.swiggy.android.feature.appUpdate;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppUpdateFragment f47737a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppUpdateFragment f47738c;

    public e(AppUpdateFragment appUpdateFragment, kotlin.jvm.internal.f fVar, AppUpdateFragment appUpdateFragment2) {
        this.f47737a = appUpdateFragment;
        this.b = fVar;
        this.f47738c = appUpdateFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dagger.internal.e eVar = this.f47738c.O;
        if (eVar != null) {
            return new ViewModelProvider(this.f47737a, new i(eVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
