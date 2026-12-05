package in.swiggy.matchhours.domain;

import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.matchhours.utils.f;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$startPollingFlow$1", f = "MatchHourStatePollingUsecase.kt", l = {76, 85, 87, 89, 90}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "Lin/swiggy/android/tejas/feature/matchhours/c;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourStatePollingUsecase$startPollingFlow$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85106a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f85107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f85108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f85109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f85110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.matchhours.d f85111g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourStatePollingUsecase$startPollingFlow$1(boolean z, b bVar, BusinessLine businessLine, d0 d0Var, in.swiggy.android.tejas.feature.matchhours.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f85107c = z;
        this.f85108d = bVar;
        this.f85109e = businessLine;
        this.f85110f = d0Var;
        this.f85111g = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MatchHourStatePollingUsecase$startPollingFlow$1 matchHourStatePollingUsecase$startPollingFlow$1 = new MatchHourStatePollingUsecase$startPollingFlow$1(this.f85107c, this.f85108d, this.f85109e, this.f85110f, this.f85111g, dVar);
        matchHourStatePollingUsecase$startPollingFlow$1.b = obj;
        return matchHourStatePollingUsecase$startPollingFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourStatePollingUsecase$startPollingFlow$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:43|77|44|(1:46)|47) */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        if (r1.b(r5, r19.f85109e, r19) == r4) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
    
        in.swiggy.android.discovery.viewmodels.l.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e6, code lost:
    
        if (r5 == r4) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f6, code lost:
    
        if (r5 == r4) goto L74;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0124 -> B:37:0x0091). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objA;
        List listC;
        Long interval;
        long jLongValue;
        Object objB;
        b bVar = this.f85108d;
        IFeatureFlags iFeatureFlags = bVar.f85126c;
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85106a;
        if (i2 == 0) {
            l.b(obj);
            boolean z = this.f85107c;
            if (!z) {
                if (n.u(this.f85110f)) {
                }
                return Unit.f87273a;
            }
            iFeatureFlags.getClass();
            if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                String value = iFeatureFlags.getValue("android_ipl_2025_config");
                try {
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    if (value == null) {
                        value = "";
                    }
                    aVar.getClass();
                    in.swiggy.android.discovery.viewmodels.l.b = (f) aVar.b(value, f.Companion.serializer());
                } catch (Exception unused) {
                    in.swiggy.android.discovery.viewmodels.l.b = null;
                }
            }
            f fVar = in.swiggy.android.discovery.viewmodels.l.b;
            if (!(fVar != null ? fVar.f85315h : true)) {
                if (n.u(this.f85110f)) {
                }
                return Unit.f87273a;
            }
            this.b = null;
            this.f85106a = 1;
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            return Unit.f87273a;
        }
        if (i2 == 2) {
            l.b(obj);
            objB = obj;
            listC = (List) objB;
        } else if (i2 == 3) {
            l.b(obj);
            objA = obj;
            listC = z.c(objA);
        } else {
            if (i2 == 4) {
                l.b(obj);
                interval = this.f85111g.getInterval();
                if (interval != null) {
                    jLongValue = interval.longValue();
                } else {
                    jLongValue = 30;
                }
                this.b = hVar;
                this.f85106a = 5;
                if (n.l(jLongValue * 1000, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 5) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (n.u(this.f85110f) || !bVar.b.b()) {
            return Unit.f87273a;
        }
        iFeatureFlags.getClass();
        if (in.swiggy.android.discovery.viewmodels.l.b == null) {
            String value2 = iFeatureFlags.getValue("android_ipl_2025_config");
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            if (value2 == null) {
                value2 = "";
            }
            aVar2.getClass();
            in.swiggy.android.discovery.viewmodels.l.b = (f) aVar2.b(value2, f.Companion.serializer());
        }
        f fVar2 = in.swiggy.android.discovery.viewmodels.l.b;
        if (!(fVar2 != null ? fVar2.f85315h : true) || bVar.f85127d.b.isEmpty()) {
            in.swiggy.matchhours.data.a aVar3 = bVar.f85125a;
            this.b = hVar;
            this.f85106a = 3;
            objA = aVar3.a(this);
        } else {
            this.b = hVar;
            this.f85106a = 2;
            objB = bVar.b(false, null, this);
        }
        return coroutineSingletons;
        this.b = hVar;
        this.f85106a = 4;
        if (hVar.emit(listC, this) != coroutineSingletons) {
            interval = this.f85111g.getInterval();
            if (interval != null) {
                jLongValue = interval.longValue();
            } else {
                jLongValue = 30;
            }
            this.b = hVar;
            this.f85106a = 5;
            if (n.l(jLongValue * 1000, this) != coroutineSingletons) {
                if (n.u(this.f85110f)) {
                }
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}
