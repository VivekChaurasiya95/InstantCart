package in.swiggy.android.widget_item_dinersone_restaurant;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.widget_item_dinersone_restaurant_kit.e {
    public final String A;
    public final String B;
    public final String C;
    public final int D;
    public final ObservableBoolean E;
    public final ObservableField F;
    public final String G;
    public final ObservableField H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final in.swiggy.android.dls.c L;
    public final b M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DinersoneRestaurantEntity f79297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f79298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f79299m;
    public final in.swiggy.android.exoplayer.b n;
    public final String o;
    public in.swiggy.android.repositories.interfaces.a p;
    public in.swiggy.android.listingkit.interfaces.k q;
    public in.swiggy.android.analytics.impl.a r;
    public in.swiggy.android.listingkit.handlers.a s;
    public io.reactivex.internal.disposables.a t;
    public in.swiggy.android.commonsui.utils.dls.j u;
    public in.swiggy.android.commonsui.utils.dls.i v;
    public in.swiggy.android.mxn.feature.dineout.viewModels.services.c w;
    public in.swiggy.android.mvvm.services.k x;
    public final ObservableField y;
    public final ObservableField z;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(DinersoneRestaurantEntity dinersoneRestaurantEntity, int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.exoplayer.b bVar) {
        String name;
        String screenName;
        Integer position;
        String context;
        String context2;
        String value;
        String value2;
        String clickObjectName;
        String impressionObjectName;
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        AnalyticsData analyticsData = dinersoneRestaurantEntity.getAnalyticsData();
        String str2 = (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? "" : impressionObjectName;
        AnalyticsData analyticsData2 = dinersoneRestaurantEntity.getAnalyticsData();
        String str3 = (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) ? "" : clickObjectName;
        AnalyticsData analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
        String str4 = (analyticsData3 == null || (value2 = analyticsData3.getValue()) == null) ? "" : value2;
        AnalyticsData analyticsData4 = dinersoneRestaurantEntity.getAnalyticsData();
        String str5 = (analyticsData4 == null || (value = analyticsData4.getValue()) == null) ? "" : value;
        AnalyticsData analyticsData5 = dinersoneRestaurantEntity.getAnalyticsData();
        String str6 = (analyticsData5 == null || (context2 = analyticsData5.getContext()) == null) ? "" : context2;
        AnalyticsData analyticsData6 = dinersoneRestaurantEntity.getAnalyticsData();
        String str7 = (analyticsData6 == null || (context = analyticsData6.getContext()) == null) ? "" : context;
        AnalyticsData analyticsData7 = dinersoneRestaurantEntity.getAnalyticsData();
        super(aVar, str2, str4, str6, str3, str5, str7, (analyticsData7 == null || (position = analyticsData7.getPosition()) == null) ? 9999 : position.intValue());
        this.f79297k = dinersoneRestaurantEntity;
        this.f79298l = i2;
        this.f79299m = i3;
        this.n = bVar;
        AnalyticsData analyticsData8 = dinersoneRestaurantEntity.getAnalyticsData();
        this.o = (analyticsData8 == null || (screenName = analyticsData8.getScreenName()) == null) ? str : screenName;
        this.y = new ObservableField();
        this.z = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = i4;
        ObservableBoolean observableBoolean = new ObservableBoolean(Intrinsics.e(dinersoneRestaurantEntity.getData().isFavourite(), Boolean.TRUE));
        this.E = observableBoolean;
        this.F = new ObservableField("");
        AccessibilityData accessibility = dinersoneRestaurantEntity.getData().getAccessibility();
        if ((accessibility == null || (name = accessibility.getAltText()) == null) && (name = dinersoneRestaurantEntity.getData().getName()) == null) {
            name = "";
        }
        this.G = name;
        this.H = new ObservableField("");
        final int i5 = 0;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String altTextCta;
                int i6 = i5;
                c cVar = this.b;
                switch (i6) {
                    case 0:
                        AccessibilityData accessibility2 = cVar.f79297k.getData().getAccessibility();
                        return (accessibility2 == null || (altTextCta = accessibility2.getAltTextCta()) == null) ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.action_open) : altTextCta;
                    case 1:
                        String text = cVar.f79297k.getCta().getText();
                        return text == null ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.paybill) : text;
                    case 2:
                        return new in.swiggy.android.dls.a(String.valueOf(cVar.F.b), String.valueOf(cVar.H.b));
                    default:
                        return String.valueOf(cVar.F.b);
                }
            }
        });
        final int i6 = 1;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String altTextCta;
                int i7 = i6;
                c cVar = this.b;
                switch (i7) {
                    case 0:
                        AccessibilityData accessibility2 = cVar.f79297k.getData().getAccessibility();
                        return (accessibility2 == null || (altTextCta = accessibility2.getAltTextCta()) == null) ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.action_open) : altTextCta;
                    case 1:
                        String text = cVar.f79297k.getCta().getText();
                        return text == null ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.paybill) : text;
                    case 2:
                        return new in.swiggy.android.dls.a(String.valueOf(cVar.F.b), String.valueOf(cVar.H.b));
                    default:
                        return String.valueOf(cVar.F.b);
                }
            }
        });
        this.K = LazyKt.lazy(new in.swiggy.android.widget.menu.filter.badge.compose.b(22, this, aVar));
        final int i7 = 2;
        final int i8 = 3;
        this.L = new in.swiggy.android.dls.c(observableBoolean.b, new BaseDinersoneRestaurantItemViewModel$favoriteInfo$1(0, this, c.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String altTextCta;
                int i9 = i7;
                c cVar = this.b;
                switch (i9) {
                    case 0:
                        AccessibilityData accessibility2 = cVar.f79297k.getData().getAccessibility();
                        return (accessibility2 == null || (altTextCta = accessibility2.getAltTextCta()) == null) ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.action_open) : altTextCta;
                    case 1:
                        String text = cVar.f79297k.getCta().getText();
                        return text == null ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.paybill) : text;
                    case 2:
                        return new in.swiggy.android.dls.a(String.valueOf(cVar.F.b), String.valueOf(cVar.H.b));
                    default:
                        return String.valueOf(cVar.F.b);
                }
            }
        }, new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String altTextCta;
                int i9 = i8;
                c cVar = this.b;
                switch (i9) {
                    case 0:
                        AccessibilityData accessibility2 = cVar.f79297k.getData().getAccessibility();
                        return (accessibility2 == null || (altTextCta = accessibility2.getAltTextCta()) == null) ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.action_open) : altTextCta;
                    case 1:
                        String text = cVar.f79297k.getCta().getText();
                        return text == null ? cVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.paybill) : text;
                    case 2:
                        return new in.swiggy.android.dls.a(String.valueOf(cVar.F.b), String.valueOf(cVar.H.b));
                    default:
                        return String.valueOf(cVar.F.b);
                }
            }
        });
        this.M = new b(this);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return Integer.valueOf(this.D);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.A;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b
    public final void I0(Map map) {
        AnalyticsData analyticsData = this.f79297k.getAnalyticsData();
        m(analyticsData != null ? analyticsData.getExtraData() : null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return this.C;
    }

    public final in.swiggy.android.commonsui.utils.dls.i M0() {
        in.swiggy.android.commonsui.utils.dls.i iVar = this.v;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final in.swiggy.android.commonsui.utils.dls.j P0() {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.u;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final in.swiggy.android.widget_item_dinersone_restaurant_kit.d Q0() {
        return (in.swiggy.android.widget_item_dinersone_restaurant_kit.d) this.K.getF87262a();
    }

    public final List R0(Integer num, Integer num2) {
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(P0(), BusinessLine.Dineout, num, num2, false, false, 946);
        in.swiggy.android.commonsui.utils.dls.i iVarM0 = M0();
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVarM0, in.swiggy.android.commons.liteListing.g.f31891a.b ? in.swiggy.dls.componentkit.f.dls_ck_bg_dinersone_rx_placeholder : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
        if (this.f79297k.getData().getMediaFiles().isEmpty()) {
            String str = "dineout/rx-card/placeholder_horizontal.png";
            try {
                if (StringsKt.K("dineout/rx-card/placeholder_horizontal.png", "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t("dineout/rx-card/placeholder_horizontal.png", "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused) {
            }
            return z.c(new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC));
        }
        List<Media> mediaFiles = this.f79297k.getData().getMediaFiles();
        ArrayList arrayList = new ArrayList(b0.q(mediaFiles, 10));
        Iterator<T> it = mediaFiles.iterator();
        while (it.hasNext()) {
            String url = ((Media) it.next()).getUrl();
            if (url == null) {
                url = "";
            }
            try {
                if (StringsKt.K(url, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    url = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(url, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused2) {
            }
            arrayList.add(new in.swiggy.android.dls.imageloading.e(url, aVarA, gVarC));
        }
        return CollectionsKt.E0(arrayList);
    }

    public final in.swiggy.android.mvvm.services.k T0() {
        in.swiggy.android.mvvm.services.k kVar = this.x;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    public final Media U0() {
        Object next;
        Iterator<T> it = this.f79297k.getData().getMediaFiles().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.text.x.q(((Media) next).getType(), CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, true)) {
                return (Media) next;
            }
        }
        next = null;
        return (Media) next;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final /* bridge */ /* synthetic */ Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        VideoCard videoCardInfo;
        Media placeholder;
        VideoCard videoCardInfo2;
        super.init();
        ObservableField observableField = this.y;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.b;
        if (exoPlayerCustomVideoModel != null) {
            exoPlayerCustomVideoModel.setPlayerEvents(this.M);
        }
        Media mediaU0 = U0();
        boolean autoPlay = false;
        float f2 = (mediaU0 == null || (videoCardInfo2 = mediaU0.getVideoCardInfo()) == null) ? false : videoCardInfo2.getMute() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f;
        if (U0() != null) {
            Media mediaU1 = U0();
            String url = null;
            String url2 = mediaU1 != null ? mediaU1.getUrl() : null;
            Media mediaU2 = U0();
            if (mediaU2 != null && (placeholder = mediaU2.getPlaceholder()) != null) {
                url = placeholder.getUrl();
            }
            String str = url;
            Media mediaU3 = U0();
            if (mediaU3 != null && (videoCardInfo = mediaU3.getVideoCardInfo()) != null) {
                autoPlay = videoCardInfo.getAutoPlay();
            }
            observableField.f(new ExoPlayerCustomVideoModel(url2, str, true, autoPlay, true, true, 0L, false, f2, null, false, false, false, false, 4, BusinessLine.Dineout, 11968, null));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        AnalyticsData analyticsData = this.f79297k.getAnalyticsData();
        m(analyticsData != null ? analyticsData.getExtraData() : null);
    }

    public final void onClick() {
        String id;
        in.swiggy.android.analytics.impl.a aVar;
        String queryParameter;
        in.swiggy.android.listingkit.handlers.a aVar2 = this.s;
        DinersoneRestaurantEntity dinersoneRestaurantEntity = this.f79297k;
        if (aVar2 != null) {
            aVar2.Q0(dinersoneRestaurantEntity);
        }
        AnalyticsData analyticsData = dinersoneRestaurantEntity.getAnalyticsData();
        Z0(analyticsData != null ? analyticsData.getExtraData() : null);
        CTA cta = dinersoneRestaurantEntity.getCta();
        String type = dinersoneRestaurantEntity.getCta().getType();
        String link = cta.getLink();
        String link2 = cta.getLink();
        Uri uri = link2 != null ? Uri.parse(link2) : null;
        String authority = uri != null ? uri.getAuthority() : null;
        boolean zE = Intrinsics.e(authority, "pay");
        boolean zE2 = Intrinsics.e(authority, "details");
        boolean z = (uri == null || (queryParameter = uri.getQueryParameter("isExpressPayment")) == null) ? false : Boolean.parseBoolean(queryParameter);
        if ((zE || (zE2 && z)) && (id = dinersoneRestaurantEntity.getData().getId()) != null) {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id != null && (aVar = this.r) != null) {
                aVar.e(id);
            }
        }
        in.swiggy.android.listingkit.interfaces.k kVar = this.q;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, type, link, null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public void onRelease() {
        super.onRelease();
        this.z.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
        this.y.f(null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.B;
    }
}
