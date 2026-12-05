package com.airbnb.lottie;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 {
    public final LottieAnimationView b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14302a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14303c = true;

    public j0(LottieAnimationView lottieAnimationView) {
        this.b = lottieAnimationView;
    }

    public final void a(String str, String str2) {
        this.f14302a.put(str, str2);
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
    }
}
