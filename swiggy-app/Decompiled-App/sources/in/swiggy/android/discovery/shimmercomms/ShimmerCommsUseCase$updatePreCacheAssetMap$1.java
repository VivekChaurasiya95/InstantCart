package in.swiggy.android.discovery.shimmercomms;

import android.app.Application;
import androidx.collection.g;
import com.bumptech.glide.util.f;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.shimmercomms.ShimmerCommsUseCase$updatePreCacheAssetMap$1", f = "ShimmerCommsUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShimmerCommsUseCase$updatePreCacheAssetMap$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f42445a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerCommsUseCase$updatePreCacheAssetMap$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f42445a = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShimmerCommsUseCase$updatePreCacheAssetMap$1(this.f42445a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShimmerCommsUseCase$updatePreCacheAssetMap$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        g gVar = new g(0);
        List<in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a> list = (List) this.f42445a.r.getF87262a();
        d dVar = this.f42445a;
        for (in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a aVar : list) {
            if (aVar.d() == CreativeType.IMAGE) {
                String strC = aVar.c();
                Lazy lazy = dVar.f42460k;
                String strM = in.swiggy.android.commons.utils.imageutil.g.m(((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), 480, null, strC, false, true, false, false);
                com.bumptech.glide.l lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.d(((Application) dVar.f42454e.get()).getApplicationContext()).t(strM).C(new com.bumptech.glide.load.engine.d(in.swiggy.android.services.precache.handlers.impl.a.f64428a))).o();
                lVar.Q(new c(0, gVar, strM), null, lVar, f.f15609a);
            }
        }
        d dVar2 = this.f42445a;
        synchronized (dVar2.f42461l) {
            dVar2.f42461l = gVar;
        }
        return Unit.f87273a;
    }
}
