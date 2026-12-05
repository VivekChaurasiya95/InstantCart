package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableField;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsHelper$logImmersiveAdsVisibilityCall$1", f = "TrackImmersiveAdsHelper.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackImmersiveAdsHelper$logImmersiveAdsVisibilityCall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f67527a;
    public final /* synthetic */ ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TrackDisplayState f67528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f67529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f67530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f67531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.data.immersiveads.model.a f67532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f67533h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsHelper$logImmersiveAdsVisibilityCall$1(j jVar, ObservableField observableField, TrackDisplayState trackDisplayState, boolean z, boolean z2, long j2, in.swiggy.android.track.v4.data.immersiveads.model.a aVar, boolean z3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67527a = jVar;
        this.b = observableField;
        this.f67528c = trackDisplayState;
        this.f67529d = z;
        this.f67530e = z2;
        this.f67531f = j2;
        this.f67532g = aVar;
        this.f67533h = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackImmersiveAdsHelper$logImmersiveAdsVisibilityCall$1(this.f67527a, this.b, this.f67528c, this.f67529d, this.f67530e, this.f67531f, this.f67532g, this.f67533h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsHelper$logImmersiveAdsVisibilityCall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strName;
        String strName2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        j jVar = this.f67527a;
        in.swiggy.android.track.v4.repository.e eVar = jVar.b;
        in.swiggy.android.track.v4.repository.f fVar = eVar.f66965c;
        h hVar = (h) this.b.e();
        int size = hVar != null ? hVar.f67549a.getInfo().size() : -1;
        MapBuilder mapBuilder = new MapBuilder();
        String str = "";
        TrackDisplayState trackDisplayState = this.f67528c;
        if (trackDisplayState == null || (strName = trackDisplayState.name()) == null) {
            strName = "";
        }
        mapBuilder.put("backend_display_state", strName);
        mapBuilder.put("show_map", String.valueOf(this.f67529d));
        mapBuilder.put("first_api_call", String.valueOf(this.f67530e));
        mapBuilder.put("map_switch_timer_ms", String.valueOf(this.f67531f));
        in.swiggy.android.track.v4.data.immersiveads.model.a aVar = this.f67532g;
        mapBuilder.put("has_immersive_ads", String.valueOf(aVar.f66475a));
        TrackDisplayState trackDisplayState2 = aVar.f66479f;
        if (trackDisplayState2 != null && (strName2 = trackDisplayState2.name()) != null) {
            str = strName2;
        }
        mapBuilder.put("prev_display_state_response", str);
        mapBuilder.put("total_ad_count", String.valueOf(size));
        mapBuilder.put("is_map_expanded", String.valueOf(this.f67533h));
        mapBuilder.put("stored_last_seen_view", fVar.f66968c);
        mapBuilder.put("stored_last_seen_ad_banner_id", fVar.f66967a);
        mapBuilder.put("stored_last_seen_ad_banner_position", fVar.b);
        mapBuilder.put("stored_last_update_timestamp", String.valueOf(fVar.f66969d));
        jVar.f67564a.a(jVar.f67564a.s(jVar.f67565c, "immersive-ads-visibility", eVar.f66964a, 9999, "-", mapBuilder.b()));
        return Unit.f87273a;
    }
}
