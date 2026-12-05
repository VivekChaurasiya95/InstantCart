package androidx.compose.foundation.relocation;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.compose.foundation.gestures.i;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.ui.focus.j;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.unit.m;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import defpackage.w;
import in.swiggy.android.analytics.newrelic.l;
import in.swiggy.android.application.h;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.k;
import kotlin.text.StringsKt;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.connection.ConnectPlan;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4473a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4475d;

    public /* synthetic */ f(int i2, Object obj, Object obj2, Object obj3) {
        this.f4473a = i2;
        this.b = obj;
        this.f4474c = obj2;
        this.f4475d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2;
        String strJ;
        int iQ;
        Object failure;
        int i3 = this.f4473a;
        strM = null;
        String strM = null;
        Object obj = this.f4475d;
        Object obj2 = this.f4474c;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                g gVar = (g) obj3;
                androidx.compose.ui.geometry.c cVarA1 = g.a1(gVar, (g1) obj2, (Function0) obj);
                if (cVarA1 == null) {
                    return null;
                }
                i iVar = gVar.o;
                if (m.b(iVar.v, -1L)) {
                    androidx.compose.foundation.internal.a.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return cVarA1.i(iVar.e1(cVarA1, iVar.b1(), 0L) ^ (-9223372034707292160L));
            case 1:
                ((androidx.compose.runtime.internal.a) obj3).a();
                AtomicInt atomicInt = (AtomicInt) ((androidx.compose.runtime.internal.b) obj2).f6553c;
                int i4 = ((Ref$IntRef) obj).f87427a;
                do {
                    i2 = atomicInt.get();
                } while (!atomicInt.compareAndSet(i2, ((i2 >>> 27) & 15) == i4 ? i2 - 1 : i2));
                return Unit.f87273a;
            case 2:
                return ((String) obj3) + " [ " + ((String) obj2) + " = " + obj + " ]";
            case 3:
                ((l) obj3).q("swiggy_generic_event", (String) obj2, (Map) obj);
                return Unit.f87273a;
            case 4:
                ((l) obj3).q("swiggy_page_load", (String) obj2, (HashMap) obj);
                return Unit.f87273a;
            case 5:
                h hVar = (h) obj3;
                Application application = (Application) obj2;
                Executor executor = (Executor) obj;
                if (!hVar.f30201l) {
                    hVar.f30202m = 1;
                    application.registerActivityLifecycleCallbacks(new com.moengage.core.internal.lifecycle.b(hVar, executor));
                    application.registerComponentCallbacks(new in.swiggy.android.application.g(hVar, executor));
                    hVar.f30201l = true;
                    executor.execute(new androidx.compose.ui.platform.l(3, new com.moengage.core.internal.data.userattributes.c(hVar, Resources.getSystem().getConfiguration().uiMode)));
                }
                return Unit.f87273a;
            case 6:
                j jVar = (j) obj2;
                r rVar = (r) obj;
                if (!((Boolean) ((h1) obj3).getValue()).booleanValue()) {
                    return Boolean.valueOf(r.a(rVar));
                }
                ((androidx.compose.ui.focus.m) jVar).c(false);
                return Unit.f87273a;
            case 7:
                Activity activity = (Activity) obj2;
                in.swiggy.android.perfkit.jankstats.internal.i iVar2 = (in.swiggy.android.perfkit.jankstats.internal.i) obj;
                com.moengage.core.internal.cache.b bVar = in.swiggy.android.perfkit.jankstats.b.f61868f;
                bVar.getClass();
                WeakReference weakReference = (WeakReference) bVar.f23997a.get((String) obj3);
                if ((weakReference != null ? (Activity) weakReference.get() : null) == activity && !activity.isDestroyed()) {
                    iVar2.s(activity);
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.perfkit.startup.internal.b bVar2 = (in.swiggy.android.perfkit.startup.internal.b) obj3;
                Activity activity2 = (Activity) obj2;
                String str = (String) obj;
                FragmentActivity fragmentActivity = activity2 instanceof FragmentActivity ? (FragmentActivity) activity2 : null;
                if (fragmentActivity != null) {
                    List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
                    fragments.getClass();
                    LifecycleOwner lifecycleOwnerC = in.swiggy.android.perfkit.startup.internal.b.c(fragments);
                    if (lifecycleOwnerC != null) {
                        String simpleName = lifecycleOwnerC.getClass().getSimpleName();
                        in.swiggy.android.perfkit.jankstats.f fVar = lifecycleOwnerC instanceof in.swiggy.android.perfkit.jankstats.f ? (in.swiggy.android.perfkit.jankstats.f) lifecycleOwnerC : null;
                        if (fVar == null || (strJ = fVar.j()) == null || (iQ = StringsKt.Q(strJ, '~', 0, 6)) < 0) {
                            strM = simpleName;
                        } else {
                            String strSubstring = strJ.substring(iQ + 1);
                            try {
                                k kVar = Result.b;
                                failure = Uri.parse(strSubstring).getQueryParameter("layout_type");
                            } catch (Throwable th) {
                                k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            String str2 = (String) (failure instanceof Result.Failure ? null : failure);
                            if (str2 != null) {
                                strM = w.m(simpleName, "~", str2);
                            } else {
                                strM = simpleName;
                            }
                        }
                    }
                    break;
                }
                in.swiggy.android.perfkit.utils.b bVar3 = bVar2.f62074c;
                String strN = w.n("onNextDraw: activity=", activity2.getLocalClassName(), " visibleFragment=", strM);
                bVar3.getClass();
                bVar3.b(PerfkitLogLevel.DEBUG, strN);
                Handler handler = (Handler) defpackage.j.f86954a.getF87262a();
                in.swiggy.android.perfkit.startup.internal.a aVar = new in.swiggy.android.perfkit.startup.internal.a(bVar2, activity2, str, strM);
                handler.getClass();
                Message messageObtain = Message.obtain(handler, new defpackage.i(aVar, 0));
                messageObtain.setAsynchronous(true);
                handler.sendMessageAtFrontOfQueue(messageObtain);
                return Unit.f87273a;
            default:
                return ConnectPlan.connectTls$lambda$0((CertificatePinner) obj3, (Handshake) obj2, (Address) obj);
        }
    }
}
