package in.swiggy.android.mndutils.litemode;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.e1;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.w;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f57155a = new a();
    public static volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f57156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f57157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f57158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile e f57159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile int f57160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f57161h;

    public static in.swiggy.android.tejas.feature.common.a a() {
        return new in.swiggy.android.tejas.feature.common.a(b);
    }

    public static boolean d() {
        return b && !f57157d;
    }

    public static boolean e() {
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        DineoutLiteSession$completeProgressAndAwait$1 dineoutLiteSession$completeProgressAndAwait$1;
        Object failure;
        Object objS;
        if (continuationImpl instanceof DineoutLiteSession$completeProgressAndAwait$1) {
            dineoutLiteSession$completeProgressAndAwait$1 = (DineoutLiteSession$completeProgressAndAwait$1) continuationImpl;
            int i2 = dineoutLiteSession$completeProgressAndAwait$1.f57154c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dineoutLiteSession$completeProgressAndAwait$1.f57154c = i2 - Integer.MIN_VALUE;
            } else {
                dineoutLiteSession$completeProgressAndAwait$1 = new DineoutLiteSession$completeProgressAndAwait$1(this, continuationImpl);
            }
        } else {
            dineoutLiteSession$completeProgressAndAwait$1 = new DineoutLiteSession$completeProgressAndAwait$1(this, continuationImpl);
        }
        Object obj = dineoutLiteSession$completeProgressAndAwait$1.f57153a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dineoutLiteSession$completeProgressAndAwait$1.f57154c;
        if (i3 == 0) {
            l.b(obj);
            if (!d() && !f57156c) {
                f57157d = true;
                f57158e = true;
                return Unit.f87273a;
            }
            e eVar = f57159f;
            if (eVar != null) {
                dineoutLiteSession$completeProgressAndAwait$1.f57154c = 1;
                ObservableInt observableInt = eVar.f57168f;
                if (eVar.r || observableInt.b < 100) {
                    if (eVar.f57174l.b < 1.0f || eVar.o != null || eVar.p != null) {
                        eVar.S3();
                        ValueAnimator valueAnimator = eVar.o;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        eVar.o = null;
                        eVar.R3(1.0f);
                    }
                    ValueAnimator valueAnimator2 = eVar.f57175m;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    eVar.r = true;
                    int i4 = observableInt.b;
                    if (i4 > 99) {
                        i4 = 99;
                    }
                    try {
                        k kVar = Result.b;
                        failure = ValueAnimator.ofFloat(i4, 100.0f);
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    ValueAnimator valueAnimator3 = (ValueAnimator) failure;
                    if (valueAnimator3 == null) {
                        eVar.T3(100.0f);
                        eVar.X3(true);
                        objS = Unit.f87273a;
                    } else {
                        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dineoutLiteSession$completeProgressAndAwait$1));
                        mVar.t();
                        valueAnimator3.setDuration(300L);
                        valueAnimator3.setInterpolator(new LinearInterpolator());
                        valueAnimator3.addUpdateListener(new w(eVar, 12));
                        valueAnimator3.addListener(new e1(9, eVar, mVar));
                        eVar.f57175m = valueAnimator3;
                        mVar.v(new d(valueAnimator3, 0));
                        valueAnimator3.start();
                        objS = mVar.s();
                        if (objS != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            objS = Unit.f87273a;
                        }
                    }
                } else {
                    objS = Unit.f87273a;
                }
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        e eVar2 = f57159f;
        if (eVar2 != null) {
            eVar2.S3();
            eVar2.X3(false);
        }
        f57159f = null;
        f57156c = false;
        f57157d = true;
        f57158e = true;
        f57160g = 100;
        return Unit.f87273a;
    }

    public final synchronized void c() {
        e eVar = f57159f;
        if (eVar != null) {
            eVar.S3();
            eVar.X3(false);
        }
        f57159f = null;
        b = false;
        f57156c = false;
        f57157d = true;
        f57158e = true;
        f57160g = 0;
    }

    public final synchronized boolean f() {
        if (!b && !f57157d && !f57158e) {
            b = true;
            return true;
        }
        return false;
    }
}
