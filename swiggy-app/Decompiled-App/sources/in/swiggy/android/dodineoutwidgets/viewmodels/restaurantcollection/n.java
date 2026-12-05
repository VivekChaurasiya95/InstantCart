package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements in.swiggy.android.listingkit.interfaces.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantLuxeTileData f46952a;
    public final in.swiggy.android.commonsui.utils.dls.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f46953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f46954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.g f46955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f46956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.f f46957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f46958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f46959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f46960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f46961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CornerRadius f46962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f46963m;
    public final int n;
    public final boolean o;
    public final String p;
    public final String q;
    public final boolean r;
    public final TextColor s;
    public final List t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final ExoPlayerCustomVideoModel x;
    public final in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c y;
    public final ArrayList z;

    /* JADX WARN: Code duplicated, block: B:81:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    public n(DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dodineoutwidgets.factories.g gVar, in.swiggy.android.dls.c cVar2, ArrayList arrayList, in.swiggy.android.dodineoutwidgets.factories.f fVar, int i2, int i3) {
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        in.swiggy.android.dls.imageloading.e eVarB;
        in.swiggy.android.dodineoutwidgets.models.luxe.b bVar;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2;
        String str;
        cVar.getClass();
        this.f46952a = dineoutRestaurantLuxeTileData;
        this.b = jVar;
        this.f46953c = iVar;
        this.f46954d = eVar;
        this.f46955e = gVar;
        this.f46956f = arrayList;
        this.f46957g = fVar;
        ObservableField observableField = new ObservableField();
        this.f46958h = observableField;
        Object[] objArr = 0;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f46959i = observableBoolean;
        Media mediaD = d();
        if (mediaD == null && (mediaD = c()) == null) {
            mediaD = (Media) CollectionsKt.firstOrNull(dineoutRestaurantLuxeTileData.getMediaFiles());
        }
        Dimension width = mediaD != null ? mediaD.getWidth() : null;
        Dimension height = mediaD != null ? mediaD.getHeight() : null;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        in.swiggy.android.listingkit.utils.c cVar3 = new in.swiggy.android.listingkit.utils.c(cVar, width, height, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        int iD = cVar3.d();
        Integer numValueOf = iD <= 0 ? null : Integer.valueOf(iD);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i2;
        this.f46960j = iIntValue;
        int iC = cVar3.c();
        Integer numValueOf2 = iC <= 0 ? null : Integer.valueOf(iC);
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : i3;
        this.f46961k = iIntValue2;
        this.f46962l = mediaD != null ? mediaD.getCornerRadius() : null;
        BrandLogo brandLogo = dineoutRestaurantLuxeTileData.getBrandLogo();
        Dimension width2 = brandLogo != null ? brandLogo.getWidth() : null;
        BrandLogo brandLogo2 = dineoutRestaurantLuxeTileData.getBrandLogo();
        in.swiggy.android.listingkit.utils.c cVar4 = new in.swiggy.android.listingkit.utils.c(cVar, width2, brandLogo2 != null ? brandLogo2.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        this.f46963m = cVar4.d();
        this.n = cVar4.c();
        char c2 = 1;
        this.o = dineoutRestaurantLuxeTileData.getBrandLogo() != null;
        BrandLogo brandLogo3 = dineoutRestaurantLuxeTileData.getBrandLogo();
        String tint = brandLogo3 != null ? brandLogo3.getTint() : null;
        this.p = tint == null ? "" : tint;
        this.q = dineoutRestaurantLuxeTileData.getRating();
        this.r = !StringsKt.T(dineoutRestaurantLuxeTileData.getRating());
        this.s = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
        this.t = dineoutRestaurantLuxeTileData.getSecondaryInfo();
        final Object[] objArr2 = objArr == true ? 1 : 0;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = objArr2;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = nVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = nVar.f46953c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = nVar.f46953c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        nVar.f46957g.invoke();
                        nVar.f46955e.invoke(nVar.f46952a);
                        return Unit.f87273a;
                }
            }
        });
        final char c3 = c2 == true ? 1 : 0;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = c3;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = nVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = nVar.f46953c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = nVar.f46953c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        nVar.f46957g.invoke();
                        nVar.f46955e.invoke(nVar.f46952a);
                        return Unit.f87273a;
                }
            }
        });
        final int i4 = 2;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = nVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = nVar.f46953c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = nVar.f46953c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        nVar.f46957g.invoke();
                        nVar.f46955e.invoke(nVar.f46952a);
                        return Unit.f87273a;
                }
            }
        });
        Media mediaD2 = d();
        if (mediaD2 != null) {
            String url = mediaD2.getUrl();
            if (url == null) {
                exoPlayerCustomVideoModel2 = null;
            } else {
                String str2 = !StringsKt.T(url) ? url : null;
                if (str2 == null) {
                    exoPlayerCustomVideoModel2 = null;
                } else {
                    VideoCard videoCardInfo = mediaD2.getVideoCardInfo();
                    boolean mute = videoCardInfo != null ? videoCardInfo.getMute() : true;
                    Media placeholder = mediaD2.getPlaceholder();
                    if (placeholder == null || (thumbnail = placeholder.getUrl()) == null) {
                        VideoCard videoCardInfo2 = mediaD2.getVideoCardInfo();
                        if (videoCardInfo2 != null) {
                            String thumbnail = videoCardInfo2.getThumbnail();
                            str = thumbnail;
                        } else {
                            str = null;
                        }
                    } else {
                        str = thumbnail;
                    }
                    float f3 = mute ? f2 : 1.0f;
                    VideoCard videoCardInfo3 = mediaD2.getVideoCardInfo();
                    exoPlayerCustomVideoModel2 = new ExoPlayerCustomVideoModel(str2, str, true, videoCardInfo3 != null ? videoCardInfo3.getAutoPlay() : false, true, true, 0L, false, f3, null, mute, false, false, false, 4, null, 43712, null);
                }
            }
            exoPlayerCustomVideoModel = exoPlayerCustomVideoModel2;
        } else {
            exoPlayerCustomVideoModel = null;
        }
        this.x = exoPlayerCustomVideoModel;
        Media mediaC = c();
        if (mediaC != null && (url = mediaC.getUrl()) != null) {
            String url2 = StringsKt.T(url2) ? null : url2;
            eVarB = (url2 == null || (eVarB = b(url2)) == null) ? (in.swiggy.android.dls.imageloading.e) CollectionsKt.firstOrNull(a()) : eVarB;
        }
        List listA = a();
        listA = listA.isEmpty() ? a0.k(eVarB) : listA;
        final int i5 = 3;
        this.y = new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c(listA, exoPlayerCustomVideoModel, observableField, null, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), cVar2, dineoutRestaurantLuxeTileData.getPromoted(), new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                n nVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = nVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = nVar.f46953c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = nVar.f46953c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        nVar.f46957g.invoke();
                        nVar.f46955e.invoke(nVar.f46952a);
                        return Unit.f87273a;
                }
            }
        }, null, observableBoolean, 4096);
        List<Offer> offers = dineoutRestaurantLuxeTileData.getOffers();
        ArrayList arrayList2 = new ArrayList();
        for (Offer offer : offers) {
            DoTextInfoV2 doTextInfoV2C = g0.c(offer.getText());
            doTextInfoV2C = (!doTextInfoV2C.f79603d || StringsKt.T(doTextInfoV2C.f79601a)) ? null : doTextInfoV2C;
            String logo = offer.getLogo();
            logo = StringsKt.T(logo) ? null : logo;
            in.swiggy.android.dls.imageloading.e eVarB2 = logo != null ? b(logo) : null;
            String icon = offer.getIcon();
            icon = StringsKt.T(icon) ? null : icon;
            in.swiggy.android.dls.imageloading.e eVarB3 = icon != null ? b(icon) : null;
            if (doTextInfoV2C == null && eVarB2 == null && eVarB3 == null) {
                bVar = null;
            } else {
                TextInfoV2 text = offer.getText();
                String color = text != null ? text.getColor() : null;
                bVar = new in.swiggy.android.dodineoutwidgets.models.luxe.b(doTextInfoV2C, color == null ? "" : color, offer.getBackgroundColor(), offer.getCornerRadius(), eVarB2, eVarB3, offer.getShowSeparator());
            }
            if (bVar != null) {
                arrayList2.add(bVar);
            }
        }
        this.z = arrayList2;
    }

    public final List a() {
        String url;
        in.swiggy.android.dls.imageloading.e eVarB;
        in.swiggy.android.dls.imageloading.g gVar;
        Media mediaC = c();
        in.swiggy.android.dls.imageloading.e eVar = null;
        if (mediaC == null || (url = mediaC.getUrl()) == null || StringsKt.T(url)) {
            url = null;
        }
        if (url == null || (eVarB = b(url)) == null) {
            in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) this.u.getF87262a();
            if (hVar != null && (gVar = (in.swiggy.android.dls.imageloading.g) this.w.getF87262a()) != null) {
                eVar = new in.swiggy.android.dls.imageloading.e("", hVar, gVar);
            }
            eVarB = eVar;
        }
        return a0.k(eVarB);
    }

    public final in.swiggy.android.dls.imageloading.e b(String str) {
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) this.u.getF87262a();
        if (hVar == null || (gVar = (in.swiggy.android.dls.imageloading.g) this.v.getF87262a()) == null) {
            return null;
        }
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, hVar, gVar);
    }

    public final Media c() {
        Object obj;
        Object next;
        DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData = this.f46952a;
        Iterator<T> it = dineoutRestaurantLuxeTileData.getMediaFiles().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!x.q(((Media) next).getType(), "IMAGE", true));
        Media media = (Media) next;
        if (media != null) {
            return media;
        }
        for (Object obj2 : dineoutRestaurantLuxeTileData.getMediaFiles()) {
            if (!x.q(((Media) obj2).getType(), "VIDEO", true)) {
                obj = obj2;
                break;
            }
        }
        return (Media) obj;
    }

    public final Media d() {
        Object next;
        Iterator<T> it = this.f46952a.getMediaFiles().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (x.q(((Media) next).getType(), "VIDEO", true)) {
                return (Media) next;
            }
        }
        next = null;
        return (Media) next;
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants = i2 == 100 ? LifeCycleVideoViewConstants.ON_APPEARED : LifeCycleVideoViewConstants.ON_DISAPPEARED;
        ObservableField observableField = this.f46958h;
        observableField.f(lifeCycleVideoViewConstants);
        boolean z = i2 == 100;
        ObservableBoolean observableBoolean = this.f46959i;
        observableBoolean.f(z);
        observableField.b();
        observableBoolean.b();
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        String videoId;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.x;
        return (exoPlayerCustomVideoModel == null || (videoId = exoPlayerCustomVideoModel.getVideoId()) == null || videoId.length() <= 0) ? false : true;
    }
}
