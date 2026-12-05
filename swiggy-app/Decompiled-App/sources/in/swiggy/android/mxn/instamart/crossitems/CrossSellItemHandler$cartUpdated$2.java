package in.swiggy.android.mxn.instamart.crossitems;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.e;
import in.swiggy.android.imCart.operations.f;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.crossitems.CrossSellItemHandler$cartUpdated$2", f = "CrossSellItemHandler.kt", l = {187}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CrossSellItemHandler$cartUpdated$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59752a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f59753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f59755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f59757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.instamart.item.kit.interfaces.c f59758h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossSellItemHandler$cartUpdated$2(b bVar, i iVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, String str, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f59753c = iVar;
        this.f59754d = arrayList;
        this.f59755e = map;
        this.f59756f = arrayList2;
        this.f59757g = str;
        this.f59758h = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new CrossSellItemHandler$cartUpdated$2(this.b, this.f59753c, this.f59754d, this.f59755e, this.f59756f, this.f59757g, this.f59758h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CrossSellItemHandler$cartUpdated$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        String str2;
        String superCategory;
        Variation variation;
        Variation variation2;
        String brandName;
        Variation variation3;
        String category;
        Variation variation4;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f59752a;
        if (i2 == 0) {
            l.b(obj);
            this.f59752a = 1;
            b bVar = this.b;
            bVar.getClass();
            i iVar = this.f59753c;
            boolean z = iVar instanceof f;
            f fVar = z ? (f) iVar : null;
            String str3 = "";
            if (fVar == null || (str = fVar.f52426g) == null) {
                str = "";
            }
            bVar.q = str;
            f fVar2 = z ? (f) iVar : null;
            if (fVar2 == null || (str2 = fVar2.f52421a) == null) {
                str2 = "";
            }
            f fVar3 = z ? (f) iVar : null;
            Boolean boolValueOf = fVar3 != null ? Boolean.valueOf(fVar3.f52424e) : null;
            f fVar4 = z ? (f) iVar : null;
            in.swiggy.android.imCart.data.l lVar = fVar4 != null ? fVar4.b : null;
            if (lVar == null || (variation4 = lVar.f52274c) == null || (superCategory = variation4.getSuperCategory()) == null) {
                superCategory = "";
            }
            if (lVar != null && (variation3 = lVar.f52274c) != null && (category = variation3.getCategory()) != null) {
                str3 = category;
            }
            Object objG = bVar.g(bVar.q, str2, boolValueOf, superCategory, str3, this.f59754d, this.f59755e, this.f59756f, (6144 & 256) == 0, (lVar == null || (variation2 = lVar.f52274c) == null || (brandName = variation2.getBrandName()) == null || StringsKt.T(brandName)) ? null : brandName, this.f59757g, (6144 & Barcode.FORMAT_PDF417) != 0 ? false : (lVar == null || (variation = lVar.f52274c) == null || !variation.isSwitchItem()) ? false : true, (6144 & 4096) != 0 ? null : this.f59758h, this);
            if (objG != obj2) {
                objG = Unit.f87273a;
            }
            if (objG == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
