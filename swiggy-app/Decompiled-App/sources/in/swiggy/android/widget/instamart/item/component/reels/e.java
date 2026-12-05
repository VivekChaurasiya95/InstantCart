package in.swiggy.android.widget.instamart.item.component.reels;

import android.content.Context;
import androidx.concurrent.futures.q;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.cache.h;
import com.google.android.exoplayer2.upstream.cache.p;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commonsui.view.video.VideoCache;
import in.swiggy.android.tejas.r;
import in.swiggy.android.widget.dish.compose.factory.j;
import in.swiggy.android.widget.instamart.item.component.l0;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f74033g = {r.ERROR_CODE_BAD_REQUEST, r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN, r.ERROR_CODE_INTERNAL_SECONDARY, 404, 410};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f74034h = LazyKt.lazy(new l0(2));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f74035a = n.a(kotlin.coroutines.g.c(n.d(), (z) f74034h.getF87262a()).plus(new c0("ImReelsPrecache")));
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.exoplayer2.util.r f74036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f74037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f74038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f74039f;

    public e() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        mapSynchronizedMap.getClass();
        this.b = mapSynchronizedMap;
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        setSynchronizedSet.getClass();
        this.f74037d = setSynchronizedSet;
        Set setSynchronizedSet2 = Collections.synchronizedSet(new HashSet());
        setSynchronizedSet2.getClass();
        this.f74038e = setSynchronizedSet2;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        mapSynchronizedMap2.getClass();
        this.f74039f = mapSynchronizedMap2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.Map] */
    public static final Object a(e eVar, String str, Context context, ContinuationImpl continuationImpl) {
        ImReelsVideoPrecacheHelper$runPrecacheTask$1 imReelsVideoPrecacheHelper$runPrecacheTask$1;
        p videoCache;
        boolean z;
        if (continuationImpl instanceof ImReelsVideoPrecacheHelper$runPrecacheTask$1) {
            imReelsVideoPrecacheHelper$runPrecacheTask$1 = (ImReelsVideoPrecacheHelper$runPrecacheTask$1) continuationImpl;
            int i2 = imReelsVideoPrecacheHelper$runPrecacheTask$1.f74018d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                imReelsVideoPrecacheHelper$runPrecacheTask$1.f74018d = i2 - Integer.MIN_VALUE;
            } else {
                imReelsVideoPrecacheHelper$runPrecacheTask$1 = new ImReelsVideoPrecacheHelper$runPrecacheTask$1(eVar, continuationImpl);
            }
        } else {
            imReelsVideoPrecacheHelper$runPrecacheTask$1 = new ImReelsVideoPrecacheHelper$runPrecacheTask$1(eVar, continuationImpl);
        }
        Object obj = imReelsVideoPrecacheHelper$runPrecacheTask$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = imReelsVideoPrecacheHelper$runPrecacheTask$1.f74018d;
        try {
            if (i3 == 0) {
                l.b(obj);
                if (eVar.f74037d.contains(str)) {
                    return Unit.f87273a;
                }
                VideoCache videoCache2 = VideoCache.INSTANCE;
                synchronized (videoCache2) {
                    videoCache = videoCache2.getInstance(context);
                }
                com.google.android.exoplayer2.util.r rVar = eVar.f74036c;
                if (rVar == null) {
                    rVar = new com.google.android.exoplayer2.util.r(4, false);
                    rVar.b = videoCache;
                    com.google.android.exoplayer2.ext.okhttp.a aVarA = in.swiggy.android.commonsui.exoplayer.datasource.b.a();
                    aVarA.f17204c = LoggingConstants.THREE_DS_ANDROID;
                    rVar.f19748d = aVarA;
                    rVar.f19746a = 2;
                    eVar.f74036c = rVar;
                }
                synchronized (videoCache) {
                    com.google.android.exoplayer2.util.c.i(!videoCache.f19551i);
                    h hVarK = videoCache.f19545c.K(str);
                    z = hVarK != null && hVarK.a(0L, FileUtils.ONE_MB) >= FileUtils.ONE_MB;
                }
                if (z) {
                    eVar.f74037d.add(str);
                    return Unit.f87273a;
                }
                in.swiggy.android.widget.cart.crouton.compose.p pVar = new in.swiggy.android.widget.cart.crouton.compose.p(23, rVar, str);
                imReelsVideoPrecacheHelper$runPrecacheTask$1.f74016a = str;
                imReelsVideoPrecacheHelper$runPrecacheTask$1.f74018d = 1;
                if (kotlinx.coroutines.f.f(EmptyCoroutineContext.f87364a, pVar, imReelsVideoPrecacheHelper$runPrecacheTask$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = imReelsVideoPrecacheHelper$runPrecacheTask$1.f74016a;
                l.b(obj);
            }
            eVar.f74037d.add(str);
            eVar = eVar.f74039f;
            eVar.remove(str);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            th = th;
            int i4 = 0;
            while (true) {
                if (th != null && i4 < 8) {
                    if (!(th instanceof MalformedURLException) && !(th instanceof IllegalArgumentException) && !(th instanceof UnsupportedOperationException) && !(th instanceof HttpDataSource$CleartextNotPermittedException)) {
                        if (th instanceof HttpDataSource$InvalidResponseCodeException) {
                            if (x.s(((HttpDataSource$InvalidResponseCodeException) th).b, f74033g)) {
                            }
                        }
                        Throwable cause = th.getCause();
                        if (cause != th) {
                            i4++;
                            th = cause;
                        }
                    }
                    eVar.f74038e.add(str);
                }
                synchronized (eVar.f74039f) {
                    try {
                        Integer num = (Integer) eVar.f74039f.get(str);
                        eVar.f74039f.put(str, new Integer((num != null ? num.intValue() : 0) + 1));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return Unit.f87273a;
    }

    public final void b(Context context, List list) {
        ArrayList arrayList;
        boolean zContainsKey;
        context.getClass();
        list.getClass();
        if (list.isEmpty() || !n.u(this.f74035a)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        LinkedHashSet linkedHashSet = new LinkedHashSet(list);
        synchronized (this.b) {
            arrayList = new ArrayList();
            Iterator it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                g1 g1Var = (g1) entry.getValue();
                if (!linkedHashSet.contains(str)) {
                    it.remove();
                    arrayList.add(g1Var);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((g1) it2.next()).e(null);
        }
        Iterator it3 = linkedHashSet.iterator();
        it3.getClass();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            if (!this.f74037d.contains(str2) && !this.f74038e.contains(str2)) {
                Integer num = (Integer) this.f74039f.get(str2);
                if ((num != null ? num.intValue() : 0) < 3) {
                    synchronized (this.b) {
                        zContainsKey = this.b.containsKey(str2);
                    }
                    if (zContainsKey) {
                        continue;
                    } else {
                        u1 u1VarW = n.w(this.f74035a, null, CoroutineStart.LAZY, new ImReelsVideoPrecacheHelper$precache$job$1(this, str2, applicationContext, null), 1);
                        synchronized (this.b) {
                            this.b.put(str2, u1VarW);
                        }
                        u1VarW.E(new j(7, this, str2, u1VarW));
                        u1VarW.start();
                    }
                } else {
                    continue;
                }
            }
        }
    }
}
