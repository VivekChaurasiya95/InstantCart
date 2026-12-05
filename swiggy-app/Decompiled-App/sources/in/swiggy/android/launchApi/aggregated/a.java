package in.swiggy.android.launchApi.aggregated;

import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f55367a;
    public final in.swiggy.android.imshoppinglist.databinding.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f55368c;

    public a(c cVar, in.swiggy.android.imshoppinglist.databinding.f fVar, in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f55367a = cVar;
        this.b = fVar;
        this.f55368c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.android.tejas.oldapi.network.requests.e eVar, LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) {
        AggregateLaunchManager$fireAggregatedLaunchApi$1 aggregateLaunchManager$fireAggregatedLaunchApi$1;
        if (continuationImpl instanceof AggregateLaunchManager$fireAggregatedLaunchApi$1) {
            aggregateLaunchManager$fireAggregatedLaunchApi$1 = (AggregateLaunchManager$fireAggregatedLaunchApi$1) continuationImpl;
            int i2 = aggregateLaunchManager$fireAggregatedLaunchApi$1.f55362c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aggregateLaunchManager$fireAggregatedLaunchApi$1.f55362c = i2 - Integer.MIN_VALUE;
            } else {
                aggregateLaunchManager$fireAggregatedLaunchApi$1 = new AggregateLaunchManager$fireAggregatedLaunchApi$1(this, continuationImpl);
            }
        } else {
            aggregateLaunchManager$fireAggregatedLaunchApi$1 = new AggregateLaunchManager$fireAggregatedLaunchApi$1(this, continuationImpl);
        }
        Object objA = aggregateLaunchManager$fireAggregatedLaunchApi$1.f55361a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aggregateLaunchManager$fireAggregatedLaunchApi$1.f55362c;
        in.swiggy.android.analytics.newrelic.b bVar = this.f55368c;
        try {
            if (i3 == 0) {
                l.b(objA);
                c cVar = this.f55367a;
                aggregateLaunchManager$fireAggregatedLaunchApi$1.f55362c = 1;
                objA = cVar.a(linkedHashMap, eVar, aggregateLaunchManager$fireAggregatedLaunchApi$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objA;
            if (fVar instanceof h) {
                d dVar = (d) ((h) fVar).c();
                Integer statusCode = dVar.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 0) {
                    Iterator it = ((Set) this.b.b).iterator();
                    while (it.hasNext()) {
                        ((in.swiggy.android.launchApi.a) it.next()).a(dVar);
                    }
                    return dVar;
                }
                c();
                return dVar;
            }
            if (!(fVar instanceof g)) {
                throw new NoWhenBranchMatchedException();
            }
            String strB = ((g) fVar).b();
            if (strB == null) {
                strB = "";
            }
            Pair pair = new Pair("error-message", strB);
            Integer numC = ((g) fVar).c();
            String strValueOf = numC != null ? String.valueOf(numC.intValue()) : null;
            if (strValueOf == null) {
                strValueOf = "";
            }
            bVar.h("launch-proto-errors", p0.g(pair, new Pair("status_code", strValueOf), new Pair("source", LoggingConstants.FAILURE)));
            c();
            return null;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            bVar.h("launch-proto-errors", p0.g(new Pair("error-message", message != null ? message : ""), new Pair("source", LogLevel.EXCEPTION)));
            w.l("AggregateLaunchManager", e3);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(in.swiggy.android.tejas.oldapi.network.requests.e eVar, LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) {
        AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1 aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1;
        Integer statusCode;
        if (continuationImpl instanceof AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1) {
            aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1 = (AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1) continuationImpl;
            int i2 = aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1.f55364c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1.f55364c = i2 - Integer.MIN_VALUE;
            } else {
                aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1 = new AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1(this, continuationImpl);
            }
        } else {
            aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1 = new AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1(this, continuationImpl);
        }
        Object objA = aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1.f55363a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1.f55364c;
        try {
            if (i3 == 0) {
                l.b(objA);
                c cVar = this.f55367a;
                aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1.f55364c = 1;
                objA = cVar.b.a(linkedHashMap, eVar, aggregateLaunchManager$fireAggregatedLaunchLegacyApi$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            Response response = (Response) objA;
            if (!response.isSuccessful()) {
                c();
                return null;
            }
            d dVar = (d) response.body();
            if (dVar != null && (statusCode = dVar.getStatusCode()) != null && statusCode.intValue() == 0) {
                Iterator it = ((Set) this.b.b).iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.launchApi.a) it.next()).a(dVar);
                }
                return dVar;
            }
            c();
            return dVar;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("AggregateLaunchManager", e3);
            return null;
        }
    }

    public final void c() {
        Iterator it = ((Set) this.b.b).iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.launchApi.a) it.next()).b();
        }
    }
}
