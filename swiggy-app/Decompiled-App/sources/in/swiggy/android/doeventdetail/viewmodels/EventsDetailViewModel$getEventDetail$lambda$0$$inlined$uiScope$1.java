package in.swiggy.android.doeventdetail.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.address.requestAddress.ui.g;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.doeventdetail.viewmodels.EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1", f = "EventsDetailViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47064a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f47065c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1(d dVar, f fVar, b bVar) {
        super(2, dVar);
        this.b = fVar;
        this.f47065c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1 eventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1 = new EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f47065c);
        eventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1.f47064a = obj;
        return eventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EventsDetailViewModel$getEventDetail$lambda$0$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        b bVar = this.f47065c;
        ObservableBoolean observableBoolean = bVar.X1;
        String str2 = bVar.z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.b;
        if (fVar instanceof h) {
            bVar.Y3((h) fVar, p0.i(new Pair("screen_name", str2), new Pair("eventId", bVar.C0)), new g(3, bVar, fVar));
            in.swiggy.android.analytics.impl.a aVar = bVar.K;
            if (aVar == null) {
                Intrinsics.l("swiggyEventLogger");
                throw null;
            }
            aVar.j("event_description_page", p0.e(new Pair("event_ID", bVar.C0), new Pair("event_name", bVar.x1), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, bVar.c4()), new Pair("ticket_starting_price", bVar.y1), new Pair("user_segment", Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) bVar.f4()).Z())), new Pair("userID", ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f4()).t())));
            in.swiggy.android.analytics.firebase.b bVar2 = bVar.L;
            if (bVar2 == null) {
                Intrinsics.l("firebaseAnalyticsUtils");
                throw null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("event_ID", bVar.C0);
            bundle.putString("event_name", bVar.x1);
            bundle.putString(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, bVar.c4());
            bundle.putString("ticket_starting_price", bVar.y1);
            bundle.putBoolean("user_segment", ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f4()).Z());
            bundle.putString("userID", ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f4()).t());
            bVar2.b("event_description_page", bundle);
            str = "success";
        } else {
            if (fVar instanceof in.swiggy.android.tejas.g) {
                observableBoolean.f(false);
                observableBoolean.b();
                bVar.W3((in.swiggy.android.tejas.g) fVar, p0.i(new Pair("screen_name", str2), new Pair("eventId", bVar.C0)));
            }
            str = LoggingConstants.FAILURE;
        }
        bVar.P.f(false);
        bVar.R3(str, str2);
        return Unit.f87273a;
    }
}
