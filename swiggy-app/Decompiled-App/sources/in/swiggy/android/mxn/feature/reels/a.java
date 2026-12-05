package in.swiggy.android.mxn.feature.reels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dagger.a f59116a;
    public dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f59117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f59118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f59119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f59120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f59121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f59122h;

    public a(ReelListingEntity reelListingEntity) {
        reelListingEntity.getClass();
        this.f59117c = UUID.randomUUID();
        this.f59118d = LazyKt.lazy(new x(this, 15));
        this.f59119e = new ObservableBoolean(true);
        f fVar = new f();
        fVar.f59132a = PlayTimeCalculator$State.IDLE;
        this.f59122h = fVar;
    }

    public abstract ReelListingEntity a();

    public final long b() {
        long j2;
        f fVar = this.f59122h;
        synchronized (fVar) {
            try {
                int i2 = e.f59131a[fVar.f59132a.ordinal()];
                if (i2 == 1) {
                    j2 = 0;
                } else if (i2 == 2) {
                    j2 = fVar.f59133c;
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j3 = fVar.b;
                    j2 = fVar.f59133c;
                    if (jCurrentTimeMillis >= j3) {
                        j2 += jCurrentTimeMillis - fVar.b;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public final Boolean c() {
        return this.f59120f;
    }

    public final void d() {
        this.f59122h.a();
    }

    public final void e() {
        f fVar = this.f59122h;
        synchronized (fVar) {
            fVar.f59132a = PlayTimeCalculator$State.IDLE;
            fVar.b = 0L;
            fVar.f59133c = 0L;
        }
    }

    public final void f() {
        if (Intrinsics.e(this.f59120f, Boolean.TRUE)) {
            f fVar = this.f59122h;
            synchronized (fVar) {
                try {
                    int i2 = e.f59131a[fVar.f59132a.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        fVar.f59132a = PlayTimeCalculator$State.PLAYING;
                        fVar.b = System.currentTimeMillis();
                    } else if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void g() {
        f fVar = this.f59122h;
        synchronized (fVar) {
            fVar.f59132a = PlayTimeCalculator$State.IDLE;
            fVar.b = 0L;
            fVar.f59133c = 0L;
        }
        h();
    }

    public abstract void h();

    public final void i(Boolean bool) {
        this.f59120f = bool;
        this.f59119e.f(!Intrinsics.e(bool, Boolean.TRUE));
    }
}
