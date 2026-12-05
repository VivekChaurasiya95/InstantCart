package in.swiggy.android.imOverlay.viewmodels;

import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.viewmodels.MiniOverlayViewModel$makeAPICall$1", f = "MiniOverlayViewModel.kt", l = {844, 869, 872}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MiniOverlayViewModel$makeAPICall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52705a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f52706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f52708e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniOverlayViewModel$makeAPICall$1(boolean z, boolean z2, g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52706c = z;
        this.f52707d = z2;
        this.f52708e = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MiniOverlayViewModel$makeAPICall$1 miniOverlayViewModel$makeAPICall$1 = new MiniOverlayViewModel$makeAPICall$1(this.f52706c, this.f52707d, this.f52708e, dVar);
        miniOverlayViewModel$makeAPICall$1.b = obj;
        return miniOverlayViewModel$makeAPICall$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniOverlayViewModel$makeAPICall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b4  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r2.emit(r3, r25) == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0180, code lost:
    
        if (in.swiggy.android.imOverlay.viewmodels.g.R3(r8, r2, r5, r7, r25) == r1) goto L66;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String frontSpinId;
        Object objK;
        InstamartProduct item;
        in.swiggy.android.tejas.f fVar;
        LinkedHashMap linkedHashMap;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52705a;
        boolean z = this.f52706c;
        boolean z2 = this.f52707d;
        g gVar = this.f52708e;
        if (i2 == 0) {
            l.b(obj);
            if (z || z2) {
                ((k) gVar.X3().get()).a();
                dagger.a aVar = gVar.q;
                if (aVar == null) {
                    Intrinsics.l("discountInfoRepository");
                    throw null;
                }
                ((in.swiggy.android.instamart.repository.a) aVar.get()).f54063a = null;
            }
            gVar.Q.f(false);
            String str = gVar.A;
            if (str == null) {
                j0 j0Var = gVar.Z;
                in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(in.swiggy.android.imOverlay.action.c.f52519a);
                this.b = null;
                this.f52705a = 1;
            } else {
                Object obj2 = gVar.X3().get();
                obj2.getClass();
                StoreType storeType = StoreType.PRIMARY;
                String strF = ((k) obj2).f(storeType);
                if (strF == null) {
                    strF = gVar.W3(storeType);
                }
                k kVar = (k) gVar.X3().get();
                StoreType storeType2 = StoreType.SECONDARY;
                String strF2 = kVar.f(storeType2);
                if (strF2 == null) {
                    strF2 = gVar.W3(storeType2);
                }
                IMProductWithAnalytics iMProductWithAnalytics = gVar.z;
                if (iMProductWithAnalytics == null || (frontSpinId = iMProductWithAnalytics.getFrontSpinId()) == null) {
                    frontSpinId = gVar.B;
                }
                String str2 = frontSpinId;
                dagger.a aVar2 = gVar.n;
                if (aVar2 == null) {
                    Intrinsics.l("repository");
                    throw null;
                }
                Object obj3 = aVar2.get();
                obj3.getClass();
                in.swiggy.android.instamart.repository.f fVar2 = (in.swiggy.android.instamart.repository.f) obj3;
                dagger.a aVar3 = gVar.r;
                if (aVar3 == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                double d2 = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar3.get())).f85010f.getValue()).f84864a.f85061a;
                dagger.a aVar4 = gVar.r;
                if (aVar4 == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                double d3 = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar4.get())).f85010f.getValue()).f84864a.b;
                String str3 = (z || z2) ? "" : strF;
                if (z || z2) {
                    strF2 = "";
                }
                String strC = ((k) gVar.X3().get()).c();
                Integer intOrNull = StringsKt.toIntOrNull(strF);
                IMProductWithAnalytics iMProductWithAnalytics2 = gVar.z;
                n nVarB = in.swiggy.android.instamart.repository.f.b(fVar2, d2, d3, new in.swiggy.android.tejas.im.feature.k(str, null, str2, null, null, null, new in.swiggy.android.tejas.im.feature.l(str2, (iMProductWithAnalytics2 == null || (item = iMProductWithAnalytics2.getItem()) == null) ? null : String.valueOf(item.getInStock()), intOrNull), 58), str3, strF2, strC, str, null, null, null, 1792);
                this.b = null;
                this.f52705a = 2;
                objK = i.k(nVarB, this);
                if (objK != coroutineSingletons) {
                    fVar = (in.swiggy.android.tejas.f) objK;
                    if (fVar instanceof in.swiggy.android.tejas.h) {
                        in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                        this.b = null;
                        this.f52705a = 3;
                    } else {
                        if (fVar instanceof in.swiggy.android.tejas.g) {
                            p.j();
                            return null;
                        }
                        in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar;
                        s sVarA = gVar2.a();
                        Integer numC = gVar2.c();
                        gVar.getClass();
                        linkedHashMap = null;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$handleErrorResponse$1(gVar, sVarA, numC, null), 3);
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            return Unit.f87273a;
        }
        if (i2 == 2) {
            l.b(obj);
            objK = obj;
            fVar = (in.swiggy.android.tejas.f) objK;
            if (fVar instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.tejas.feature.listing.l lVar3 = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                this.b = null;
                this.f52705a = 3;
            } else {
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    p.j();
                    return null;
                }
                in.swiggy.android.tejas.g gVar3 = (in.swiggy.android.tejas.g) fVar;
                s sVarA2 = gVar3.a();
                Integer numC2 = gVar3.c();
                gVar.getClass();
                linkedHashMap = null;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$handleErrorResponse$1(gVar, sVarA2, numC2, null), 3);
            }
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        linkedHashMap = null;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(6, "mini_pdp", linkedHashMap));
        return Unit.f87273a;
    }
}
