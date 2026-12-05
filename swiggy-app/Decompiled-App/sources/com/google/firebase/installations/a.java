package com.google.firebase.installations;

import android.view.ViewGroup;
import android.view.Window;
import com.facebook.internal.x;
import com.google.gson.internal.c;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.u;
import in.swiggy.android.activities.v;
import in.swiggy.android.commonsui.glide.preload.monitor.b;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23220a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23221c;

    public /* synthetic */ a(boolean z, HomeActivity homeActivity) {
        this.f23220a = 2;
        this.f23221c = z;
        this.b = homeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23220a;
        Object obj = this.b;
        boolean z = this.f23221c;
        switch (i2) {
            case 0:
                ((FirebaseInstallations) obj).lambda$doRegistrationOrRefresh$3(z);
                return;
            case 1:
                ((FirebaseInstallations) obj).lambda$getToken$2(z);
                return;
            default:
                HomeActivity homeActivity = (HomeActivity) obj;
                int i3 = HomeActivity.r2;
                int i4 = 0;
                if (!z) {
                    Window window = homeActivity.getWindow();
                    window.getClass();
                    x.N(window, new u(homeActivity, i4));
                }
                ViewGroup.LayoutParams layoutParams = homeActivity.w1().M.getLayoutParams();
                int identifier = homeActivity.getResources().getIdentifier("status_bar_height", "dimen", "android");
                layoutParams.height = identifier > 0 ? homeActivity.getResources().getDimensionPixelSize(identifier) : 0;
                homeActivity.w1().M.setLayoutParams(layoutParams);
                homeActivity.w1().P.setOffscreenPageLimit(5);
                homeActivity.w1().P.setPageTransformer(new c(10));
                HashMap map = b.f32269a;
                dagger.a aVar = homeActivity.x1;
                if (aVar == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                b.b = new in.swiggy.android.feature.featureFlags.v2.validation.c((in.swiggy.android.analytics.newrelic.b) obj2, 2);
                homeActivity.v1().F3.observe(homeActivity, new v(homeActivity, 1));
                homeActivity.v1().q4.observe(homeActivity, new v(homeActivity, i4));
                return;
        }
    }

    public /* synthetic */ a(FirebaseInstallations firebaseInstallations, boolean z, int i2) {
        this.f23220a = i2;
        this.b = firebaseInstallations;
        this.f23221c = z;
    }
}
