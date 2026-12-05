package in.swiggy.android.nux.network;

import in.swiggy.android.tejas.api.c;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.feature.landing.ILandingResultAPI;
import in.swiggy.android.tejas.feature.landing.d;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f60864a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f60865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f60866d;

    public b(d dVar, a aVar, e eVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.f60864a = dVar;
        this.b = aVar;
        this.f60865c = cVar;
        this.f60866d = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final Object a(String str, double d2, double d3, String str2, Map map, ContinuationImpl continuationImpl) {
        NuxManager$getPostSignUpApiData$1 nuxManager$getPostSignUpApiData$1;
        ?? r2;
        if (continuationImpl instanceof NuxManager$getPostSignUpApiData$1) {
            nuxManager$getPostSignUpApiData$1 = (NuxManager$getPostSignUpApiData$1) continuationImpl;
            int i2 = nuxManager$getPostSignUpApiData$1.f60862c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nuxManager$getPostSignUpApiData$1.f60862c = i2 - Integer.MIN_VALUE;
            } else {
                nuxManager$getPostSignUpApiData$1 = new NuxManager$getPostSignUpApiData$1(this, continuationImpl);
            }
        } else {
            nuxManager$getPostSignUpApiData$1 = new NuxManager$getPostSignUpApiData$1(this, continuationImpl);
        }
        Object obj = nuxManager$getPostSignUpApiData$1.f60861a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = nuxManager$getPostSignUpApiData$1.f60862c;
        a aVar = null;
        try {
            if (i3 == 0) {
                l.b(obj);
                d dVar = this.f60864a;
                nuxManager$getPostSignUpApiData$1.f60862c = 1;
                NuxManager$getPostSignUpApiData$1 nuxManager$getPostSignUpApiData$2 = nuxManager$getPostSignUpApiData$1;
                r2 = 0;
                try {
                    Object featureCollection$default = ILandingResultAPI.getFeatureCollection$default(dVar, str, d2, d3, null, null, null, null, str2, map, null, null, nuxManager$getPostSignUpApiData$2, 1536, null);
                    if (featureCollection$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = featureCollection$default;
                    r2 = r2;
                } catch (Exception e2) {
                    e = e2;
                    return new g(e.a(e), r2, r2, 30);
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                r2 = 0;
            }
            r rVar = r.INSTANCE;
            c cVar = this.f60865c;
            aVar = this.b;
            return rVar.b((Response) obj, cVar, aVar, this.f60866d);
        } catch (Exception e3) {
            e = e3;
            r2 = aVar;
        }
    }
}
