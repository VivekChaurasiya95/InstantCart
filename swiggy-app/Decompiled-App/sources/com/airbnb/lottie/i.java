package com.airbnb.lottie;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14289a;
    public final WeakReference b;

    public i(LottieAnimationView lottieAnimationView, int i2) {
        this.f14289a = i2;
        switch (i2) {
            case 1:
                this.b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f14289a;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView != null) {
                    int i3 = lottieAnimationView.f13952d;
                    if (i3 != 0) {
                        lottieAnimationView.setImageResource(i3);
                    }
                    z zVar = lottieAnimationView.f13951c;
                    if (zVar == null) {
                        zVar = LottieAnimationView.n;
                    }
                    zVar.onResult(th);
                    break;
                }
                break;
            default:
                j jVar = (j) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(jVar);
                    break;
                }
                break;
        }
    }
}
