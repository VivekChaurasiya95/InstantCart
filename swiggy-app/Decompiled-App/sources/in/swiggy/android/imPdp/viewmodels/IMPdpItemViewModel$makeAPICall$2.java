package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$makeAPICall$2", f = "IMPdpItemViewModel.kt", l = {3381}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpItemViewModel$makeAPICall$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52812a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f52813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.im.feature.k f52814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$makeAPICall$2(u uVar, in.swiggy.android.tejas.f fVar, in.swiggy.android.tejas.im.feature.k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = uVar;
        this.f52813c = fVar;
        this.f52814d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpItemViewModel$makeAPICall$2(this.b, this.f52813c, this.f52814d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$makeAPICall$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0107  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String productId;
        in.swiggy.android.tejas.f fVar;
        Object objK;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item;
        InstamartProduct item2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52812a;
        u uVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            uVar.c3.f(false);
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = uVar.m4();
            if (aVarM4 != null) {
                aVarM4.b();
            }
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM5 = uVar.m4();
            if (aVarM5 != null) {
                aVarM5.f54833h.f(true);
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = uVar.Z1;
            if ((iMProductWithAnalytics2 == null || (item2 = iMProductWithAnalytics2.getItem()) == null || (productId = item2.getProductId()) == null) && (productId = uVar.e2) == null) {
                productId = "";
            }
            String str = productId;
            in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarR4.f(storeType);
            if (strF == null) {
                strF = uVar.q4(storeType);
            }
            String str2 = strF;
            in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarR5.f(storeType2);
            if (strF2 == null) {
                strF2 = uVar.q4(storeType2);
            }
            String str3 = strF2;
            String parentProductId = (!uVar.B4() || (iMProductWithAnalytics = uVar.Z1) == null || (item = iMProductWithAnalytics.getItem()) == null) ? null : item.getParentProductId();
            fVar = this.f52813c;
            if (fVar == null) {
                in.swiggy.android.instamart.repository.f fVar2 = uVar.M;
                if (fVar2 == null) {
                    Intrinsics.l("repository");
                    throw null;
                }
                kotlinx.coroutines.flow.n nVarB = in.swiggy.android.instamart.repository.f.b(fVar2, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.i4()).f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.i4()).f85010f.getValue()).f84864a.b, this.f52814d, str2, str3, uVar.r4().c(), str, null, parentProductId, u.R3(uVar), 128);
                this.f52812a = 1;
                objK = kotlinx.coroutines.flow.i.k(nVarB, this);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (fVar instanceof in.swiggy.android.tejas.h) {
                uVar.y4((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c(), false);
            } else {
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                uVar.w4(true);
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        objK = obj;
        fVar = (in.swiggy.android.tejas.f) objK;
        uVar.s.put(u.V3(this.f52814d), fVar);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            uVar.y4((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c(), false);
        } else {
            if (fVar instanceof in.swiggy.android.tejas.g) {
                androidx.work.impl.model.p.j();
                return null;
            }
            uVar.w4(true);
        }
        return Unit.f87273a;
    }
}
