package in.swiggy.android.tejas.feature.landing;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final ILandingResultAPI api;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorCheckerLanding;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformerLanding;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c exceptionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c landingTransformer;

    public a(d dVar, in.swiggy.android.tejas.commons.transformers.c cVar, e eVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        this.api = dVar;
        this.landingTransformer = cVar;
        this.exceptionTransformer = eVar;
        this.errorCheckerLanding = cVar2;
        this.errorTransformerLanding = cVar3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, String str3, String str4, Object obj, ContinuationImpl continuationImpl) {
        LandingManager$getCollectionV3$1 landingManager$getCollectionV3$1;
        if (continuationImpl instanceof LandingManager$getCollectionV3$1) {
            landingManager$getCollectionV3$1 = (LandingManager$getCollectionV3$1) continuationImpl;
            int i2 = landingManager$getCollectionV3$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getCollectionV3$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getCollectionV3$1 = new LandingManager$getCollectionV3$1(this, continuationImpl);
            }
        } else {
            landingManager$getCollectionV3$1 = new LandingManager$getCollectionV3$1(this, continuationImpl);
        }
        LandingManager$getCollectionV3$1 landingManager$getCollectionV3$2 = landingManager$getCollectionV3$1;
        Object collectionV3 = landingManager$getCollectionV3$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getCollectionV3$2.label;
        try {
            if (i3 == 0) {
                l.b(collectionV3);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getCollectionV3$2.L$0 = null;
                landingManager$getCollectionV3$2.L$1 = null;
                landingManager$getCollectionV3$2.L$2 = null;
                landingManager$getCollectionV3$2.L$3 = null;
                landingManager$getCollectionV3$2.L$4 = null;
                landingManager$getCollectionV3$2.label = 1;
                collectionV3 = iLandingResultAPI.getCollectionV3(str, str2, str3, str4, obj, landingManager$getCollectionV3$2);
                if (collectionV3 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(collectionV3);
            }
            return r.INSTANCE.b((Response) collectionV3, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(String str, String str2, Object obj, ContinuationImpl continuationImpl) {
        LandingManager$getFavorites$1 landingManager$getFavorites$1;
        if (continuationImpl instanceof LandingManager$getFavorites$1) {
            landingManager$getFavorites$1 = (LandingManager$getFavorites$1) continuationImpl;
            int i2 = landingManager$getFavorites$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getFavorites$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getFavorites$1 = new LandingManager$getFavorites$1(this, continuationImpl);
            }
        } else {
            landingManager$getFavorites$1 = new LandingManager$getFavorites$1(this, continuationImpl);
        }
        Object favorites = landingManager$getFavorites$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getFavorites$1.label;
        try {
            if (i3 == 0) {
                l.b(favorites);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getFavorites$1.L$0 = null;
                landingManager$getFavorites$1.L$1 = null;
                landingManager$getFavorites$1.L$2 = null;
                landingManager$getFavorites$1.label = 1;
                favorites = iLandingResultAPI.getFavorites(str, str2, obj, landingManager$getFavorites$1);
                if (favorites == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(favorites);
            }
            return r.INSTANCE.b((Response) favorites, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final Object c(String str, double d2, double d3, in.swiggy.android.tejas.feature.listing.pagination.model.a aVar, Object obj, String str2, String str3, Map map, Boolean bool, in.swiggy.android.tejas.feature.common.a aVar2, ContinuationImpl continuationImpl) {
        LandingManager$getFeatureCollection$1 landingManager$getFeatureCollection$1;
        ?? r2;
        if (continuationImpl instanceof LandingManager$getFeatureCollection$1) {
            landingManager$getFeatureCollection$1 = (LandingManager$getFeatureCollection$1) continuationImpl;
            int i2 = landingManager$getFeatureCollection$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getFeatureCollection$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getFeatureCollection$1 = new LandingManager$getFeatureCollection$1(this, continuationImpl);
            }
        } else {
            landingManager$getFeatureCollection$1 = new LandingManager$getFeatureCollection$1(this, continuationImpl);
        }
        Object obj2 = landingManager$getFeatureCollection$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getFeatureCollection$1.label;
        try {
            if (i3 == 0) {
                l.b(obj2);
                ILandingResultAPI iLandingResultAPI = this.api;
                String nextOffset = aVar != null ? aVar.getNextOffset() : null;
                landingManager$getFeatureCollection$1.L$0 = null;
                landingManager$getFeatureCollection$1.L$1 = null;
                landingManager$getFeatureCollection$1.L$2 = null;
                landingManager$getFeatureCollection$1.L$3 = null;
                landingManager$getFeatureCollection$1.L$4 = null;
                landingManager$getFeatureCollection$1.L$5 = null;
                landingManager$getFeatureCollection$1.L$6 = null;
                landingManager$getFeatureCollection$1.L$7 = null;
                landingManager$getFeatureCollection$1.L$8 = null;
                landingManager$getFeatureCollection$1.D$0 = d2;
                landingManager$getFeatureCollection$1.D$1 = d3;
                landingManager$getFeatureCollection$1.label = 1;
                LandingManager$getFeatureCollection$1 landingManager$getFeatureCollection$2 = landingManager$getFeatureCollection$1;
                r2 = 0;
                try {
                    Object featureCollection = iLandingResultAPI.getFeatureCollection(str, d2, d3, null, nextOffset, obj, str2, str3, map, bool, aVar2, landingManager$getFeatureCollection$2);
                    if (featureCollection == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj2 = featureCollection;
                    r2 = r2;
                } catch (Exception e2) {
                    e = e2;
                    s qVar = (s) this.exceptionTransformer.transform(e);
                    if (qVar == null) {
                        qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
                    }
                    return new g(qVar, r2, r2, 30);
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj2);
                r2 = 0;
            }
            return r.INSTANCE.b((Response) obj2, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e3) {
            e = e3;
            r2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(String str, String str2, String str3, String str4, in.swiggy.android.tejas.feature.restaurant.model.d dVar, ContinuationImpl continuationImpl) {
        LandingManager$getFoodReelsData$1 landingManager$getFoodReelsData$1;
        if (continuationImpl instanceof LandingManager$getFoodReelsData$1) {
            landingManager$getFoodReelsData$1 = (LandingManager$getFoodReelsData$1) continuationImpl;
            int i2 = landingManager$getFoodReelsData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getFoodReelsData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getFoodReelsData$1 = new LandingManager$getFoodReelsData$1(this, continuationImpl);
            }
        } else {
            landingManager$getFoodReelsData$1 = new LandingManager$getFoodReelsData$1(this, continuationImpl);
        }
        LandingManager$getFoodReelsData$1 landingManager$getFoodReelsData$2 = landingManager$getFoodReelsData$1;
        Object foodReelsData = landingManager$getFoodReelsData$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getFoodReelsData$2.label;
        try {
            if (i3 == 0) {
                l.b(foodReelsData);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getFoodReelsData$2.L$0 = null;
                landingManager$getFoodReelsData$2.L$1 = null;
                landingManager$getFoodReelsData$2.L$2 = null;
                landingManager$getFoodReelsData$2.L$3 = null;
                landingManager$getFoodReelsData$2.L$4 = null;
                landingManager$getFoodReelsData$2.label = 1;
                foodReelsData = iLandingResultAPI.getFoodReelsData(str, str2, str3, str4, dVar, landingManager$getFoodReelsData$2);
                if (foodReelsData == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(foodReelsData);
            }
            return r.INSTANCE.b((Response) foodReelsData, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object f(String str, String str2, Object obj, ContinuationImpl continuationImpl) {
        LandingManager$getHiddenRestaurants$1 landingManager$getHiddenRestaurants$1;
        if (continuationImpl instanceof LandingManager$getHiddenRestaurants$1) {
            landingManager$getHiddenRestaurants$1 = (LandingManager$getHiddenRestaurants$1) continuationImpl;
            int i2 = landingManager$getHiddenRestaurants$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getHiddenRestaurants$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getHiddenRestaurants$1 = new LandingManager$getHiddenRestaurants$1(this, continuationImpl);
            }
        } else {
            landingManager$getHiddenRestaurants$1 = new LandingManager$getHiddenRestaurants$1(this, continuationImpl);
        }
        Object hiddenRestaurants = landingManager$getHiddenRestaurants$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getHiddenRestaurants$1.label;
        try {
            if (i3 == 0) {
                l.b(hiddenRestaurants);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getHiddenRestaurants$1.L$0 = null;
                landingManager$getHiddenRestaurants$1.L$1 = null;
                landingManager$getHiddenRestaurants$1.L$2 = null;
                landingManager$getHiddenRestaurants$1.label = 1;
                hiddenRestaurants = iLandingResultAPI.getHiddenRestaurants(str, str2, obj, landingManager$getHiddenRestaurants$1);
                if (hiddenRestaurants == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(hiddenRestaurants);
            }
            return r.INSTANCE.b((Response) hiddenRestaurants, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object g(String str, String str2, Object obj, ContinuationImpl continuationImpl) {
        LandingManager$getIrctcData$1 landingManager$getIrctcData$1;
        if (continuationImpl instanceof LandingManager$getIrctcData$1) {
            landingManager$getIrctcData$1 = (LandingManager$getIrctcData$1) continuationImpl;
            int i2 = landingManager$getIrctcData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getIrctcData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getIrctcData$1 = new LandingManager$getIrctcData$1(this, continuationImpl);
            }
        } else {
            landingManager$getIrctcData$1 = new LandingManager$getIrctcData$1(this, continuationImpl);
        }
        Object irctcData = landingManager$getIrctcData$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getIrctcData$1.label;
        try {
            if (i3 == 0) {
                l.b(irctcData);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getIrctcData$1.L$0 = null;
                landingManager$getIrctcData$1.L$1 = null;
                landingManager$getIrctcData$1.L$2 = null;
                landingManager$getIrctcData$1.label = 1;
                irctcData = iLandingResultAPI.getIrctcData(str, str2, obj, landingManager$getIrctcData$1);
                if (irctcData == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(irctcData);
            }
            return r.INSTANCE.b((Response) irctcData, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object h(String str, String str2, String str3, String str4, String str5, String str6, ContinuationImpl continuationImpl) {
        LandingManager$getItemCollectionV1$1 landingManager$getItemCollectionV1$1;
        if (continuationImpl instanceof LandingManager$getItemCollectionV1$1) {
            landingManager$getItemCollectionV1$1 = (LandingManager$getItemCollectionV1$1) continuationImpl;
            int i2 = landingManager$getItemCollectionV1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getItemCollectionV1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getItemCollectionV1$1 = new LandingManager$getItemCollectionV1$1(this, continuationImpl);
            }
        } else {
            landingManager$getItemCollectionV1$1 = new LandingManager$getItemCollectionV1$1(this, continuationImpl);
        }
        LandingManager$getItemCollectionV1$1 landingManager$getItemCollectionV1$2 = landingManager$getItemCollectionV1$1;
        Object itemCollectionV1 = landingManager$getItemCollectionV1$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getItemCollectionV1$2.label;
        try {
            if (i3 == 0) {
                l.b(itemCollectionV1);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getItemCollectionV1$2.L$0 = null;
                landingManager$getItemCollectionV1$2.L$1 = null;
                landingManager$getItemCollectionV1$2.L$2 = null;
                landingManager$getItemCollectionV1$2.L$3 = null;
                landingManager$getItemCollectionV1$2.L$4 = null;
                landingManager$getItemCollectionV1$2.L$5 = null;
                landingManager$getItemCollectionV1$2.label = 1;
                itemCollectionV1 = iLandingResultAPI.getItemCollectionV1(str, str2, str3, str4, str5, str6, landingManager$getItemCollectionV1$2);
                if (itemCollectionV1 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(itemCollectionV1);
            }
            return r.INSTANCE.b((Response) itemCollectionV1, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object i(String str, String str2, String str3, Object obj, kotlin.coroutines.d dVar) {
        LandingManager$getItemCollectionV2$1 landingManager$getItemCollectionV2$1;
        if (dVar instanceof LandingManager$getItemCollectionV2$1) {
            landingManager$getItemCollectionV2$1 = (LandingManager$getItemCollectionV2$1) dVar;
            int i2 = landingManager$getItemCollectionV2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getItemCollectionV2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getItemCollectionV2$1 = new LandingManager$getItemCollectionV2$1(this, dVar);
            }
        } else {
            landingManager$getItemCollectionV2$1 = new LandingManager$getItemCollectionV2$1(this, dVar);
        }
        LandingManager$getItemCollectionV2$1 landingManager$getItemCollectionV2$2 = landingManager$getItemCollectionV2$1;
        Object itemCollectionV2 = landingManager$getItemCollectionV2$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getItemCollectionV2$2.label;
        try {
            if (i3 == 0) {
                l.b(itemCollectionV2);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getItemCollectionV2$2.L$0 = null;
                landingManager$getItemCollectionV2$2.L$1 = null;
                landingManager$getItemCollectionV2$2.L$2 = null;
                landingManager$getItemCollectionV2$2.L$3 = null;
                landingManager$getItemCollectionV2$2.L$4 = null;
                landingManager$getItemCollectionV2$2.label = 1;
                itemCollectionV2 = iLandingResultAPI.getItemCollectionV2(str, str2, str3, null, obj, landingManager$getItemCollectionV2$2);
                if (itemCollectionV2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(itemCollectionV2);
            }
            return r.INSTANCE.b((Response) itemCollectionV2, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(String str, String str2, String str3, Object obj, ContinuationImpl continuationImpl) {
        LandingManager$getMealCollection$1 landingManager$getMealCollection$1;
        if (continuationImpl instanceof LandingManager$getMealCollection$1) {
            landingManager$getMealCollection$1 = (LandingManager$getMealCollection$1) continuationImpl;
            int i2 = landingManager$getMealCollection$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingManager$getMealCollection$1.label = i2 - Integer.MIN_VALUE;
            } else {
                landingManager$getMealCollection$1 = new LandingManager$getMealCollection$1(this, continuationImpl);
            }
        } else {
            landingManager$getMealCollection$1 = new LandingManager$getMealCollection$1(this, continuationImpl);
        }
        LandingManager$getMealCollection$1 landingManager$getMealCollection$2 = landingManager$getMealCollection$1;
        Object mealCollection = landingManager$getMealCollection$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingManager$getMealCollection$2.label;
        try {
            if (i3 == 0) {
                l.b(mealCollection);
                ILandingResultAPI iLandingResultAPI = this.api;
                landingManager$getMealCollection$2.L$0 = null;
                landingManager$getMealCollection$2.L$1 = null;
                landingManager$getMealCollection$2.L$2 = null;
                landingManager$getMealCollection$2.L$3 = null;
                landingManager$getMealCollection$2.L$4 = null;
                landingManager$getMealCollection$2.label = 1;
                mealCollection = iLandingResultAPI.getMealCollection(str, str2, str3, null, obj, landingManager$getMealCollection$2);
                if (mealCollection == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(mealCollection);
            }
            return r.INSTANCE.b((Response) mealCollection, this.errorCheckerLanding, this.landingTransformer, this.errorTransformerLanding);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }
}
