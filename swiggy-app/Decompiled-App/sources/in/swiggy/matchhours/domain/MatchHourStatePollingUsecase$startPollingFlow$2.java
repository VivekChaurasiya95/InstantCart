package in.swiggy.matchhours.domain;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$startPollingFlow$2", f = "MatchHourStatePollingUsecase.kt", l = {102, 110}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lin/swiggy/android/tejas/feature/matchhours/c;", "eventDataList", "", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourStatePollingUsecase$startPollingFlow$2 extends SuspendLambda implements Function2<List<? extends in.swiggy.android.tejas.feature.matchhours.c>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f85112a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.matchhours.c f85113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f85114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f85117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f85118h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourStatePollingUsecase$startPollingFlow$2(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f85118h = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MatchHourStatePollingUsecase$startPollingFlow$2 matchHourStatePollingUsecase$startPollingFlow$2 = new MatchHourStatePollingUsecase$startPollingFlow$2(this.f85118h, dVar);
        matchHourStatePollingUsecase$startPollingFlow$2.f85117g = obj;
        return matchHourStatePollingUsecase$startPollingFlow$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourStatePollingUsecase$startPollingFlow$2) create((List) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        b bVar;
        Iterator it;
        List list = (List) this.f85117g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f85116f;
        if (i3 == 0) {
            l.b(obj);
            Iterator it2 = list.iterator();
            i2 = 0;
            bVar = this.f85118h;
            it = it2;
        } else if (i3 == 1) {
            i2 = this.f85115e;
            String str = this.f85114d;
            in.swiggy.android.tejas.feature.matchhours.c cVar = this.f85113c;
            Iterator it3 = this.b;
            b bVar2 = this.f85112a;
            l.b(obj);
            w.n("MatchHourStatePollingUsecase", "Updated state manager for " + str + ": live=" + cVar.getIsMatchLive());
            it = it3;
            bVar = bVar2;
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f85115e;
            it = this.b;
            bVar = this.f85112a;
            l.b(obj);
        }
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.matchhours.c cVar2 = (in.swiggy.android.tejas.feature.matchhours.c) it.next();
            String eventType = cVar2.getEventType();
            if (eventType != null) {
                in.swiggy.matchhours.state.b bVar3 = (in.swiggy.matchhours.state.b) bVar.b.a(eventType);
                bVar3.f85143d = Intrinsics.e(cVar2.getIsMatchLive(), Boolean.TRUE);
                this.f85117g = null;
                this.f85112a = bVar;
                this.b = it;
                this.f85113c = cVar2;
                this.f85114d = eventType;
                this.f85115e = i2;
                this.f85116f = 1;
                if (bVar3.f(cVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                Iterator it4 = it;
                b bVar4 = bVar;
                w.n("MatchHourStatePollingUsecase", "Updated state manager for " + eventType + ": live=" + cVar2.getIsMatchLive());
                it = it4;
                bVar = bVar4;
            } else {
                in.swiggy.matchhours.state.b bVar5 = (in.swiggy.matchhours.state.b) bVar.b.a(in.swiggy.matchhours.utils.b.a(IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE));
                bVar5.f85143d = Intrinsics.e(cVar2.getIsMatchLive(), Boolean.TRUE);
                this.f85117g = null;
                this.f85112a = bVar;
                this.b = it;
                this.f85113c = null;
                this.f85114d = null;
                this.f85115e = i2;
                this.f85116f = 2;
                if (bVar5.f(cVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return Unit.f87273a;
    }
}
