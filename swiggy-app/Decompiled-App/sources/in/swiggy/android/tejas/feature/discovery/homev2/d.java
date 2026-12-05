package in.swiggy.android.tejas.feature.discovery.homev2;

import android.content.SharedPreferences;
import android.os.Build;
import com.facebook.appevents.j;
import com.google.android.gms.maps.model.LatLng;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Response;
import defpackage.e;
import in.swiggy.android.tejas.feature.home.IDiscoveryAPI;
import in.swiggy.android.tejas.feature.home.IDiscoveryJsonApi;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.mobilenativefoundation.store.store5.f;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final c Companion = new c(0);
    private static final long MAX_TTL_IN_SEC = 300;
    private static final long MIN_TTL_IN_SEC = 60;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;
    private f discoveryStore;
    private boolean forceEnableCache;

    @NotNull
    private final IDiscoveryJsonApi jsonApi;
    private long maxTTLInMillis;
    private long minTTLInMillis;

    @NotNull
    private final kotlinx.coroutines.sync.a mutex;
    private volatile Pair<LatLng, Response> preloadedDiscoveryResponse;

    @NotNull
    private final IDiscoveryAPI protoApi;

    public d(IDiscoveryAPI iDiscoveryAPI, IDiscoveryJsonApi iDiscoveryJsonApi, in.swiggy.android.commons.utils.a aVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        sharedPreferences.getClass();
        this.protoApi = iDiscoveryAPI;
        this.jsonApi = iDiscoveryJsonApi;
        this.appBuildDetails = aVar;
        String string = sharedPreferences.getString("home_v2_min_ttl_in_sec", "60");
        long jU = j.U(60L, string == null ? "" : string);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.minTTLInMillis = timeUnit.toMillis(jU);
        String string2 = sharedPreferences.getString("home_v2_max_ttl_in_sec", ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT);
        this.maxTTLInMillis = timeUnit.toMillis(j.U(300L, string2 != null ? string2 : ""));
        this.mutex = kotlinx.coroutines.sync.d.a();
        this.minTTLInMillis = 60000L;
        this.maxTTLInMillis = 300000L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        DiscoveryStoreManager$deleteAllResponse$1 discoveryStoreManager$deleteAllResponse$1;
        if (continuationImpl instanceof DiscoveryStoreManager$deleteAllResponse$1) {
            discoveryStoreManager$deleteAllResponse$1 = (DiscoveryStoreManager$deleteAllResponse$1) continuationImpl;
            int i2 = discoveryStoreManager$deleteAllResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryStoreManager$deleteAllResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoveryStoreManager$deleteAllResponse$1 = new DiscoveryStoreManager$deleteAllResponse$1(this, continuationImpl);
            }
        } else {
            discoveryStoreManager$deleteAllResponse$1 = new DiscoveryStoreManager$deleteAllResponse$1(this, continuationImpl);
        }
        Object obj = discoveryStoreManager$deleteAllResponse$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = discoveryStoreManager$deleteAllResponse$1.label;
        if (i3 == 0) {
            l.b(obj);
            f fVar = this.discoveryStore;
            if (fVar != null) {
                discoveryStoreManager$deleteAllResponse$1.label = 1;
                if (((org.mobilenativefoundation.store.store5.impl.c) fVar).a() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        this.preloadedDiscoveryResponse = null;
        return Unit.f87273a;
    }

    public final Boolean b(long j2) {
        return Boolean.valueOf((j2 <= this.maxTTLInMillis && this.minTTLInMillis + 1 <= j2 && Build.VERSION.SDK_INT >= 28) || this.forceEnableCache);
    }

    public final void c(boolean z) {
        this.forceEnableCache = z;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8 A[PHI: r2 r10 r11
  0x00f8: PHI (r2v7 in.swiggy.android.tejas.feature.home.model.configs.a) = 
  (r2v4 in.swiggy.android.tejas.feature.home.model.configs.a)
  (r2v9 in.swiggy.android.tejas.feature.home.model.configs.a)
 binds: [B:43:0x00f5, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r10v5 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = (r10v2 in.swiggy.android.tejas.feature.home.IDiscoveryAPI), (r10v7 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) binds: [B:43:0x00f5, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r11v20 java.lang.Object) = (r11v19 java.lang.Object), (r11v1 java.lang.Object) binds: [B:43:0x00f5, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x010a A[PHI: r2 r10
  0x010a: PHI (r2v10 in.swiggy.android.tejas.feature.home.model.configs.a) = 
  (r2v4 in.swiggy.android.tejas.feature.home.model.configs.a)
  (r2v7 in.swiggy.android.tejas.feature.home.model.configs.a)
  (r2v12 in.swiggy.android.tejas.feature.home.model.configs.a)
 binds: [B:41:0x00e8, B:46:0x0107, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r10v8 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = 
  (r10v2 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
  (r10v5 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
  (r10v10 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
 binds: [B:41:0x00e8, B:46:0x0107, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0138 A[PHI: r2 r10
  0x0138: PHI (r2v13 in.swiggy.android.tejas.feature.home.model.configs.a) = 
  (r2v4 in.swiggy.android.tejas.feature.home.model.configs.a)
  (r2v15 in.swiggy.android.tejas.feature.home.model.configs.a)
 binds: [B:57:0x0135, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x0138: PHI (r10v12 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = (r10v2 in.swiggy.android.tejas.feature.home.IDiscoveryAPI), (r10v14 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) binds: [B:57:0x0135, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0146 A[PHI: r2 r10
  0x0146: PHI (r2v16 in.swiggy.android.tejas.feature.home.model.configs.a) = 
  (r2v13 in.swiggy.android.tejas.feature.home.model.configs.a)
  (r2v18 in.swiggy.android.tejas.feature.home.model.configs.a)
 binds: [B:60:0x0143, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x0146: PHI (r10v15 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = 
  (r10v12 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
  (r10v17 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
 binds: [B:60:0x0143, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(in.swiggy.android.tejas.feature.home.model.configs.a aVar, ContinuationImpl continuationImpl) {
        DiscoveryStoreManager$getAPIResponse$1 discoveryStoreManager$getAPIResponse$1;
        kotlinx.coroutines.flow.j jVar;
        in.swiggy.android.tejas.feature.home.model.configs.a aVar2;
        IDiscoveryAPI iDiscoveryAPI;
        in.swiggy.android.tejas.feature.home.model.configs.a aVar3;
        Object objA;
        Object objE;
        if (continuationImpl instanceof DiscoveryStoreManager$getAPIResponse$1) {
            discoveryStoreManager$getAPIResponse$1 = (DiscoveryStoreManager$getAPIResponse$1) continuationImpl;
            int i2 = discoveryStoreManager$getAPIResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryStoreManager$getAPIResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoveryStoreManager$getAPIResponse$1 = new DiscoveryStoreManager$getAPIResponse$1(this, continuationImpl);
            }
        } else {
            discoveryStoreManager$getAPIResponse$1 = new DiscoveryStoreManager$getAPIResponse$1(this, continuationImpl);
        }
        Object objF = discoveryStoreManager$getAPIResponse$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (discoveryStoreManager$getAPIResponse$1.label) {
            case 0:
                l.b(objF);
                Pair<LatLng, Response> pair = this.preloadedDiscoveryResponse;
                if (pair != null && ((LatLng) pair.f87263a).f21233a == aVar.b() && ((LatLng) pair.f87263a).b == aVar.c()) {
                    this.preloadedDiscoveryResponse = null;
                    jVar = new kotlinx.coroutines.flow.j(retrofit2.Response.success(pair.b), 1);
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    return jVar;
                }
                IDiscoveryAPI iDiscoveryAPI2 = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.protoApi : this.jsonApi;
                long jI = aVar.i();
                discoveryStoreManager$getAPIResponse$1.L$0 = aVar;
                discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI2;
                discoveryStoreManager$getAPIResponse$1.label = 1;
                Boolean boolB = b(jI);
                if (boolB != obj) {
                    aVar2 = aVar;
                    iDiscoveryAPI = iDiscoveryAPI2;
                    objF = boolB;
                    if (((Boolean) objF).booleanValue()) {
                        discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        discoveryStoreManager$getAPIResponse$1.label = 6;
                        if (f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1) != obj) {
                            discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                            discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                            discoveryStoreManager$getAPIResponse$1.label = 7;
                            if (a(discoveryStoreManager$getAPIResponse$1) != obj) {
                                discoveryStoreManager$getAPIResponse$1.L$0 = null;
                                discoveryStoreManager$getAPIResponse$1.L$1 = null;
                                discoveryStoreManager$getAPIResponse$1.label = 8;
                                objE = e(iDiscoveryAPI, aVar2, discoveryStoreManager$getAPIResponse$1);
                                if (objE != obj) {
                                    return objE;
                                }
                            }
                        }
                    } else if (aVar2.a()) {
                        discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        discoveryStoreManager$getAPIResponse$1.label = 2;
                        objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                        if (objF != obj) {
                            discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                            discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                            discoveryStoreManager$getAPIResponse$1.label = 3;
                            if (((org.mobilenativefoundation.store.store5.impl.c) ((f) objF)).a() != obj) {
                                discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                                discoveryStoreManager$getAPIResponse$1.L$1 = null;
                                discoveryStoreManager$getAPIResponse$1.label = 4;
                                objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                                if (objF != obj) {
                                    aVar3 = aVar2;
                                    discoveryStoreManager$getAPIResponse$1.L$0 = null;
                                    discoveryStoreManager$getAPIResponse$1.L$1 = null;
                                    discoveryStoreManager$getAPIResponse$1.label = 5;
                                    objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                                    if (objA == obj) {
                                        return objA;
                                    }
                                }
                            }
                        }
                    } else {
                        discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$1 = null;
                        discoveryStoreManager$getAPIResponse$1.label = 4;
                        objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                        if (objF != obj) {
                            aVar3 = aVar2;
                            discoveryStoreManager$getAPIResponse$1.L$0 = null;
                            discoveryStoreManager$getAPIResponse$1.L$1 = null;
                            discoveryStoreManager$getAPIResponse$1.label = 5;
                            objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                            if (objA == obj) {
                                return objA;
                            }
                        }
                    }
                }
                return obj;
            case 1:
                iDiscoveryAPI = (IDiscoveryAPI) discoveryStoreManager$getAPIResponse$1.L$1;
                aVar2 = (in.swiggy.android.tejas.feature.home.model.configs.a) discoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objF);
                if (((Boolean) objF).booleanValue()) {
                    discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                    discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                    discoveryStoreManager$getAPIResponse$1.label = 6;
                    if (f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1) != obj) {
                        discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        discoveryStoreManager$getAPIResponse$1.label = 7;
                        if (a(discoveryStoreManager$getAPIResponse$1) != obj) {
                            discoveryStoreManager$getAPIResponse$1.L$0 = null;
                            discoveryStoreManager$getAPIResponse$1.L$1 = null;
                            discoveryStoreManager$getAPIResponse$1.label = 8;
                            objE = e(iDiscoveryAPI, aVar2, discoveryStoreManager$getAPIResponse$1);
                            if (objE != obj) {
                                return objE;
                            }
                        }
                    }
                } else if (aVar2.a()) {
                    discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                    discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                    discoveryStoreManager$getAPIResponse$1.label = 2;
                    objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                    if (objF != obj) {
                        discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        discoveryStoreManager$getAPIResponse$1.label = 3;
                        if (((org.mobilenativefoundation.store.store5.impl.c) ((f) objF)).a() != obj) {
                            discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                            discoveryStoreManager$getAPIResponse$1.L$1 = null;
                            discoveryStoreManager$getAPIResponse$1.label = 4;
                            objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                            if (objF != obj) {
                                aVar3 = aVar2;
                                discoveryStoreManager$getAPIResponse$1.L$0 = null;
                                discoveryStoreManager$getAPIResponse$1.L$1 = null;
                                discoveryStoreManager$getAPIResponse$1.label = 5;
                                objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                                if (objA == obj) {
                                    return objA;
                                }
                            }
                        }
                    }
                } else {
                    discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                    discoveryStoreManager$getAPIResponse$1.L$1 = null;
                    discoveryStoreManager$getAPIResponse$1.label = 4;
                    objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                    if (objF != obj) {
                        aVar3 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$0 = null;
                        discoveryStoreManager$getAPIResponse$1.L$1 = null;
                        discoveryStoreManager$getAPIResponse$1.label = 5;
                        objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                        if (objA == obj) {
                            return objA;
                        }
                    }
                }
                return obj;
            case 2:
                iDiscoveryAPI = (IDiscoveryAPI) discoveryStoreManager$getAPIResponse$1.L$1;
                aVar2 = (in.swiggy.android.tejas.feature.home.model.configs.a) discoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objF);
                discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                discoveryStoreManager$getAPIResponse$1.label = 3;
                if (((org.mobilenativefoundation.store.store5.impl.c) ((f) objF)).a() != obj) {
                    discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                    discoveryStoreManager$getAPIResponse$1.L$1 = null;
                    discoveryStoreManager$getAPIResponse$1.label = 4;
                    objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                    if (objF != obj) {
                        aVar3 = aVar2;
                        discoveryStoreManager$getAPIResponse$1.L$0 = null;
                        discoveryStoreManager$getAPIResponse$1.L$1 = null;
                        discoveryStoreManager$getAPIResponse$1.label = 5;
                        objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                        if (objA == obj) {
                            return objA;
                        }
                    }
                }
                return obj;
            case 3:
                iDiscoveryAPI = (IDiscoveryAPI) discoveryStoreManager$getAPIResponse$1.L$1;
                aVar2 = (in.swiggy.android.tejas.feature.home.model.configs.a) discoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objF);
                discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                discoveryStoreManager$getAPIResponse$1.L$1 = null;
                discoveryStoreManager$getAPIResponse$1.label = 4;
                objF = f(iDiscoveryAPI, discoveryStoreManager$getAPIResponse$1);
                if (objF != obj) {
                    aVar3 = aVar2;
                    discoveryStoreManager$getAPIResponse$1.L$0 = null;
                    discoveryStoreManager$getAPIResponse$1.L$1 = null;
                    discoveryStoreManager$getAPIResponse$1.label = 5;
                    objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                    if (objA == obj) {
                        return objA;
                    }
                }
                return obj;
            case 4:
                aVar3 = (in.swiggy.android.tejas.feature.home.model.configs.a) discoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objF);
                discoveryStoreManager$getAPIResponse$1.L$0 = null;
                discoveryStoreManager$getAPIResponse$1.L$1 = null;
                discoveryStoreManager$getAPIResponse$1.label = 5;
                objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objF, aVar3, discoveryStoreManager$getAPIResponse$1);
                if (objA == obj) {
                    return obj;
                }
                return objA;
            case 5:
            case 8:
                l.b(objF);
                return objF;
            case 6:
                iDiscoveryAPI = (IDiscoveryAPI) discoveryStoreManager$getAPIResponse$1.L$1;
                aVar2 = (in.swiggy.android.tejas.feature.home.model.configs.a) discoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objF);
                discoveryStoreManager$getAPIResponse$1.L$0 = aVar2;
                discoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                discoveryStoreManager$getAPIResponse$1.label = 7;
                if (a(discoveryStoreManager$getAPIResponse$1) != obj) {
                    discoveryStoreManager$getAPIResponse$1.L$0 = null;
                    discoveryStoreManager$getAPIResponse$1.L$1 = null;
                    discoveryStoreManager$getAPIResponse$1.label = 8;
                    objE = e(iDiscoveryAPI, aVar2, discoveryStoreManager$getAPIResponse$1);
                    if (objE != obj) {
                        return objE;
                    }
                }
                return obj;
            case 7:
                iDiscoveryAPI = (IDiscoveryAPI) discoveryStoreManager$getAPIResponse$1.L$1;
                aVar2 = (in.swiggy.android.tejas.feature.home.model.configs.a) discoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objF);
                discoveryStoreManager$getAPIResponse$1.L$0 = null;
                discoveryStoreManager$getAPIResponse$1.L$1 = null;
                discoveryStoreManager$getAPIResponse$1.label = 8;
                objE = e(iDiscoveryAPI, aVar2, discoveryStoreManager$getAPIResponse$1);
                if (objE != obj) {
                    return obj;
                }
                return objE;
            default:
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object e(IDiscoveryAPI iDiscoveryAPI, in.swiggy.android.tejas.feature.home.model.configs.a aVar, ContinuationImpl continuationImpl) {
        DiscoveryStoreManager$getActiveAPIResponse$1 discoveryStoreManager$getActiveAPIResponse$1;
        Object homeListing;
        if (continuationImpl instanceof DiscoveryStoreManager$getActiveAPIResponse$1) {
            discoveryStoreManager$getActiveAPIResponse$1 = (DiscoveryStoreManager$getActiveAPIResponse$1) continuationImpl;
            int i2 = discoveryStoreManager$getActiveAPIResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryStoreManager$getActiveAPIResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoveryStoreManager$getActiveAPIResponse$1 = new DiscoveryStoreManager$getActiveAPIResponse$1(this, continuationImpl);
            }
        } else {
            discoveryStoreManager$getActiveAPIResponse$1 = new DiscoveryStoreManager$getActiveAPIResponse$1(this, continuationImpl);
        }
        DiscoveryStoreManager$getActiveAPIResponse$1 discoveryStoreManager$getActiveAPIResponse$2 = discoveryStoreManager$getActiveAPIResponse$1;
        Object obj = discoveryStoreManager$getActiveAPIResponse$2.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = discoveryStoreManager$getActiveAPIResponse$2.label;
        if (i3 == 0) {
            l.b(obj);
            double dB = aVar.b();
            double dC = aVar.c();
            Integer numD = aVar.d();
            String strE = aVar.e();
            String strH = aVar.h();
            String strG = aVar.g();
            Boolean boolL = aVar.l();
            String strJ = aVar.j();
            String strK = aVar.k();
            String strF = aVar.f();
            discoveryStoreManager$getActiveAPIResponse$2.L$0 = null;
            discoveryStoreManager$getActiveAPIResponse$2.L$1 = null;
            discoveryStoreManager$getActiveAPIResponse$2.L$2 = null;
            discoveryStoreManager$getActiveAPIResponse$2.I$0 = 0;
            discoveryStoreManager$getActiveAPIResponse$2.label = 1;
            homeListing = iDiscoveryAPI.getHomeListing(dB, dC, numD, strE, strH, strG, strJ, strK, boolL, strF, discoveryStoreManager$getActiveAPIResponse$2);
            if (homeListing == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            homeListing = obj;
        }
        return new kotlinx.coroutines.flow.j((retrofit2.Response) homeListing, 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(IDiscoveryAPI iDiscoveryAPI, ContinuationImpl continuationImpl) {
        DiscoveryStoreManager$getStore$1 discoveryStoreManager$getStore$1;
        kotlinx.coroutines.sync.a aVar;
        if (continuationImpl instanceof DiscoveryStoreManager$getStore$1) {
            discoveryStoreManager$getStore$1 = (DiscoveryStoreManager$getStore$1) continuationImpl;
            int i2 = discoveryStoreManager$getStore$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryStoreManager$getStore$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoveryStoreManager$getStore$1 = new DiscoveryStoreManager$getStore$1(this, continuationImpl);
            }
        } else {
            discoveryStoreManager$getStore$1 = new DiscoveryStoreManager$getStore$1(this, continuationImpl);
        }
        Object obj = discoveryStoreManager$getStore$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = discoveryStoreManager$getStore$1.label;
        int i4 = 0;
        int i5 = 1;
        if (i3 == 0) {
            l.b(obj);
            aVar = this.mutex;
            discoveryStoreManager$getStore$1.L$0 = iDiscoveryAPI;
            discoveryStoreManager$getStore$1.L$1 = null;
            discoveryStoreManager$getStore$1.L$2 = aVar;
            discoveryStoreManager$getStore$1.I$0 = 0;
            discoveryStoreManager$getStore$1.label = 1;
            if (aVar.a(discoveryStoreManager$getStore$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) discoveryStoreManager$getStore$1.L$2;
            IDiscoveryAPI iDiscoveryAPI2 = (IDiscoveryAPI) discoveryStoreManager$getStore$1.L$0;
            l.b(obj);
            aVar = aVar2;
            iDiscoveryAPI = iDiscoveryAPI2;
        }
        try {
            f fVarA = this.discoveryStore;
            if (fVarA == null) {
                fVarA = new org.mobilenativefoundation.store.store5.impl.a(new io.github.jamsesso.jsonlogic.evaluator.b(new org.mobilenativefoundation.store.store5.a(new org.mobilenativefoundation.store.store5.a(new DiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(this, iDiscoveryAPI, null), i5), i4))).a();
                this.discoveryStore = fVarA;
            }
            return fVarA;
        } finally {
            aVar.e(null);
        }
    }
}
