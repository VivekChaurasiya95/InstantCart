package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import in.swiggy.android.instamart.models.PageContext;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryItemEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stackedDiscovery.viewmodels.StackedDiscoveryViewModel$fetchSelectedCategoryItems$2$1", f = "StackedDiscoveryViewModel.kt", l = {561, 565, 567, 573}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StackedDiscoveryViewModel$fetchSelectedCategoryItems$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78600a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StackedDiscoveryItemEntity f78601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedDiscoveryViewModel$fetchSelectedCategoryItems$2$1(l lVar, StackedDiscoveryItemEntity stackedDiscoveryItemEntity, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f78601c = stackedDiscoveryItemEntity;
        this.f78602d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedDiscoveryViewModel$fetchSelectedCategoryItems$2$1(this.b, this.f78601c, this.f78602d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedDiscoveryViewModel$fetchSelectedCategoryItems$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c0, code lost:
    
        if (in.swiggy.android.widget.stackedDiscovery.viewmodels.l.F0(r9, r19.f78602d, r2, r19) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d9, code lost:
    
        if (r9.Y0("response_failure", r3, r2, r19) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        if (in.swiggy.android.widget.stackedDiscovery.viewmodels.l.a1(r9, "results_empty", r2, r19, 4) == r1) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f78600a;
        StackedDiscoveryItemEntity stackedDiscoveryItemEntity = this.f78601c;
        l lVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                objK = obj;
            } else {
                if (i2 != 2 && i2 != 3 && i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        dagger.a aVar = lVar.s;
        if (aVar == null) {
            Intrinsics.l("contextualDiscoveryUseCase");
            throw null;
        }
        in.swiggy.android.instamart.usecase.a aVar2 = (in.swiggy.android.instamart.usecase.a) aVar.get();
        String str = lVar.b;
        String itemId = stackedDiscoveryItemEntity.getItemId();
        PageContext pageContext = PageContext.PAGE_CONTEXT_SEARCH_PAGE;
        String strV0 = l.V0(lVar.f78664j);
        Object obj2 = lVar.X0().get();
        obj2.getClass();
        kotlinx.coroutines.flow.n nVarA = aVar2.a(new in.swiggy.android.instamart.models.b(str, itemId, pageContext, strV0, ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY), ((in.swiggy.android.instamart.repository.k) lVar.X0().get()).f(StoreType.SECONDARY), ((in.swiggy.android.instamart.repository.k) lVar.X0().get()).c(), lVar.f78656a.getData().g()));
        this.f78600a = 1;
        objK = kotlinx.coroutines.flow.i.k(nVarA, this);
        if (objK != coroutineSingletons) {
        }
        return coroutineSingletons;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            if (!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty()) {
                List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                this.f78600a = 2;
            }
        }
        if (fVar instanceof in.swiggy.android.tejas.g) {
            String itemId2 = stackedDiscoveryItemEntity.getItemId();
            Integer numC = ((in.swiggy.android.tejas.g) fVar).c();
            this.f78600a = 3;
        } else {
            String itemId3 = stackedDiscoveryItemEntity.getItemId();
            this.f78600a = 4;
        }
    }
}
