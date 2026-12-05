package coil;

import android.graphics.Bitmap;
import coil.request.k;
import coil.request.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.RealImageLoader$executeMain$result$1", f = "RealImageLoader.kt", l = {181}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil/request/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil/request/l;"}, k = 3, mv = {1, 6, 0})
final class RealImageLoader$executeMain$result$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12976a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f12977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ coil.size.f f12978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f12979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f12980f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$executeMain$result$1(k kVar, g gVar, coil.size.f fVar, c cVar, Bitmap bitmap, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f12977c = gVar;
        this.f12978d = fVar;
        this.f12979e = cVar;
        this.f12980f = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RealImageLoader$executeMain$result$1(this.b, this.f12977c, this.f12978d, this.f12979e, this.f12980f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealImageLoader$executeMain$result$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12976a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        ArrayList arrayList = this.f12977c.f13215j;
        boolean z = this.f12980f != null;
        k kVar = this.b;
        coil.intercept.c cVar = new coil.intercept.c(kVar, arrayList, 0, kVar, this.f12978d, this.f12979e, z);
        this.f12976a = 1;
        Object objB = cVar.b(kVar, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
