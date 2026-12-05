package in.swiggy.android.repositories.cart.impl;

import coil3.network.g;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartMetaData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartSuperData;
import in.swiggy.android.tejas.im.feature.model.cartdata.MetaDataValues;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.repositories.cart.interfaces.cart.c {
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62766c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f62771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f62772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f62773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f62774k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f62765a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62767d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62768e = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient io.reactivex.processors.c f62775l = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient io.reactivex.processors.c f62776m = new io.reactivex.processors.c();

    public final void a(String str) {
        if (StringsKt.T(this.f62768e)) {
            g.I(str, this.f62765a.isEmpty());
        }
    }

    public final void b(GetIMCartData getIMCartData) {
        MetaDataValues values;
        InstamartSuperData superData = getIMCartData.getSuperData();
        Boolean contactlessDelivery = null;
        this.f62770g = superData != null ? superData.getSubscriptionPlanId() : null;
        InstamartMetaData metaData = getIMCartData.getMetaData();
        if (metaData != null && (values = metaData.getValues()) != null) {
            contactlessDelivery = values.getContactlessDelivery();
        }
        this.f62771h = contactlessDelivery;
        this.f62772i = getIMCartData.getAddressId();
        this.f62773j = getIMCartData.getDeliveryType();
        this.f62774k = getIMCartData.getSlotId();
        this.f62768e = in.swiggy.android.nux.fragments.b.M(getIMCartData);
    }

    public final void c() {
        Collection collectionValues = this.f62765a.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((LocalInstamartItem) it.next()).getQuantity();
        }
        this.f62766c = quantity;
        Collection<LocalInstamartItem> collectionValues2 = this.f62765a.values();
        collectionValues2.getClass();
        double price = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (LocalInstamartItem localInstamartItem : collectionValues2) {
            price += localInstamartItem.getPrice() * ((double) localInstamartItem.getQuantity());
        }
        this.b = price;
    }

    public final void d() {
        this.f62765a = new HashMap();
        this.b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f62766c = 0;
        this.f62767d = "";
        this.f62769f = null;
        this.f62770g = null;
        this.f62771h = null;
        this.f62772i = null;
        this.f62773j = null;
        this.f62774k = null;
        this.f62776m.onNext(Unit.f87273a);
    }
}
