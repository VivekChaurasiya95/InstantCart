package in.swiggy.android.mxn.grid.helpers;

import android.os.Handler;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f59388a;
    public io.reactivex.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f59389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f59390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f59392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f59393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LambdaSubscriber f59394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f59395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f59396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f59397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.itemanimators.c f59398l;

    public a(AutoscrollConfig autoscrollConfig, Function0 function0, io.reactivex.internal.disposables.a aVar) {
        function0.getClass();
        aVar.getClass();
        this.f59388a = aVar;
        this.f59389c = new Handler();
        this.f59390d = new Handler();
        this.f59393g = true;
        this.f59395i = ((long) autoscrollConfig.getDurationInSec()) * 1000;
        this.f59396j = ((long) autoscrollConfig.getResetDurationInSec()) * 1000;
        this.f59397k = autoscrollConfig.isEnabled();
        this.f59398l = new in.swiggy.android.commonsui.utils.itemanimators.c(this, function0, false, 4);
    }

    public final void a() {
        this.f59389c.removeCallbacksAndMessages(null);
        this.f59390d.removeCallbacksAndMessages(null);
        LambdaSubscriber lambdaSubscriber = this.f59394h;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.f59394h = null;
    }

    public final void b() {
        if (this.f59391e) {
            return;
        }
        this.f59391e = true;
        LambdaSubscriber lambdaSubscriber = this.f59394h;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        io.reactivex.d dVar = this.b;
        if (dVar == null) {
            Intrinsics.l("appForegroundStream");
            throw null;
        }
        io.reactivex.disposables.b bVarL = dVar.l(new in.swiggy.android.menupage.provider.c(new in.swiggy.android.menupage.service.a(this, 13), 10), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(4), 11));
        this.f59394h = (LambdaSubscriber) bVarL;
        this.f59388a.b(bVarL);
        if (this.f59397k) {
            this.f59389c.postDelayed(this.f59398l, this.f59395i);
        }
    }

    public final void c() {
        this.f59392f = true;
        Handler handler = this.f59390d;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new in.swiggy.android.imOverlay.ui.b(this, 14), this.f59396j);
    }

    public final void d(float f2) {
        LambdaSubscriber lambdaSubscriber;
        if (f2 >= 100.0f) {
            b();
            return;
        }
        if (this.f59391e) {
            this.f59391e = false;
            this.f59392f = false;
            this.f59389c.removeCallbacksAndMessages(null);
            this.f59390d.removeCallbacksAndMessages(null);
        }
        if (!this.f59393g || (lambdaSubscriber = this.f59394h) == null) {
            return;
        }
        SubscriptionHelper.cancel(lambdaSubscriber);
    }
}
