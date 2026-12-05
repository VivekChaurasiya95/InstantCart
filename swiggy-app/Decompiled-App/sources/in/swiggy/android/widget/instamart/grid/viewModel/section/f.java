package in.swiggy.android.widget.instamart.grid.viewModel.section;

import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig$Surface;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyTelemetry$Surface;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73666a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f73666a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f73666a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                return com.bumptech.glide.d.n0(v.r(gVar.f73677l.b.f74126d).a(VideoAutoplayPolicyFeatureConfig$Surface.IM_HOME_INLINE_REELS));
            case 1:
                in.swiggy.android.analytics.interfaces.a aVar = gVar.f73677l.b.p;
                if (aVar != null) {
                    return new in.swiggy.android.widget.commons.mediapolicy.i(aVar, VideoAutoplayPolicyTelemetry$Surface.IM_HOME_INLINE_REELS);
                }
                return null;
            default:
                return Boolean.valueOf(gVar.a().f61921a);
        }
    }
}
