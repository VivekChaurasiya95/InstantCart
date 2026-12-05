package in.swiggy.android.dovoucher.usecase;

import androidx.concurrent.futures.q;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dovoucher.models.VoucherCartMetaData;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VegClassifier;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Unit;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f47480a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f47481c;

    public d(b bVar) {
        bVar.getClass();
        this.f47480a = bVar;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f47481c = n.a(g.c(w1VarD, m.f88127a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r9, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ObservableInt observableInt, SkuData skuData, ContinuationImpl continuationImpl) throws Throwable {
        VoucherCartSyncManager$clearCartItem$1 voucherCartSyncManager$clearCartItem$1;
        if (continuationImpl instanceof VoucherCartSyncManager$clearCartItem$1) {
            voucherCartSyncManager$clearCartItem$1 = (VoucherCartSyncManager$clearCartItem$1) continuationImpl;
            int i2 = voucherCartSyncManager$clearCartItem$1.f47412d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartSyncManager$clearCartItem$1.f47412d = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartSyncManager$clearCartItem$1 = new VoucherCartSyncManager$clearCartItem$1(this, continuationImpl);
            }
        } else {
            voucherCartSyncManager$clearCartItem$1 = new VoucherCartSyncManager$clearCartItem$1(this, continuationImpl);
        }
        Object objD = voucherCartSyncManager$clearCartItem$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartSyncManager$clearCartItem$1.f47412d;
        if (i3 != 0) {
            if (i3 == 1) {
                observableInt = voucherCartSyncManager$clearCartItem$1.f47410a;
                l.b(objD);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
            return Unit.f87273a;
        }
        l.b(objD);
        observableInt.f(0);
        VoucherItem voucherItemC = c(skuData, 0);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        VoucherCartSyncManager$clearCartItem$updatedQuantity$1 voucherCartSyncManager$clearCartItem$updatedQuantity$1 = new VoucherCartSyncManager$clearCartItem$updatedQuantity$1(this, voucherItemC, null);
        voucherCartSyncManager$clearCartItem$1.f47410a = observableInt;
        voucherCartSyncManager$clearCartItem$1.f47412d = 1;
        objD = n.D(dVar, voucherCartSyncManager$clearCartItem$updatedQuantity$1, voucherCartSyncManager$clearCartItem$1);
        if (objD != coroutineSingletons) {
        }
        return coroutineSingletons;
        int iIntValue = ((Number) objD).intValue();
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.android.d dVar2 = m.f88127a.f87714d;
        VoucherCartSyncManager$clearCartItem$2 voucherCartSyncManager$clearCartItem$2 = new VoucherCartSyncManager$clearCartItem$2(observableInt, iIntValue, null);
        voucherCartSyncManager$clearCartItem$1.f47410a = null;
        voucherCartSyncManager$clearCartItem$1.f47412d = 2;
    }

    public final Object b(SuspendLambda suspendLambda) throws Throwable {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new VoucherCartSyncManager$clearWholeCart$2(this, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final VoucherItem c(SkuData skuData, int i2) {
        String voucherId;
        DealInformation deal;
        Integer offerPrice;
        DealInformation deal2;
        Integer mrp;
        Category category;
        TextInfoV2 dishName;
        SkuInfoData info;
        DealInformation deal3;
        skuData.getClass();
        String str = null;
        Object[] objArr = 0;
        if (this.b == null) {
            Intrinsics.l("voucherUseCase");
            throw null;
        }
        String dealId = (skuData == null || (info = skuData.getInfo()) == null || (deal3 = info.getDeal()) == null) ? null : deal3.getDealId();
        SkuInfoData info2 = skuData.getInfo();
        String title = (info2 == null || (dishName = info2.getDishName()) == null) ? null : dishName.getTitle();
        SkuInfoData info3 = skuData.getInfo();
        VegClassifier vegClassifier = (info3 == null || (category = info3.getCategory()) == null) ? null : category.getVegClassifier();
        if (vegClassifier != null) {
            int i3 = c.f47479a[vegClassifier.ordinal()];
        }
        SkuInfoData info4 = skuData.getInfo();
        int iIntValue = 0;
        int iIntValue2 = (info4 == null || (deal2 = info4.getDeal()) == null || (mrp = deal2.getMrp()) == null) ? 0 : mrp.intValue();
        SkuInfoData info5 = skuData.getInfo();
        if (info5 != null && (deal = info5.getDeal()) != null && (offerPrice = deal.getOfferPrice()) != null) {
            iIntValue = offerPrice.intValue();
        }
        int i4 = iIntValue2 - iIntValue;
        SkuInfoData info6 = skuData.getInfo();
        return new VoucherItem((info6 == null || (voucherId = info6.getVoucherId()) == null) ? "" : voucherId, dealId == null ? "" : dealId, title, i2, i4, VoucherItemKt.DINEOUT, new VoucherCartMetaData(str, 1, (DefaultConstructorMarker) (objArr == true ? 1 : 0)));
    }

    public final Object d(kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new VoucherCartSyncManager$getQuantity$2(this, null), dVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0113, code lost:
    
        if (kotlinx.coroutines.n.D(r13, r2, r0) == r1) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ObservableInt observableInt, SkuData skuData, DealInformation dealInformation, ContinuationImpl continuationImpl) throws Throwable {
        VoucherCartSyncManager$handleDecrement$1 voucherCartSyncManager$handleDecrement$1;
        Integer num;
        VoucherItem voucherItemC;
        Integer num2;
        ObservableInt observableInt2;
        int i2;
        Integer num3;
        VoucherItem voucherItem;
        int i3;
        int i4;
        int i5;
        if (continuationImpl instanceof VoucherCartSyncManager$handleDecrement$1) {
            voucherCartSyncManager$handleDecrement$1 = (VoucherCartSyncManager$handleDecrement$1) continuationImpl;
            int i6 = voucherCartSyncManager$handleDecrement$1.f47424h;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                voucherCartSyncManager$handleDecrement$1.f47424h = i6 - Integer.MIN_VALUE;
            } else {
                voucherCartSyncManager$handleDecrement$1 = new VoucherCartSyncManager$handleDecrement$1(this, continuationImpl);
            }
        } else {
            voucherCartSyncManager$handleDecrement$1 = new VoucherCartSyncManager$handleDecrement$1(this, continuationImpl);
        }
        Object objD = voucherCartSyncManager$handleDecrement$1.f47422f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = voucherCartSyncManager$handleDecrement$1.f47424h;
        if (i7 == 0) {
            l.b(objD);
            if (dealInformation != null) {
                num = new Integer(dealInformation.getMinAllowed());
                if (num.intValue() <= 0) {
                    num = null;
                }
            } else {
                num = null;
            }
            voucherItemC = c(skuData, observableInt.b);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1 voucherCartSyncManager$handleDecrement$currentQuantityFromCart$1 = new VoucherCartSyncManager$handleDecrement$currentQuantityFromCart$1(this, voucherItemC, null);
            voucherCartSyncManager$handleDecrement$1.f47418a = observableInt;
            voucherCartSyncManager$handleDecrement$1.b = num;
            voucherCartSyncManager$handleDecrement$1.f47419c = voucherItemC;
            voucherCartSyncManager$handleDecrement$1.f47424h = 1;
            Object objD2 = n.D(dVar, voucherCartSyncManager$handleDecrement$currentQuantityFromCart$1, voucherCartSyncManager$handleDecrement$1);
            if (objD2 != coroutineSingletons) {
                num2 = num;
                objD = objD2;
            }
            return coroutineSingletons;
        }
        if (i7 == 1) {
            VoucherItem voucherItem2 = voucherCartSyncManager$handleDecrement$1.f47419c;
            Integer num4 = voucherCartSyncManager$handleDecrement$1.b;
            ObservableInt observableInt3 = voucherCartSyncManager$handleDecrement$1.f47418a;
            l.b(objD);
            num2 = num4;
            voucherItemC = voucherItem2;
            observableInt = observableInt3;
        } else {
            if (i7 == 2) {
                i2 = voucherCartSyncManager$handleDecrement$1.f47420d;
                VoucherItem voucherItem3 = voucherCartSyncManager$handleDecrement$1.f47419c;
                Integer num5 = voucherCartSyncManager$handleDecrement$1.b;
                ObservableInt observableInt4 = voucherCartSyncManager$handleDecrement$1.f47418a;
                l.b(objD);
                num3 = num5;
                voucherItem = voucherItem3;
                observableInt2 = observableInt4;
                if (i2 <= 0) {
                    return Boolean.FALSE;
                }
                i3 = 0;
                if ((num3 != null || i2 != num3.intValue()) && (i4 = i2 - 1) >= 0) {
                }
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
                VoucherCartSyncManager$handleDecrement$updatedQuantity$1 voucherCartSyncManager$handleDecrement$updatedQuantity$1 = new VoucherCartSyncManager$handleDecrement$updatedQuantity$1(this, voucherItem, i3, null);
                voucherCartSyncManager$handleDecrement$1.f47418a = observableInt2;
                voucherCartSyncManager$handleDecrement$1.b = null;
                voucherCartSyncManager$handleDecrement$1.f47419c = null;
                voucherCartSyncManager$handleDecrement$1.f47420d = i2;
                voucherCartSyncManager$handleDecrement$1.f47421e = i3;
                voucherCartSyncManager$handleDecrement$1.f47424h = 3;
                objD = n.D(dVar2, voucherCartSyncManager$handleDecrement$updatedQuantity$1, voucherCartSyncManager$handleDecrement$1);
                if (objD != coroutineSingletons) {
                    i5 = i3;
                    int iIntValue = ((Number) objD).intValue();
                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar3 = m.f88127a.f87714d;
                    VoucherCartSyncManager$handleDecrement$3 voucherCartSyncManager$handleDecrement$3 = new VoucherCartSyncManager$handleDecrement$3(observableInt2, iIntValue, null);
                    voucherCartSyncManager$handleDecrement$1.f47418a = null;
                    voucherCartSyncManager$handleDecrement$1.b = null;
                    voucherCartSyncManager$handleDecrement$1.f47419c = null;
                    voucherCartSyncManager$handleDecrement$1.f47420d = i2;
                    voucherCartSyncManager$handleDecrement$1.f47421e = i5;
                    voucherCartSyncManager$handleDecrement$1.f47424h = 4;
                }
                return coroutineSingletons;
            }
            if (i7 == 3) {
                i5 = voucherCartSyncManager$handleDecrement$1.f47421e;
                i2 = voucherCartSyncManager$handleDecrement$1.f47420d;
                observableInt2 = voucherCartSyncManager$handleDecrement$1.f47418a;
                l.b(objD);
                int iIntValue2 = ((Number) objD).intValue();
                kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
                kotlinx.coroutines.android.d dVar4 = m.f88127a.f87714d;
                VoucherCartSyncManager$handleDecrement$3 voucherCartSyncManager$handleDecrement$4 = new VoucherCartSyncManager$handleDecrement$3(observableInt2, iIntValue2, null);
                voucherCartSyncManager$handleDecrement$1.f47418a = null;
                voucherCartSyncManager$handleDecrement$1.b = null;
                voucherCartSyncManager$handleDecrement$1.f47419c = null;
                voucherCartSyncManager$handleDecrement$1.f47420d = i2;
                voucherCartSyncManager$handleDecrement$1.f47421e = i5;
                voucherCartSyncManager$handleDecrement$1.f47424h = 4;
            } else {
                if (i7 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
        }
        return Boolean.TRUE;
        Integer num6 = num2;
        int iIntValue3 = ((Number) objD).intValue();
        kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
        kotlinx.coroutines.android.d dVar5 = m.f88127a.f87714d;
        VoucherCartSyncManager$handleDecrement$2 voucherCartSyncManager$handleDecrement$2 = new VoucherCartSyncManager$handleDecrement$2(observableInt, iIntValue3, null);
        voucherCartSyncManager$handleDecrement$1.f47418a = observableInt;
        voucherCartSyncManager$handleDecrement$1.b = num6;
        voucherCartSyncManager$handleDecrement$1.f47419c = voucherItemC;
        voucherCartSyncManager$handleDecrement$1.f47420d = iIntValue3;
        voucherCartSyncManager$handleDecrement$1.f47424h = 2;
        if (n.D(dVar5, voucherCartSyncManager$handleDecrement$2, voucherCartSyncManager$handleDecrement$1) != coroutineSingletons) {
            VoucherItem voucherItem4 = voucherItemC;
            observableInt2 = observableInt;
            i2 = iIntValue3;
            num3 = num6;
            voucherItem = voucherItem4;
            if (i2 <= 0) {
                return Boolean.FALSE;
            }
            i3 = 0;
            i3 = num3 != null ? i4 : i4;
            kotlinx.coroutines.scheduling.e eVar6 = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar6 = kotlinx.coroutines.scheduling.d.f88225a;
            VoucherCartSyncManager$handleDecrement$updatedQuantity$1 voucherCartSyncManager$handleDecrement$updatedQuantity$2 = new VoucherCartSyncManager$handleDecrement$updatedQuantity$1(this, voucherItem, i3, null);
            voucherCartSyncManager$handleDecrement$1.f47418a = observableInt2;
            voucherCartSyncManager$handleDecrement$1.b = null;
            voucherCartSyncManager$handleDecrement$1.f47419c = null;
            voucherCartSyncManager$handleDecrement$1.f47420d = i2;
            voucherCartSyncManager$handleDecrement$1.f47421e = i3;
            voucherCartSyncManager$handleDecrement$1.f47424h = 3;
            objD = n.D(dVar6, voucherCartSyncManager$handleDecrement$updatedQuantity$2, voucherCartSyncManager$handleDecrement$1);
            if (objD != coroutineSingletons) {
                i5 = i3;
                int iIntValue4 = ((Number) objD).intValue();
                kotlinx.coroutines.scheduling.e eVar7 = o0.f88175a;
                kotlinx.coroutines.android.d dVar7 = m.f88127a.f87714d;
                VoucherCartSyncManager$handleDecrement$3 voucherCartSyncManager$handleDecrement$5 = new VoucherCartSyncManager$handleDecrement$3(observableInt2, iIntValue4, null);
                voucherCartSyncManager$handleDecrement$1.f47418a = null;
                voucherCartSyncManager$handleDecrement$1.b = null;
                voucherCartSyncManager$handleDecrement$1.f47419c = null;
                voucherCartSyncManager$handleDecrement$1.f47420d = i2;
                voucherCartSyncManager$handleDecrement$1.f47421e = i5;
                voucherCartSyncManager$handleDecrement$1.f47424h = 4;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:47:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x016c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170  */
    /* JADX WARN: Code duplicated, block: B:55:0x0179  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x014d, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r2, r4) == r5) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01ea, code lost:
    
        if (kotlinx.coroutines.n.D(r2, r3, r4) == r5) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0218, code lost:
    
        if (kotlinx.coroutines.n.D(r2, r8, r4) == r5) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ObservableInt observableInt, SkuData skuData, DealInformation dealInformation, Function1 function1, Function1 function2, ContinuationImpl continuationImpl) throws Throwable {
        VoucherCartSyncManager$handleIncrement$1 voucherCartSyncManager$handleIncrement$1;
        Integer num;
        Integer num2;
        Function1 function3;
        ObservableInt observableInt2;
        DealInformation dealInformation2;
        VoucherItem voucherItem;
        Integer num3;
        Function1 function4;
        int iIntValue;
        kotlinx.coroutines.android.d dVar;
        VoucherCartSyncManager$handleIncrement$2 voucherCartSyncManager$handleIncrement$2;
        Integer num4;
        ObservableInt observableInt3;
        Integer num5;
        DealInformation dealInformation3;
        VoucherItem voucherItem2;
        int i2;
        Function1 function5;
        Function1 function6;
        int iMin;
        int iMin2;
        Object objD;
        DealInformation dealInformation4;
        int i3;
        int i4;
        int i5;
        Integer num6;
        Function1 function7;
        Function1 function8;
        ObservableInt observableInt4;
        Integer num7;
        int iIntValue2;
        if (continuationImpl instanceof VoucherCartSyncManager$handleIncrement$1) {
            voucherCartSyncManager$handleIncrement$1 = (VoucherCartSyncManager$handleIncrement$1) continuationImpl;
            int i6 = voucherCartSyncManager$handleIncrement$1.f47442m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                voucherCartSyncManager$handleIncrement$1.f47442m = i6 - Integer.MIN_VALUE;
            } else {
                voucherCartSyncManager$handleIncrement$1 = new VoucherCartSyncManager$handleIncrement$1(this, continuationImpl);
            }
        } else {
            voucherCartSyncManager$handleIncrement$1 = new VoucherCartSyncManager$handleIncrement$1(this, continuationImpl);
        }
        Object objD2 = voucherCartSyncManager$handleIncrement$1.f47440k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (voucherCartSyncManager$handleIncrement$1.f47442m) {
            case 0:
                l.b(objD2);
                if (dealInformation != null) {
                    num = new Integer(dealInformation.getMaxAllowed());
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                } else {
                    num = null;
                }
                if (dealInformation != null) {
                    num2 = new Integer(dealInformation.getMinAllowed());
                    if (num2.intValue() <= 1) {
                        num2 = null;
                    }
                } else {
                    num2 = null;
                }
                VoucherItem voucherItemC = c(skuData, observableInt.b);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
                VoucherCartSyncManager$handleIncrement$currentQuantityFromCart$1 voucherCartSyncManager$handleIncrement$currentQuantityFromCart$1 = new VoucherCartSyncManager$handleIncrement$currentQuantityFromCart$1(this, voucherItemC, null);
                voucherCartSyncManager$handleIncrement$1.f47431a = observableInt;
                voucherCartSyncManager$handleIncrement$1.b = dealInformation;
                voucherCartSyncManager$handleIncrement$1.f47432c = function1;
                function3 = function2;
                voucherCartSyncManager$handleIncrement$1.f47433d = function3;
                voucherCartSyncManager$handleIncrement$1.f47434e = num;
                voucherCartSyncManager$handleIncrement$1.f47435f = num2;
                voucherCartSyncManager$handleIncrement$1.f47436g = voucherItemC;
                voucherCartSyncManager$handleIncrement$1.f47442m = 1;
                objD2 = n.D(dVar2, voucherCartSyncManager$handleIncrement$currentQuantityFromCart$1, voucherCartSyncManager$handleIncrement$1);
                if (objD2 != coroutineSingletons) {
                    observableInt2 = observableInt;
                    dealInformation2 = dealInformation;
                    voucherItem = voucherItemC;
                    num3 = num2;
                    function4 = function1;
                    iIntValue = ((Number) objD2).intValue();
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    dVar = m.f88127a.f87714d;
                    voucherCartSyncManager$handleIncrement$2 = new VoucherCartSyncManager$handleIncrement$2(observableInt2, iIntValue, null);
                    voucherCartSyncManager$handleIncrement$1.f47431a = observableInt2;
                    voucherCartSyncManager$handleIncrement$1.b = dealInformation2;
                    voucherCartSyncManager$handleIncrement$1.f47432c = function4;
                    voucherCartSyncManager$handleIncrement$1.f47433d = function3;
                    voucherCartSyncManager$handleIncrement$1.f47434e = num;
                    voucherCartSyncManager$handleIncrement$1.f47435f = num3;
                    voucherCartSyncManager$handleIncrement$1.f47436g = voucherItem;
                    voucherCartSyncManager$handleIncrement$1.f47437h = iIntValue;
                    voucherCartSyncManager$handleIncrement$1.f47442m = 2;
                    if (n.D(dVar, voucherCartSyncManager$handleIncrement$2, voucherCartSyncManager$handleIncrement$1) != coroutineSingletons) {
                        num4 = num;
                        observableInt3 = observableInt2;
                        num5 = num3;
                        dealInformation3 = dealInformation2;
                        voucherItem2 = voucherItem;
                        i2 = iIntValue;
                        function5 = function4;
                        function6 = function3;
                        if (num4 != null && i2 >= num4.intValue()) {
                            kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar3 = m.f88127a.f87714d;
                            VoucherCartSyncManager$handleIncrement$3 voucherCartSyncManager$handleIncrement$3 = new VoucherCartSyncManager$handleIncrement$3(observableInt3, i2, function5, dealInformation3, null);
                            voucherCartSyncManager$handleIncrement$1.f47431a = null;
                            voucherCartSyncManager$handleIncrement$1.b = null;
                            voucherCartSyncManager$handleIncrement$1.f47432c = null;
                            voucherCartSyncManager$handleIncrement$1.f47433d = null;
                            voucherCartSyncManager$handleIncrement$1.f47434e = null;
                            voucherCartSyncManager$handleIncrement$1.f47435f = null;
                            voucherCartSyncManager$handleIncrement$1.f47436g = null;
                            voucherCartSyncManager$handleIncrement$1.f47437h = i2;
                            voucherCartSyncManager$handleIncrement$1.f47442m = 3;
                        } else {
                            if (i2 == 0 || num5 == null) {
                                iMin = i2 + 1;
                            } else {
                                iMin = num4 != null ? Math.min(num5.intValue(), num4.intValue()) : num5.intValue();
                            }
                            if (num4 != null) {
                                iMin2 = Math.min(iMin, num4.intValue());
                            } else {
                                iMin2 = iMin;
                            }
                            kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
                            kotlinx.coroutines.scheduling.d dVar4 = kotlinx.coroutines.scheduling.d.f88225a;
                            VoucherCartSyncManager$handleIncrement$updatedQuantity$1 voucherCartSyncManager$handleIncrement$updatedQuantity$1 = new VoucherCartSyncManager$handleIncrement$updatedQuantity$1(this, voucherItem2, iMin2, null);
                            voucherCartSyncManager$handleIncrement$1.f47431a = observableInt3;
                            voucherCartSyncManager$handleIncrement$1.b = dealInformation3;
                            voucherCartSyncManager$handleIncrement$1.f47432c = function5;
                            voucherCartSyncManager$handleIncrement$1.f47433d = function6;
                            voucherCartSyncManager$handleIncrement$1.f47434e = num4;
                            voucherCartSyncManager$handleIncrement$1.f47435f = num5;
                            voucherCartSyncManager$handleIncrement$1.f47436g = null;
                            voucherCartSyncManager$handleIncrement$1.f47437h = i2;
                            voucherCartSyncManager$handleIncrement$1.f47438i = iMin;
                            voucherCartSyncManager$handleIncrement$1.f47439j = iMin2;
                            voucherCartSyncManager$handleIncrement$1.f47442m = 4;
                            objD = n.D(dVar4, voucherCartSyncManager$handleIncrement$updatedQuantity$1, voucherCartSyncManager$handleIncrement$1);
                            if (objD != coroutineSingletons) {
                                dealInformation4 = dealInformation3;
                                i3 = i2;
                                i4 = iMin;
                                objD2 = objD;
                                i5 = iMin2;
                                num6 = num4;
                                function7 = function5;
                                function8 = function6;
                                observableInt4 = observableInt3;
                                num7 = num5;
                                iIntValue2 = ((Number) objD2).intValue();
                                if (iIntValue2 != i3) {
                                    kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
                                    kotlinx.coroutines.android.d dVar5 = m.f88127a.f87714d;
                                    VoucherCartSyncManager$handleIncrement$5 voucherCartSyncManager$handleIncrement$5 = new VoucherCartSyncManager$handleIncrement$5(observableInt4, iIntValue2, i3, num7, function8, dealInformation4, num6, function7, null);
                                    voucherCartSyncManager$handleIncrement$1.f47431a = null;
                                    voucherCartSyncManager$handleIncrement$1.b = null;
                                    voucherCartSyncManager$handleIncrement$1.f47432c = null;
                                    voucherCartSyncManager$handleIncrement$1.f47433d = null;
                                    voucherCartSyncManager$handleIncrement$1.f47434e = null;
                                    voucherCartSyncManager$handleIncrement$1.f47435f = null;
                                    voucherCartSyncManager$handleIncrement$1.f47436g = null;
                                    voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                                    voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                                    voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                                    voucherCartSyncManager$handleIncrement$1.f47442m = 6;
                                } else {
                                    kotlinx.coroutines.scheduling.e eVar6 = o0.f88175a;
                                    kotlinx.coroutines.android.d dVar6 = m.f88127a.f87714d;
                                    VoucherCartSyncManager$handleIncrement$4 voucherCartSyncManager$handleIncrement$4 = new VoucherCartSyncManager$handleIncrement$4(observableInt4, iIntValue2, num6, function7, dealInformation4, null);
                                    voucherCartSyncManager$handleIncrement$1.f47431a = null;
                                    voucherCartSyncManager$handleIncrement$1.b = null;
                                    voucherCartSyncManager$handleIncrement$1.f47432c = null;
                                    voucherCartSyncManager$handleIncrement$1.f47433d = null;
                                    voucherCartSyncManager$handleIncrement$1.f47434e = null;
                                    voucherCartSyncManager$handleIncrement$1.f47435f = null;
                                    voucherCartSyncManager$handleIncrement$1.f47436g = null;
                                    voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                                    voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                                    voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                                    voucherCartSyncManager$handleIncrement$1.f47442m = 5;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
                voucherItem = voucherCartSyncManager$handleIncrement$1.f47436g;
                num3 = voucherCartSyncManager$handleIncrement$1.f47435f;
                num = voucherCartSyncManager$handleIncrement$1.f47434e;
                Function1 function9 = voucherCartSyncManager$handleIncrement$1.f47433d;
                function4 = voucherCartSyncManager$handleIncrement$1.f47432c;
                dealInformation2 = voucherCartSyncManager$handleIncrement$1.b;
                observableInt2 = voucherCartSyncManager$handleIncrement$1.f47431a;
                l.b(objD2);
                function3 = function9;
                iIntValue = ((Number) objD2).intValue();
                kotlinx.coroutines.scheduling.e eVar7 = o0.f88175a;
                dVar = m.f88127a.f87714d;
                voucherCartSyncManager$handleIncrement$2 = new VoucherCartSyncManager$handleIncrement$2(observableInt2, iIntValue, null);
                voucherCartSyncManager$handleIncrement$1.f47431a = observableInt2;
                voucherCartSyncManager$handleIncrement$1.b = dealInformation2;
                voucherCartSyncManager$handleIncrement$1.f47432c = function4;
                voucherCartSyncManager$handleIncrement$1.f47433d = function3;
                voucherCartSyncManager$handleIncrement$1.f47434e = num;
                voucherCartSyncManager$handleIncrement$1.f47435f = num3;
                voucherCartSyncManager$handleIncrement$1.f47436g = voucherItem;
                voucherCartSyncManager$handleIncrement$1.f47437h = iIntValue;
                voucherCartSyncManager$handleIncrement$1.f47442m = 2;
                if (n.D(dVar, voucherCartSyncManager$handleIncrement$2, voucherCartSyncManager$handleIncrement$1) != coroutineSingletons) {
                    num4 = num;
                    observableInt3 = observableInt2;
                    num5 = num3;
                    dealInformation3 = dealInformation2;
                    voucherItem2 = voucherItem;
                    i2 = iIntValue;
                    function5 = function4;
                    function6 = function3;
                    if (num4 != null) {
                        if (i2 == 0) {
                            iMin = i2 + 1;
                        } else {
                            iMin = i2 + 1;
                        }
                        if (num4 != null) {
                            iMin2 = Math.min(iMin, num4.intValue());
                        } else {
                            iMin2 = iMin;
                        }
                        kotlinx.coroutines.scheduling.e eVar8 = o0.f88175a;
                        kotlinx.coroutines.scheduling.d dVar7 = kotlinx.coroutines.scheduling.d.f88225a;
                        VoucherCartSyncManager$handleIncrement$updatedQuantity$1 voucherCartSyncManager$handleIncrement$updatedQuantity$2 = new VoucherCartSyncManager$handleIncrement$updatedQuantity$1(this, voucherItem2, iMin2, null);
                        voucherCartSyncManager$handleIncrement$1.f47431a = observableInt3;
                        voucherCartSyncManager$handleIncrement$1.b = dealInformation3;
                        voucherCartSyncManager$handleIncrement$1.f47432c = function5;
                        voucherCartSyncManager$handleIncrement$1.f47433d = function6;
                        voucherCartSyncManager$handleIncrement$1.f47434e = num4;
                        voucherCartSyncManager$handleIncrement$1.f47435f = num5;
                        voucherCartSyncManager$handleIncrement$1.f47436g = null;
                        voucherCartSyncManager$handleIncrement$1.f47437h = i2;
                        voucherCartSyncManager$handleIncrement$1.f47438i = iMin;
                        voucherCartSyncManager$handleIncrement$1.f47439j = iMin2;
                        voucherCartSyncManager$handleIncrement$1.f47442m = 4;
                        objD = n.D(dVar7, voucherCartSyncManager$handleIncrement$updatedQuantity$2, voucherCartSyncManager$handleIncrement$1);
                        if (objD != coroutineSingletons) {
                            dealInformation4 = dealInformation3;
                            i3 = i2;
                            i4 = iMin;
                            objD2 = objD;
                            i5 = iMin2;
                            num6 = num4;
                            function7 = function5;
                            function8 = function6;
                            observableInt4 = observableInt3;
                            num7 = num5;
                            iIntValue2 = ((Number) objD2).intValue();
                            if (iIntValue2 != i3) {
                                kotlinx.coroutines.scheduling.e eVar9 = o0.f88175a;
                                kotlinx.coroutines.android.d dVar8 = m.f88127a.f87714d;
                                VoucherCartSyncManager$handleIncrement$5 voucherCartSyncManager$handleIncrement$6 = new VoucherCartSyncManager$handleIncrement$5(observableInt4, iIntValue2, i3, num7, function8, dealInformation4, num6, function7, null);
                                voucherCartSyncManager$handleIncrement$1.f47431a = null;
                                voucherCartSyncManager$handleIncrement$1.b = null;
                                voucherCartSyncManager$handleIncrement$1.f47432c = null;
                                voucherCartSyncManager$handleIncrement$1.f47433d = null;
                                voucherCartSyncManager$handleIncrement$1.f47434e = null;
                                voucherCartSyncManager$handleIncrement$1.f47435f = null;
                                voucherCartSyncManager$handleIncrement$1.f47436g = null;
                                voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                                voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                                voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                                voucherCartSyncManager$handleIncrement$1.f47442m = 6;
                            } else {
                                kotlinx.coroutines.scheduling.e eVar10 = o0.f88175a;
                                kotlinx.coroutines.android.d dVar9 = m.f88127a.f87714d;
                                VoucherCartSyncManager$handleIncrement$4 voucherCartSyncManager$handleIncrement$7 = new VoucherCartSyncManager$handleIncrement$4(observableInt4, iIntValue2, num6, function7, dealInformation4, null);
                                voucherCartSyncManager$handleIncrement$1.f47431a = null;
                                voucherCartSyncManager$handleIncrement$1.b = null;
                                voucherCartSyncManager$handleIncrement$1.f47432c = null;
                                voucherCartSyncManager$handleIncrement$1.f47433d = null;
                                voucherCartSyncManager$handleIncrement$1.f47434e = null;
                                voucherCartSyncManager$handleIncrement$1.f47435f = null;
                                voucherCartSyncManager$handleIncrement$1.f47436g = null;
                                voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                                voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                                voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                                voucherCartSyncManager$handleIncrement$1.f47442m = 5;
                            }
                        }
                    } else {
                        if (i2 == 0) {
                            iMin = i2 + 1;
                        } else {
                            iMin = i2 + 1;
                        }
                        if (num4 != null) {
                            iMin2 = Math.min(iMin, num4.intValue());
                        } else {
                            iMin2 = iMin;
                        }
                        kotlinx.coroutines.scheduling.e eVar11 = o0.f88175a;
                        kotlinx.coroutines.scheduling.d dVar10 = kotlinx.coroutines.scheduling.d.f88225a;
                        VoucherCartSyncManager$handleIncrement$updatedQuantity$1 voucherCartSyncManager$handleIncrement$updatedQuantity$3 = new VoucherCartSyncManager$handleIncrement$updatedQuantity$1(this, voucherItem2, iMin2, null);
                        voucherCartSyncManager$handleIncrement$1.f47431a = observableInt3;
                        voucherCartSyncManager$handleIncrement$1.b = dealInformation3;
                        voucherCartSyncManager$handleIncrement$1.f47432c = function5;
                        voucherCartSyncManager$handleIncrement$1.f47433d = function6;
                        voucherCartSyncManager$handleIncrement$1.f47434e = num4;
                        voucherCartSyncManager$handleIncrement$1.f47435f = num5;
                        voucherCartSyncManager$handleIncrement$1.f47436g = null;
                        voucherCartSyncManager$handleIncrement$1.f47437h = i2;
                        voucherCartSyncManager$handleIncrement$1.f47438i = iMin;
                        voucherCartSyncManager$handleIncrement$1.f47439j = iMin2;
                        voucherCartSyncManager$handleIncrement$1.f47442m = 4;
                        objD = n.D(dVar10, voucherCartSyncManager$handleIncrement$updatedQuantity$3, voucherCartSyncManager$handleIncrement$1);
                        if (objD != coroutineSingletons) {
                            dealInformation4 = dealInformation3;
                            i3 = i2;
                            i4 = iMin;
                            objD2 = objD;
                            i5 = iMin2;
                            num6 = num4;
                            function7 = function5;
                            function8 = function6;
                            observableInt4 = observableInt3;
                            num7 = num5;
                            iIntValue2 = ((Number) objD2).intValue();
                            if (iIntValue2 != i3) {
                                kotlinx.coroutines.scheduling.e eVar12 = o0.f88175a;
                                kotlinx.coroutines.android.d dVar11 = m.f88127a.f87714d;
                                VoucherCartSyncManager$handleIncrement$5 voucherCartSyncManager$handleIncrement$8 = new VoucherCartSyncManager$handleIncrement$5(observableInt4, iIntValue2, i3, num7, function8, dealInformation4, num6, function7, null);
                                voucherCartSyncManager$handleIncrement$1.f47431a = null;
                                voucherCartSyncManager$handleIncrement$1.b = null;
                                voucherCartSyncManager$handleIncrement$1.f47432c = null;
                                voucherCartSyncManager$handleIncrement$1.f47433d = null;
                                voucherCartSyncManager$handleIncrement$1.f47434e = null;
                                voucherCartSyncManager$handleIncrement$1.f47435f = null;
                                voucherCartSyncManager$handleIncrement$1.f47436g = null;
                                voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                                voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                                voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                                voucherCartSyncManager$handleIncrement$1.f47442m = 6;
                            } else {
                                kotlinx.coroutines.scheduling.e eVar13 = o0.f88175a;
                                kotlinx.coroutines.android.d dVar12 = m.f88127a.f87714d;
                                VoucherCartSyncManager$handleIncrement$4 voucherCartSyncManager$handleIncrement$9 = new VoucherCartSyncManager$handleIncrement$4(observableInt4, iIntValue2, num6, function7, dealInformation4, null);
                                voucherCartSyncManager$handleIncrement$1.f47431a = null;
                                voucherCartSyncManager$handleIncrement$1.b = null;
                                voucherCartSyncManager$handleIncrement$1.f47432c = null;
                                voucherCartSyncManager$handleIncrement$1.f47433d = null;
                                voucherCartSyncManager$handleIncrement$1.f47434e = null;
                                voucherCartSyncManager$handleIncrement$1.f47435f = null;
                                voucherCartSyncManager$handleIncrement$1.f47436g = null;
                                voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                                voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                                voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                                voucherCartSyncManager$handleIncrement$1.f47442m = 5;
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 2:
                i2 = voucherCartSyncManager$handleIncrement$1.f47437h;
                voucherItem2 = voucherCartSyncManager$handleIncrement$1.f47436g;
                num5 = voucherCartSyncManager$handleIncrement$1.f47435f;
                num4 = voucherCartSyncManager$handleIncrement$1.f47434e;
                function6 = voucherCartSyncManager$handleIncrement$1.f47433d;
                function5 = voucherCartSyncManager$handleIncrement$1.f47432c;
                dealInformation3 = voucherCartSyncManager$handleIncrement$1.b;
                observableInt3 = voucherCartSyncManager$handleIncrement$1.f47431a;
                l.b(objD2);
                if (num4 != null) {
                    if (i2 == 0) {
                        iMin = i2 + 1;
                    } else {
                        iMin = i2 + 1;
                    }
                    if (num4 != null) {
                        iMin2 = Math.min(iMin, num4.intValue());
                    } else {
                        iMin2 = iMin;
                    }
                    kotlinx.coroutines.scheduling.e eVar14 = o0.f88175a;
                    kotlinx.coroutines.scheduling.d dVar13 = kotlinx.coroutines.scheduling.d.f88225a;
                    VoucherCartSyncManager$handleIncrement$updatedQuantity$1 voucherCartSyncManager$handleIncrement$updatedQuantity$4 = new VoucherCartSyncManager$handleIncrement$updatedQuantity$1(this, voucherItem2, iMin2, null);
                    voucherCartSyncManager$handleIncrement$1.f47431a = observableInt3;
                    voucherCartSyncManager$handleIncrement$1.b = dealInformation3;
                    voucherCartSyncManager$handleIncrement$1.f47432c = function5;
                    voucherCartSyncManager$handleIncrement$1.f47433d = function6;
                    voucherCartSyncManager$handleIncrement$1.f47434e = num4;
                    voucherCartSyncManager$handleIncrement$1.f47435f = num5;
                    voucherCartSyncManager$handleIncrement$1.f47436g = null;
                    voucherCartSyncManager$handleIncrement$1.f47437h = i2;
                    voucherCartSyncManager$handleIncrement$1.f47438i = iMin;
                    voucherCartSyncManager$handleIncrement$1.f47439j = iMin2;
                    voucherCartSyncManager$handleIncrement$1.f47442m = 4;
                    objD = n.D(dVar13, voucherCartSyncManager$handleIncrement$updatedQuantity$4, voucherCartSyncManager$handleIncrement$1);
                    if (objD != coroutineSingletons) {
                        dealInformation4 = dealInformation3;
                        i3 = i2;
                        i4 = iMin;
                        objD2 = objD;
                        i5 = iMin2;
                        num6 = num4;
                        function7 = function5;
                        function8 = function6;
                        observableInt4 = observableInt3;
                        num7 = num5;
                        iIntValue2 = ((Number) objD2).intValue();
                        if (iIntValue2 != i3) {
                            kotlinx.coroutines.scheduling.e eVar15 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar14 = m.f88127a.f87714d;
                            VoucherCartSyncManager$handleIncrement$5 voucherCartSyncManager$handleIncrement$10 = new VoucherCartSyncManager$handleIncrement$5(observableInt4, iIntValue2, i3, num7, function8, dealInformation4, num6, function7, null);
                            voucherCartSyncManager$handleIncrement$1.f47431a = null;
                            voucherCartSyncManager$handleIncrement$1.b = null;
                            voucherCartSyncManager$handleIncrement$1.f47432c = null;
                            voucherCartSyncManager$handleIncrement$1.f47433d = null;
                            voucherCartSyncManager$handleIncrement$1.f47434e = null;
                            voucherCartSyncManager$handleIncrement$1.f47435f = null;
                            voucherCartSyncManager$handleIncrement$1.f47436g = null;
                            voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                            voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                            voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                            voucherCartSyncManager$handleIncrement$1.f47442m = 6;
                        } else {
                            kotlinx.coroutines.scheduling.e eVar16 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar15 = m.f88127a.f87714d;
                            VoucherCartSyncManager$handleIncrement$4 voucherCartSyncManager$handleIncrement$11 = new VoucherCartSyncManager$handleIncrement$4(observableInt4, iIntValue2, num6, function7, dealInformation4, null);
                            voucherCartSyncManager$handleIncrement$1.f47431a = null;
                            voucherCartSyncManager$handleIncrement$1.b = null;
                            voucherCartSyncManager$handleIncrement$1.f47432c = null;
                            voucherCartSyncManager$handleIncrement$1.f47433d = null;
                            voucherCartSyncManager$handleIncrement$1.f47434e = null;
                            voucherCartSyncManager$handleIncrement$1.f47435f = null;
                            voucherCartSyncManager$handleIncrement$1.f47436g = null;
                            voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                            voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                            voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                            voucherCartSyncManager$handleIncrement$1.f47442m = 5;
                        }
                    }
                    break;
                } else {
                    if (i2 == 0) {
                        iMin = i2 + 1;
                    } else {
                        iMin = i2 + 1;
                    }
                    if (num4 != null) {
                        iMin2 = Math.min(iMin, num4.intValue());
                    } else {
                        iMin2 = iMin;
                    }
                    kotlinx.coroutines.scheduling.e eVar17 = o0.f88175a;
                    kotlinx.coroutines.scheduling.d dVar16 = kotlinx.coroutines.scheduling.d.f88225a;
                    VoucherCartSyncManager$handleIncrement$updatedQuantity$1 voucherCartSyncManager$handleIncrement$updatedQuantity$5 = new VoucherCartSyncManager$handleIncrement$updatedQuantity$1(this, voucherItem2, iMin2, null);
                    voucherCartSyncManager$handleIncrement$1.f47431a = observableInt3;
                    voucherCartSyncManager$handleIncrement$1.b = dealInformation3;
                    voucherCartSyncManager$handleIncrement$1.f47432c = function5;
                    voucherCartSyncManager$handleIncrement$1.f47433d = function6;
                    voucherCartSyncManager$handleIncrement$1.f47434e = num4;
                    voucherCartSyncManager$handleIncrement$1.f47435f = num5;
                    voucherCartSyncManager$handleIncrement$1.f47436g = null;
                    voucherCartSyncManager$handleIncrement$1.f47437h = i2;
                    voucherCartSyncManager$handleIncrement$1.f47438i = iMin;
                    voucherCartSyncManager$handleIncrement$1.f47439j = iMin2;
                    voucherCartSyncManager$handleIncrement$1.f47442m = 4;
                    objD = n.D(dVar16, voucherCartSyncManager$handleIncrement$updatedQuantity$5, voucherCartSyncManager$handleIncrement$1);
                    if (objD != coroutineSingletons) {
                        dealInformation4 = dealInformation3;
                        i3 = i2;
                        i4 = iMin;
                        objD2 = objD;
                        i5 = iMin2;
                        num6 = num4;
                        function7 = function5;
                        function8 = function6;
                        observableInt4 = observableInt3;
                        num7 = num5;
                        iIntValue2 = ((Number) objD2).intValue();
                        if (iIntValue2 != i3) {
                            kotlinx.coroutines.scheduling.e eVar18 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar17 = m.f88127a.f87714d;
                            VoucherCartSyncManager$handleIncrement$5 voucherCartSyncManager$handleIncrement$12 = new VoucherCartSyncManager$handleIncrement$5(observableInt4, iIntValue2, i3, num7, function8, dealInformation4, num6, function7, null);
                            voucherCartSyncManager$handleIncrement$1.f47431a = null;
                            voucherCartSyncManager$handleIncrement$1.b = null;
                            voucherCartSyncManager$handleIncrement$1.f47432c = null;
                            voucherCartSyncManager$handleIncrement$1.f47433d = null;
                            voucherCartSyncManager$handleIncrement$1.f47434e = null;
                            voucherCartSyncManager$handleIncrement$1.f47435f = null;
                            voucherCartSyncManager$handleIncrement$1.f47436g = null;
                            voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                            voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                            voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                            voucherCartSyncManager$handleIncrement$1.f47442m = 6;
                        } else {
                            kotlinx.coroutines.scheduling.e eVar19 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar18 = m.f88127a.f87714d;
                            VoucherCartSyncManager$handleIncrement$4 voucherCartSyncManager$handleIncrement$13 = new VoucherCartSyncManager$handleIncrement$4(observableInt4, iIntValue2, num6, function7, dealInformation4, null);
                            voucherCartSyncManager$handleIncrement$1.f47431a = null;
                            voucherCartSyncManager$handleIncrement$1.b = null;
                            voucherCartSyncManager$handleIncrement$1.f47432c = null;
                            voucherCartSyncManager$handleIncrement$1.f47433d = null;
                            voucherCartSyncManager$handleIncrement$1.f47434e = null;
                            voucherCartSyncManager$handleIncrement$1.f47435f = null;
                            voucherCartSyncManager$handleIncrement$1.f47436g = null;
                            voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                            voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                            voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                            voucherCartSyncManager$handleIncrement$1.f47442m = 5;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                l.b(objD2);
                return Boolean.FALSE;
            case 4:
                i5 = voucherCartSyncManager$handleIncrement$1.f47439j;
                i4 = voucherCartSyncManager$handleIncrement$1.f47438i;
                int i7 = voucherCartSyncManager$handleIncrement$1.f47437h;
                num5 = voucherCartSyncManager$handleIncrement$1.f47435f;
                Integer num8 = voucherCartSyncManager$handleIncrement$1.f47434e;
                Function1 function10 = voucherCartSyncManager$handleIncrement$1.f47433d;
                Function1 function11 = voucherCartSyncManager$handleIncrement$1.f47432c;
                DealInformation dealInformation5 = voucherCartSyncManager$handleIncrement$1.b;
                observableInt3 = voucherCartSyncManager$handleIncrement$1.f47431a;
                l.b(objD2);
                dealInformation4 = dealInformation5;
                i3 = i7;
                num6 = num8;
                function8 = function10;
                function7 = function11;
                observableInt4 = observableInt3;
                num7 = num5;
                iIntValue2 = ((Number) objD2).intValue();
                if (iIntValue2 != i3) {
                    kotlinx.coroutines.scheduling.e eVar110 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar19 = m.f88127a.f87714d;
                    VoucherCartSyncManager$handleIncrement$4 voucherCartSyncManager$handleIncrement$14 = new VoucherCartSyncManager$handleIncrement$4(observableInt4, iIntValue2, num6, function7, dealInformation4, null);
                    voucherCartSyncManager$handleIncrement$1.f47431a = null;
                    voucherCartSyncManager$handleIncrement$1.b = null;
                    voucherCartSyncManager$handleIncrement$1.f47432c = null;
                    voucherCartSyncManager$handleIncrement$1.f47433d = null;
                    voucherCartSyncManager$handleIncrement$1.f47434e = null;
                    voucherCartSyncManager$handleIncrement$1.f47435f = null;
                    voucherCartSyncManager$handleIncrement$1.f47436g = null;
                    voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                    voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                    voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                    voucherCartSyncManager$handleIncrement$1.f47442m = 5;
                    break;
                } else {
                    kotlinx.coroutines.scheduling.e eVar111 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar110 = m.f88127a.f87714d;
                    VoucherCartSyncManager$handleIncrement$5 voucherCartSyncManager$handleIncrement$15 = new VoucherCartSyncManager$handleIncrement$5(observableInt4, iIntValue2, i3, num7, function8, dealInformation4, num6, function7, null);
                    voucherCartSyncManager$handleIncrement$1.f47431a = null;
                    voucherCartSyncManager$handleIncrement$1.b = null;
                    voucherCartSyncManager$handleIncrement$1.f47432c = null;
                    voucherCartSyncManager$handleIncrement$1.f47433d = null;
                    voucherCartSyncManager$handleIncrement$1.f47434e = null;
                    voucherCartSyncManager$handleIncrement$1.f47435f = null;
                    voucherCartSyncManager$handleIncrement$1.f47436g = null;
                    voucherCartSyncManager$handleIncrement$1.f47437h = i3;
                    voucherCartSyncManager$handleIncrement$1.f47438i = i4;
                    voucherCartSyncManager$handleIncrement$1.f47439j = i5;
                    voucherCartSyncManager$handleIncrement$1.f47442m = 6;
                    break;
                }
                return coroutineSingletons;
            case 5:
                l.b(objD2);
                return Boolean.FALSE;
            case 6:
                l.b(objD2);
                return Boolean.TRUE;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final void g(ObservableInt observableInt, SkuData skuData) {
        observableInt.getClass();
        skuData.getClass();
        h(observableInt, skuData, null);
        n.w(this.f47481c, null, null, new VoucherCartSyncManager$initCartSync$1(this, observableInt, skuData, null), 3);
    }

    public final void h(ObservableInt observableInt, SkuData skuData, in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar) {
        observableInt.getClass();
        skuData.getClass();
        VoucherItem voucherItemC = c(skuData, observableInt.b);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(this.f47481c, kotlinx.coroutines.scheduling.d.f88225a, null, new VoucherCartSyncManager$loadQuantityFromStorage$1(this, voucherItemC, observableInt, bVar, null), 2);
    }
}
