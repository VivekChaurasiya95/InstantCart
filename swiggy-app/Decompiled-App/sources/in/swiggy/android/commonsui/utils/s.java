package in.swiggy.android.commonsui.utils;

import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements com.airbnb.lottie.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32668a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32669c;

    public /* synthetic */ s(long j2, Object obj, int i2) {
        this.f32668a = i2;
        this.b = j2;
        this.f32669c = obj;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f32668a;
        Object obj2 = this.f32669c;
        long j2 = this.b;
        switch (i2) {
            case 0:
                long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                ((kotlin.jvm.functions.c) obj2).invoke(Boolean.TRUE, Long.valueOf(jCurrentTimeMillis), (com.airbnb.lottie.j) obj);
                break;
            default:
                in.swiggy.dls.componentkit.util.b bVar = (in.swiggy.dls.componentkit.util.b) obj2;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                if (jVar != null) {
                    long j3 = bVar.f82235d;
                    LottieAnimationView lottieAnimationView = bVar.f82233a;
                    if (j2 != j3) {
                        jVar = null;
                    }
                    if (jVar != null) {
                        lottieAnimationView.setComposition(jVar);
                        lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
                break;
        }
    }
}
