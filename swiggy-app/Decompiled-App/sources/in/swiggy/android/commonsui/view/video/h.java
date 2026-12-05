package in.swiggy.android.commonsui.view.video;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32997a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f32997a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f32997a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ExoPlayerVideoViewHandler.CacheDataSourceFactory.simpleCache_delegate$lambda$0((ExoPlayerVideoViewHandler.CacheDataSourceFactory) obj);
            default:
                return ExoPlayerHandler.exoPlayerCustomVideoModel_delegate$lambda$0((ExoPlayerHandler) obj);
        }
    }
}
