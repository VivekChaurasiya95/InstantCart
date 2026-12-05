package in.swiggy.android.dodineoutwidgets.factories;

import androidx.databinding.ObservableBoolean;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dodineoutwidgets.models.TagDisplayType;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f46580a;
    public final /* synthetic */ BusinessLine b;

    public /* synthetic */ j(l lVar, BusinessLine businessLine) {
        this.f46580a = lVar;
        this.b = businessLine;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4  */
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.dls.imageloading.e eVar;
        Iterator it;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.dodineoutwidgets.models.a aVar;
        String title;
        long jIntValue;
        String str;
        in.swiggy.android.dls.imageloading.e eVar3;
        String str2;
        String str3;
        String imageId;
        final DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity = (DineoutRestaurantSmallTileEntity) obj;
        final int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        int iIntValue3 = ((Integer) obj4).intValue();
        dineoutRestaurantSmallTileEntity.getClass();
        DineoutRestaurantSmallTileData data = dineoutRestaurantSmallTileEntity.getData();
        io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
        ObservableBoolean observableBoolean = new ObservableBoolean(data.isFavourite());
        String id = data.getId();
        final l lVar = this.f46580a;
        ObservableBoolean observableBoolean2 = observableBoolean;
        in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar = new in.swiggy.android.widget_item_dinersone_restaurant_kit.d(observableBoolean2, id, lVar.f46588h, lVar.f46585e, lVar.f46587g, lVar.b, aVar2, null);
        BrandLogo brandLogo = data.getBrandLogo();
        String str4 = CLConstants.DOT_SALT_DELIMETER;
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
                eVar = new in.swiggy.android.dls.imageloading.e(imageId, lVar.b(), (in.swiggy.android.dls.imageloading.g) lVar.n.getF87262a());
            } else {
                eVar = null;
            }
        }
        List<Tag> tags = data.getTags();
        int i2 = 10;
        ArrayList arrayList = new ArrayList(b0.q(tags, 10));
        Iterator it2 = tags.iterator();
        while (it2.hasNext()) {
            Tag tag = (Tag) it2.next();
            List<Tag.TagItem> items = tag.getItems();
            in.swiggy.android.dls.imageloading.e eVar4 = eVar;
            DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = data;
            ArrayList arrayList2 = new ArrayList(b0.q(items, i2));
            Iterator it3 = items.iterator();
            while (it3.hasNext()) {
                Tag.TagItem tagItem = (Tag.TagItem) it3.next();
                TextInfo title2 = tagItem.getTitle();
                String info = title2 != null ? title2.getInfo() : null;
                Iterator it4 = it3;
                String str5 = info == null ? "" : info;
                TextInfo title3 = tagItem.getTitle();
                ObservableBoolean observableBoolean3 = observableBoolean2;
                TextInfoV2 textInfoV2 = new TextInfoV2(str5, title3 != null ? title3.getColor() : null, null, 28);
                String logo = tagItem.getLogo();
                if (StringsKt.T(logo)) {
                    logo = null;
                }
                if (logo != null) {
                    try {
                        if (StringsKt.K(logo, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                            str2 = logo;
                            try {
                                str = str4;
                                try {
                                    str3 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(logo, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{str4}, false, 0, 6, null));
                                } catch (Exception unused2) {
                                    str3 = str2;
                                }
                            } catch (Exception unused3) {
                                str = str4;
                            }
                            eVar3 = new in.swiggy.android.dls.imageloading.e(str3, lVar.b(), (in.swiggy.android.dls.imageloading.g) lVar.f46592l.getF87262a());
                        } else {
                            str2 = logo;
                        }
                    } catch (Exception unused4) {
                    }
                    str = str4;
                    str3 = str2;
                    eVar3 = new in.swiggy.android.dls.imageloading.e(str3, lVar.b(), (in.swiggy.android.dls.imageloading.g) lVar.f46592l.getF87262a());
                } else {
                    str = str4;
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
                it2 = it2;
                it3 = it4;
                observableBoolean2 = observableBoolean3;
                str4 = str;
            }
            Iterator it5 = it2;
            ObservableBoolean observableBoolean4 = observableBoolean2;
            String str7 = str4;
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
            eVar = eVar4;
            it2 = it5;
            data = dineoutRestaurantSmallTileData;
            observableBoolean2 = observableBoolean4;
            str4 = str7;
            i2 = 10;
        }
        in.swiggy.android.dls.imageloading.e eVar5 = eVar;
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData2 = data;
        ObservableBoolean observableBoolean5 = observableBoolean2;
        String str8 = str4;
        List<Offer> offers = dineoutRestaurantSmallTileData2.getOffers();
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
                eVar2 = new in.swiggy.android.dls.imageloading.e(icon, lVar.b(), (in.swiggy.android.dls.imageloading.g) lVar.f46593m.getF87262a());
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
        in.swiggy.android.commons.utils.contextservice.c cVar = lVar.f46582a;
        in.swiggy.android.commonsui.utils.dls.j jVar = lVar.f46583c;
        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f46584d;
        final int i3 = 0;
        g gVar = new g(lVar, i3);
        DineoutRestaurantSectionFactory$buildSmallTileViewModel$2 dineoutRestaurantSectionFactory$buildSmallTileViewModel$2 = new DineoutRestaurantSectionFactory$buildSmallTileViewModel$2(0, dVar, in.swiggy.android.widget_item_dinersone_restaurant_kit.d.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0);
        Function0 function0 = new Function0() { // from class: in.swiggy.android.dodineoutwidgets.factories.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                int i5 = iIntValue;
                DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity2 = dineoutRestaurantSmallTileEntity;
                l lVar2 = lVar;
                switch (i4) {
                    case 0:
                        lVar2.f46589i.A(dineoutRestaurantSmallTileEntity2, i5);
                        break;
                    default:
                        lVar2.f46589i.z(dineoutRestaurantSmallTileEntity2, i5);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 1;
        Function0 function1 = new Function0() { // from class: in.swiggy.android.dodineoutwidgets.factories.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                int i6 = iIntValue;
                DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity2 = dineoutRestaurantSmallTileEntity;
                l lVar2 = lVar;
                switch (i5) {
                    case 0:
                        lVar2.f46589i.A(dineoutRestaurantSmallTileEntity2, i6);
                        break;
                    default:
                        lVar2.f46589i.z(dineoutRestaurantSmallTileEntity2, i6);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i5 = 0;
        final int i6 = 1;
        return new t(dineoutRestaurantSmallTileData2, this.b, cVar, jVar, iVar, gVar, dineoutRestaurantSectionFactory$buildSmallTileViewModel$2, observableBoolean5, dVar, eVar5, arrayList, arrayList3, aVar2, function0, function1, new Function1() { // from class: in.swiggy.android.dodineoutwidgets.factories.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                int i7 = i5;
                int i8 = iIntValue;
                l lVar2 = lVar;
                CTA cta = (CTA) obj5;
                switch (i7) {
                    case 0:
                        cta.getClass();
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) lVar2.f46589i.f68557c).g(cta.getAnalytics(), "DO-Home", i8, false);
                        in.swiggy.android.listingkit.interfaces.k kVar = lVar2.b;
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
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) lVar2.f46589i.f68557c).g(cta.getAnalytics(), "DO-Home", i8, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1() { // from class: in.swiggy.android.dodineoutwidgets.factories.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                int i7 = i6;
                int i8 = iIntValue;
                l lVar2 = lVar;
                CTA cta = (CTA) obj5;
                switch (i7) {
                    case 0:
                        cta.getClass();
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) lVar2.f46589i.f68557c).g(cta.getAnalytics(), "DO-Home", i8, false);
                        in.swiggy.android.listingkit.interfaces.k kVar = lVar2.b;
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
                        ((in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b) lVar2.f46589i.f68557c).g(cta.getAnalytics(), "DO-Home", i8, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, iIntValue2, iIntValue3);
    }
}
