package in.swiggy.android.mvvm.aarch;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MvvmFragment f57516a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MvvmFragment f57517c;

    public e(MvvmFragment mvvmFragment, kotlin.jvm.internal.f fVar, MvvmFragment mvvmFragment2) {
        this.f57516a = mvvmFragment;
        this.b = fVar;
        this.f57517c = mvvmFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f57517c.Q;
        if (aVar != null) {
            return new ViewModelProvider(this.f57516a, new i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
