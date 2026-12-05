package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart_base.product.InstaUpAnchorTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends u {
    public final in.swiggy.android.commonsui.lifecycle.a Y4;
    public dagger.b Z4;
    public final ObservableArrayList a5;
    public final ObservableBoolean b5;
    public final Lazy c5;
    public final Lazy d5;
    public final Lazy e5;
    public final Lazy f5;
    public final in.swiggy.android.commonsui.utils.dls.a g5;
    public final Lazy h5;
    public final ObservableBoolean i5;
    public final ObservableBoolean j5;
    public final Lazy k5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, ObservableInt observableInt, int i2, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z2) {
        super(kVar, jVar, iVar, cVar, z, observableInt, i2, aVar, z2);
        observableInt.getClass();
        this.Y4 = aVar;
        this.a5 = new ObservableArrayList();
        this.b5 = new ObservableBoolean(false);
        this.c5 = LazyKt.lazy(new v(this, 0));
        this.d5 = LazyKt.lazy(new v(this, 1));
        this.e5 = LazyKt.lazy(new v(this, 2));
        this.f5 = LazyKt.lazy(new v(this, 3));
        this.g5 = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
        this.h5 = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(15));
        this.i5 = new ObservableBoolean(false);
        this.j5 = new ObservableBoolean(false);
        this.k5 = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.b(19, jVar, iVar, this));
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final void I4(in.swiggy.android.tejas.feature.listing.l lVar) throws Throwable {
        HashMap map;
        InstamartProduct item;
        List<Variation> variations;
        Throwable th;
        String str;
        int i2;
        String itemId;
        Map<String, String> metaData;
        String itemId2;
        InstaUpAnchorTag instaUpAnchorTagE;
        lVar.getClass();
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = this.Q3;
        int i3 = 1;
        this.i5.f((aVar != null ? aVar.e() : null) != null);
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = this.Q3;
        if (aVar2 != null && (instaUpAnchorTagE = aVar2.e()) != null) {
            j jVar = (j) this.k5.getF87262a();
            jVar.getClass();
            jVar.p = j.c(instaUpAnchorTagE.getTitle());
            jVar.q = j.c(instaUpAnchorTagE.getSubTitle());
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(instaUpAnchorTagE.getTitleColor(), "text_color_high_emphasis");
            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(instaUpAnchorTagE.getSubTitleColor(), "text_color_high_emphasis");
            jVar.f52892g.f(j.a(instaUpAnchorTagE.getTitle(), textColorC).f55046a);
            jVar.f52893h.f(j.a(instaUpAnchorTagE.getSubTitle(), textColorC2).f55046a);
            jVar.f52894i.f(!instaUpAnchorTagE.getImages().isEmpty());
            jVar.f52895j.f(instaUpAnchorTagE.getActionIndex() >= 0);
            jVar.o = instaUpAnchorTagE.getActionIndex();
            ObservableField observableField = jVar.f52898m;
            String str2 = (String) CollectionsKt.firstOrNull(instaUpAnchorTagE.getImages());
            if (str2 == null) {
                str2 = "";
            }
            observableField.f(str2);
            jVar.n.f(instaUpAnchorTagE.getSubTitle().length() == 0);
            if (jVar.p.length() > 0) {
                jVar.b("impression-pdp-instaupgrade-cta", true);
            }
        }
        ObservableArrayList observableArrayList = this.u3;
        observableArrayList.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = this.X1;
        if (map2 != null) {
            map2.put("fullScreen", String.valueOf(this.m3));
            Variation variationP4 = p4();
            if (variationP4 == null || (itemId2 = variationP4.getItemId()) == null) {
                itemId2 = "";
            }
            map2.put("itemId", itemId2);
            map = map2;
        } else {
            map = null;
        }
        int size = lVar.i().size();
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        for (Object obj : CollectionsKt.P(lVar.i(), 1)) {
            int i7 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            int i8 = i5 + i3;
            RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
            if (contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) {
                th = null;
                str = null;
            } else {
                th = null;
                str = metaData.get("GROUPED_CARD_KEY");
            }
            boolean zE = Intrinsics.e(str, OrderInfo.JOB_TYPE_INSTAMART);
            if (zE && !z) {
                arrayList = new ArrayList();
            }
            if (zE || !z) {
                i2 = i6;
            } else {
                String strF = r4().f(StoreType.PRIMARY);
                Variation variationP5 = p4();
                if (variationP5 == null || (itemId = variationP5.getItemId()) == null) {
                    itemId = "";
                }
                l0 l0Var = new l0(strF, itemId, arrayList);
                dagger.b bVar = this.Z4;
                if (bVar == null) {
                    Intrinsics.l("productHighlightInjector");
                    throw th;
                }
                bVar.injectMembers(l0Var);
                arrayList2.add(l0Var);
                i2 = i3;
            }
            ArrayList arrayList3 = zE ? arrayList : arrayList2;
            in.swiggy.android.viewmodelfactoryutils.l lVar2 = this.S;
            if (lVar2 == null) {
                Intrinsics.l("viewModelFactory");
                throw th;
            }
            in.swiggy.android.mvvm.base.a aVarC = lVar2.c(i8, listingCardEntity, arrayList3, (HashMap) this.h5.getF87262a(), BusinessLine.Instamart, new v(this, 4), map);
            if (aVarC != null) {
                arrayList3.add(aVarC);
            }
            if (i2 != 0 && i4 != size - 2) {
                arrayList2.add(new in.swiggy.android.pagination.viewmodels.a(this.f52935d.n(in.swiggy.android.commonsui.ui.g.dimen_1dp), in.swiggy.android.searchresults.i.filter_divider));
            }
            i5 = i8;
            i4 = i7;
            i6 = i2;
            i3 = 1;
            z = zE;
        }
        observableArrayList.addAll(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext() && !(((in.swiggy.android.mvvm.base.a) it.next()) instanceof l0)) {
        }
        this.j5.f(false);
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = m4();
        if (aVarM4 != null) {
            aVarM4.f54832g.f(false);
        }
        U4();
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        z4((iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (variations = item.getVariations()) == null) ? null : variations.get(0));
        T3();
        U3();
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final ObservableArrayList K4() {
        return this.u3;
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final ObservableArrayList L4() {
        return this.u3;
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final void T4(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.a5) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final HashMap X3() {
        return (HashMap) this.h5.getF87262a();
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final void X4() {
        com.google.android.gms.internal.mlkit_genai_prompt.a.n(this.f52935d, in.swiggy.android.commonsui.ui.g.dimen_127dp, this.V2);
        this.b5.f(true);
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final void a5(boolean z) {
        super.a5(z);
        dagger.a aVar = this.K;
        if (aVar == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        ((in.swiggy.android.imCart.listeners.l) aVar.get()).getClass();
        in.swiggy.android.imCart.listeners.l.a(this.a5, z);
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final void g5() {
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = m4();
        if (aVarM4 == null) {
            return;
        }
        ObservableArrayList observableArrayList = this.u3;
        if (!observableArrayList.isEmpty() || observableArrayList.contains(aVarM4)) {
            return;
        }
        observableArrayList.add(aVarM4);
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final ObservableArrayList i5() {
        return this.a5;
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Lazy lazy = this.c5;
        if (lazy.isInitialized()) {
            PdpContentItems pdpContentItems = (PdpContentItems) lazy.getF87262a();
            pdpContentItems.f52826c.c(pdpContentItems.f52827d);
        }
        ObservableArrayList observableArrayList = this.a5;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }

    @Override // in.swiggy.android.imPdp.viewmodels.u
    public final void w4(boolean z) {
    }
}
