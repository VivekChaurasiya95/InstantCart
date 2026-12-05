package in.swiggy.android.track.v4.service;

import com.google.android.gms.maps.model.LatLngBounds;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackMapHandlerService$setupFullscreenMapCameraAndPadding$1", f = "TrackMapHandlerService.kt", l = {736, 741}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackMapHandlerService$setupFullscreenMapCameraAndPadding$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67092a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f67093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f67096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.maps.g f67097g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapHandlerService$setupFullscreenMapCameraAndPadding$1(int i2, s sVar, int i3, int i4, int i5, com.google.android.gms.maps.g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f67093c = sVar;
        this.f67094d = i3;
        this.f67095e = i4;
        this.f67096f = i5;
        this.f67097g = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackMapHandlerService$setupFullscreenMapCameraAndPadding$1(this.b, this.f67093c, this.f67094d, this.f67095e, this.f67096f, this.f67097g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapHandlerService$setupFullscreenMapCameraAndPadding$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (kotlinx.coroutines.n.l((long) (r1 * 0.2f), r13) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67092a;
        com.google.android.gms.maps.g gVar = this.f67097g;
        int i3 = this.f67096f;
        int i4 = this.f67095e;
        int i5 = this.f67094d;
        s sVar = this.f67093c;
        int i6 = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f67092a = 1;
                if (kotlinx.coroutines.n.l((long) (i6 * 0.1f), this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            if (!sVar.h()) {
                return Unit.f87273a;
            }
            in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
            LatLngBounds latLngBoundsC = sVar.c();
            int i7 = (int) (i6 * 0.12f);
            if (gVar != null) {
                try {
                    gVar.e(in.swiggy.android.utils.toolargetool.d.x(latLngBoundsC, i5, i4, i3), i7, null);
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l("TrackServiceUtils", th);
                }
            }
            return Unit.f87273a;
            if (!sVar.h()) {
                return Unit.f87273a;
            }
            float f2 = i6;
            gVar.e(in.swiggy.android.utils.toolargetool.d.x(sVar.c(), i5, i4, i3), (int) (0.15f * f2), null);
            this.f67092a = 2;
        } catch (Throwable th2) {
            in.swiggy.android.commons.utils.w.l("TrackMapHandlerService", th2);
        }
    }
}
