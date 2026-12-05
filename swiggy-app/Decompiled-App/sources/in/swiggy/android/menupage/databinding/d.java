package in.swiggy.android.menupage.databinding;

import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56215a;
    public in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f56215a) {
            case 0:
                in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c cVar = this.b;
                Banner bannerS3 = cVar.S3();
                cVar.T3(bannerS3 != null ? bannerS3.getPrimaryCta() : null, "primary");
                break;
            default:
                in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c cVar2 = this.b;
                Banner bannerS4 = cVar2.S3();
                cVar2.T3(bannerS4 != null ? bannerS4.getSecondaryCta() : null, "secondary");
                break;
        }
        return null;
    }
}
