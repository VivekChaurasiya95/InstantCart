package in.swiggy.android.imPdp.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1", f = "IMPdpItemViewModel.kt", l = {184}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52808a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f52809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f52811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1(kotlin.coroutines.d dVar, u uVar, boolean z, boolean z2) {
        super(2, dVar);
        this.f52809c = uVar;
        this.f52810d = z;
        this.f52811e = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1 iMPdpItemViewModel$makeAPICall$$inlined$ioScope$1 = new IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1(dVar, this.f52809c, this.f52810d, this.f52811e);
        iMPdpItemViewModel$makeAPICall$$inlined$ioScope$1.b = obj;
        return iMPdpItemViewModel$makeAPICall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String productId;
        String storeId;
        Object objK;
        InstamartProduct item;
        IMProductWithAnalytics iMProductWithAnalytics;
        IMProductWithAnalytics iMProductWithAnalytics2;
        InstamartProduct item2;
        InstamartProduct item3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52808a;
        u uVar = this.f52809c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            IMProductWithAnalytics iMProductWithAnalytics3 = uVar.Z1;
            String str = ((iMProductWithAnalytics3 == null || (item3 = iMProductWithAnalytics3.getItem()) == null || (productId = item3.getProductId()) == null) && (productId = uVar.e2) == null) ? "" : productId;
            in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarR4.f(storeType);
            if (strF == null) {
                strF = uVar.q4(storeType);
            }
            in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarR5.f(storeType2);
            if (strF2 == null) {
                strF2 = uVar.q4(storeType2);
            }
            String parentProductId = (!uVar.B4() || (iMProductWithAnalytics2 = uVar.Z1) == null || (item2 = iMProductWithAnalytics2.getItem()) == null) ? null : item2.getParentProductId();
            String frontSpinId = (!uVar.B4() || (iMProductWithAnalytics = uVar.Z1) == null) ? null : iMProductWithAnalytics.getFrontSpinId();
            Variation variationP4 = uVar.p4();
            if (variationP4 == null || (storeId = variationP4.getStoreId()) == null) {
                storeId = strF;
            } else {
                if (StringsKt.T(storeId)) {
                    storeId = null;
                }
                if (storeId == null) {
                    storeId = strF;
                }
            }
            in.swiggy.android.instamart.repository.f fVar = uVar.M;
            if (fVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.i4()).f85010f.getValue()).f84864a.f85061a;
            double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.i4()).f85010f.getValue()).f84864a.b;
            boolean z = this.f52810d;
            if (z) {
                strF = "";
            }
            if (z) {
                strF2 = "";
            }
            String strC = uVar.r4().c();
            HashMap mapR3 = u.R3(uVar);
            Integer intOrNull = StringsKt.toIntOrNull(storeId);
            IMProductWithAnalytics iMProductWithAnalytics4 = uVar.Z1;
            kotlinx.coroutines.flow.n nVarB = in.swiggy.android.instamart.repository.f.b(fVar, d2, d3, new in.swiggy.android.tejas.im.feature.k(str, parentProductId, frontSpinId, null, null, null, new in.swiggy.android.tejas.im.feature.l(frontSpinId, (iMProductWithAnalytics4 == null || (item = iMProductWithAnalytics4.getItem()) == null) ? null : String.valueOf(item.getInStock()), intOrNull), 56), strF, strF2, strC, str, null, parentProductId, mapR3, 384);
            this.b = null;
            this.f52808a = 1;
            objK = kotlinx.coroutines.flow.i.k(nVarB, this);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objK = obj;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1(null, this.f52811e, uVar, (in.swiggy.android.tejas.f) objK, this.f52810d), 2);
        return Unit.f87273a;
    }
}
