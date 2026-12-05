package in.swiggy.android.track.v4.viewmodels.crosssell;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.listeners.j;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.imCart.q;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.track.v4.navigation.s;
import java.util.List;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f67490a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f67491c;

    public b(j jVar, MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        this.f67490a = jVar;
        this.b = mutableLiveData;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final int A3(String str, ItemType itemType) {
        str.getClass();
        itemType.getClass();
        return this.f67490a.A3(str, itemType);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final List B0(String str) {
        str.getClass();
        return this.f67490a.B0(str);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        instamartProduct.getClass();
        return this.f67490a.G(instamartProduct, z, z2);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final int W1(String str, String str2, ItemType itemType) {
        str.getClass();
        str2.getClass();
        itemType.getClass();
        return this.f67490a.W1(str, str2, itemType);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final boolean X2(InstamartProduct instamartProduct) {
        instamartProduct.getClass();
        return false;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda) {
        Object objD = this.f67490a.d(offerToastInfo, suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final e0 getCart() {
        return this.f67490a.f52388a.getCart();
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void o(i iVar) {
        if (!this.f67491c) {
            this.f67490a.o(iVar);
            return;
        }
        this.b.setValue(new l(new s(true)));
        this.f67491c = false;
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void p(q qVar) {
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final Object s3(Set set, d dVar) {
        Object objS3 = this.f67490a.s3(set, dVar);
        return objS3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objS3 : Unit.f87273a;
    }
}
