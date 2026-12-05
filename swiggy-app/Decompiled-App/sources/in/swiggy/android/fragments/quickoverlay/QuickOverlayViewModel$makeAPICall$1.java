package in.swiggy.android.fragments.quickoverlay;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.activities.PDPLaunchType;
import in.swiggy.android.imPdp.deeplink.NativePDPProcessor;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$makeAPICall$1", f = "QuickOverlayViewModel.kt", l = {3157, 3190, 3212, 3216}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayViewModel$makeAPICall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51460a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f51461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f51462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f51463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayViewModel$makeAPICall$1(boolean z, boolean z2, v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51461c = z;
        this.f51462d = z2;
        this.f51463e = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayViewModel$makeAPICall$1(this.f51461c, this.f51462d, this.f51463e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayViewModel$makeAPICall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x022b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0242  */
    /* JADX WARN: Code duplicated, block: B:142:0x0246  */
    /* JADX WARN: Code duplicated, block: B:144:0x0254  */
    /* JADX WARN: Code duplicated, block: B:146:0x0258  */
    /* JADX WARN: Code duplicated, block: B:149:0x025e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0261  */
    /* JADX WARN: Code duplicated, block: B:154:0x0285  */
    /* JADX WARN: Code duplicated, block: B:78:0x0107  */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0222, code lost:
    
        if (r2 == r1) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x023c, code lost:
    
        if (in.swiggy.android.fragments.quickoverlay.v.S3(r11, r2, r7, r8, r42) == r1) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0173, code lost:
    
        if (r2 == r1) goto L138;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String productId;
        String storeId;
        Integer num;
        Object objK;
        InstamartProduct item;
        Object objK2;
        InstamartProduct item2;
        in.swiggy.android.tejas.f fVar;
        Integer numC;
        boolean z;
        Integer num2;
        ?? r1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        int i3 = 0;
        boolean z2 = this.f51461c;
        boolean z3 = this.f51462d;
        v vVar = this.f51463e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (z2 || z3) {
                vVar.s5().a();
                in.swiggy.android.instamart.repository.a aVar = vVar.M;
                if (aVar == null) {
                    Intrinsics.l("discountInfoRepository");
                    throw null;
                }
                aVar.f54063a = null;
            }
            vVar.X2.f(false);
            if (vVar.A1 != PDPLaunchType.FULL_SCREEN) {
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY4 = vVar.Y4();
                if (aVarY4 == null) {
                    aVarY4 = null;
                }
                if (aVarY4 != null) {
                    com.bumptech.glide.f.n(500L, new in.swiggy.android.instamart_widgets.pdp.infocard.d(aVarY4, 1));
                }
                this.b = 1;
                if (kotlinx.coroutines.n.l(1000L, this) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                int i4 = this.f51460a;
                kotlin.l.b(obj);
                i3 = i4;
                num = null;
                objK2 = obj;
                fVar = (in.swiggy.android.tejas.f) objK2;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                    this.f51460a = i3;
                    this.b = 4;
                } else {
                    if (fVar instanceof in.swiggy.android.tejas.g) {
                        Integer num3 = num;
                        androidx.work.impl.model.p.j();
                        return num3;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
                    numC = gVar.c();
                    if ((2 & 2) != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if ((2 & 4) != 0) {
                        num2 = num;
                    } else {
                        num2 = numC;
                    }
                    vVar.getClass();
                    ?? r2 = num;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), r2, r2, new QuickOverlayViewModel$handleErrorResponse$1(vVar, sVarA, num2, z, null), 3);
                    r1 = r2;
                }
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(6, NativePDPProcessor.PERF_SCREEN_NAME_PDP, (LinkedHashMap) r1));
                return Unit.f87273a;
            }
            if (i2 == 3) {
                int i5 = this.f51460a;
                kotlin.l.b(obj);
                i3 = i5;
                num = null;
                objK = obj;
                fVar = (in.swiggy.android.tejas.f) objK;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                    this.f51460a = i3;
                    this.b = 4;
                } else {
                    if (fVar instanceof in.swiggy.android.tejas.g) {
                        Integer num4 = num;
                        androidx.work.impl.model.p.j();
                        return num4;
                    }
                    in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar;
                    in.swiggy.android.tejas.commons.error.s sVarA2 = gVar2.a();
                    numC = gVar2.c();
                    if ((2 & 2) != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if ((2 & 4) != 0) {
                        num2 = num;
                    } else {
                        num2 = numC;
                    }
                    vVar.getClass();
                    ?? r3 = num;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), r3, r3, new QuickOverlayViewModel$handleErrorResponse$1(vVar, sVarA2, num2, z, null), 3);
                    r1 = r3;
                }
                in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(6, NativePDPProcessor.PERF_SCREEN_NAME_PDP, (LinkedHashMap) r1));
                return Unit.f87273a;
            }
            if (i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            num = null;
        }
        r1 = num;
        in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(6, NativePDPProcessor.PERF_SCREEN_NAME_PDP, (LinkedHashMap) r1));
        return Unit.f87273a;
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY5 = vVar.Y4();
        ObservableBoolean observableBoolean = vVar.C3;
        if (aVarY5 == null) {
            aVarY5 = null;
        }
        if (aVarY5 != null) {
            aVarY5.b();
        }
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY6 = vVar.Y4();
        if (aVarY6 == null) {
            aVarY6 = null;
        }
        if (aVarY6 != null) {
            aVarY6.f54833h.f(true);
        }
        IMProductWithAnalytics iMProductWithAnalytics = vVar.e1;
        if (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null || (productId = item2.getProductId()) == null) {
            productId = vVar.x1;
        }
        String str = productId;
        in.swiggy.android.instamart.repository.k kVarS5 = vVar.s5();
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVarS5.f(storeType);
        if (strF == null) {
            strF = vVar.r5(storeType);
        }
        in.swiggy.android.instamart.repository.k kVarS6 = vVar.s5();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVarS6.f(storeType2);
        if (strF2 == null) {
            strF2 = vVar.r5(storeType2);
        }
        String str2 = vVar.y1;
        if ((str == null || str.length() == 0) && str2 != null && str2.length() != 0) {
            i3 = 1;
        }
        Variation variationM5 = vVar.m5();
        if (variationM5 == null || (storeId = variationM5.getStoreId()) == null) {
            storeId = strF;
        } else {
            if (StringsKt.T(storeId)) {
                storeId = null;
            }
            if (storeId == null) {
                storeId = strF;
            }
        }
        in.swiggy.android.instamart.repository.f fVar2 = vVar.I;
        if (i3 == 0) {
            num = null;
            if (fVar2 == null) {
                Intrinsics.l("repository");
                throw null;
            }
            double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) vVar.L4()).f85010f.getValue()).f84864a.f85061a;
            double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) vVar.L4()).f85010f.getValue()).f84864a.b;
            String str3 = (z2 || z3) ? "" : strF;
            String str4 = (z2 || z3) ? "" : strF2;
            String strC = vVar.s5().c();
            String str5 = str == null ? "" : str;
            String str6 = observableBoolean.b ? "gifting_pdp" : null;
            Integer intOrNull = StringsKt.toIntOrNull(storeId);
            IMProductWithAnalytics iMProductWithAnalytics2 = vVar.e1;
            kotlinx.coroutines.flow.n nVarB = in.swiggy.android.instamart.repository.f.b(fVar2, d2, d3, new in.swiggy.android.tejas.im.feature.k(str, null, null, null, null, null, new in.swiggy.android.tejas.im.feature.l(null, (iMProductWithAnalytics2 == null || (item = iMProductWithAnalytics2.getItem()) == null) ? null : String.valueOf(item.getInStock()), intOrNull), 56), str3, str4, strC, str5, str6, null, null, 1152);
            this.f51460a = i3;
            this.b = 3;
            objK = kotlinx.coroutines.flow.i.k(nVarB, this);
        } else {
            if (fVar2 == null) {
                Intrinsics.l("repository");
                throw null;
            }
            num = null;
            kotlinx.coroutines.flow.n nVarA = in.swiggy.android.instamart.repository.f.a(fVar2, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) vVar.L4()).f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) vVar.L4()).f85010f.getValue()).f84864a.b, (z2 || z3) ? "" : strF, (z2 || z3) ? "" : strF2, vVar.s5().c(), str2, observableBoolean.b ? "gifting_pdp" : null, 64);
            this.f51460a = i3;
            this.b = 2;
            objK2 = kotlinx.coroutines.flow.i.k(nVarA, this);
        }
        return coroutineSingletons;
    }
}
