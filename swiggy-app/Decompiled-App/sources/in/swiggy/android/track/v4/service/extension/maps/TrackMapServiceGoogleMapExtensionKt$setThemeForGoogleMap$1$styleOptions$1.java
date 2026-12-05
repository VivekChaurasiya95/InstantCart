package in.swiggy.android.track.v4.service.extension.maps;

import android.content.Context;
import com.google.android.gms.maps.model.MapStyleOptions;
import in.swiggy.android.track.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.extension.maps.TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1", f = "TrackMapServiceGoogleMapExtension.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcom/google/android/gms/maps/model/MapStyleOptions;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcom/google/android/gms/maps/model/MapStyleOptions;"}, k = 3, mv = {2, 2, 0})
final class TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super MapStyleOptions>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67228a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1(Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67228a = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1(this.f67228a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return MapStyleOptions.a(this.f67228a, m.google_maps_style_track_v4);
    }
}
