package in.swiggy.android.dodineoutwidgets.factories;

import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dodineoutwidgets.models.TagDisplayType;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.u;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements in.swiggy.android.viewmodelfactoryutils.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46600a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f46601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f46602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f46603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c f46605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f46606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f46607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f46608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f46609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f46610l;

    public p(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2, in.swiggy.android.web.intentChooser.b bVar) {
        cVar.getClass();
        kVar.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f46600a = cVar;
        this.b = kVar;
        this.f46601c = jVar;
        this.f46602d = iVar;
        this.f46603e = aVar;
        this.f46604f = aVar2;
        this.f46605g = cVar2;
        this.f46606h = bVar;
        final int i2 = 0;
        this.f46607i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.o
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                p pVar = this.b;
                switch (i3) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(pVar.f46601c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 11);
                }
            }
        });
        final int i3 = 1;
        this.f46608j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.o
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                p pVar = this.b;
                switch (i4) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(pVar.f46601c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 11);
                }
            }
        });
        final int i4 = 2;
        this.f46609k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.o
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                p pVar = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(pVar.f46601c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 11);
                }
            }
        });
        final int i5 = 3;
        this.f46610l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.o
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                p pVar = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(pVar.f46601c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(pVar.f46602d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 11);
                }
            }
        });
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final /* bridge */ /* synthetic */ in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        return b((DineoutRestaurantSmallTileEntity) listingCardEntity, i2, businessLine);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d2  */
    public final in.swiggy.android.widget.commons.d b(final DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity, final int i2, BusinessLine businessLine) {
        in.swiggy.android.dls.imageloading.e eVar;
        Iterator it;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.dodineoutwidgets.models.a aVar;
        String title;
        long jIntValue;
        Tag.TagItem tagItem;
        in.swiggy.android.dls.imageloading.e eVar3;
        String str;
        String str2;
        String imageId;
        dineoutRestaurantSmallTileEntity.getClass();
        businessLine.getClass();
        DineoutRestaurantSmallTileData data = dineoutRestaurantSmallTileEntity.getData();
        io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
        ObservableBoolean observableBoolean = new ObservableBoolean(data.isFavourite());
        in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar = new in.swiggy.android.widget_item_dinersone_restaurant_kit.d(observableBoolean, data.getId(), this.f46605g, this.f46603e, this.f46604f, this.b, aVar2, null);
        BrandLogo brandLogo = data.getBrandLogo();
        Lazy lazy = this.f46607i;
        String str3 = CLConstants.DOT_SALT_DELIMETER;
        if (brandLogo == null || (imageId = brandLogo.getImageId()) == null) {
            eVar = null;
        } else {
            if (StringsKt.T(imageId)) {
                imageId = null;
            }
            if (imageId != null) {
                try {
                    if (StringsKt.K(imageId, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        imageId = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(imageId, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                    }
                } catch (Exception unused) {
                }
                eVar = new in.swiggy.android.dls.imageloading.e(imageId, (in.swiggy.android.dls.imageloading.h) lazy.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.f46610l.getF87262a());
            } else {
                eVar = null;
            }
        }
        List<Tag> tags = data.getTags();
        int i3 = 10;
        ArrayList arrayList = new ArrayList(b0.q(tags, 10));
        Iterator it2 = tags.iterator();
        while (it2.hasNext()) {
            Tag tag = (Tag) it2.next();
            List<Tag.TagItem> items = tag.getItems();
            Iterator it3 = it2;
            ArrayList arrayList2 = new ArrayList(b0.q(items, i3));
            Iterator it4 = items.iterator();
            while (it4.hasNext()) {
                Tag.TagItem tagItem2 = (Tag.TagItem) it4.next();
                TextInfo title2 = tagItem2.getTitle();
                String info = title2 != null ? title2.getInfo() : null;
                Iterator it5 = it4;
                String str4 = info == null ? "" : info;
                TextInfo title3 = tagItem2.getTitle();
                String str5 = str3;
                DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = data;
                TextInfoV2 textInfoV2 = new TextInfoV2(str4, title3 != null ? title3.getColor() : null, null, 28);
                String logo = tagItem2.getLogo();
                if (StringsKt.T(logo)) {
                    logo = null;
                }
                if (logo != null) {
                    try {
                        if (StringsKt.K(logo, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                            str = logo;
                            try {
                                tagItem = tagItem2;
                                try {
                                    str2 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(logo, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{str5}, false, 0, 6, null));
                                } catch (Exception unused2) {
                                    str2 = str;
                                }
                            } catch (Exception unused3) {
                                tagItem = tagItem2;
                            }
                            eVar3 = new in.swiggy.android.dls.imageloading.e(str2, (in.swiggy.android.dls.imageloading.h) lazy.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.f46608j.getF87262a());
                        } else {
                            str = logo;
                        }
                    } catch (Exception unused4) {
                    }
                    tagItem = tagItem2;
                    str2 = str;
                    eVar3 = new in.swiggy.android.dls.imageloading.e(str2, (in.swiggy.android.dls.imageloading.h) lazy.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.f46608j.getF87262a());
                } else {
                    tagItem = tagItem2;
                    eVar3 = null;
                }
                String background_color = tagItem.getBackground_color();
                CornerRadius corner_radius = tagItem.getCorner_radius();
                in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = corner_radius != null ? new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null;
                BorderStyle border = tagItem.getBorder();
                String color = border != null ? border.getColor() : null;
                String str6 = color == null ? "" : color;
                BorderStyle border2 = tagItem.getBorder();
                arrayList2.add(new in.swiggy.android.dodineoutwidgets.models.c(textInfoV2, eVar3, background_color, cornerRadius, str6, border2 != null ? border2.getHeight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                lazy = lazy;
                it4 = it5;
                str3 = str5;
                data = dineoutRestaurantSmallTileData;
            }
            Lazy lazy2 = lazy;
            String str7 = str3;
            DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData2 = data;
            AnimationConfig animation_config = tag.getAnimation_config();
            TagDisplayType tagDisplayTypeA = in.swiggy.android.dodineoutwidgets.models.d.a(tag, arrayList2.size());
            if (animation_config != null) {
                int duration = animation_config.getDuration();
                Integer numValueOf = Integer.valueOf(duration);
                if (duration <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    jIntValue = numValueOf.intValue();
                } else {
                    jIntValue = 80;
                }
            } else {
                jIntValue = 80;
            }
            arrayList.add(new in.swiggy.android.dodineoutwidgets.models.b(arrayList2, tagDisplayTypeA, jIntValue));
            it2 = it3;
            lazy = lazy2;
            str3 = str7;
            data = dineoutRestaurantSmallTileData2;
            i3 = 10;
        }
        Lazy lazy3 = lazy;
        String str8 = str3;
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData3 = data;
        List<Offer> offers = dineoutRestaurantSmallTileData3.getOffers();
        ArrayList arrayList3 = new ArrayList();
        Iterator it6 = offers.iterator();
        while (it6.hasNext()) {
            Offer offer = (Offer) it6.next();
            TextInfoV2 text = offer.getText();
            if (text == null || (title = text.getTitle()) == null || StringsKt.T(title)) {
                text = null;
            }
            String icon = offer.getIcon();
            if (StringsKt.T(icon)) {
                icon = null;
            }
            if (icon != null) {
                try {
                    if (StringsKt.K(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        it = it6;
                        try {
                            icon = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{str8}, false, 0, 6, null));
                        } catch (Exception unused5) {
                        }
                    } else {
                        it = it6;
                    }
                } catch (Exception unused6) {
                }
                eVar2 = new in.swiggy.android.dls.imageloading.e(icon, (in.swiggy.android.dls.imageloading.h) lazy3.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.f46609k.getF87262a());
            } else {
                it = it6;
                eVar2 = null;
            }
            if (text == null && eVar2 == null) {
                aVar = null;
            } else {
                Integer numValueOf2 = Integer.valueOf(in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder);
                if (eVar2 != null) {
                    numValueOf2 = null;
                }
                aVar = new in.swiggy.android.dodineoutwidgets.models.a(text, eVar2, numValueOf2);
            }
            if (aVar != null) {
                arrayList3.add(aVar);
            }
            it6 = it;
        }
        DineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$1 dineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$1 = new DineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$1(1, this, p.class, "onSmallTileClick", "onSmallTileClick(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;)V", 0);
        DineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$2 dineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$2 = new DineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$2(0, dVar, in.swiggy.android.widget_item_dinersone_restaurant_kit.d.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0);
        final int i4 = 0;
        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.m
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                int i6 = i2;
                DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity2 = dineoutRestaurantSmallTileEntity;
                p pVar = this.b;
                switch (i5) {
                    case 0:
                        pVar.f46606h.A(dineoutRestaurantSmallTileEntity2, i6);
                        break;
                    default:
                        pVar.f46606h.z(dineoutRestaurantSmallTileEntity2, i6);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i5 = 1;
        Function0 function1 = new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.m
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                int i7 = i2;
                DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity2 = dineoutRestaurantSmallTileEntity;
                p pVar = this.b;
                switch (i6) {
                    case 0:
                        pVar.f46606h.A(dineoutRestaurantSmallTileEntity2, i7);
                        break;
                    default:
                        pVar.f46606h.z(dineoutRestaurantSmallTileEntity2, i7);
                        break;
                }
                return Unit.f87273a;
            }
        };
        Function1 function2 = new Function1(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.n
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i4;
                int i7 = i2;
                p pVar = this.b;
                CTA cta = (CTA) obj;
                switch (i6) {
                    case 0:
                        cta.getClass();
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) pVar.f46606h.f68557c).g(cta.getAnalytics(), "DO-Home", i7, false);
                        in.swiggy.android.listingkit.interfaces.k kVar = pVar.b;
                        String type = cta.getType();
                        if (StringsKt.T(type)) {
                            type = "deeplink";
                        }
                        String link = cta.getLink();
                        if (link == null) {
                            link = "";
                        }
                        in.swiggy.android.listingkit.interfaces.k.v(kVar, type, link, null, 4);
                        break;
                    default:
                        cta.getClass();
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) pVar.f46606h.f68557c).g(cta.getAnalytics(), "DO-Home", i7, true);
                        break;
                }
                return Unit.f87273a;
            }
        };
        Function1 function3 = new Function1(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.n
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                int i7 = i2;
                p pVar = this.b;
                CTA cta = (CTA) obj;
                switch (i6) {
                    case 0:
                        cta.getClass();
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) pVar.f46606h.f68557c).g(cta.getAnalytics(), "DO-Home", i7, false);
                        in.swiggy.android.listingkit.interfaces.k kVar = pVar.b;
                        String type = cta.getType();
                        if (StringsKt.T(type)) {
                            type = "deeplink";
                        }
                        String link = cta.getLink();
                        if (link == null) {
                            link = "";
                        }
                        in.swiggy.android.listingkit.interfaces.k.v(kVar, type, link, null, 4);
                        break;
                    default:
                        cta.getClass();
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) pVar.f46606h.f68557c).g(cta.getAnalytics(), "DO-Home", i7, true);
                        break;
                }
                return Unit.f87273a;
            }
        };
        in.swiggy.android.commonsui.utils.dls.j jVar = (786432 & 16) != 0 ? null : this.f46601c;
        in.swiggy.android.commonsui.utils.dls.i iVar = (786432 & 32) != 0 ? null : this.f46602d;
        Function0 fVar = (786432 & 128) != 0 ? new in.swiggy.android.dochatbot.viewmodels.f(17) : dineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$2;
        if ((786432 & 256) != 0) {
            observableBoolean = new ObservableBoolean(dineoutRestaurantSmallTileData3.isFavourite());
        }
        if ((786432 & 512) != 0) {
            dVar = null;
        }
        in.swiggy.android.dls.imageloading.e eVar4 = (786432 & 1024) != 0 ? null : eVar;
        List list = arrayList;
        if ((786432 & Barcode.FORMAT_PDF417) != 0) {
            list = EmptyList.f87280a;
        }
        List list2 = list;
        List list3 = arrayList3;
        if ((786432 & 4096) != 0) {
            list3 = EmptyList.f87280a;
        }
        t tVar = new t(dineoutRestaurantSmallTileData3, businessLine, this.f46600a, jVar, iVar, dineoutRestaurantSmallTileViewModelFactory$create$smallTileViewModel$1, fVar, observableBoolean, dVar, eVar4, list2, list3, (786432 & 8192) != 0 ? null : aVar2, (786432 & 16384) != 0 ? null : function0, (32768 & 786432) != 0 ? null : function1, function2, (131072 & 786432) != 0 ? null : function3, 0, 0);
        return dineoutRestaurantSmallTileEntity.getData().getPrimaryButton() != null ? new u(dineoutRestaurantSmallTileEntity.getData(), tVar, this.f46600a, new DineoutRestaurantSmallTileViewModelFactory$create$1(1, this, p.class, "onPrimaryButtonClick", "onPrimaryButtonClick(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;)V", 0)) : tVar;
    }
}
