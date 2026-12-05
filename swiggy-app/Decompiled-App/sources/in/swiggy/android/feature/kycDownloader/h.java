package in.swiggy.android.feature.kycDownloader;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49225a;
    public final /* synthetic */ KycDownloaderBottomSheetFragment b;

    public /* synthetic */ h(KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment, int i2) {
        this.f49225a = i2;
        this.b = kycDownloaderBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49225a;
        KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment = this.b;
        switch (i2) {
            case 0:
                return KycDownloaderBottomSheetFragment.u1(kycDownloaderBottomSheetFragment);
            case 1:
                return new g(kycDownloaderBottomSheetFragment.v1());
            default:
                return in.swiggy.android.commons.utils.c.u(kycDownloaderBottomSheetFragment.requireContext().getApplicationContext());
        }
    }
}
