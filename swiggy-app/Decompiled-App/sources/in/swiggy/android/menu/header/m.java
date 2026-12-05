package in.swiggy.android.menu.header;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f55923a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f55926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f55927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Restaurant f55928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f55929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f55930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f55931j;

    /* JADX WARN: Code duplicated, block: B:66:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x004b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public m(RestaurantEntity restaurantEntity, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.menu.impl.a aVar2, String str, ObservableInt observableInt) {
        List<ImageBadge> imageBadges;
        String imageDesc;
        String iconImg;
        restaurantEntity.getClass();
        observableInt.getClass();
        this.f55923a = kVar;
        this.b = cVar;
        this.f55924c = aVar;
        this.f55925d = aVar2;
        this.f55926e = str;
        this.f55927f = observableInt;
        Restaurant data = restaurantEntity.getData();
        this.f55928g = data;
        this.f55929h = kotlin.collections.p0.e(new Pair("widgetId", restaurantEntity.getWidgetId()));
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f55930i = observableArrayList;
        this.f55931j = new ArrayList();
        observableArrayList.clear();
        List<RestAttributes> list = data.attributes;
        if (list != null) {
            for (RestAttributes restAttributes : list) {
                String type = restAttributes.getType();
                if (type != null) {
                    int iHashCode = type.hashCode();
                    if (iHashCode != -1874333439) {
                        if (iHashCode != 68505054) {
                            if (iHashCode == 2091563561 && type.equals(in.swiggy.android.tejas.commons.oldapi.models.restaurant.i.HYGIENE)) {
                                iconImg = restAttributes.getIconImg();
                                if (iconImg == null && !StringsKt.T(iconImg)) {
                                    in.swiggy.android.mvvm.services.k kVar2 = this.f55923a;
                                    int iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_44dp);
                                    kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_44dp);
                                    a(this, iconImg, iN);
                                }
                            }
                        } else if (type.equals(in.swiggy.android.tejas.commons.oldapi.models.restaurant.i.HALAL)) {
                            iconImg = restAttributes.getIconImg();
                            if (iconImg == null) {
                            }
                        }
                    } else if (type.equals(in.swiggy.android.tejas.commons.oldapi.models.restaurant.i.QUALITY_PACKAGING)) {
                        iconImg = restAttributes.getIconImg();
                        if (iconImg == null) {
                        }
                    }
                }
            }
        }
        this.f55931j.clear();
        Badges badges = data.restaurantBadges;
        if (badges != null && (imageBadges = badges.getImageBadges()) != null) {
            for (ImageBadge imageBadge : imageBadges) {
                String imageId = imageBadge.getImageId();
                if (imageId != null && !StringsKt.T(imageId)) {
                    in.swiggy.android.mvvm.services.k kVar3 = this.f55923a;
                    int iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_25dp);
                    kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_66dp);
                    if (a(this, imageId, iN2) && (imageDesc = imageBadge.getImageDesc()) != null && !StringsKt.T(imageDesc)) {
                        this.f55931j.add(imageBadge);
                    }
                }
            }
        }
        int size = observableArrayList.size();
        ObservableInt observableInt2 = this.f55927f;
        if (size <= 0) {
            observableInt2.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            return;
        }
        observableInt2.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f55924c;
        String str2 = data.mId;
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(this.f55931j);
        strC.getClass();
        String str3 = this.f55926e;
        aVar3.a(aVar3.i("menu", "impression-menu-badge", str2, "9999", strC, kotlin.collections.p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3 == null ? "null" : str3))));
    }

    public static boolean a(m mVar, String str, int i2) {
        ObservableArrayList observableArrayList = mVar.f55930i;
        if (observableArrayList.size() >= 2) {
            return false;
        }
        observableArrayList.add(new e(i2, in.swiggy.android.commons.utils.contextservice.c.a(mVar.b, str, mVar.f55929h), mVar.f55923a.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
        return true;
    }
}
