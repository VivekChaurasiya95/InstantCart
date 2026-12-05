package in.swiggy.android.commonsui.view.video;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32992a;
    public final /* synthetic */ ExoPlayerVideoViewHandler b;

    public /* synthetic */ c(ExoPlayerVideoViewHandler exoPlayerVideoViewHandler, int i2) {
        this.f32992a = i2;
        this.b = exoPlayerVideoViewHandler;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f32992a;
        ExoPlayerVideoViewHandler exoPlayerVideoViewHandler = this.b;
        switch (i2) {
            case 0:
                return ExoPlayerVideoViewHandler.showAndHidePlayControlOverlayLayout$lambda$0(exoPlayerVideoViewHandler);
            default:
                return ExoPlayerVideoViewHandler.hidePlayControlOverlayLayout$lambda$0(exoPlayerVideoViewHandler);
        }
    }
}
