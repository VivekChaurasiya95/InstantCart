package in.swiggy.android.rive;

import app.rive.runtime.kotlin.core.FileAsset;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.SwiggyRiveAssetLoader$loadContents$2", f = "SwiggyRiveAssetLoader.kt", l = {82}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyRiveAssetLoader$loadContents$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62906a;
    public final /* synthetic */ FileAsset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f62907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyRiveAssetLoader$loadContents$2(FileAsset fileAsset, q qVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fileAsset;
        this.f62907c = qVar;
        this.f62908d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SwiggyRiveAssetLoader$loadContents$2(this.b, this.f62907c, this.f62908d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyRiveAssetLoader$loadContents$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62906a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            SwiggyRiveAssetLoader$loadContents$2$invokeSuspend$$inlined$ioWith$1 swiggyRiveAssetLoader$loadContents$2$invokeSuspend$$inlined$ioWith$1 = new SwiggyRiveAssetLoader$loadContents$2$invokeSuspend$$inlined$ioWith$1(null, this.f62907c, this.f62908d);
            this.f62906a = 1;
            obj = kotlinx.coroutines.n.D(coroutineContextI, swiggyRiveAssetLoader$loadContents$2$invokeSuspend$$inlined$ioWith$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.tejas.feature.home.grid.service.data.a aVar = (in.swiggy.android.tejas.feature.home.grid.service.data.a) obj;
        if (!(aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.b)) {
            if (!(aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            try {
                this.b.decode(((in.swiggy.android.tejas.feature.home.grid.service.data.c) aVar).a());
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
        return Unit.f87273a;
    }
}
