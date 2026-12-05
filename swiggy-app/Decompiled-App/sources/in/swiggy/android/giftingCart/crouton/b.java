package in.swiggy.android.giftingCart.crouton;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commonsui.utils.dls.g;
import in.swiggy.android.discovery.gifting.e;
import in.swiggy.android.giftingCart.d;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.giftingCartKit.operations.f;
import in.swiggy.android.imCart.crouton.c;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.giftingCartKit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f51633a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f51634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f51635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f51636e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f51637f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f51638g = new ObservableField();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f51639h = new ObservableField();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.fragments.scenesOnboarding.c f51640i = new in.swiggy.android.fragments.scenesOnboarding.c(this, 4);

    public b(d dVar, g gVar, in.swiggy.android.commonsui.utils.dls.a aVar, e eVar) {
        this.f51633a = dVar;
        this.b = gVar;
        this.f51634c = aVar;
        this.f51635d = eVar;
        a();
    }

    public static int b(in.swiggy.android.giftingCartKit.models.a aVar) {
        List list;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = aVar.b;
        int size = 0;
        int size2 = aVar2 != null ? aVar2.C().size() : 0;
        i iVar = aVar.f51673a;
        if (iVar != null && (list = iVar.b) != null) {
            size = list.size();
        }
        return size2 + size;
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.a
    public final void O1(f fVar) {
        fVar.getClass();
        a();
    }

    public final void a() {
        in.swiggy.dls.im.componentkit.croutons.cart.gifting.a aVar;
        GiftingItemType giftingItemTypeD;
        MenuItem menuItemM;
        Variation variation;
        List<String> images;
        List list;
        List<l> list2;
        d dVar = this.f51633a;
        in.swiggy.android.giftingCartKit.models.a aVarB = dVar != null ? dVar.b() : new in.swiggy.android.giftingCartKit.models.a(null, null);
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = aVarB.b;
        double dI0 = (aVar2 != null ? aVar2.i0() : 0.0d) + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if ((aVar2 != null ? aVar2.l() : 0.0d) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && aVar2 != null) {
            aVar2.i0();
        }
        i iVar = aVarB.f51673a;
        if (iVar != null && (list2 = iVar.b) != null) {
            for (l lVar : list2) {
                dI0 += lVar.f52274c.getPrice().getDiscounted() * ((double) lVar.b);
                lVar.f52274c.getPrice().getActual();
            }
        }
        Double dValueOf = Double.valueOf(dI0);
        Integer numValueOf = Integer.valueOf(dVar != null ? dVar.e() : 0);
        double dDoubleValue = dValueOf.doubleValue();
        int iIntValue = numValueOf.intValue();
        in.swiggy.android.giftingCartKit.models.a aVarB2 = dVar != null ? dVar.b() : new in.swiggy.android.giftingCartKit.models.a(null, null);
        g gVar = this.b;
        in.swiggy.android.commonsui.utils.dls.a aVar3 = this.f51634c;
        if (dVar != null && (giftingItemTypeD = dVar.f51644e.d()) != null) {
            int i2 = a.f51632a[giftingItemTypeD.ordinal()];
            ObservableField observableField = this.f51638g;
            if (i2 == 1) {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar4 = aVarB2.b;
                MenuItemInCart menuItemInCart = aVar4 != null ? (MenuItemInCart) CollectionsKt.d0(aVar4.B()) : null;
                observableField.f(new in.swiggy.dls.im.componentkit.croutons.cart.gifting.c((menuItemInCart == null || (menuItemM = menuItemInCart.m()) == null) ? null : menuItemM.mImagePath, b(aVarB2), aVar3, gVar));
            } else if (i2 != 2) {
                p.j();
                return;
            } else {
                i iVar2 = aVarB2.f51673a;
                l lVar2 = (iVar2 == null || (list = iVar2.b) == null) ? null : (l) CollectionsKt.d0(list);
                observableField.f(new in.swiggy.dls.im.componentkit.croutons.cart.gifting.c((lVar2 == null || (variation = lVar2.f52274c) == null || (images = variation.getImages()) == null) ? null : (String) CollectionsKt.firstOrNull(images), b(aVarB2), aVar3, gVar));
            }
        }
        if (iIntValue == 0) {
            aVar = null;
        } else if (iIntValue != 1) {
            aVar = new in.swiggy.dls.im.componentkit.croutons.cart.gifting.a(iIntValue + " Items | ₹" + kotlin.math.c.a(dDoubleValue), dDoubleValue);
        } else {
            aVar = new in.swiggy.dls.im.componentkit.croutons.cart.gifting.a(androidx.camera.camera2.internal.l.i(kotlin.math.c.a(dDoubleValue), "1 Item | ₹"), dDoubleValue);
        }
        ObservableField observableField2 = this.f51639h;
        ObservableBoolean observableBoolean = this.f51637f;
        if (aVar == null) {
            observableBoolean.f(false);
            observableField2.f(null);
        } else {
            observableBoolean.f(true);
            StringBuilder sbL = k.l("you have ", aVar.f83538a, aVar.b, " that costs ");
            sbL.append(" and ");
            observableField2.f(new in.swiggy.dls.im.componentkit.croutons.cart.gifting.b(aVar, aVar3, gVar, new in.swiggy.android.dls.a(sbL.toString(), "go to cart")));
        }
    }
}
