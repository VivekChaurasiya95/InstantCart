package in.swiggy.android.feature.kycDownloader;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KycDownloaderBottomSheetFragment f49227a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ KycDownloaderBottomSheetFragment f49228c;

    public j(KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment, kotlin.jvm.internal.f fVar, KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment2) {
        this.f49227a = kycDownloaderBottomSheetFragment;
        this.b = fVar;
        this.f49228c = kycDownloaderBottomSheetFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f49228c.O;
        if (aVar != null) {
            return new ViewModelProvider(this.f49227a, new in.swiggy.android.mvvm.utils.i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
