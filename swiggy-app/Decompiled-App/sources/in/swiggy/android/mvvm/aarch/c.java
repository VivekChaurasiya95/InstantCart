package in.swiggy.android.mvvm.aarch;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MvvmBottomSheetDialogFragment f57512a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MvvmBottomSheetDialogFragment f57513c;

    public c(MvvmBottomSheetDialogFragment mvvmBottomSheetDialogFragment, kotlin.jvm.internal.f fVar, MvvmBottomSheetDialogFragment mvvmBottomSheetDialogFragment2) {
        this.f57512a = mvvmBottomSheetDialogFragment;
        this.b = fVar;
        this.f57513c = mvvmBottomSheetDialogFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f57513c.A1;
        if (aVar != null) {
            return new ViewModelProvider(this.f57512a, new i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
