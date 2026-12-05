package in.swiggy.android.mxn.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.compose.ui.input.pointer.b0;
import androidx.concurrent.futures.q;
import com.google.android.gms.ads.internal.client.g0;
import com.google.android.gms.ads.internal.client.o2;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.client.y1;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbet;
import com.google.android.gms.internal.ads.zzbfv;
import com.google.android.gms.internal.ads.zzbta;
import com.google.common.util.concurrent.h;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f58265a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f58266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f58267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f58268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f58269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f58270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f58271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f58272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f58273j;

    public c(Context context, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commons.utils.a aVar) {
        context.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        aVar.getClass();
        this.f58265a = context;
        this.b = iFeatureFlags;
        this.f58266c = bVar;
        this.f58269f = new LinkedHashMap();
        e eVar = o0.f88175a;
        this.f58270g = n.a(m.f88127a);
        j0 j0VarB = k.b(0, 10, null, 4);
        this.f58271h = j0VarB;
        this.f58272i = i.c(j0VarB);
        this.f58273j = LazyKt.lazy(new d(this, 28));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final Object a(c cVar, String str, kotlin.coroutines.d dVar) {
        com.google.android.gms.ads.d dVar2;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = mVar;
        mVar.v(new b0(ref$ObjectRef, 8));
        com.google.android.gms.ads.d dVar3 = new com.google.android.gms.ads.d(cVar.f58265a, str);
        g0 g0Var = dVar3.b;
        try {
            g0Var.y0(new zzbta(new org.jose4j.jwa.e(ref$ObjectRef, cVar, str)));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.f("Failed to add google native ad listener", e2);
        }
        try {
            g0Var.Y(new o2(new b(ref$ObjectRef, cVar, str)));
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.e.f("Failed to set AdListener.", e3);
        }
        try {
            dVar2 = dVar3;
            try {
                g0Var.m(new zzbfv(4, false, -1, false, 1, null, false, 2, 0, false, 1 - 1));
            } catch (RemoteException e4) {
                e = e4;
                com.google.android.gms.ads.internal.util.client.e.f("Failed to specify native ad options", e);
            }
        } catch (RemoteException e5) {
            e = e5;
            dVar2 = dVar3;
        }
        com.google.android.gms.ads.e eVarA = dVar2.a();
        y1 y1Var = new y1();
        y1Var.f20142d.add("B3EEABB8EE11C2BE770B684D95219ECB");
        z1 z1Var = new z1(y1Var);
        Context context = eVarA.f20022a;
        zzbcv.zza(context);
        if (((Boolean) zzbet.zzc.zze()).booleanValue()) {
            if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlw)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.b.b.execute(new h(7, eVarA, z1Var));
            } else {
                try {
                    eVarA.b.L(r2.a(context, z1Var));
                } catch (RemoteException e6) {
                    com.google.android.gms.ads.internal.util.client.e.d("Failed to load ad.", e6);
                }
            }
        } else {
            eVarA.b.L(r2.a(context, z1Var));
        }
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public static final void b(c cVar, boolean z, Integer num, String str) {
        in.swiggy.android.analytics.newrelic.b bVar = cVar.f58266c;
        if (z) {
            bVar.a("google_ad_displayed", p0.e(new Pair("is_google_ad_displayed", Boolean.TRUE), new Pair("adUnitId", str)));
        } else if (num != null) {
            bVar.a("google_ad_loading_errors", p0.e(new Pair("google_ad_error_code", num), new Pair("adUnitId", str)));
        }
    }

    public final Object c(Context context, kotlin.coroutines.d dVar) throws Throwable {
        e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new GoogleAdsManagerV2$initializeSDK$2(this, context, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public final Object d(String str, SuspendLambda suspendLambda) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new GoogleAdsManagerV2$loadAdOnDemand$2(this, str, null), suspendLambda);
    }

    public final void e() {
        this.f58269f.clear();
        w.e("GoogleAdsManagerV2", "Resources released");
    }
}
