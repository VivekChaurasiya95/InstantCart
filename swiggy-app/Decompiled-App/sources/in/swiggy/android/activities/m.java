package in.swiggy.android.activities;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.a2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ForceUpdateActivity f29855a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ForceUpdateActivity f29856c;

    public m(ForceUpdateActivity forceUpdateActivity, kotlin.jvm.internal.f fVar, ForceUpdateActivity forceUpdateActivity2) {
        this.f29855a = forceUpdateActivity;
        this.b = fVar;
        this.f29856c = forceUpdateActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a2 a2Var = this.f29856c.p;
        if (a2Var != null) {
            return new ViewModelProvider(this.f29855a, new in.swiggy.android.mvvm.utils.i(a2Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
