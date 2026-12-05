package in.swiggy.android.instamartcommons.imReels.sneakpeek;

import android.animation.AnimatorSet;
import android.content.SharedPreferences;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.config.l;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f55210a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.fragment.b f55211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.fragment.b f55212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.fragment.b f55213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.fragment.b f55214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.c f55215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f55216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f55217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewPager2 f55218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f55219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f55220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f55221m;
    public boolean n;
    public boolean o;
    public boolean p;

    public b(SharedPreferences sharedPreferences, l lVar, in.swiggy.android.instamartcommons.imReels.fragment.b bVar, in.swiggy.android.instamartcommons.imReels.fragment.b bVar2, in.swiggy.android.instamartcommons.imReels.fragment.b bVar3, in.swiggy.android.instamartcommons.imReels.fragment.b bVar4, in.swiggy.android.instamart.repository.c cVar, in.swiggy.android.instamartcommons.imReels.fragment.b bVar5) {
        f fVar = new f();
        sharedPreferences.getClass();
        cVar.getClass();
        this.f55210a = sharedPreferences;
        this.b = lVar;
        this.f55211c = bVar;
        this.f55212d = bVar2;
        this.f55213e = bVar3;
        this.f55214f = bVar4;
        this.f55215g = cVar;
        this.f55216h = fVar;
        this.f55217i = bVar5;
    }

    public final boolean a() {
        if (!this.o && ((Number) this.f55213e.invoke()).intValue() >= 2 && !this.p) {
            int i2 = this.f55215g.f54065a;
            l lVar = this.b;
            if (i2 < lVar.b && this.f55210a.getInt("im_reels_sneak_peek_lifetime_count", 0) < lVar.f53424c) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        u1 u1Var = this.f55220l;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f55220l = null;
        ViewPager2 viewPager2 = this.f55218j;
        f fVar = (f) this.f55216h;
        AnimatorSet animatorSet = fVar.f55229f;
        fVar.f55229f = null;
        if (animatorSet != null) {
            try {
                animatorSet.cancel();
            } catch (Exception e2) {
                w.p("ImReelSneakPeekAnimationEngine", "animator cancel failed", e2);
            }
        }
        if (viewPager2 != null) {
            fVar.e(viewPager2);
        }
        fVar.i();
    }

    public final void c(int i2) {
        if (!this.n && i2 == 0) {
            l lVar = this.b;
            if (lVar.f53423a) {
                int i3 = a.f55209a[lVar.f53425d.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        p.j();
                        return;
                    } else {
                        if (this.f55221m) {
                            d();
                            return;
                        }
                        return;
                    }
                }
                if (a()) {
                    u1 u1Var = this.f55220l;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    this.f55220l = n.w((d0) this.f55211c.invoke(), null, null, new ImReelSneakPeekController$onVideoStarted$1(this, null), 3);
                }
            }
        }
    }

    public final void d() {
        Object failure;
        if (this.n) {
            return;
        }
        l lVar = this.b;
        if (!lVar.f53423a) {
            this.f55221m = false;
            return;
        }
        if (((Boolean) this.f55212d.invoke()).booleanValue()) {
            if (((Number) this.f55214f.invoke()).intValue() != 0) {
                this.f55221m = false;
                return;
            }
            if (!a()) {
                this.f55221m = false;
                return;
            }
            ViewPager2 viewPager2 = this.f55218j;
            if (viewPager2 == null) {
                this.f55221m = false;
                return;
            }
            SharedPreferences sharedPreferences = this.f55210a;
            int i2 = sharedPreferences.getInt("im_reels_sneak_peek_lifetime_count", 0);
            try {
                k kVar = Result.b;
                failure = Boolean.valueOf(((f) this.f55216h).k(viewPager2, this.f55219k, lVar));
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            boolean zBooleanValue = ((Boolean) failure).booleanValue();
            this.f55221m = false;
            if (zBooleanValue) {
                this.o = true;
                this.f55215g.f54065a++;
                sharedPreferences.edit().putInt("im_reels_sneak_peek_lifetime_count", i2 + 1).apply();
                this.f55217i.invoke();
            }
        }
    }
}
