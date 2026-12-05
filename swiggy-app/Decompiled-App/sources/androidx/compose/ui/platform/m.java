package androidx.compose.ui.platform;

import android.os.Build;
import android.os.SystemClock;
import com.appsflyer.internal.AFj1sSDK;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.newrelic.agent.android.TaskQueue;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.util.UiBackgroundListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8083a;

    public /* synthetic */ m(int i2) {
        this.f8083a = i2;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // java.lang.Runnable
    public final void run() {
        TreeSet treeSetB;
        final int i2 = 0;
        final int i3 = 1;
        Set setD = null;
        switch (this.f8083a) {
            case 0:
                androidx.collection.l0 l0Var = u.x2;
                synchronized (l0Var) {
                    try {
                        int i4 = Build.VERSION.SDK_INT;
                        Object[] objArr = l0Var.f2162a;
                        int i5 = l0Var.b;
                        if (i4 < 30) {
                            for (int i6 = 0; i6 < i5; i6++) {
                                final u uVar = (u) objArr[i6];
                                boolean showLayoutBounds = uVar.getShowLayoutBounds();
                                Class cls = u.u2;
                                uVar.setShowLayoutBounds(m1.h());
                                if (showLayoutBounds != uVar.getShowLayoutBounds()) {
                                    uVar.post(new Runnable() { // from class: androidx.compose.ui.platform.n
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i7 = i2;
                                            u uVar2 = uVar;
                                            switch (i7) {
                                                case 0:
                                                    u.m(uVar2.getRoot());
                                                    break;
                                                default:
                                                    u.m(uVar2.getRoot());
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        } else {
                            while (i2 < i5) {
                                final u uVar2 = (u) objArr[i2];
                                uVar2.post(new Runnable() { // from class: androidx.compose.ui.platform.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i7 = i3;
                                        u uVar3 = uVar2;
                                        switch (i7) {
                                            case 0:
                                                u.m(uVar3.getRoot());
                                                break;
                                            default:
                                                u.m(uVar3.getRoot());
                                                break;
                                        }
                                    }
                                });
                                i2++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                com.amazon.android.amazonpay.api.a.f14611a.shutdown();
                return;
            case 2:
                AFj1sSDK.getCurrencyIso4217Code();
                return;
            case 3:
                com.facebook.appevents.a.a();
                return;
            case 4:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.e.f16023c = null;
                    String str = com.facebook.appevents.g.f16031c;
                    if (com.moengage.pushbase.a.w() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                        com.facebook.appevents.e.d(FlushReason.TIMER);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.e.class);
                    return;
                }
            case 5:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.f.L(com.facebook.appevents.e.f16022a);
                    com.facebook.appevents.e.f16022a = new com.bumptech.glide.load.model.y(1);
                    return;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.e.class);
                    return;
                }
            case 6:
                HashSet hashSet = new HashSet();
                com.bumptech.glide.load.model.y yVar = com.facebook.appevents.e.f16022a;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
                    try {
                        setD = com.facebook.appevents.e.f16022a.d();
                    } catch (Throwable th4) {
                        com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.e.class);
                    }
                    break;
                }
                Iterator it = setD.iterator();
                while (it.hasNext()) {
                    hashSet.add(((AccessTokenAppIdPair) it.next()).f15927a);
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    com.facebook.internal.q.k((String) it2.next(), true);
                }
                return;
            case 7:
                com.facebook.appevents.iap.r.f();
                return;
            case 8:
                AtomicBoolean atomicBoolean = com.facebook.internal.t.f16334c;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.internal.t.class)) {
                    return;
                }
                try {
                    try {
                        for (com.facebook.internal.s sVar : com.facebook.internal.t.b) {
                            synchronized (sVar) {
                                try {
                                    com.facebook.internal.t tVar = com.facebook.internal.t.f16333a;
                                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.internal.t.class)) {
                                        treeSetB = null;
                                    } else {
                                        try {
                                            treeSetB = tVar.b(sVar);
                                        } catch (Throwable th5) {
                                            com.facebook.internal.instrument.crashshield.a.a(th5, com.facebook.internal.t.class);
                                            treeSetB = null;
                                        }
                                    }
                                    if (treeSetB == null || treeSetB.isEmpty()) {
                                        switch (sVar.f16332a) {
                                            case 1:
                                                if (com.facebook.k.a().getApplicationInfo().targetSdkVersion >= 30) {
                                                    LogInstrumentation.w(com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.internal.t.class) ? null : "com.facebook.internal.t", "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
                                                }
                                                break;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                                break;
                            }
                        }
                        atomicBoolean.set(false);
                        return;
                    } catch (Throwable th7) {
                        atomicBoolean.set(false);
                        throw th7;
                    }
                } catch (Throwable th8) {
                    com.facebook.internal.instrument.crashshield.a.a(th8, com.facebook.internal.t.class);
                    return;
                }
            case 9:
                TaskQueue.dequeue();
                return;
            case 10:
                PayloadController.lambda$static$0();
                return;
            case 11:
                PayloadController.lambda$static$1();
                return;
            case 12:
                UiBackgroundListener.lambda$new$0();
                return;
            case 13:
                kotlin.jvm.internal.m.p = Long.valueOf(SystemClock.uptimeMillis());
                return;
            default:
                ArrayList arrayList = in.swiggy.android.perfkit.startup.internal.app_lifecycle.a.f62057a;
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((Function0) it3.next()).invoke();
                }
                arrayList.clear();
                return;
        }
    }
}
