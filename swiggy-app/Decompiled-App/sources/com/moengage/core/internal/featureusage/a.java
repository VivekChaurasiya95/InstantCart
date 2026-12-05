package com.moengage.core.internal.featureusage;

import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.model.p;
import com.facebook.appevents.f;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.config.a1;
import com.moengage.core.config.c0;
import com.moengage.core.config.d1;
import com.moengage.core.config.f0;
import com.moengage.core.config.g1;
import com.moengage.core.config.i;
import com.moengage.core.config.i0;
import com.moengage.core.config.k1;
import com.moengage.core.config.l;
import com.moengage.core.config.l0;
import com.moengage.core.config.n;
import com.moengage.core.config.o;
import com.moengage.core.config.o0;
import com.moengage.core.config.r0;
import com.moengage.core.config.s;
import com.moengage.core.config.t;
import com.moengage.core.config.t0;
import com.moengage.core.config.u0;
import com.moengage.core.config.w;
import com.moengage.core.config.x0;
import com.moengage.core.config.z;
import com.moengage.core.internal.executor.ExecutorServiceType;
import com.moengage.core.internal.executor.d;
import com.moengage.core.internal.logger.g;
import com.moengage.core.model.environment.MoEngageEnvironment;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24103a;

    public /* synthetic */ a(int i2) {
        this.f24103a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objNewCachedThreadPool;
        switch (this.f24103a) {
            case 0:
                return "Core_FeaturesUsageTracker setupUsageTracker(): ";
            case 1:
                return "Core_FeaturesUsageTracker addUsageInfo(): ";
            case 2:
                return "Core_FeaturesUsageTracker getUsage(): ";
            case 3:
                return "Core_FeaturesUsageTracker getUsage(): no need to sync feature usage";
            case 4:
                ExecutorServiceType executorServiceType = ExecutorServiceType.UNRESTRICTED_POOL_SIZE;
                com.google.android.gms.common.util.concurrent.a aVar = new com.google.android.gms.common.util.concurrent.a(f.C(null, null), 1);
                int i2 = d.f24084a[executorServiceType.ordinal()];
                if (i2 == 1) {
                    objNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
                } else if (i2 == 2) {
                    objNewCachedThreadPool = Executors.newFixedThreadPool(Integer.MAX_VALUE, aVar);
                } else {
                    if (i2 != 3) {
                        p.j();
                        return null;
                    }
                    objNewCachedThreadPool = Executors.newScheduledThreadPool(Integer.MAX_VALUE, aVar);
                }
                if (objNewCachedThreadPool != null) {
                    return objNewCachedThreadPool;
                }
                com.google.gson.internal.c.s("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
                return null;
            case 5:
                return new Handler(Looper.getMainLooper());
            case 6:
                return new com.moengage.core.internal.system.b();
            case 7:
                int i3 = com.moengage.core.internal.inapp.a.f24128a;
                return "Core_InAppManager loadInAppHandler() : InApp Module not present ";
            case 8:
                int i4 = com.moengage.core.internal.inbox.a.f24129a;
                return "Core_InboxManager loadInAppHandler() : Inbox Module not present ";
            case 9:
                try {
                    Class.forName("com.moengage.inbox.ui.internal.InboxUIHandlerImpl").newInstance();
                    break;
                } catch (Throwable unused) {
                    Lazy lazy = g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new a(10), 6);
                }
                return null;
            case 10:
                Lazy lazy2 = com.moengage.core.internal.inbox.ui.a.f24130a;
                return "Core_InboxUIManager loadHandler() : InboxUI module not found";
            case 11:
                return "Core_DeInitialisationHandler shouldDeInitializeSDK(): ";
            case 12:
                return "Core_EnvironmentHandler setupEnvironment() : No environment saved, will not switch";
            case 13:
                return "Core_EnvironmentHandler setupEnvironment() : environment has not switched.";
            case 14:
                return "Core_EnvironmentHandler setupEnvironment() : Environment switched, clearing data.";
            case 15:
                return "Core_EnvironmentHandler setupEnvironment() : data cleared.";
            case 16:
                return "Core_EnvironmentHandler setupEnvironment() : ";
            case 17:
                d1.Companion.getClass();
                a1.Companion.getClass();
                return new d1(new a1(false));
            case 18:
                f0.Companion.getClass();
                c0.Companion.getClass();
                c0 c0Var = new c0(false, "", "");
                z.Companion.getClass();
                z zVar = new z(false, false);
                i.Companion.getClass();
                return new f0(c0Var, zVar, true, new i(""));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                k1.Companion.getClass();
                return new k1(false);
            case 20:
                com.moengage.core.config.c.Companion.getClass();
                return com.moengage.core.config.b.a();
            case 21:
                w.Companion.getClass();
                return new w(MoEngageEnvironment.DEFAULT);
            case 22:
                l0.Companion.getClass();
                return new l0("");
            case 23:
                o0.Companion.getClass();
                i0.Companion.getClass();
                i0 i0Var = new i0(-1, -1, -1, false, true, true, false);
                l.Companion.getClass();
                l lVar = new l(true);
                r0.Companion.getClass();
                return new o0(20L, i0Var, lVar, new r0(false));
            case 24:
                s.Companion.getClass();
                return new s(3, false);
            case 25:
                g1.Companion.getClass();
                EmptyList emptyList = t.b;
                x0.Companion.getClass();
                return new g1(true, true, emptyList, new x0(t.f23974c, false));
            case 26:
                u0.Companion.getClass();
                return t0.a();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                o.Companion.getClass();
                return n.a();
            case 28:
                com.moengage.core.config.f.Companion.getClass();
                return new com.moengage.core.config.f(-1L, true, true);
            default:
                return "Core_InitialisationHandler setupModules(): ";
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f24103a = i2;
    }
}
