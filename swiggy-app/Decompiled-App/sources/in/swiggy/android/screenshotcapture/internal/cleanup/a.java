package in.swiggy.android.screenshotcapture.internal.cleanup;

import android.content.SharedPreferences;
import com.google.android.play.core.integrity.d;
import com.newrelic.agent.android.payload.PayloadController;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.k7;
import in.swiggy.android.screenshotcapture.internal.f;
import in.swiggy.android.screenshotcapture.internal.store.e;
import in.swiggy.android.screenshotcapture.internal.store.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.cachemanager.datacleaner.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f63058a;
    public final in.swiggy.android.screenshotcapture.internal.config.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f63059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f63060d;

    public a(i iVar, in.swiggy.android.screenshotcapture.internal.config.a aVar, f fVar, d dVar) {
        fVar.getClass();
        this.f63058a = iVar;
        this.b = aVar;
        this.f63059c = fVar;
        this.f63060d = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3 A[PHI: r1 r4
  0x00a3: PHI (r1v6 java.lang.Object) = (r1v5 java.lang.Object), (r1v1 java.lang.Object) binds: [B:34:0x00a0, B:19:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r4v7 in.swiggy.android.screenshotcapture.kit.a) = (r4v6 in.swiggy.android.screenshotcapture.kit.a), (r4v10 in.swiggy.android.screenshotcapture.kit.a) binds: [B:34:0x00a0, B:19:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r11.a(r2) == r3) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (r1.i(r2) == r3) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(a aVar, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotDataCleaner$cleanQueue$1 screenshotDataCleaner$cleanQueue$1;
        in.swiggy.android.screenshotcapture.kit.a aVar2;
        d dVar;
        long jB;
        int iA;
        i iVar;
        long j2;
        if (continuationImpl instanceof ScreenshotDataCleaner$cleanQueue$1) {
            screenshotDataCleaner$cleanQueue$1 = (ScreenshotDataCleaner$cleanQueue$1) continuationImpl;
            int i2 = screenshotDataCleaner$cleanQueue$1.f63057d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotDataCleaner$cleanQueue$1.f63057d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotDataCleaner$cleanQueue$1 = new ScreenshotDataCleaner$cleanQueue$1(aVar, continuationImpl);
            }
        } else {
            screenshotDataCleaner$cleanQueue$1 = new ScreenshotDataCleaner$cleanQueue$1(aVar, continuationImpl);
        }
        Object objH = screenshotDataCleaner$cleanQueue$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotDataCleaner$cleanQueue$1.f63057d;
        if (i3 == 0) {
            l.b(objH);
            in.swiggy.android.screenshotcapture.kit.a aVarA = aVar.b.a();
            boolean z = aVarA.f63315a;
            i iVar2 = aVar.f63058a;
            if (z) {
                screenshotDataCleaner$cleanQueue$1.f63055a = aVarA;
                screenshotDataCleaner$cleanQueue$1.f63057d = 2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (androidx.room.util.a.f(iVar2.f63220a.f63195a, screenshotDataCleaner$cleanQueue$1, new k7(2, jCurrentTimeMillis, jCurrentTimeMillis - PayloadController.PAYLOAD_REQUEUE_PERIOD_MS), false, true) != coroutineSingletons) {
                    aVar2 = aVarA;
                    i iVar3 = aVar.f63058a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    screenshotDataCleaner$cleanQueue$1.f63055a = aVar2;
                    screenshotDataCleaner$cleanQueue$1.f63057d = 3;
                    objH = iVar3.h(jCurrentTimeMillis2, screenshotDataCleaner$cleanQueue$1);
                    if (objH != coroutineSingletons) {
                        e eVar = (e) objH;
                        dVar = aVar.f63060d;
                        jB = eVar.b();
                        iA = eVar.a();
                        if (iA > 0) {
                            dVar.l("screenshot_expired_cleared", p0.g(new Pair("total_bytes", Long.valueOf(jB)), new Pair("count", Integer.valueOf(iA))));
                        }
                        iVar = aVar.f63058a;
                        j2 = aVar2.f63322i;
                        screenshotDataCleaner$cleanQueue$1.f63055a = null;
                        screenshotDataCleaner$cleanQueue$1.f63057d = 4;
                        if (iVar.c(j2, screenshotDataCleaner$cleanQueue$1) != coroutineSingletons) {
                            i iVar4 = aVar.f63058a;
                            screenshotDataCleaner$cleanQueue$1.f63055a = null;
                            screenshotDataCleaner$cleanQueue$1.f63057d = 5;
                        }
                    }
                }
            } else {
                screenshotDataCleaner$cleanQueue$1.f63055a = null;
                screenshotDataCleaner$cleanQueue$1.f63057d = 1;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            l.b(objH);
            return Unit.f87273a;
        }
        if (i3 == 2) {
            aVar2 = screenshotDataCleaner$cleanQueue$1.f63055a;
            l.b(objH);
            i iVar5 = aVar.f63058a;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            screenshotDataCleaner$cleanQueue$1.f63055a = aVar2;
            screenshotDataCleaner$cleanQueue$1.f63057d = 3;
            objH = iVar5.h(jCurrentTimeMillis3, screenshotDataCleaner$cleanQueue$1);
            if (objH != coroutineSingletons) {
                e eVar2 = (e) objH;
                dVar = aVar.f63060d;
                jB = eVar2.b();
                iA = eVar2.a();
                if (iA > 0) {
                    dVar.l("screenshot_expired_cleared", p0.g(new Pair("total_bytes", Long.valueOf(jB)), new Pair("count", Integer.valueOf(iA))));
                }
                iVar = aVar.f63058a;
                j2 = aVar2.f63322i;
                screenshotDataCleaner$cleanQueue$1.f63055a = null;
                screenshotDataCleaner$cleanQueue$1.f63057d = 4;
                if (iVar.c(j2, screenshotDataCleaner$cleanQueue$1) != coroutineSingletons) {
                    i iVar6 = aVar.f63058a;
                    screenshotDataCleaner$cleanQueue$1.f63055a = null;
                    screenshotDataCleaner$cleanQueue$1.f63057d = 5;
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 3) {
            aVar2 = screenshotDataCleaner$cleanQueue$1.f63055a;
            l.b(objH);
            e eVar3 = (e) objH;
            dVar = aVar.f63060d;
            jB = eVar3.b();
            iA = eVar3.a();
            if (iA > 0) {
                dVar.l("screenshot_expired_cleared", p0.g(new Pair("total_bytes", Long.valueOf(jB)), new Pair("count", Integer.valueOf(iA))));
            }
            iVar = aVar.f63058a;
            j2 = aVar2.f63322i;
            screenshotDataCleaner$cleanQueue$1.f63055a = null;
            screenshotDataCleaner$cleanQueue$1.f63057d = 4;
            if (iVar.c(j2, screenshotDataCleaner$cleanQueue$1) != coroutineSingletons) {
                i iVar7 = aVar.f63058a;
                screenshotDataCleaner$cleanQueue$1.f63055a = null;
                screenshotDataCleaner$cleanQueue$1.f63057d = 5;
            }
            return coroutineSingletons;
        }
        if (i3 == 4) {
            l.b(objH);
            i iVar8 = aVar.f63058a;
            screenshotDataCleaner$cleanQueue$1.f63055a = null;
            screenshotDataCleaner$cleanQueue$1.f63057d = 5;
        } else {
            if (i3 != 5) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objH);
        }
        f fVar = aVar.f63059c;
        synchronized (fVar.b) {
            try {
                String strC = fVar.c();
                Set<String> setKeySet = fVar.f63099a.getAll().keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    String str = (String) obj;
                    str.getClass();
                    if (!f.a(str, strC)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    SharedPreferences.Editor editorEdit = fVar.f63099a.edit();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        editorEdit.remove((String) it.next());
                    }
                    editorEdit.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.cachemanager.datacleaner.a
    public final void clean() {
        try {
            n.y(new ScreenshotDataCleaner$clean$1(this, null));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("ScreenshotDataCleaner", e3);
        }
    }
}
