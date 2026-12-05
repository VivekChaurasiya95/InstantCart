package in.swiggy.android.mvvm.home.viewmodel;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$clearStaleTrackDataFromSharedPreference$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$clearStaleTrackDataFromSharedPreference$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57709a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$clearStaleTrackDataFromSharedPreference$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57709a = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$clearStaleTrackDataFromSharedPreference$1(this.f57709a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$clearStaleTrackDataFromSharedPreference$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        dagger.a aVar = this.f57709a.p2;
        if (aVar == null) {
            Intrinsics.l("removeTrackOrderStaleDataUseCase");
            throw null;
        }
        in.swiggy.android.track.v4.usecase.a aVar2 = (in.swiggy.android.track.v4.usecase.a) aVar.get();
        in.swiggy.android.analytics.newrelic.b bVar = aVar2.f67333c;
        Object obj2 = aVar2.f67332a.get();
        obj2.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj2;
        String string = sharedPreferences.getString("trackOrderState", "");
        String str = string != null ? string : "";
        if (str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jU = com.facebook.appevents.j.U(Long.parseLong("345600000"), ((IFeatureFlags) aVar2.b.get()).getValue("track_order_state_stale_timeout"));
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        long jOptLong = jSONObjectOptJSONObject.optLong("lastUpdateTimeStamp", 0L);
                        if (jOptLong <= 0 || jCurrentTimeMillis - jOptLong > jU) {
                            next.getClass();
                            arrayList.add(next);
                        } else {
                            next.getClass();
                            arrayList2.add(next);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONObject.remove((String) it.next());
                    }
                    com.facebook.appevents.internal.e.P(sharedPreferences, "trackOrderState", JSONObjectInstrumentation.toString(jSONObject));
                }
                HashMap map = new HashMap();
                map.put("stale_order_ids", CollectionsKt.b0(arrayList, ",", null, null, null, 62));
                map.put("valid_order_ids", CollectionsKt.b0(arrayList2, ",", null, null, null, 62));
                bVar.a("track_stale_order_removal_event", map);
            } catch (Exception e2) {
                HashMap map2 = new HashMap();
                map2.put("error", e2.toString());
                bVar.h("track_stale_order_error_event", map2);
            }
        }
        return Unit.f87273a;
    }
}
