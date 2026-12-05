package in.swiggy.android.mxn.instamart.shoppingList;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableField;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.dls.im.componentkit.items.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f59938m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59939a;
    public final IMProductWithAnalytics b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f59940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f59941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f59942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f59943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f59944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f59945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f59946i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f59947j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f59948k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f59949l;

    public a(int i2, IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar) {
        iMProductWithAnalytics.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f59939a = i2;
        this.b = iMProductWithAnalytics;
        this.f59940c = hVar;
        this.f59941d = gVar;
        this.f59943f = new ObservableField();
        this.f59944g = new ObservableField();
        this.f59945h = new ObservableField();
        this.f59946i = new ObservableField(new in.swiggy.dls.im.componentkit.items.shoppingList.f(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(7), false, false));
        this.f59947j = true;
        this.f59948k = true;
        this.f59949l = LazyKt.lazy(new in.swiggy.android.mxn.grid.nativemxn.i(9));
    }

    public static in.swiggy.dls.im.componentkit.items.shoppingList.a I0(Variation variation) {
        return new in.swiggy.dls.im.componentkit.items.shoppingList.a(l.i((int) variation.getPrice().getActual(), "₹"), l.i((int) variation.getPrice().getDiscounted(), "₹"), 12);
    }

    public ObservableField F0() {
        return this.f59946i;
    }

    public abstract boolean K0();

    public boolean M0() {
        return this.f59947j;
    }

    public boolean P0() {
        return this.f59948k;
    }

    public int Q0() {
        return ((Number) this.f59949l.getF87262a()).intValue();
    }

    public int R0() {
        return 1;
    }

    public final dagger.a T0() {
        dagger.a aVar = this.f59942e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("shoppingListItemListener");
        throw null;
    }

    public final void U0(Variation variation) {
        Object next;
        String id;
        Iterator<T> it = variation.getMediaItems().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MediaItem) next).getType() != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a);
        MediaItem mediaItem = (MediaItem) next;
        if ((mediaItem == null || (id = mediaItem.getId()) == null) && (id = (String) CollectionsKt.firstOrNull(variation.getImages())) == null) {
            id = "";
        }
        this.f59943f.f(new in.swiggy.dls.im.componentkit.items.shoppingList.h(variation.getName(), variation.getQuantityPrimaryDescription(), new in.swiggy.android.dls.imageloading.e(id, this.f59940c, this.f59941d), variation.getInStock(), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(19, this, variation)));
        a1(variation, false);
        X0(variation);
        Y0(variation);
    }

    public void V0(Variation variation) {
        Object obj = T0().get();
        obj.getClass();
        ((b) obj).a(this.b, variation.getSpinId(), new ArrayList(), new HashMap());
    }

    public abstract void X0(Variation variation);

    public void Y0(Variation variation) {
    }

    public final void a1(Variation variation, boolean z) {
        a0 a0VarB;
        in.swiggy.dls.im.componentkit.items.shoppingList.a aVar;
        boolean zM0 = M0();
        ObservableField observableField = this.f59944g;
        if (!zM0) {
            observableField.f(null);
            return;
        }
        String strI = l.i((int) variation.getPrice().getActual(), "₹");
        if (!K0() || (a0VarB = in.swiggy.android.imCart.utils.a.b(variation, z, false)) == null) {
            aVar = I0(variation);
        } else if (variation.getPrice().getFlashSalePrice() != null) {
            int iR0 = R0();
            FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
            if (flashSalePrice != null && iR0 <= flashSalePrice.getRedemptionUnits()) {
                aVar = new in.swiggy.dls.im.componentkit.items.shoppingList.a(strI, l.i((int) variation.getPrice().getDiscounted(), "₹"), 4);
            } else {
                FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
                aVar = new in.swiggy.dls.im.componentkit.items.shoppingList.a(strI, flashSalePrice2 != null ? l.i((int) flashSalePrice2.getNonFlashSalePrice(), "₹") : null, 12);
            }
        } else {
            aVar = a0VarB.f83752d ? new in.swiggy.dls.im.componentkit.items.shoppingList.a(strI, l.i(a0VarB.f83750a, "₹"), 8) : I0(variation);
        }
        observableField.f(aVar);
    }
}
