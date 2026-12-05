package in.swiggy.android.track.v4.repository;

import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.track.v4.network.TrackApis;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.repository.TrackRepository$loadWidgets$2", f = "TrackRepository.kt", l = {77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/feature/listing/l;"}, k = 3, mv = {2, 2, 0})
final class TrackRepository$loadWidgets$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f66953a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f66954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f66955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TrackOrderType f66956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f66957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f66958g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackRepository$loadWidgets$2(j jVar, String str, TrackOrderType trackOrderType, f fVar, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f66954c = jVar;
        this.f66955d = str;
        this.f66956e = trackOrderType;
        this.f66957f = fVar;
        this.f66958g = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackRepository$loadWidgets$2(this.f66954c, this.f66955d, this.f66956e, this.f66957f, this.f66958g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackRepository$loadWidgets$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TrackRepository$loadWidgets$2 trackRepository$loadWidgets$2;
        j jVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j jVar2 = this.f66954c;
            TrackApis trackApis = jVar2.f66972a;
            this.f66953a = jVar2;
            this.b = 1;
            trackRepository$loadWidgets$2 = this;
            Object trackOrderData = trackApis.getTrackOrderData(this.f66955d, this.f66956e, this.f66957f, this.f66958g, trackRepository$loadWidgets$2);
            if (trackOrderData == coroutineSingletons) {
                return coroutineSingletons;
            }
            jVar = jVar2;
            obj = trackOrderData;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jVar = this.f66953a;
            kotlin.l.b(obj);
            trackRepository$loadWidgets$2 = this;
        }
        return j.a(jVar, (in.swiggy.android.tejas.f) obj, trackRepository$loadWidgets$2.f66955d);
    }
}
