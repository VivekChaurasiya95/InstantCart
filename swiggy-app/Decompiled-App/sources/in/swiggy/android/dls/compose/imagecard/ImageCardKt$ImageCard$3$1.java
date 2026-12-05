package in.swiggy.android.dls.compose.imagecard;

import androidx.compose.runtime.h1;
import androidx.compose.ui.unit.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.imagecard.ImageCardKt$ImageCard$3$1", f = "ImageCard.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class ImageCardKt$ImageCard$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a f44280a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f44281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f44282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCardKt$ImageCard$3$1(in.swiggy.android.dls.imageloading.a aVar, String str, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f44280a = aVar;
        this.b = str;
        this.f44281c = h1Var;
        this.f44282d = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImageCardKt$ImageCard$3$1(this.f44280a, this.b, this.f44281c, this.f44282d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageCardKt$ImageCard$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h1 h1Var = this.f44281c;
        if (((int) (((m) h1Var.getValue()).f8737a >> 32)) <= 0 || ((int) (((m) h1Var.getValue()).f8737a & 4294967295L)) <= 0) {
            return Unit.f87273a;
        }
        in.swiggy.android.dls.imageloading.a aVar = this.f44280a;
        aVar.b.R(aVar.f45171a.b((int) (4294967295L & ((m) h1Var.getValue()).f8737a), (int) (((m) h1Var.getValue()).f8737a >> 32), this.b), new com.google.android.material.internal.l(this.f44282d, 23));
        return Unit.f87273a;
    }
}
