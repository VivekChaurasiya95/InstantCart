package in.swiggy.android.track.v4.service.extension.maps;

import android.content.Context;
import com.google.android.gms.maps.model.MapStyleOptions;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.extension.maps.TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1", f = "TrackMapServiceGoogleMapExtension.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67226a;
    public final /* synthetic */ com.google.android.gms.maps.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f67227c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1(com.google.android.gms.maps.g gVar, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f67227c = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1(this.b, this.f67227c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67226a;
        try {
            if (i2 == 0) {
                l.b(obj);
                kotlinx.coroutines.scheduling.d dVar = in.swiggy.android.commons.utils.e.f31962c;
                TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1 trackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1 = new TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1(this.f67227c, null);
                this.f67226a = 1;
                obj = n.D(dVar, trackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1$styleOptions$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            MapStyleOptions mapStyleOptions = (MapStyleOptions) obj;
            mapStyleOptions.getClass();
            try {
                this.b.j(mapStyleOptions);
            } catch (RuntimeException e2) {
                w.l("TrackMapHandlerService", e2);
            }
            return Unit.f87273a;
        } catch (CancellationException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            w.l("TrackMapHandlerService", e4);
            return Unit.f87273a;
        }
    }
}
