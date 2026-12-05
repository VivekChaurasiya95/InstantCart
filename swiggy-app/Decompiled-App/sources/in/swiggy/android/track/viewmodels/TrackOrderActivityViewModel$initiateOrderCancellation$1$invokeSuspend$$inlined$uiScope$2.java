package in.swiggy.android.track.viewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.track.v4.navigation.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.viewmodels.TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2", f = "TrackOrderActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67827a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f67828c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2(d dVar, f fVar, b bVar) {
        super(2, dVar);
        this.b = fVar;
        this.f67828c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2 trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2 = new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2(dVar, this.b, this.f67828c);
        trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2.f67827a = obj;
        return trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strF;
        String conversationId;
        String strF2;
        b bVar = this.f67828c;
        MutableLiveData mutableLiveData = bVar.f67852m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.b;
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            bVar.n.setValue(Boolean.TRUE);
            in.swiggy.android.tejas.feature.cancellation.c cVar = (in.swiggy.android.tejas.feature.cancellation.c) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
            if (cVar == null || (conversationId = cVar.getConversationId()) == null || (strF2 = p.f(conversationId)) == null) {
                String statusMessage = ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getStatusMessage();
                if (statusMessage != null && (strF = p.f(statusMessage)) != null) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c(strF)));
                }
            } else {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new e(strF2)));
            }
        } else {
            if (!(fVar instanceof g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            g gVar = (g) fVar;
            dagger.a aVar = bVar.f67850k;
            if (aVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            String string = ((k) aVar.get()).getString(in.swiggy.android.payment.f.something_went_wrong_try_again);
            s sVarA = gVar.a();
            if (sVarA instanceof in.swiggy.android.tejas.commons.error.g) {
                s sVarA2 = gVar.a();
                sVarA2.getClass();
                String strB = ((in.swiggy.android.tejas.commons.error.g) sVarA2).b();
                if (strB != null) {
                    string = strB;
                }
            } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.l) {
                dagger.a aVar2 = bVar.f67850k;
                if (aVar2 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                string = ((k) aVar2.get()).getString(n.network_not_available_message);
            }
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c(string)));
        }
        return Unit.f87273a;
    }
}
