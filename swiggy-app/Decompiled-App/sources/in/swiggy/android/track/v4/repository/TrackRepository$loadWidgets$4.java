package in.swiggy.android.track.v4.repository;

import in.swiggy.android.tejas.feature.listing.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.repository.TrackRepository$loadWidgets$4", f = "TrackRepository.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/feature/listing/l;"}, k = 3, mv = {2, 2, 0})
final class TrackRepository$loadWidgets$4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f66959a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66960c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackRepository$loadWidgets$4(j jVar, in.swiggy.android.tejas.f fVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f66959a = jVar;
        this.b = fVar;
        this.f66960c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackRepository$loadWidgets$4(this.f66959a, this.b, this.f66960c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackRepository$loadWidgets$4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return j.a(this.f66959a, this.b, this.f66960c);
    }
}
