package in.swiggy.android.tejas.feature.discovery.food;

import android.content.SharedPreferences;
import android.os.Build;
import com.facebook.appevents.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e;
import in.swiggy.android.tejas.feature.home.IDiscoveryAPI;
import in.swiggy.android.tejas.feature.home.IDiscoveryJsonApi;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.mobilenativefoundation.store.store5.f;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final c Companion = new c(0);
    private static final long MAX_TTL_IN_SEC = 300;
    private static final long MIN_TTL_IN_SEC = 60;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;
    private f foodDiscoveryStore;
    private boolean forceEnableCache;

    @NotNull
    private final IDiscoveryJsonApi jsonApi;
    private long maxTTLInMillis;
    private long minTTLInMillis;

    @NotNull
    private final kotlinx.coroutines.sync.a mutex;

    @NotNull
    private final IDiscoveryAPI protoApi;

    public d(IDiscoveryAPI iDiscoveryAPI, IDiscoveryJsonApi iDiscoveryJsonApi, in.swiggy.android.commons.utils.a aVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        sharedPreferences.getClass();
        this.protoApi = iDiscoveryAPI;
        this.jsonApi = iDiscoveryJsonApi;
        this.appBuildDetails = aVar;
        String string = sharedPreferences.getString("food_min_ttl_in_sec", "60");
        long jU = j.U(60L, string == null ? "" : string);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.minTTLInMillis = timeUnit.toMillis(jU);
        String string2 = sharedPreferences.getString("food_max_ttl_in_sec", ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT);
        this.maxTTLInMillis = timeUnit.toMillis(j.U(300L, string2 != null ? string2 : ""));
        this.mutex = kotlinx.coroutines.sync.d.a();
        this.minTTLInMillis = 60000L;
        this.maxTTLInMillis = 300000L;
    }

    public final Boolean a(long j2) {
        return Boolean.valueOf((j2 <= this.maxTTLInMillis && this.minTTLInMillis + 1 <= j2 && Build.VERSION.SDK_INT >= 28) || this.forceEnableCache);
    }

    public final void b(boolean z) {
        this.forceEnableCache = z;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce A[PHI: r2 r8 r9
  0x00ce: PHI (r2v7 in.swiggy.android.tejas.feature.home.model.configs.b) = 
  (r2v4 in.swiggy.android.tejas.feature.home.model.configs.b)
  (r2v9 in.swiggy.android.tejas.feature.home.model.configs.b)
 binds: [B:33:0x00ca, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x00ce: PHI (r8v5 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = (r8v2 in.swiggy.android.tejas.feature.home.IDiscoveryAPI), (r8v7 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) binds: [B:33:0x00ca, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x00ce: PHI (r9v18 java.lang.Object) = (r9v17 java.lang.Object), (r9v1 java.lang.Object) binds: [B:33:0x00ca, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0 A[PHI: r2 r8
  0x00e0: PHI (r2v10 in.swiggy.android.tejas.feature.home.model.configs.b) = 
  (r2v4 in.swiggy.android.tejas.feature.home.model.configs.b)
  (r2v7 in.swiggy.android.tejas.feature.home.model.configs.b)
  (r2v12 in.swiggy.android.tejas.feature.home.model.configs.b)
 binds: [B:31:0x00bd, B:36:0x00dd, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r8v8 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = 
  (r8v2 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
  (r8v5 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
  (r8v10 in.swiggy.android.tejas.feature.home.IDiscoveryAPI)
 binds: [B:31:0x00bd, B:36:0x00dd, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e A[PHI: r2 r8
  0x010e: PHI (r2v13 in.swiggy.android.tejas.feature.home.model.configs.b) = 
  (r2v4 in.swiggy.android.tejas.feature.home.model.configs.b)
  (r2v15 in.swiggy.android.tejas.feature.home.model.configs.b)
 binds: [B:47:0x010b, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x010e: PHI (r8v12 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = (r8v2 in.swiggy.android.tejas.feature.home.IDiscoveryAPI), (r8v14 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) binds: [B:47:0x010b, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:58:0x012a A[PHI: r2 r8
  0x012a: PHI (r2v16 in.swiggy.android.tejas.feature.home.model.configs.b) = 
  (r2v13 in.swiggy.android.tejas.feature.home.model.configs.b)
  (r2v18 in.swiggy.android.tejas.feature.home.model.configs.b)
 binds: [B:56:0x0127, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x012a: PHI (r8v15 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) = (r8v12 in.swiggy.android.tejas.feature.home.IDiscoveryAPI), (r8v17 in.swiggy.android.tejas.feature.home.IDiscoveryAPI) binds: [B:56:0x0127, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(in.swiggy.android.tejas.feature.home.model.configs.b bVar, ContinuationImpl continuationImpl) {
        FoodDiscoveryStoreManager$getAPIResponse$1 foodDiscoveryStoreManager$getAPIResponse$1;
        in.swiggy.android.tejas.feature.home.model.configs.b bVar2;
        IDiscoveryAPI iDiscoveryAPI;
        in.swiggy.android.tejas.feature.home.model.configs.b bVar3;
        Object objA;
        f fVar;
        Object objA2;
        Object objD;
        if (continuationImpl instanceof FoodDiscoveryStoreManager$getAPIResponse$1) {
            foodDiscoveryStoreManager$getAPIResponse$1 = (FoodDiscoveryStoreManager$getAPIResponse$1) continuationImpl;
            int i2 = foodDiscoveryStoreManager$getAPIResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryStoreManager$getAPIResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryStoreManager$getAPIResponse$1 = new FoodDiscoveryStoreManager$getAPIResponse$1(this, continuationImpl);
            }
        } else {
            foodDiscoveryStoreManager$getAPIResponse$1 = new FoodDiscoveryStoreManager$getAPIResponse$1(this, continuationImpl);
        }
        Object objE = foodDiscoveryStoreManager$getAPIResponse$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (foodDiscoveryStoreManager$getAPIResponse$1.label) {
            case 0:
                l.b(objE);
                IDiscoveryAPI iDiscoveryAPI2 = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g() ? this.protoApi : this.jsonApi;
                long jG = bVar.g();
                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar;
                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI2;
                foodDiscoveryStoreManager$getAPIResponse$1.label = 1;
                Boolean boolA = a(jG);
                if (boolA != obj) {
                    bVar2 = bVar;
                    iDiscoveryAPI = iDiscoveryAPI2;
                    objE = boolA;
                    if (((Boolean) objE).booleanValue()) {
                        e.INSTANCE.getClass();
                        e.g();
                        if (bVar2.a()) {
                            foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                            foodDiscoveryStoreManager$getAPIResponse$1.label = 2;
                            objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                            if (objE != obj) {
                                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                                foodDiscoveryStoreManager$getAPIResponse$1.label = 3;
                                if (((org.mobilenativefoundation.store.store5.impl.c) ((f) objE)).a() != obj) {
                                    foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                                    foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                                    foodDiscoveryStoreManager$getAPIResponse$1.label = 4;
                                    objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                                    if (objE != obj) {
                                        bVar3 = bVar2;
                                        foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                                        foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                                        foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                                        objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                                        if (objA == obj) {
                                            return objA;
                                        }
                                    }
                                }
                            }
                        } else {
                            foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                            foodDiscoveryStoreManager$getAPIResponse$1.label = 4;
                            objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                            if (objE != obj) {
                                bVar3 = bVar2;
                                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                                foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                                objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                                if (objA == obj) {
                                    return objA;
                                }
                            }
                        }
                    } else {
                        foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                        foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        foodDiscoveryStoreManager$getAPIResponse$1.label = 6;
                        if (e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1) != obj) {
                            foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                            foodDiscoveryStoreManager$getAPIResponse$1.label = 7;
                            fVar = this.foodDiscoveryStore;
                            if (fVar != null || (objA2 = ((org.mobilenativefoundation.store.store5.impl.c) fVar).a()) != obj) {
                                objA2 = Unit.f87273a;
                            }
                            if (objA2 != obj) {
                                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                                foodDiscoveryStoreManager$getAPIResponse$1.label = 8;
                                objD = d(iDiscoveryAPI, bVar2, foodDiscoveryStoreManager$getAPIResponse$1);
                                if (objD != obj) {
                                    return objD;
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                iDiscoveryAPI = (IDiscoveryAPI) foodDiscoveryStoreManager$getAPIResponse$1.L$1;
                bVar2 = (in.swiggy.android.tejas.feature.home.model.configs.b) foodDiscoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objE);
                if (((Boolean) objE).booleanValue()) {
                    e.INSTANCE.getClass();
                    e.g();
                    if (bVar2.a()) {
                        foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                        foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        foodDiscoveryStoreManager$getAPIResponse$1.label = 2;
                        objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                        if (objE != obj) {
                            foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                            foodDiscoveryStoreManager$getAPIResponse$1.label = 3;
                            if (((org.mobilenativefoundation.store.store5.impl.c) ((f) objE)).a() != obj) {
                                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                                foodDiscoveryStoreManager$getAPIResponse$1.label = 4;
                                objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                                if (objE != obj) {
                                    bVar3 = bVar2;
                                    foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                                    foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                                    foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                                    objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                                    if (objA == obj) {
                                        return objA;
                                    }
                                }
                            }
                        }
                    } else {
                        foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                        foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                        foodDiscoveryStoreManager$getAPIResponse$1.label = 4;
                        objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                        if (objE != obj) {
                            bVar3 = bVar2;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                            foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                            objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                            if (objA == obj) {
                                return objA;
                            }
                        }
                    }
                } else {
                    foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                    foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                    foodDiscoveryStoreManager$getAPIResponse$1.label = 6;
                    if (e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1) != obj) {
                        foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                        foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                        foodDiscoveryStoreManager$getAPIResponse$1.label = 7;
                        fVar = this.foodDiscoveryStore;
                        if (fVar != null) {
                            objA2 = Unit.f87273a;
                        } else {
                            objA2 = Unit.f87273a;
                        }
                        if (objA2 != obj) {
                            foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                            foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                            foodDiscoveryStoreManager$getAPIResponse$1.label = 8;
                            objD = d(iDiscoveryAPI, bVar2, foodDiscoveryStoreManager$getAPIResponse$1);
                            if (objD != obj) {
                                return objD;
                            }
                        }
                    }
                }
                return obj;
            case 2:
                iDiscoveryAPI = (IDiscoveryAPI) foodDiscoveryStoreManager$getAPIResponse$1.L$1;
                bVar2 = (in.swiggy.android.tejas.feature.home.model.configs.b) foodDiscoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objE);
                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                foodDiscoveryStoreManager$getAPIResponse$1.label = 3;
                if (((org.mobilenativefoundation.store.store5.impl.c) ((f) objE)).a() != obj) {
                    foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                    foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                    foodDiscoveryStoreManager$getAPIResponse$1.label = 4;
                    objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                    if (objE != obj) {
                        bVar3 = bVar2;
                        foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                        foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                        foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                        objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                        if (objA == obj) {
                            return objA;
                        }
                    }
                }
                return obj;
            case 3:
                iDiscoveryAPI = (IDiscoveryAPI) foodDiscoveryStoreManager$getAPIResponse$1.L$1;
                bVar2 = (in.swiggy.android.tejas.feature.home.model.configs.b) foodDiscoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objE);
                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                foodDiscoveryStoreManager$getAPIResponse$1.label = 4;
                objE = e(iDiscoveryAPI, foodDiscoveryStoreManager$getAPIResponse$1);
                if (objE != obj) {
                    bVar3 = bVar2;
                    foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                    foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                    foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                    objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                    if (objA == obj) {
                        return objA;
                    }
                }
                return obj;
            case 4:
                bVar3 = (in.swiggy.android.tejas.feature.home.model.configs.b) foodDiscoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objE);
                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                foodDiscoveryStoreManager$getAPIResponse$1.label = 5;
                objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((f) objE, bVar3, foodDiscoveryStoreManager$getAPIResponse$1);
                if (objA == obj) {
                    return obj;
                }
                return objA;
            case 5:
            case 8:
                l.b(objE);
                return objE;
            case 6:
                iDiscoveryAPI = (IDiscoveryAPI) foodDiscoveryStoreManager$getAPIResponse$1.L$1;
                bVar2 = (in.swiggy.android.tejas.feature.home.model.configs.b) foodDiscoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objE);
                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = bVar2;
                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = iDiscoveryAPI;
                foodDiscoveryStoreManager$getAPIResponse$1.label = 7;
                fVar = this.foodDiscoveryStore;
                if (fVar != null) {
                    objA2 = Unit.f87273a;
                } else {
                    objA2 = Unit.f87273a;
                }
                if (objA2 != obj) {
                    foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                    foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                    foodDiscoveryStoreManager$getAPIResponse$1.label = 8;
                    objD = d(iDiscoveryAPI, bVar2, foodDiscoveryStoreManager$getAPIResponse$1);
                    if (objD != obj) {
                        return objD;
                    }
                }
                return obj;
            case 7:
                iDiscoveryAPI = (IDiscoveryAPI) foodDiscoveryStoreManager$getAPIResponse$1.L$1;
                bVar2 = (in.swiggy.android.tejas.feature.home.model.configs.b) foodDiscoveryStoreManager$getAPIResponse$1.L$0;
                l.b(objE);
                foodDiscoveryStoreManager$getAPIResponse$1.L$0 = null;
                foodDiscoveryStoreManager$getAPIResponse$1.L$1 = null;
                foodDiscoveryStoreManager$getAPIResponse$1.label = 8;
                objD = d(iDiscoveryAPI, bVar2, foodDiscoveryStoreManager$getAPIResponse$1);
                if (objD != obj) {
                    return obj;
                }
                return objD;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b4, code lost:
    
        if (r1 == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x010e, code lost:
    
        if (r1 == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0152, code lost:
    
        if (r1 == r2) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(IDiscoveryAPI iDiscoveryAPI, in.swiggy.android.tejas.feature.home.model.configs.b bVar, ContinuationImpl continuationImpl) {
        FoodDiscoveryStoreManager$getActiveAPIResponse$1 foodDiscoveryStoreManager$getActiveAPIResponse$1;
        Response response;
        if (continuationImpl instanceof FoodDiscoveryStoreManager$getActiveAPIResponse$1) {
            foodDiscoveryStoreManager$getActiveAPIResponse$1 = (FoodDiscoveryStoreManager$getActiveAPIResponse$1) continuationImpl;
            int i2 = foodDiscoveryStoreManager$getActiveAPIResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryStoreManager$getActiveAPIResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryStoreManager$getActiveAPIResponse$1 = new FoodDiscoveryStoreManager$getActiveAPIResponse$1(this, continuationImpl);
            }
        } else {
            foodDiscoveryStoreManager$getActiveAPIResponse$1 = new FoodDiscoveryStoreManager$getActiveAPIResponse$1(this, continuationImpl);
        }
        FoodDiscoveryStoreManager$getActiveAPIResponse$1 foodDiscoveryStoreManager$getActiveAPIResponse$2 = foodDiscoveryStoreManager$getActiveAPIResponse$1;
        Object foodListing = foodDiscoveryStoreManager$getActiveAPIResponse$2.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = foodDiscoveryStoreManager$getActiveAPIResponse$2.label;
        int i4 = 1;
        if (i3 == 0) {
            l.b(foodListing);
            if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).a() == AppType.Toing) {
                double dB = bVar.b();
                double dC = bVar.c();
                boolean zJ = bVar.j();
                boolean zH = bVar.h();
                Boolean boolK = bVar.k();
                Object objE = bVar.e();
                boolean zM = bVar.m();
                String strD = bVar.d();
                boolean zI = bVar.i();
                foodDiscoveryStoreManager$getActiveAPIResponse$2.L$0 = null;
                foodDiscoveryStoreManager$getActiveAPIResponse$2.L$1 = null;
                foodDiscoveryStoreManager$getActiveAPIResponse$2.L$2 = null;
                foodDiscoveryStoreManager$getActiveAPIResponse$2.I$0 = 0;
                foodDiscoveryStoreManager$getActiveAPIResponse$2.label = 1;
                foodListing = iDiscoveryAPI.getToingFoodListing(dB, dC, zJ, zH, boolK, objE, zM, strD, zI, foodDiscoveryStoreManager$getActiveAPIResponse$2);
            } else {
                i4 = 1;
                if (bVar.l()) {
                    double dB2 = bVar.b();
                    double dC2 = bVar.c();
                    boolean zJ2 = bVar.j();
                    boolean zH2 = bVar.h();
                    Boolean boolK2 = bVar.k();
                    Object objE2 = bVar.e();
                    boolean zM2 = bVar.m();
                    String strD2 = bVar.d();
                    boolean zL = bVar.l();
                    boolean zI2 = bVar.i();
                    String strF = bVar.f();
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.L$0 = null;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.L$1 = null;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.L$2 = null;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.I$0 = 0;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.label = 2;
                    foodListing = iDiscoveryAPI.getFoodListingV2(dB2, dC2, zJ2, zH2, boolK2, objE2, zM2, strD2, zL, zI2, strF, foodDiscoveryStoreManager$getActiveAPIResponse$2);
                } else {
                    double dB3 = bVar.b();
                    double dC3 = bVar.c();
                    boolean zJ3 = bVar.j();
                    boolean zH3 = bVar.h();
                    Boolean boolK3 = bVar.k();
                    Object objE3 = bVar.e();
                    boolean zM3 = bVar.m();
                    String strD3 = bVar.d();
                    boolean zI3 = bVar.i();
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.L$0 = null;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.L$1 = null;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.L$2 = null;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.I$0 = 0;
                    foodDiscoveryStoreManager$getActiveAPIResponse$2.label = 3;
                    foodListing = iDiscoveryAPI.getFoodListing(dB3, dC3, zJ3, zH3, boolK3, objE3, zM3, strD3, zI3, foodDiscoveryStoreManager$getActiveAPIResponse$2);
                }
            }
            return obj;
        }
        if (i3 == 1) {
            l.b(foodListing);
            response = (Response) foodListing;
        } else if (i3 == 2) {
            l.b(foodListing);
            i4 = 1;
            response = (Response) foodListing;
        } else {
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(foodListing);
            i4 = 1;
            response = (Response) foodListing;
        }
        return new kotlinx.coroutines.flow.j(response, i4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(IDiscoveryAPI iDiscoveryAPI, ContinuationImpl continuationImpl) {
        FoodDiscoveryStoreManager$getStore$1 foodDiscoveryStoreManager$getStore$1;
        kotlinx.coroutines.sync.a aVar;
        if (continuationImpl instanceof FoodDiscoveryStoreManager$getStore$1) {
            foodDiscoveryStoreManager$getStore$1 = (FoodDiscoveryStoreManager$getStore$1) continuationImpl;
            int i2 = foodDiscoveryStoreManager$getStore$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryStoreManager$getStore$1.label = i2 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryStoreManager$getStore$1 = new FoodDiscoveryStoreManager$getStore$1(this, continuationImpl);
            }
        } else {
            foodDiscoveryStoreManager$getStore$1 = new FoodDiscoveryStoreManager$getStore$1(this, continuationImpl);
        }
        Object obj = foodDiscoveryStoreManager$getStore$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = foodDiscoveryStoreManager$getStore$1.label;
        int i4 = 0;
        int i5 = 1;
        if (i3 == 0) {
            l.b(obj);
            aVar = this.mutex;
            foodDiscoveryStoreManager$getStore$1.L$0 = iDiscoveryAPI;
            foodDiscoveryStoreManager$getStore$1.L$1 = null;
            foodDiscoveryStoreManager$getStore$1.L$2 = aVar;
            foodDiscoveryStoreManager$getStore$1.I$0 = 0;
            foodDiscoveryStoreManager$getStore$1.label = 1;
            if (aVar.a(foodDiscoveryStoreManager$getStore$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) foodDiscoveryStoreManager$getStore$1.L$2;
            IDiscoveryAPI iDiscoveryAPI2 = (IDiscoveryAPI) foodDiscoveryStoreManager$getStore$1.L$0;
            l.b(obj);
            aVar = aVar2;
            iDiscoveryAPI = iDiscoveryAPI2;
        }
        try {
            f fVarA = this.foodDiscoveryStore;
            if (fVarA == null) {
                fVarA = new org.mobilenativefoundation.store.store5.impl.a(new io.github.jamsesso.jsonlogic.evaluator.b(new org.mobilenativefoundation.store.store5.a(new org.mobilenativefoundation.store.store5.a(new FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(this, iDiscoveryAPI, null), i5), i4))).a();
                this.foodDiscoveryStore = fVarA;
            }
            return fVarA;
        } finally {
            aVar.e(null);
        }
    }
}
