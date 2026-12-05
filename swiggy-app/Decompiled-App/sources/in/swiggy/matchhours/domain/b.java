package in.swiggy.matchhours.domain;

import androidx.concurrent.futures.q;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.matchhours.f;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.matchhours.data.a f85125a;
    public final in.swiggy.matchhours.state.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f85126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.matchhours.utils.c f85127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f85128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f85129f;

    public b(in.swiggy.matchhours.data.a aVar, in.swiggy.matchhours.state.c cVar, IFeatureFlags iFeatureFlags, in.swiggy.matchhours.utils.c cVar2) {
        cVar.getClass();
        iFeatureFlags.getClass();
        cVar2.getClass();
        this.f85125a = aVar;
        this.b = cVar;
        this.f85126c = iFeatureFlags;
        this.f85127d = cVar2;
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        this.f85128e = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(b bVar, Throwable th, long j2, ContinuationImpl continuationImpl) {
        MatchHourStatePollingUsecase$shouldRetry$1 matchHourStatePollingUsecase$shouldRetry$1;
        if (continuationImpl instanceof MatchHourStatePollingUsecase$shouldRetry$1) {
            matchHourStatePollingUsecase$shouldRetry$1 = (MatchHourStatePollingUsecase$shouldRetry$1) continuationImpl;
            int i2 = matchHourStatePollingUsecase$shouldRetry$1.f85105c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                matchHourStatePollingUsecase$shouldRetry$1.f85105c = i2 - Integer.MIN_VALUE;
            } else {
                matchHourStatePollingUsecase$shouldRetry$1 = new MatchHourStatePollingUsecase$shouldRetry$1(bVar, continuationImpl);
            }
        } else {
            matchHourStatePollingUsecase$shouldRetry$1 = new MatchHourStatePollingUsecase$shouldRetry$1(bVar, continuationImpl);
        }
        Object obj = matchHourStatePollingUsecase$shouldRetry$1.f85104a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = matchHourStatePollingUsecase$shouldRetry$1.f85105c;
        boolean z = true;
        if (i3 == 0) {
            l.b(obj);
            if (((th instanceof IOException) || (th instanceof HttpException)) && j2 < 3) {
                long jPow = (long) (Math.pow(2.0d, j2) * 1000.0d);
                matchHourStatePollingUsecase$shouldRetry$1.f85105c = 1;
                if (n.l(jPow, matchHourStatePollingUsecase$shouldRetry$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                z = false;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(boolean z, BusinessLine businessLine, ContinuationImpl continuationImpl) {
        MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1 matchHourStatePollingUsecase$fetchFromMultiEventAPI$1;
        if (continuationImpl instanceof MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1) {
            matchHourStatePollingUsecase$fetchFromMultiEventAPI$1 = (MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1) continuationImpl;
            int i2 = matchHourStatePollingUsecase$fetchFromMultiEventAPI$1.f85097c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                matchHourStatePollingUsecase$fetchFromMultiEventAPI$1.f85097c = i2 - Integer.MIN_VALUE;
            } else {
                matchHourStatePollingUsecase$fetchFromMultiEventAPI$1 = new MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1(this, continuationImpl);
            }
        } else {
            matchHourStatePollingUsecase$fetchFromMultiEventAPI$1 = new MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1(this, continuationImpl);
        }
        Object objB = matchHourStatePollingUsecase$fetchFromMultiEventAPI$1.f85096a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = matchHourStatePollingUsecase$fetchFromMultiEventAPI$1.f85097c;
        try {
            if (i3 == 0) {
                l.b(objB);
                Set set = this.f85127d.b;
                in.swiggy.matchhours.data.a aVar = this.f85125a;
                List listE0 = CollectionsKt.E0(set);
                matchHourStatePollingUsecase$fetchFromMultiEventAPI$1.f85097c = 1;
                objB = aVar.b(listE0, z, businessLine, matchHourStatePollingUsecase$fetchFromMultiEventAPI$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objB);
            }
            List events = ((f) objB).getEvents();
            if (events == null) {
                return EmptyList.f87280a;
            }
            List<in.swiggy.android.tejas.feature.matchhours.b> list = events;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (in.swiggy.android.tejas.feature.matchhours.b bVar : list) {
                Boolean live = bVar.getLive();
                boolean z2 = false;
                if ((live != null ? live.booleanValue() : false) || Intrinsics.e(bVar.getEventName(), in.swiggy.matchhours.utils.b.a(IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE))) {
                    z2 = true;
                }
                arrayList.add(new in.swiggy.android.tejas.feature.matchhours.c(Boolean.valueOf(z2), bVar.getOfferEndTimeSeconds(), bVar.getEventName()));
            }
            return arrayList;
        } catch (Exception e2) {
            w.l("MatchHourStatePollingUsecase", e2);
            return EmptyList.f87280a;
        }
    }

    public final void c(in.swiggy.android.tejas.feature.matchhours.d dVar, boolean z, BusinessLine businessLine) {
        u1 u1Var = this.f85129f;
        if (u1Var == null || !u1Var.a()) {
            this.f85129f = n.w(this.f85128e, null, null, new MatchHourStatePollingUsecase$invoke$1(this, dVar, z, businessLine, null), 3);
        }
    }
}
