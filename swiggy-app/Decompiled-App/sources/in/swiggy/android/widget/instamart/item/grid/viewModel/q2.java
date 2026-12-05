package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.logging.MessageValidator;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class q2 extends d {
    public final IMProductWithAnalytics D;
    public final int E;
    public final BusinessLine F;
    public final Function0 G;
    public final in.swiggy.android.widget.instamart.item.dependencies.a H;
    public final ObservableField I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, ItemCollectionCard.ViewType.VIEW_TYPE_YGTI.INSTANCE, map, aVar, bVar, function0, kVar2, yVar, function2, observableInt, z, z2, aVar2, MessageValidator.MAX_MESSAGE_LEN);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        kVar2.getClass();
        observableInt.getClass();
        aVar2.getClass();
        this.D = iMProductWithAnalytics;
        this.E = i3;
        this.F = businessLine;
        this.G = function0;
        this.H = aVar2;
        this.I = new ObservableField();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public void B1() {
        this.I.f(F1());
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void E1(in.swiggy.android.imCart.operations.i iVar) {
        Object next;
        Object next2;
        Variation variation;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        Variation variation2 = null;
        IMProductWithAnalytics iMProductWithAnalytics = this.D;
        if (z) {
            InstamartProduct item = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item)) {
                Iterator<T> it = item.getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        variation2 = item.getVariations().get(0);
                        break;
                    }
                    variation2 = (Variation) it.next();
                } while (!variation2.isListingVariant());
            }
            if (variation2 != null) {
                this.s = variation2;
                iMProductWithAnalytics.setFrontSpinId(variation2.getSpinId());
                return;
            }
            return;
        }
        if (!(iVar instanceof in.swiggy.android.imCart.operations.e)) {
            if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                Iterator<T> it2 = iMProductWithAnalytics.getItem().getVariations().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.e(((Variation) next).getItemId(), ((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId()));
                Variation variation3 = (Variation) next;
                if (variation3 == null) {
                    InstamartProduct item2 = iMProductWithAnalytics.getItem();
                    if (!in.swiggy.android.dagger.n0.A(item2)) {
                        Iterator<T> it3 = item2.getVariations().iterator();
                        do {
                            if (!it3.hasNext()) {
                                variation2 = item2.getVariations().get(0);
                                break;
                            }
                            variation2 = (Variation) it3.next();
                        } while (!variation2.isListingVariant());
                    }
                    variation3 = variation2;
                }
                if (variation3 != null) {
                    this.s = variation3;
                    iMProductWithAnalytics.setFrontSpinId(variation3.getSpinId());
                    return;
                }
                return;
            }
            return;
        }
        in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
        String str = eVar.b;
        String str2 = eVar.f52418c;
        ItemType itemType = this.y;
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        if (kVar.W1(str, str2, itemType) == 0) {
            Pair pair = (Pair) CollectionsKt.firstOrNull(kVar.B0(eVar.f52417a));
            Iterator<T> it4 = iMProductWithAnalytics.getItem().getVariations().iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                variation = (Variation) next2;
                if (Intrinsics.e(variation.getItemId(), pair != null ? (String) pair.f87263a : null)) {
                    break;
                }
            } while (!Intrinsics.e(variation.getSpinId(), pair != null ? (String) pair.b : null));
            Variation variation4 = (Variation) next2;
            if (variation4 == null) {
                InstamartProduct item3 = iMProductWithAnalytics.getItem();
                if (!in.swiggy.android.dagger.n0.A(item3)) {
                    Iterator<T> it5 = item3.getVariations().iterator();
                    do {
                        if (!it5.hasNext()) {
                            variation2 = item3.getVariations().get(0);
                            break;
                        }
                        variation2 = (Variation) it5.next();
                    } while (!variation2.isListingVariant());
                }
                variation4 = variation2;
            }
            if (variation4 != null) {
                this.s = variation4;
                iMProductWithAnalytics.setFrontSpinId(variation4.getSpinId());
            }
        }
    }

    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        SlotInfo slotInfo;
        String availabilityMessage;
        SlotInfo slotInfo2;
        String creativeId;
        Variation variation = this.s;
        IMProductWithAnalytics iMProductWithAnalytics = this.D;
        if (variation == null) {
            InstamartProduct item = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item)) {
                Iterator<T> it = item.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation = item.getVariations().get(0);
                        break;
                    }
                    Variation variation2 = (Variation) it.next();
                    if (variation2.isListingVariant()) {
                        variation = variation2;
                        break;
                    }
                }
            } else {
                variation = null;
            }
        }
        iMProductWithAnalytics.setFrontSpinId(variation != null ? variation.getSpinId() : null);
        String strF = in.swiggy.android.instamart.utils.b.f(variation);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.H;
        in.swiggy.android.commonsui.utils.dls.j jVar = aVar.f74128f;
        int i2 = this.E;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, in.swiggy.android.commonsui.utils.dls.j.a(jVar, this.F, Integer.valueOf(i2), Integer.valueOf(i2), false, false, 882), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        String displayName = iMProductWithAnalytics.getItem().getDisplayName();
        String strD = in.swiggy.android.instamart.utils.b.d(variation);
        String strI = variation != null ? androidx.camera.camera2.internal.l.i((int) in.swiggy.android.imCart.utils.a.d(variation, this.f74179e), "₹") : "";
        String strG = variation != null ? in.swiggy.android.instamart.utils.b.g(variation) : null;
        String strU0 = variation != null ? U0(variation) : null;
        boolean z = iMProductWithAnalytics.getItem().isAvailable() && iMProductWithAnalytics.getItem().getInStock();
        ArrayList arrayList = new ArrayList();
        for (Badge badge : iMProductWithAnalytics.getItem().getBadges()) {
            Icon icon = badge.getIcon();
            arrayList.add(new in.swiggy.dls.im.componentkit.items.u(badge.getText(), in.swiggy.android.dlsutils.e.c(badge.getTextColor(), "text_color_highest_emphasis_inverse"), badge.getBackgroundColor(), in.swiggy.android.dish.dishviewmodels.h0.v(badge.getBadgeType()), (icon == null || (creativeId = icon.getCreativeId()) == null) ? null : new in.swiggy.android.dls.imageloading.e(creativeId, in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, this.F, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, 0, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        }
        return new in.swiggy.dls.im.componentkit.items.n0(eVar, null, null, null, null, displayName, null, null, strU0, strG, strD, strI, z, arrayList, this.E, 0, 1.0f, Q0(J1()), new e(this, 11), null, null, null, null, false, null, null, iMProductWithAnalytics.getItem().getVariations().size() > 1, null, null, variation != null ? variation.isRxRequired() : false, false, null, (variation == null || (slotInfo2 = variation.getSlotInfo()) == null) ? false : slotInfo2.isAvailable(), (variation == null || (slotInfo = variation.getSlotInfo()) == null || (availabilityMessage = slotInfo.getAvailabilityMessage()) == null) ? "" : availabilityMessage, null, a1(variation), false, false, false, null, null, null, null, null, false, null, null, null, null, false, V0(variation), null, false, null, null, 1987608606, -1073742093, 15);
    }

    public in.swiggy.android.dls.addbutton.w J1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.r.f43982c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.H;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public List f1(View view) {
        view.getClass();
        return EmptyList.f87280a;
    }
}
