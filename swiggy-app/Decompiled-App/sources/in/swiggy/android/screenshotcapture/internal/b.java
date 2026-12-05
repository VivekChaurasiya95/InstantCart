package in.swiggy.android.screenshotcapture.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.os.Build;
import androidx.work.impl.model.p;
import in.swiggy.android.screenshotcapture.internal.capture.l;
import in.swiggy.android.screenshotcapture.internal.store.i;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import in.swiggy.android.screenshotcapture.kit.FailureReason;
import in.swiggy.android.screenshotcapture.kit.ImageFormat;
import in.swiggy.android.screenshotcapture.kit.SkipReason;
import in.swiggy.android.screenshotcapture.kit.m;
import in.swiggy.android.screenshotcapture.kit.q;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.random.Random;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.config.a f62998a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f62999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.capture.a f63000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f63001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.network.a f63002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f63003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f63004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f63005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f63006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f63007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f63008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicReference f63009m;

    public b(in.swiggy.android.screenshotcapture.internal.config.a aVar, a aVar2, l lVar, in.swiggy.android.screenshotcapture.internal.capture.a aVar3, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.screenshotcapture.internal.image.c cVar, in.swiggy.android.screenshotcapture.internal.network.a aVar4, i iVar, f fVar, com.google.android.play.core.integrity.d dVar, dagger.a aVar5, dagger.a aVar6) {
        in.swiggy.android.commons.utils.e eVar2 = in.swiggy.android.commons.utils.e.f31961a;
        aVar2.getClass();
        aVar4.getClass();
        fVar.getClass();
        aVar5.getClass();
        aVar6.getClass();
        this.f62998a = aVar;
        this.b = aVar2;
        this.f62999c = lVar;
        this.f63000d = aVar3;
        this.f63001e = eVar;
        this.f63002f = aVar4;
        this.f63003g = iVar;
        this.f63004h = fVar;
        this.f63005i = dVar;
        this.f63006j = aVar5;
        this.f63007k = aVar6;
        this.f63008l = new AtomicInteger(0);
        this.f63009m = new AtomicReference(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.android.screenshotcapture.kit.b bVar, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotCaptureManager$capture$1 screenshotCaptureManager$capture$1;
        in.swiggy.android.screenshotcapture.kit.f cVar;
        if (continuationImpl instanceof ScreenshotCaptureManager$capture$1) {
            screenshotCaptureManager$capture$1 = (ScreenshotCaptureManager$capture$1) continuationImpl;
            int i2 = screenshotCaptureManager$capture$1.f62975d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotCaptureManager$capture$1.f62975d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotCaptureManager$capture$1 = new ScreenshotCaptureManager$capture$1(this, continuationImpl);
            }
        } else {
            screenshotCaptureManager$capture$1 = new ScreenshotCaptureManager$capture$1(this, continuationImpl);
        }
        Object objC = screenshotCaptureManager$capture$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotCaptureManager$capture$1.f62975d;
        try {
            if (i3 == 0) {
                kotlin.l.b(objC);
                screenshotCaptureManager$capture$1.f62973a = bVar;
                screenshotCaptureManager$capture$1.f62975d = 1;
                objC = c(bVar, screenshotCaptureManager$capture$1);
                if (objC == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bVar = screenshotCaptureManager$capture$1.f62973a;
                kotlin.l.b(objC);
            }
            cVar = (in.swiggy.android.screenshotcapture.kit.f) objC;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            cVar = new in.swiggy.android.screenshotcapture.kit.c(FailureReason.UNKNOWN, e3);
        }
        this.f63005i.j(bVar.f63327a, cVar);
        return cVar;
    }

    public final void b(in.swiggy.android.screenshotcapture.kit.b bVar, in.swiggy.android.nux.login.b bVar2) throws Exception {
        AtomicReference atomicReference;
        u1 u1VarW = n.w(in.swiggy.android.commons.utils.f.a(), null, CoroutineStart.LAZY, new ScreenshotCaptureManager$captureAsync$job$1(bVar, this, bVar2, null), 1);
        do {
            atomicReference = this.f63009m;
            if (atomicReference.compareAndSet(null, u1VarW)) {
                u1VarW.E(new in.swiggy.android.orderdetails.viewmodel.account.c(7, this, u1VarW));
                u1VarW.start();
                return;
            }
        } while (atomicReference.get() == null);
        u1VarW.e(null);
        in.swiggy.android.screenshotcapture.kit.d dVar = new in.swiggy.android.screenshotcapture.kit.d(SkipReason.CAPTURE_IN_PROGRESS);
        this.f63005i.j(bVar.f63327a, dVar);
        if (bVar2 != null) {
            bVar2.invoke(dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(in.swiggy.android.screenshotcapture.kit.b bVar, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotCaptureManager$captureInternal$1 screenshotCaptureManager$captureInternal$1;
        in.swiggy.android.screenshotcapture.kit.a aVarA;
        Object objD;
        Object objD2;
        in.swiggy.android.screenshotcapture.kit.b bVar2;
        Activity activity;
        Object objB;
        in.swiggy.android.screenshotcapture.kit.a aVar;
        in.swiggy.android.screenshotcapture.internal.capture.e eVar;
        Object objE;
        if (continuationImpl instanceof ScreenshotCaptureManager$captureInternal$1) {
            screenshotCaptureManager$captureInternal$1 = (ScreenshotCaptureManager$captureInternal$1) continuationImpl;
            int i2 = screenshotCaptureManager$captureInternal$1.f62983f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotCaptureManager$captureInternal$1.f62983f = i2 - Integer.MIN_VALUE;
            } else {
                screenshotCaptureManager$captureInternal$1 = new ScreenshotCaptureManager$captureInternal$1(this, continuationImpl);
            }
        } else {
            screenshotCaptureManager$captureInternal$1 = new ScreenshotCaptureManager$captureInternal$1(this, continuationImpl);
        }
        ScreenshotCaptureManager$captureInternal$1 screenshotCaptureManager$captureInternal$2 = screenshotCaptureManager$captureInternal$1;
        Object obj = screenshotCaptureManager$captureInternal$2.f62981d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotCaptureManager$captureInternal$2.f62983f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            aVarA = this.f62998a.a();
            screenshotCaptureManager$captureInternal$2.f62979a = bVar;
            screenshotCaptureManager$captureInternal$2.b = aVarA;
            screenshotCaptureManager$captureInternal$2.f62983f = 1;
            objD = d(bVar, aVarA, screenshotCaptureManager$captureInternal$2);
            if (objD != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            in.swiggy.android.screenshotcapture.kit.a aVar2 = screenshotCaptureManager$captureInternal$2.b;
            in.swiggy.android.screenshotcapture.kit.b bVar3 = screenshotCaptureManager$captureInternal$2.f62979a;
            kotlin.l.b(obj);
            aVarA = aVar2;
            bVar = bVar3;
            objD = obj;
        } else {
            if (i3 == 2) {
                activity = screenshotCaptureManager$captureInternal$2.f62980c;
                in.swiggy.android.screenshotcapture.kit.a aVar3 = screenshotCaptureManager$captureInternal$2.b;
                in.swiggy.android.screenshotcapture.kit.b bVar4 = screenshotCaptureManager$captureInternal$2.f62979a;
                kotlin.l.b(obj);
                objD2 = obj;
                aVarA = aVar3;
                bVar2 = bVar4;
                if (objD2 == null) {
                    defpackage.e.c();
                    return null;
                }
                int i4 = aVarA.f63316c;
                screenshotCaptureManager$captureInternal$2.f62979a = bVar2;
                screenshotCaptureManager$captureInternal$2.b = aVarA;
                screenshotCaptureManager$captureInternal$2.f62980c = null;
                screenshotCaptureManager$captureInternal$2.f62983f = 3;
                objB = this.f62999c.b(activity, i4, screenshotCaptureManager$captureInternal$2);
                if (objB != obj2) {
                    aVar = aVarA;
                    obj = objB;
                }
                return obj2;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            in.swiggy.android.screenshotcapture.kit.a aVar4 = screenshotCaptureManager$captureInternal$2.b;
            bVar2 = screenshotCaptureManager$captureInternal$2.f62979a;
            kotlin.l.b(obj);
            aVar = aVar4;
        }
        eVar = (in.swiggy.android.screenshotcapture.internal.capture.e) obj;
        if (eVar instanceof in.swiggy.android.screenshotcapture.internal.capture.d) {
            return new in.swiggy.android.screenshotcapture.kit.d(((in.swiggy.android.screenshotcapture.internal.capture.d) eVar).f63035a);
        }
        if (eVar instanceof in.swiggy.android.screenshotcapture.internal.capture.b) {
            in.swiggy.android.screenshotcapture.internal.capture.b bVar5 = (in.swiggy.android.screenshotcapture.internal.capture.b) eVar;
            return new in.swiggy.android.screenshotcapture.kit.c(bVar5.f63032a, bVar5.b);
        }
        if (eVar instanceof in.swiggy.android.screenshotcapture.internal.capture.c) {
            p.j();
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmap = ((in.swiggy.android.screenshotcapture.internal.capture.c) eVar).f63033a;
        screenshotCaptureManager$captureInternal$2.f62979a = null;
        screenshotCaptureManager$captureInternal$2.b = null;
        screenshotCaptureManager$captureInternal$2.f62980c = null;
        screenshotCaptureManager$captureInternal$2.f62983f = 4;
        objE = e(bVar2, aVar, jCurrentTimeMillis, bitmap, screenshotCaptureManager$captureInternal$2);
        if (objE != obj2) {
            return obj2;
        }
        return objE;
        in.swiggy.android.screenshotcapture.kit.d dVar = (in.swiggy.android.screenshotcapture.kit.d) objD;
        if (dVar != null) {
            return dVar;
        }
        Activity activity2 = bVar.f63328c;
        if (activity2 == null) {
            activity2 = (Activity) this.b.f62997a.get();
            if (activity2 != null || activity2.isFinishing() || activity2.isDestroyed()) {
                activity2 = null;
            }
            if (activity2 == null) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.NO_VISIBLE_WINDOW);
            }
        } else {
            if (activity2.isFinishing() || activity2.isDestroyed()) {
                activity2 = null;
            }
            if (activity2 == null) {
                activity2 = (Activity) this.b.f62997a.get();
                if (activity2 != null) {
                    activity2 = null;
                } else {
                    activity2 = null;
                }
                if (activity2 == null) {
                    return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.NO_VISIBLE_WINDOW);
                }
            }
        }
        in.swiggy.android.commons.utils.e eVar2 = in.swiggy.android.commons.utils.e.f31961a;
        kotlinx.coroutines.android.d dVar2 = in.swiggy.android.commons.utils.e.b;
        ScreenshotCaptureManager$captureInternal$screenContext$1 screenshotCaptureManager$captureInternal$screenContext$1 = new ScreenshotCaptureManager$captureInternal$screenContext$1(this, activity2, null);
        screenshotCaptureManager$captureInternal$2.f62979a = bVar;
        screenshotCaptureManager$captureInternal$2.b = aVarA;
        screenshotCaptureManager$captureInternal$2.f62980c = activity2;
        screenshotCaptureManager$captureInternal$2.f62983f = 2;
        objD2 = n.D(dVar2, screenshotCaptureManager$captureInternal$screenContext$1, screenshotCaptureManager$captureInternal$2);
        if (objD2 != obj2) {
            Activity activity3 = activity2;
            bVar2 = bVar;
            activity = activity3;
            if (objD2 == null) {
                defpackage.e.c();
                return null;
            }
            int i5 = aVarA.f63316c;
            screenshotCaptureManager$captureInternal$2.f62979a = bVar2;
            screenshotCaptureManager$captureInternal$2.b = aVarA;
            screenshotCaptureManager$captureInternal$2.f62980c = null;
            screenshotCaptureManager$captureInternal$2.f62983f = 3;
            objB = this.f62999c.b(activity, i5, screenshotCaptureManager$captureInternal$2);
            if (objB != obj2) {
                aVar = aVarA;
                obj = objB;
                eVar = (in.swiggy.android.screenshotcapture.internal.capture.e) obj;
                if (eVar instanceof in.swiggy.android.screenshotcapture.internal.capture.d) {
                    return new in.swiggy.android.screenshotcapture.kit.d(((in.swiggy.android.screenshotcapture.internal.capture.d) eVar).f63035a);
                }
                if (eVar instanceof in.swiggy.android.screenshotcapture.internal.capture.b) {
                    in.swiggy.android.screenshotcapture.internal.capture.b bVar6 = (in.swiggy.android.screenshotcapture.internal.capture.b) eVar;
                    return new in.swiggy.android.screenshotcapture.kit.c(bVar6.f63032a, bVar6.b);
                }
                if (eVar instanceof in.swiggy.android.screenshotcapture.internal.capture.c) {
                    p.j();
                    return null;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Bitmap bitmap2 = ((in.swiggy.android.screenshotcapture.internal.capture.c) eVar).f63033a;
                screenshotCaptureManager$captureInternal$2.f62979a = null;
                screenshotCaptureManager$captureInternal$2.b = null;
                screenshotCaptureManager$captureInternal$2.f62980c = null;
                screenshotCaptureManager$captureInternal$2.f62983f = 4;
                objE = e(bVar2, aVar, jCurrentTimeMillis2, bitmap2, screenshotCaptureManager$captureInternal$2);
                if (objE != obj2) {
                    return objE;
                }
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x022d  */
    /* JADX WARN: Code duplicated, block: B:136:0x023a A[PHI: r2 r19
  0x023a: PHI (r2v12 in.swiggy.android.screenshotcapture.kit.a) = (r2v11 in.swiggy.android.screenshotcapture.kit.a), (r2v16 in.swiggy.android.screenshotcapture.kit.a) binds: [B:134:0x0237, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x023a: PHI (r19v4 java.lang.Object) = (r19v3 java.lang.Object), (r19v9 java.lang.Object) binds: [B:134:0x0237, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x0249  */
    /* JADX WARN: Code duplicated, block: B:142:0x0256  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010e, code lost:
    
        if (kotlin.random.Random.b.c(100) < r0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(in.swiggy.android.screenshotcapture.kit.b bVar, in.swiggy.android.screenshotcapture.kit.a aVar, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotCaptureManager$gate$1 screenshotCaptureManager$gate$1;
        boolean z;
        Object obj;
        Object obj2;
        in.swiggy.android.screenshotcapture.kit.a aVar2;
        Object failure;
        long jLongValue;
        long j2;
        i iVar;
        in.swiggy.android.screenshotcapture.kit.a aVar3;
        if (continuationImpl instanceof ScreenshotCaptureManager$gate$1) {
            screenshotCaptureManager$gate$1 = (ScreenshotCaptureManager$gate$1) continuationImpl;
            int i2 = screenshotCaptureManager$gate$1.f62987d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotCaptureManager$gate$1.f62987d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotCaptureManager$gate$1 = new ScreenshotCaptureManager$gate$1(this, continuationImpl);
            }
        } else {
            screenshotCaptureManager$gate$1 = new ScreenshotCaptureManager$gate$1(this, continuationImpl);
        }
        Object objF = screenshotCaptureManager$gate$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotCaptureManager$gate$1.f62987d;
        if (i3 != 0) {
            if (i3 == 1) {
                aVar2 = screenshotCaptureManager$gate$1.f62985a;
                kotlin.l.b(objF);
                obj = null;
            } else {
                if (i3 == 2) {
                    aVar2 = screenshotCaptureManager$gate$1.f62985a;
                    kotlin.l.b(objF);
                    obj = null;
                    jLongValue = ((Number) objF).longValue();
                    j2 = aVar2.f63322i;
                    if (jLongValue >= j2) {
                        iVar = this.f63003g;
                        screenshotCaptureManager$gate$1.f62985a = aVar2;
                        screenshotCaptureManager$gate$1.f62987d = 3;
                        if (iVar.c(j2, screenshotCaptureManager$gate$1) != coroutineSingletons) {
                            i iVar2 = this.f63003g;
                            screenshotCaptureManager$gate$1.f62985a = aVar2;
                            screenshotCaptureManager$gate$1.f62987d = 4;
                            objF = iVar2.f63220a.a(screenshotCaptureManager$gate$1);
                            if (objF != coroutineSingletons) {
                                aVar3 = aVar2;
                            }
                        }
                        return coroutineSingletons;
                    }
                    return obj;
                }
                if (i3 == 3) {
                    aVar2 = screenshotCaptureManager$gate$1.f62985a;
                    kotlin.l.b(objF);
                    obj = null;
                    i iVar3 = this.f63003g;
                    screenshotCaptureManager$gate$1.f62985a = aVar2;
                    screenshotCaptureManager$gate$1.f62987d = 4;
                    objF = iVar3.f63220a.a(screenshotCaptureManager$gate$1);
                    if (objF != coroutineSingletons) {
                        aVar3 = aVar2;
                    }
                    return coroutineSingletons;
                }
                if (i3 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar3 = screenshotCaptureManager$gate$1.f62985a;
                kotlin.l.b(objF);
                obj = null;
            }
            if (((Number) objF).longValue() >= aVar3.f63322i) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.DISK_BUDGET_REACHED);
            }
            return obj;
        }
        kotlin.l.b(objF);
        if (!((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.f63007k.get())).T()) {
            return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.USER_NOT_LOGGED_IN);
        }
        if (!aVar.f63315a) {
            return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.DISABLED);
        }
        if (Build.VERSION.SDK_INT < 26 && !aVar.x) {
            return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.UNSUPPORTED_API_LEVEL);
        }
        if (aVar.o) {
            in.swiggy.android.screenshotcapture.internal.network.a aVar4 = this.f63002f;
            aVar4.getClass();
            try {
                k kVar = Result.b;
                ConnectivityManager connectivityManager = aVar4.f63106a;
                failure = Boolean.valueOf((connectivityManager == null || connectivityManager.isActiveNetworkMetered()) ? false : true);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj3 = Boolean.TRUE;
            if (failure instanceof Result.Failure) {
                failure = obj3;
            }
            if (!((Boolean) failure).booleanValue()) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.WIFI_UPLOAD_REQUIRED);
            }
        }
        Set set = aVar.t;
        String lowerCase = bVar.f63327a.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (set.contains(lowerCase)) {
            return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.SCREEN_DENYLISTED);
        }
        int i4 = aVar.b;
        if (i4 > 0) {
            if (i4 < 100) {
                int i5 = (i4 * 100) / 100;
                Random.f87473a.getClass();
            }
            f fVar = this.f63004h;
            int i6 = aVar.f63326m;
            synchronized (fVar.b) {
                try {
                    String strConcat = "sample_".concat(fVar.c());
                    if (fVar.f63099a.contains(strConcat)) {
                        z = fVar.f63099a.getBoolean(strConcat, false);
                    } else {
                        boolean z2 = ((Number) fVar.f63101d.invoke()).intValue() < i6;
                        fVar.f63099a.edit().putBoolean(strConcat, z2).apply();
                        z = z2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.DAILY_SAMPLED_OUT);
            }
            if (this.f63008l.get() >= aVar.f63320g) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.SESSION_QUOTA_REACHED);
            }
            if (bVar.b == CaptureTrigger.EVENT && !bVar.f63330e) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.UNCHANGED_FRAME);
            }
            f fVar2 = this.f63004h;
            String str = bVar.f63327a;
            int i7 = aVar.f63324k;
            int i8 = aVar.f63325l;
            fVar2.getClass();
            str.getClass();
            synchronized (fVar2.b) {
                try {
                    obj = null;
                    String strConcat2 = "count_".concat(fVar2.c());
                    String strD = fVar2.d(str);
                    if (i7 <= 0 || fVar2.f63099a.getInt(strConcat2, 0) < i7) {
                        obj2 = (i8 <= 0 || fVar2.f63099a.getInt(strD, 0) < i8) ? c.f63010a : e.f63098a;
                    } else {
                        obj2 = d.f63079a;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (obj2.equals(d.f63079a)) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.DAILY_QUOTA_REACHED);
            }
            if (obj2.equals(e.f63098a)) {
                return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.SCREEN_DAILY_QUOTA_REACHED);
            }
            if (!obj2.equals(c.f63010a)) {
                p.j();
                return null;
            }
            i iVar4 = this.f63003g;
            screenshotCaptureManager$gate$1.f62985a = aVar;
            screenshotCaptureManager$gate$1.f62987d = 1;
            objF = androidx.room.util.a.f(iVar4.f63220a.f63195a, screenshotCaptureManager$gate$1, new in.swiggy.android.referral.c(5), true, false);
            if (objF != coroutineSingletons) {
                aVar2 = aVar;
            }
            return coroutineSingletons;
        }
        return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.SAMPLED_OUT);
        if (((Number) objF).intValue() >= aVar2.f63321h) {
            return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.QUEUE_FULL);
        }
        i iVar5 = this.f63003g;
        screenshotCaptureManager$gate$1.f62985a = aVar2;
        screenshotCaptureManager$gate$1.f62987d = 2;
        objF = iVar5.f63220a.a(screenshotCaptureManager$gate$1);
        if (objF != coroutineSingletons) {
            jLongValue = ((Number) objF).longValue();
            j2 = aVar2.f63322i;
            if (jLongValue >= j2) {
                iVar = this.f63003g;
                screenshotCaptureManager$gate$1.f62985a = aVar2;
                screenshotCaptureManager$gate$1.f62987d = 3;
                if (iVar.c(j2, screenshotCaptureManager$gate$1) != coroutineSingletons) {
                    i iVar6 = this.f63003g;
                    screenshotCaptureManager$gate$1.f62985a = aVar2;
                    screenshotCaptureManager$gate$1.f62987d = 4;
                    objF = iVar6.f63220a.a(screenshotCaptureManager$gate$1);
                    if (objF != coroutineSingletons) {
                        aVar3 = aVar2;
                        if (((Number) objF).longValue() >= aVar3.f63322i) {
                            return new in.swiggy.android.screenshotcapture.kit.d(SkipReason.DISK_BUDGET_REACHED);
                        }
                    }
                }
            }
            return obj;
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0123 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:14:0x0037, B:53:0x011d, B:55:0x0123, B:56:0x0159, B:58:0x0161, B:59:0x016a, B:61:0x016e, B:64:0x0180, B:65:0x0185, B:30:0x0082, B:32:0x0089, B:33:0x0092, B:35:0x009d, B:36:0x00b3, B:38:0x00bd, B:42:0x00c6, B:44:0x00cc, B:49:0x00df, B:46:0x00d0, B:48:0x00d6, B:26:0x005e), top: B:70:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0159 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:14:0x0037, B:53:0x011d, B:55:0x0123, B:56:0x0159, B:58:0x0161, B:59:0x016a, B:61:0x016e, B:64:0x0180, B:65:0x0185, B:30:0x0082, B:32:0x0089, B:33:0x0092, B:35:0x009d, B:36:0x00b3, B:38:0x00bd, B:42:0x00c6, B:44:0x00cc, B:49:0x00df, B:46:0x00d0, B:48:0x00d6, B:26:0x005e), top: B:70:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0161 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:14:0x0037, B:53:0x011d, B:55:0x0123, B:56:0x0159, B:58:0x0161, B:59:0x016a, B:61:0x016e, B:64:0x0180, B:65:0x0185, B:30:0x0082, B:32:0x0089, B:33:0x0092, B:35:0x009d, B:36:0x00b3, B:38:0x00bd, B:42:0x00c6, B:44:0x00cc, B:49:0x00df, B:46:0x00d0, B:48:0x00d6, B:26:0x005e), top: B:70:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:59:0x016a A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:14:0x0037, B:53:0x011d, B:55:0x0123, B:56:0x0159, B:58:0x0161, B:59:0x016a, B:61:0x016e, B:64:0x0180, B:65:0x0185, B:30:0x0082, B:32:0x0089, B:33:0x0092, B:35:0x009d, B:36:0x00b3, B:38:0x00bd, B:42:0x00c6, B:44:0x00cc, B:49:0x00df, B:46:0x00d0, B:48:0x00d6, B:26:0x005e), top: B:70:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x016e A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {all -> 0x003c, blocks: (B:14:0x0037, B:53:0x011d, B:55:0x0123, B:56:0x0159, B:58:0x0161, B:59:0x016a, B:61:0x016e, B:64:0x0180, B:65:0x0185, B:30:0x0082, B:32:0x0089, B:33:0x0092, B:35:0x009d, B:36:0x00b3, B:38:0x00bd, B:42:0x00c6, B:44:0x00cc, B:49:0x00df, B:46:0x00d0, B:48:0x00d6, B:26:0x005e), top: B:70:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0180 A[Catch: all -> 0x003c, TRY_ENTER, TryCatch #1 {all -> 0x003c, blocks: (B:14:0x0037, B:53:0x011d, B:55:0x0123, B:56:0x0159, B:58:0x0161, B:59:0x016a, B:61:0x016e, B:64:0x0180, B:65:0x0185, B:30:0x0082, B:32:0x0089, B:33:0x0092, B:35:0x009d, B:36:0x00b3, B:38:0x00bd, B:42:0x00c6, B:44:0x00cc, B:49:0x00df, B:46:0x00d0, B:48:0x00d6, B:26:0x005e), top: B:70:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object e(in.swiggy.android.screenshotcapture.kit.b bVar, in.swiggy.android.screenshotcapture.kit.a aVar, long j2, Bitmap bitmap, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotCaptureManager$persist$1 screenshotCaptureManager$persist$1;
        in.swiggy.android.screenshotcapture.kit.a aVar2;
        in.swiggy.android.screenshotcapture.kit.b bVar2;
        long j3;
        Object dVar;
        q qVar;
        in.swiggy.android.screenshotcapture.kit.b bVar3;
        in.swiggy.android.screenshotcapture.internal.store.d dVar2;
        Bitmap bitmap2 = bitmap;
        if (continuationImpl instanceof ScreenshotCaptureManager$persist$1) {
            screenshotCaptureManager$persist$1 = (ScreenshotCaptureManager$persist$1) continuationImpl;
            int i2 = screenshotCaptureManager$persist$1.f62994h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotCaptureManager$persist$1.f62994h = i2 - Integer.MIN_VALUE;
            } else {
                screenshotCaptureManager$persist$1 = new ScreenshotCaptureManager$persist$1(this, continuationImpl);
            }
        } else {
            screenshotCaptureManager$persist$1 = new ScreenshotCaptureManager$persist$1(this, continuationImpl);
        }
        ScreenshotCaptureManager$persist$1 screenshotCaptureManager$persist$2 = screenshotCaptureManager$persist$1;
        Object objD = screenshotCaptureManager$persist$2.f62992f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotCaptureManager$persist$2.f62994h;
        try {
            if (i3 == 0) {
                kotlin.l.b(objD);
                in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
                kotlinx.coroutines.scheduling.e eVar2 = in.swiggy.android.commons.utils.e.f31963d;
                ScreenshotCaptureManager$persist$encoded$1 screenshotCaptureManager$persist$encoded$1 = new ScreenshotCaptureManager$persist$encoded$1(this, bitmap2, aVar, null);
                screenshotCaptureManager$persist$2.f62988a = bVar;
                screenshotCaptureManager$persist$2.b = aVar;
                screenshotCaptureManager$persist$2.f62989c = bitmap2;
                screenshotCaptureManager$persist$2.f62991e = j2;
                screenshotCaptureManager$persist$2.f62994h = 1;
                objD = n.D(eVar2, screenshotCaptureManager$persist$encoded$1, screenshotCaptureManager$persist$2);
                if (objD != coroutineSingletons) {
                    aVar2 = aVar;
                    bVar2 = bVar;
                    j3 = j2;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                long j4 = screenshotCaptureManager$persist$2.f62991e;
                Bitmap bitmap3 = screenshotCaptureManager$persist$2.f62989c;
                in.swiggy.android.screenshotcapture.kit.a aVar3 = screenshotCaptureManager$persist$2.b;
                in.swiggy.android.screenshotcapture.kit.b bVar4 = screenshotCaptureManager$persist$2.f62988a;
                try {
                    kotlin.l.b(objD);
                    j3 = j4;
                    bitmap2 = bitmap3;
                    aVar2 = aVar3;
                    bVar2 = bVar4;
                } catch (Throwable th) {
                    th = th;
                    bitmap2 = bitmap3;
                    bitmap2.recycle();
                    throw th;
                }
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar = screenshotCaptureManager$persist$2.f62990d;
                bitmap2 = screenshotCaptureManager$persist$2.f62989c;
                bVar3 = screenshotCaptureManager$persist$2.f62988a;
                kotlin.l.b(objD);
            }
            dVar2 = (in.swiggy.android.screenshotcapture.internal.store.d) objD;
            if (dVar2 instanceof in.swiggy.android.screenshotcapture.internal.store.c) {
                this.f63008l.incrementAndGet();
                this.f63004h.b(bVar3.f63327a);
                ((in.swiggy.android.screenshotcapture.internal.upload.n) this.f63006j.get()).b();
                dVar = new in.swiggy.android.screenshotcapture.kit.e(((in.swiggy.android.screenshotcapture.internal.store.c) dVar2).b, ((in.swiggy.android.screenshotcapture.internal.store.c) dVar2).f63188a, qVar.n, qVar.o);
            } else if (Intrinsics.e(dVar2, in.swiggy.android.screenshotcapture.internal.store.a.f63186a)) {
                dVar = new in.swiggy.android.screenshotcapture.kit.c(FailureReason.QUEUE_WRITE_FAILED, null);
            } else {
                if (dVar2 instanceof in.swiggy.android.screenshotcapture.internal.store.b) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar = new in.swiggy.android.screenshotcapture.kit.c(((in.swiggy.android.screenshotcapture.internal.store.b) dVar2).f63187a, ((in.swiggy.android.screenshotcapture.internal.store.b) dVar2).b);
            }
            bitmap2.recycle();
            return dVar;
            in.swiggy.android.screenshotcapture.internal.image.a aVar4 = (in.swiggy.android.screenshotcapture.internal.image.a) objD;
            byte[] bArr = aVar4.f63103a;
            if (bArr.length == 0) {
                dVar = new in.swiggy.android.screenshotcapture.kit.c(FailureReason.COMPRESSION_FAILED, null);
            } else {
                in.swiggy.android.screenshotcapture.internal.capture.a aVar5 = this.f63000d;
                long j5 = -3750763034362895579L;
                for (byte b : bArr) {
                    j5 = (j5 ^ (((long) b) & 255)) * 1099511628211L;
                }
                long length = j5 ^ ((long) bArr.length);
                boolean z = aVar5.f63031a && length == aVar5.b;
                aVar5.b = length;
                aVar5.f63031a = true;
                if ((!z && bVar2.f63330e) || bVar2.b == CaptureTrigger.LIFECYCLE) {
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar3 = this.f63001e;
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    q qVarG = eVar3.g(string, bVar2, j3, bitmap2.getWidth(), bitmap2.getHeight(), aVar2);
                    i iVar = this.f63003g;
                    byte[] bArr2 = aVar4.f63103a;
                    ImageFormat imageFormat = aVar4.b;
                    long j6 = aVar2.f63323j;
                    screenshotCaptureManager$persist$2.f62988a = bVar2;
                    screenshotCaptureManager$persist$2.b = null;
                    screenshotCaptureManager$persist$2.f62989c = bitmap2;
                    screenshotCaptureManager$persist$2.f62990d = qVarG;
                    screenshotCaptureManager$persist$2.f62991e = j3;
                    screenshotCaptureManager$persist$2.f62994h = 2;
                    objD = iVar.d(qVarG, bArr2, imageFormat, j6, screenshotCaptureManager$persist$2);
                    if (objD != coroutineSingletons) {
                        qVar = qVarG;
                        bVar3 = bVar2;
                        dVar2 = (in.swiggy.android.screenshotcapture.internal.store.d) objD;
                        if (dVar2 instanceof in.swiggy.android.screenshotcapture.internal.store.c) {
                            this.f63008l.incrementAndGet();
                            this.f63004h.b(bVar3.f63327a);
                            ((in.swiggy.android.screenshotcapture.internal.upload.n) this.f63006j.get()).b();
                            dVar = new in.swiggy.android.screenshotcapture.kit.e(((in.swiggy.android.screenshotcapture.internal.store.c) dVar2).b, ((in.swiggy.android.screenshotcapture.internal.store.c) dVar2).f63188a, qVar.n, qVar.o);
                        } else if (Intrinsics.e(dVar2, in.swiggy.android.screenshotcapture.internal.store.a.f63186a)) {
                            dVar = new in.swiggy.android.screenshotcapture.kit.c(FailureReason.QUEUE_WRITE_FAILED, null);
                        } else {
                            if (dVar2 instanceof in.swiggy.android.screenshotcapture.internal.store.b) {
                                throw new NoWhenBranchMatchedException();
                            }
                            dVar = new in.swiggy.android.screenshotcapture.kit.c(((in.swiggy.android.screenshotcapture.internal.store.b) dVar2).f63187a, ((in.swiggy.android.screenshotcapture.internal.store.b) dVar2).b);
                        }
                    }
                    return coroutineSingletons;
                }
                dVar = new in.swiggy.android.screenshotcapture.kit.d(SkipReason.UNCHANGED_FRAME);
            }
            bitmap2.recycle();
            return dVar;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
