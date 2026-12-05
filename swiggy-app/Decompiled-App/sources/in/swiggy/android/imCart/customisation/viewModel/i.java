package in.swiggy.android.imCart.customisation.viewModel;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends b {
    public final y H;
    public final in.swiggy.android.instamart.repository.a I;
    public final dagger.a J;
    public final dagger.a K;
    public final in.swiggy.android.instamart.repository.i L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, y yVar, j jVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.a aVar2, dagger.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, dagger.a aVar4, in.swiggy.android.instamart.repository.i iVar, SharedPreferences sharedPreferences) {
        super(yVar, kVar, cVar, jVar, kVar2, sharedPreferences, aVar, false);
        kVar.getClass();
        cVar.getClass();
        yVar.getClass();
        jVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        kVar2.getClass();
        aVar4.getClass();
        iVar.getClass();
        sharedPreferences.getClass();
        this.H = yVar;
        this.I = aVar2;
        this.J = aVar3;
        this.K = aVar4;
        this.L = iVar;
    }

    @Override // in.swiggy.android.imCart.customisation.viewModel.b
    public final String T3(String str) {
        str.getClass();
        dagger.a aVar = this.f52186k;
        if (aVar != null) {
            String strG = ((in.swiggy.android.instamart.repository.k) aVar.get()).g(str);
            return strG == null ? "-" : strG;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    @Override // in.swiggy.android.imCart.customisation.viewModel.b
    public final void V3(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, String str, ArrayList arrayList, HashMap map) {
        List couponLessDiscounts;
        List couponLessDiscounts2;
        in.swiggy.android.imCart.data.i iVarS3 = S3(iMProductWithAnalytics);
        ArrayList<String> arrayList2 = new ArrayList();
        boolean z = true;
        for (Variation variation : iMProductWithAnalytics.getItem().getVariations()) {
            List<String> couponLessOffers = variation.getCouponLessOffers();
            if (couponLessOffers == null || couponLessOffers.isEmpty()) {
                z = false;
            } else {
                List<String> couponLessOffers2 = variation.getCouponLessOffers();
                if (couponLessOffers2 != null) {
                    Iterator<T> it = couponLessOffers2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((String) it.next());
                    }
                }
            }
        }
        in.swiggy.android.instamart.repository.a aVar = this.I;
        if (z) {
            in.swiggy.android.instamart_base.store.data.h hVar = aVar.f54063a;
            for (String str2 : arrayList2) {
                in.swiggy.android.instamart_base.store.data.e eVar = null;
                Object obj = null;
                eVar = null;
                if (hVar != null && (couponLessDiscounts2 = hVar.getCouponLessDiscounts()) != null) {
                    for (Object obj2 : couponLessDiscounts2) {
                        if (Intrinsics.e(((in.swiggy.android.instamart_base.store.data.e) obj2).getOfferId(), str2)) {
                            obj = obj2;
                            break;
                        }
                    }
                    eVar = (in.swiggy.android.instamart_base.store.data.e) obj;
                }
                if (eVar != null && !Intrinsics.e(eVar.getDiscountOnType(), "DELIVERY")) {
                    z = false;
                }
            }
        }
        this.r.f(z);
        in.swiggy.android.instamart_base.store.data.h hVar2 = aVar.f54063a;
        if (hVar2 == null || (couponLessDiscounts = hVar2.getCouponLessDiscounts()) == null) {
            couponLessDiscounts = EmptyList.f87280a;
        }
        List list = couponLessDiscounts;
        dagger.a aVar2 = this.J;
        R3(iMProductWithAnalytics, iVarS3, str, bool, arrayList, map, list, ((in.swiggy.android.instamart.repository.g) aVar2.get()).a().f53999a, ((in.swiggy.android.instamart.repository.g) aVar2.get()).a().b);
    }

    @Override // in.swiggy.android.imCart.customisation.viewModel.b, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.L.getClass();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartVariantSelectionViewModel$init$1(this, null), 3);
    }
}
