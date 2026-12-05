package in.swiggy.android.imCart.listeners;

import android.content.SharedPreferences;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.q;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.v0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52388a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    public j(y yVar, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences) {
        yVar.getClass();
        sharedPreferences.getClass();
        this.f52388a = yVar;
        this.b = kVar;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final int A3(String str, ItemType itemType) {
        str.getClass();
        itemType.getClass();
        e0 cart = this.f52388a.getCart();
        int i2 = 0;
        if (cart instanceof c0) {
            for (in.swiggy.android.imCart.data.l lVar : ((c0) cart).f52017a.b) {
                if (Intrinsics.e(lVar.f52273a, str) && in.swiggy.android.dovoucher.di.a.x(lVar, itemType)) {
                    i2 += lVar.b;
                }
            }
        }
        return i2;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final List B0(String str) {
        str.getClass();
        e0 cart = this.f52388a.getCart();
        if (!(cart instanceof c0)) {
            return EmptyList.f87280a;
        }
        in.swiggy.android.imCart.data.i iVar = ((c0) cart).f52017a;
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.imCart.data.l lVar : iVar.b) {
            String str2 = lVar.f52273a;
            Variation variation = lVar.f52274c;
            if (Intrinsics.e(str2, str)) {
                arrayList.add(new Pair(variation.getItemId(), variation.getSpinId()));
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        ItemType itemType;
        String spinId;
        instamartProduct.getClass();
        e0 cart = this.f52388a.getCart();
        if (!(cart instanceof c0)) {
            return new Triple(Boolean.FALSE, null, null);
        }
        List list = ((c0) cart).f52017a.b;
        Variation variation = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
        if (variation == null || (spinId = variation.getSpinId()) == null || !x.x(spinId, "BXGY_", false)) {
            itemType = z2 ? ItemType.STEAL_DEAL : ItemType.SPIN_COLLECTION_ITEM;
        } else {
            itemType = ItemType.BXGY_FREEBIE;
        }
        in.swiggy.android.imCart.quantity.f fVarH = in.swiggy.android.dovoucher.di.a.h(instamartProduct, list, z, itemType);
        if (fVarH instanceof in.swiggy.android.imCart.quantity.b) {
            Boolean bool = Boolean.FALSE;
            in.swiggy.android.imCart.data.l lVar = ((in.swiggy.android.imCart.quantity.b) fVarH).f52440a;
            return new Triple(bool, lVar.f52274c, lVar.f52276e);
        }
        if (fVarH instanceof in.swiggy.android.imCart.quantity.e) {
            return new Triple(Boolean.TRUE, null, null);
        }
        if (fVarH.equals(in.swiggy.android.imCart.quantity.c.f52441a) || (fVarH instanceof in.swiggy.android.imCart.quantity.d)) {
            return new Triple(Boolean.FALSE, null, null);
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final int W1(String str, String str2, ItemType itemType) {
        str.getClass();
        str2.getClass();
        itemType.getClass();
        e0 cart = this.f52388a.getCart();
        int i2 = 0;
        if (cart instanceof c0) {
            for (in.swiggy.android.imCart.data.l lVar : ((c0) cart).f52017a.b) {
                boolean zE = Intrinsics.e(lVar.f52274c.getItemId(), str);
                boolean zE2 = Intrinsics.e(lVar.f52274c.getSpinId(), str2);
                if (zE || zE2) {
                    if (in.swiggy.android.dovoucher.di.a.x(lVar, itemType)) {
                        i2 += lVar.b;
                    }
                }
            }
        }
        return i2;
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final boolean X2(InstamartProduct instamartProduct) {
        PrebookInfo prebookInfo;
        instamartProduct.getClass();
        instamartProduct.getClass();
        List<Variation> variations = instamartProduct.getVariations();
        if (variations.isEmpty()) {
            return false;
        }
        return variations.size() > 1 || ((prebookInfo = ((Variation) CollectionsKt.U(variations)).getPrebookInfo()) != null && prebookInfo.getShowHalfCard());
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda) {
        Object objD = this.f52388a.d(offerToastInfo, suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final e0 getCart() {
        return this.f52388a.getCart();
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final void j3(String str) {
        in.swiggy.android.listingkit.interfaces.k kVar;
        if (str == null || StringsKt.T(str) || (kVar = this.b) == null) {
            return;
        }
        kVar.c(null, "deeplink", str);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void o(in.swiggy.android.imCart.operations.i iVar) {
        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            dagger.a aVar = v0.f52491a;
            v0.c();
        }
        this.f52388a.o(iVar);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void p(q qVar) {
        this.f52388a.p(qVar);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final Object s3(Set set, kotlin.coroutines.d dVar) {
        Unit unitY = this.f52388a.y(set);
        return unitY == CoroutineSingletons.COROUTINE_SUSPENDED ? unitY : Unit.f87273a;
    }
}
