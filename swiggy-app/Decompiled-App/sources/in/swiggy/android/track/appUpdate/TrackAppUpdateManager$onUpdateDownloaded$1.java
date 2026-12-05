package in.swiggy.android.track.appUpdate;

import android.content.Context;
import defpackage.e;
import in.swiggy.android.orderdetails.utils.b;
import in.swiggy.android.track.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.appUpdate.TrackAppUpdateManager$onUpdateDownloaded$1", f = "TrackAppUpdateManager.kt", l = {98}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackAppUpdateManager$onUpdateDownloaded$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66254a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAppUpdateManager$onUpdateDownloaded$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new TrackAppUpdateManager$onUpdateDownloaded$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackAppUpdateManager$onUpdateDownloaded$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66254a;
        a aVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            Context context = aVar.f66256a;
            if (context != null) {
                String string = context.getString(n.track_app_updating);
                string.getClass();
                b.a0(context, string, 0);
            }
            long j2 = a.f66255i;
            this.f66254a = 1;
            if (kotlinx.coroutines.n.m(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        ((in.swiggy.android.apputils.appUpdate.e) aVar.b.get()).c();
        return Unit.f87273a;
    }
}
