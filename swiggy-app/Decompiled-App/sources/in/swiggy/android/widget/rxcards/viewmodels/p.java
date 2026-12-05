package in.swiggy.android.widget.rxcards.viewmodels;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.SpannableString;
import android.widget.PopupWindow;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.v;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.IconAlignment;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.t;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.search.u;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ShowMoreOutletsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.ExpressFrequencyCappingConfig;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantEntityExtraDetails;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantFreeDelCommsViewType;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantItemExtras;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.a0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.b0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.f0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.y;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.z;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import io.reactivex.s;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public class p extends in.swiggy.android.widget.commons.d implements in.swiggy.android.menucommons.intefaces.f, in.swiggy.android.listingkit.handlers.d, in.swiggy.android.searchresultskit.interfaces.a, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.widget.rxcards.kit.contracts.g {
    public final io.reactivex.internal.disposables.a A;
    public final ObservableFloat A0;
    public final String A1;
    public final v A2;
    public final IFeatureFlags B;
    public final u B2;
    public final in.swiggy.koordinates.compass.core.b C;
    public final ObservableBoolean C0;
    public final String C1;
    public final in.swiggy.android.apputils.configurablerating.b D;
    public final w E;
    public final in.swiggy.android.commonsui.utils.p F;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j G;
    public final in.swiggy.android.widget.compact.item.compose.factory.j H;
    public final c0 I;
    public final Lazy J;
    public final in.swiggy.dls.componentkit.restaurantlist.usecase.a K;
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a L;
    public final in.swiggy.android.apputils.usecase.d M;
    public final in.swiggy.android.commons.utils.a N;
    public final in.swiggy.android.imshoppinglist.databinding.f O;
    public final ObservableField P;
    public final ObservableField Q;
    public boolean R;
    public final io.reactivex.android.schedulers.e S;
    public final s T;
    public final String T1;
    public final Lazy U;
    public int U1;
    public final Lazy V;
    public int V1;
    public final Lazy W;
    public final ObservableField W1;
    public final HashMap X;
    public final ObservableField X1;
    public final ObservableField Y;
    public final ObservableField Y1;
    public final ObservableFloat Z;
    public final ObservableField Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f77997a;
    public final ObservableField a2;
    public final AnalyticsData b;
    public final ObservableField b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77998c;
    public final ObservableBoolean c0;
    public final String c1;
    public final ObservableField c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f77999d;
    public final ObservableField d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f78000e;
    public final String e1;
    public final Lazy e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f78001f;
    public final ObservableBoolean f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RestaurantEntityExtraDetails f78002g;
    public final Lazy g1;
    public final ObservableField g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Restaurant f78003h;
    public final Lazy h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.g f78004i;
    public final Lazy i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f78005j;
    public int j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f78006k;
    public boolean k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f78007l;
    public final String l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f78008m;
    public final String m2;
    public final in.swiggy.android.commons.utils.contextservice.c n;
    public final String n2;
    public final in.swiggy.android.mvvm.services.k o;
    public final boolean o2;
    public final in.swiggy.android.repositories.interfaces.a p;
    public final ObservableFloat p0;
    public final String p1;
    public final String p2;
    public final SharedPreferences q;
    public final Lazy q2;
    public final in.swiggy.android.commonsui.view.fonts.d r;
    public final String r2;
    public final in.swiggy.android.listingkit.interfaces.k s;
    public final String s2;
    public final in.swiggy.android.analytics.interfaces.a t;
    public final String t2;
    public final in.swiggy.android.listingkit.handlers.a u;
    public final String u2;
    public final in.swiggy.android.listingkit.handlers.c v;
    public final Lazy v2;
    public Map w;
    public final Lazy w2;
    public final in.swiggy.android.commonsui.utils.dls.j x;
    public final String x1;
    public final Lazy x2;
    public final in.swiggy.android.commonsui.utils.dls.i y;
    public final boolean y1;
    public final Lazy y2;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b z;
    public in.swiggy.dls.componentkit.restaurantlist.datamodels.m z2;

    public p(RestaurantEntity restaurantEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, Map map, boolean z, long j2, RestaurantEntityExtraDetails restaurantEntityExtraDetails, in.swiggy.android.mxn.feature.dynamicwidget.g gVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar, int i2) {
        TextBadge textBadge;
        TextBadge textBadge2;
        TextBadge textBadge3;
        TextBadge textBadge4;
        String header;
        TextMessage subTitle;
        String text;
        TextMessage title;
        String text2;
        TextMessage message;
        String text3;
        String iconId = null;
        map = (i2 & 16) != 0 ? null : map;
        int i3 = 0;
        z = (i2 & 32) != 0 ? false : z;
        j2 = (i2 & 64) != 0 ? 0L : j2;
        restaurantEntityExtraDetails = (i2 & 128) != 0 ? null : restaurantEntityExtraDetails;
        Restaurant data = restaurantEntity.getData();
        gVar = (i2 & 512) != 0 ? null : gVar;
        str.getClass();
        data.getClass();
        aVar.getClass();
        this.f77997a = restaurantEntity;
        this.b = analyticsData;
        this.f77998c = str;
        this.f77999d = map;
        this.f78000e = z;
        this.f78001f = j2;
        this.f78002g = restaurantEntityExtraDetails;
        this.f78003h = data;
        this.f78004i = gVar;
        this.f78008m = aVar.t;
        this.n = aVar.b;
        in.swiggy.android.mvvm.services.k kVar = aVar.f72927a;
        this.o = kVar;
        this.p = aVar.s;
        this.q = aVar.f72935j;
        this.r = aVar.v;
        this.s = aVar.f72932g;
        this.t = aVar.f72930e;
        this.u = aVar.n;
        this.v = aVar.F;
        this.x = aVar.f72928c;
        this.y = aVar.f72929d;
        this.z = aVar.f72933h;
        this.A = aVar.u;
        this.B = aVar.f72938m;
        this.C = aVar.E;
        this.D = aVar.f72936k;
        this.E = aVar.B;
        this.F = aVar.C;
        this.G = aVar.w;
        this.H = aVar.D;
        this.I = aVar.r;
        this.J = LazyKt.lazy(new m(this, 2));
        this.K = aVar.x;
        this.L = aVar.A;
        this.M = aVar.p;
        this.N = aVar.q;
        this.O = new in.swiggy.android.imshoppinglist.databinding.f(kVar);
        String str2 = "";
        this.P = new ObservableField("");
        this.Q = new ObservableField("");
        this.S = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.T = sVar;
        this.U = LazyKt.lazy(new m(this, 6));
        this.V = LazyKt.lazy(new m(this, 8));
        this.W = LazyKt.lazy(new m(this, 9));
        this.X = p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurantEntity.getData().mId), new Pair("widgetId", restaurantEntity.getWidgetId()));
        this.Y = new ObservableField();
        this.Z = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.c0 = new ObservableBoolean(false);
        this.p0 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.A0 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.C0 = new ObservableBoolean(data.q());
        String str3 = data.mName;
        this.c1 = str3 == null ? "" : str3;
        this.e1 = data.externalRatingsImageUrl;
        this.g1 = LazyKt.lazy(new m(this, 10));
        String str4 = data.contentDescription;
        this.p1 = str4 == null ? "" : str4;
        String str5 = data.actionContentDescription;
        this.x1 = str5 == null ? "" : str5;
        this.y1 = true;
        OrderabilityCommunication orderabilityCommunication = data.orderabilityCommunication;
        this.A1 = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null || (text3 = message.getText()) == null) ? "" : text3;
        OrderabilityCommunication orderabilityCommunication2 = data.orderabilityCommunication;
        this.C1 = (orderabilityCommunication2 == null || (title = orderabilityCommunication2.getTitle()) == null || (text2 = title.getText()) == null) ? "" : text2;
        OrderabilityCommunication orderabilityCommunication3 = data.orderabilityCommunication;
        this.T1 = (orderabilityCommunication3 == null || (subTitle = orderabilityCommunication3.getSubTitle()) == null || (text = subTitle.getText()) == null) ? "" : text;
        this.W1 = new ObservableField();
        this.X1 = new ObservableField();
        this.Y1 = new ObservableField();
        this.Z1 = new ObservableField();
        this.a2 = new ObservableField(-1);
        this.b2 = new ObservableField();
        this.c2 = new ObservableField();
        this.d2 = new ObservableField(8);
        this.e2 = LazyKt.lazy(new m(this, 11));
        this.f2 = new ObservableBoolean(data.isFavourite);
        this.g2 = new ObservableField();
        this.h2 = LazyKt.lazy(new m(this, i3));
        this.i2 = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(9));
        String strO = data.o();
        this.l2 = strO == null ? "" : strO;
        String strB = data.b();
        this.m2 = strB == null ? "" : strB;
        this.n2 = data.h();
        this.o2 = data.isPromoted;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(data);
        if (aggregatedDiscountInfoV3X != null && (header = aggregatedDiscountInfoV3X.getHeader()) != null) {
            str2 = header;
        }
        this.p2 = str2;
        this.q2 = LazyKt.lazy(new m(this, 12));
        List textBadges = data.restaurantBadges.getTextBadges();
        this.r2 = (textBadges == null || (textBadge4 = (TextBadge) CollectionsKt.firstOrNull(textBadges)) == null) ? null : textBadge4.getShortDesc();
        List textBadges2 = data.restaurantBadges.getTextBadges();
        this.s2 = (textBadges2 == null || (textBadge3 = (TextBadge) CollectionsKt.firstOrNull(textBadges2)) == null) ? null : textBadge3.getIconId();
        List textExtendedBadges = data.restaurantBadges.getTextExtendedBadges();
        this.t2 = (textExtendedBadges == null || (textBadge2 = (TextBadge) CollectionsKt.firstOrNull(textExtendedBadges)) == null) ? null : textBadge2.getShortDesc();
        List textExtendedBadges2 = data.restaurantBadges.getTextExtendedBadges();
        if (textExtendedBadges2 != null && (textBadge = (TextBadge) CollectionsKt.firstOrNull(textExtendedBadges2)) != null) {
            iconId = textBadge.getIconId();
        }
        this.u2 = iconId;
        this.v2 = LazyKt.lazy(new m(this, 13));
        this.w2 = LazyKt.lazy(new m(this, 3));
        int i4 = 4;
        this.x2 = LazyKt.lazy(new m(this, i4));
        this.y2 = LazyKt.lazy(new m(this, 5));
        this.A2 = new v(28);
        this.B2 = new u(this, i4);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        this.w = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.f77999d = map;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02db  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:127:0x030d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0310  */
    /* JADX WARN: Code duplicated, block: B:130:0x0313  */
    /* JADX WARN: Code duplicated, block: B:134:0x031c  */
    /* JADX WARN: Code duplicated, block: B:174:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:205:0x0468  */
    /* JADX WARN: Code duplicated, block: B:207:0x0472  */
    /* JADX WARN: Code duplicated, block: B:209:0x0478  */
    /* JADX WARN: Code duplicated, block: B:228:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:231:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:232:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:235:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:236:0x0508  */
    /* JADX WARN: Code duplicated, block: B:239:0x052a  */
    /* JADX WARN: Code duplicated, block: B:240:0x053c  */
    /* JADX WARN: Code duplicated, block: B:243:0x055b  */
    /* JADX WARN: Code duplicated, block: B:244:0x055e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:37:0x0108  */
    /* JADX WARN: Code duplicated, block: B:39:0x0116  */
    /* JADX WARN: Code duplicated, block: B:41:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x015f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0166  */
    /* JADX WARN: Code duplicated, block: B:54:0x0177  */
    /* JADX WARN: Code duplicated, block: B:59:0x018a  */
    /* JADX WARN: Code duplicated, block: B:61:0x018e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0248  */
    /* JADX WARN: Code duplicated, block: B:86:0x0269  */
    /* JADX WARN: Code duplicated, block: B:89:0x027d  */
    /* JADX WARN: Code duplicated, block: B:92:0x028b  */
    /* JADX WARN: Code duplicated, block: B:93:0x028d  */
    /* JADX WARN: Code duplicated, block: B:96:0x029c  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ac  */
    public final in.swiggy.dls.componentkit.restaurantlist.datamodels.m F0() {
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.dls.u tVar;
        in.swiggy.android.dls.u uVar;
        boolean isDisabled;
        ObservableBoolean observableBoolean;
        b0 a0Var;
        String str;
        String str2;
        in.swiggy.android.feature.egregiouscart.d dVar;
        ShowMoreOutletsData showMoreOutletsData;
        SharedPreferences sharedPreferences;
        String str3;
        String str4;
        final p pVar;
        SharedPreferences sharedPreferences2;
        String str5;
        e0 e0Var;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.c0 c0Var;
        LinkedHashMap linkedHashMap;
        String strV;
        String str6;
        IFeatureFlags iFeatureFlags;
        String str7;
        String value;
        String value2;
        SwiggyOneInfo swiggyOneInfo;
        boolean z;
        RestaurantSla restaurantSla;
        IconType iconType;
        boolean z2;
        Icon icon;
        IconColor iconColor;
        TextColor textColor;
        RestaurantEntityExtraDetails restaurantEntityExtraDetails;
        LinkedHashMap linkedHashMap2;
        boolean z3;
        List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list;
        in.swiggy.android.mxn.feature.dynamicwidget.g gVar;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar;
        Lazy lazy;
        String str8;
        com.payu.otpparser.d cVar;
        SpannableString spannableString;
        String string;
        f0 f0Var;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVarA;
        boolean z4;
        AppType appTypeI0;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.i iVar;
        boolean z5;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        String str9;
        ExpressFrequencyCappingConfig expressFrequencyCappingConfig;
        boolean zBooleanValue;
        Integer badgeType;
        AnalyticsData analytics;
        Integer position;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVar = this.z2;
        if (mVar != null) {
            return mVar;
        }
        Restaurant restaurant = this.f78003h;
        String strL = restaurant.l();
        in.swiggy.android.apputils.configurablerating.b bVar = this.D;
        bVar.getClass();
        if (strL == null) {
            strL = "--";
        }
        String strConcat = strL.concat(Q0());
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        RatingAssetBracket ratingAssetBracketA = bVar.a(restaurant.l());
        restaurant.l();
        e0 e0Var2 = new e0(strConcat, textColor2, ratingAssetBracketA, RatingAssetBracket.EXPERIMENT_OFF, ConfigurableRatingType.FILLED, Q0());
        String strG = restaurant.g();
        k kVar = (strG == null || StringsKt.T(strG)) ? null : new k(this, 0);
        if (!restaurant.disabledInfo.getIsDisabled()) {
            String str10 = restaurant.mImagePath;
            if (str10 == null || StringsKt.T(str10)) {
                eVar = null;
            } else {
                String str11 = restaurant.mImagePath;
                str11.getClass();
                eVar2 = new in.swiggy.android.dls.imageloading.e(str11, in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, Integer.valueOf(this.U1), Integer.valueOf(this.V1), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25));
            }
            if (M0().length() == 0) {
                uVar = null;
            } else {
                if (restaurant.sla.a() || StringsKt.T(M0())) {
                    tVar = new t(M0());
                } else {
                    tVar = new in.swiggy.android.dls.s(M0(), this.o.f(in.swiggy.android.dls.i.dls_ic_bolt_12dp), IconAlignment.End);
                }
                uVar = tVar;
            }
            isDisabled = restaurant.disabledInfo.getIsDisabled();
            observableBoolean = this.C0;
            if (isDisabled) {
                a0Var = new z(restaurant.disabledInfo.getDisabledDescription());
            } else if (observableBoolean.b) {
                a0Var = y.f81921a;
            } else {
                a0Var = new a0(new in.swiggy.dls.componentkit.restaurantlist.datamodels.n(this.C1, this.T1, this.A1));
            }
            b0 b0Var = a0Var;
            in.swiggy.android.dls.c cVar2 = new in.swiggy.android.dls.c(this.f2.b, new RestaurantItemViewModelV2$asDataModel$1$favoriteInfo$1(0, this, p.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new m(this, 7), new m(this, 14));
            int i2 = 1;
            if (kVar != null) {
                dVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.e(kVar);
            } else {
                str = this.u2;
                if (str != null || StringsKt.T(str)) {
                    str2 = this.e1;
                    if (str2 != null || StringsKt.T(str2)) {
                        dVar = null;
                    } else {
                        dVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.d(new k(this, 2), "");
                    }
                } else if (StringsKt.T(str)) {
                    dVar = null;
                } else {
                    String str12 = this.t2;
                    if (str12 == null) {
                        str12 = "";
                    }
                    dVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.d(new k(this, i2), str12);
                }
            }
            in.swiggy.android.feature.egregiouscart.d dVar2 = dVar;
            showMoreOutletsData = restaurant.showMoreOutlets;
            sharedPreferences = this.q;
            if (showMoreOutletsData == null && Intrinsics.e(sharedPreferences.getString("enable_show_all_outlets", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true") && (analytics = restaurant.showMoreOutlets.getAnalytics()) != null) {
                String screenName = analytics.getScreenName();
                String impressionObjectName = analytics.getImpressionObjectName();
                String value3 = analytics.getValue();
                AnalyticsData analyticsDataL = l();
                int iIntValue = (analyticsDataL == null || (position = analyticsDataL.getPosition()) == null) ? 9999 : position.intValue();
                String context = analytics.getContext();
                AnalyticsData analyticsDataL2 = l();
                this.t.a(this.t.s(screenName, impressionObjectName, value3, iIntValue, context, analyticsDataL2 != null ? analyticsDataL2.getExtraData() : null));
                String title2 = restaurant.showMoreOutlets.getTitle();
                str4 = "";
                sharedPreferences2 = sharedPreferences;
                str3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                str5 = "true";
                pVar = this;
                e0Var = e0Var2;
                c0Var = new in.swiggy.dls.componentkit.restaurantlist.datamodels.c0(title2, new RestaurantItemViewModelV2$asDataModel$1$moreOutlets$1$1(0, this, p.class, "onMoreOutletsClick", "onMoreOutletsClick()V", 0), new m(pVar, 15));
            } else {
                str3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                str4 = "";
                pVar = this;
                sharedPreferences2 = sharedPreferences;
                str5 = "true";
                e0Var = e0Var2;
                c0Var = null;
            }
            linkedHashMap = new LinkedHashMap();
            XPKeys xPKeys = XPKeys.SLA_FONT_MIGRATION_ENABLED;
            strV = pVar.G.v();
            if (strV == null) {
                strV = str4;
            }
            linkedHashMap.put(xPKeys, strV);
            XPKeys xPKeys2 = XPKeys.RESTAURANT_LIST_ITEM_REDUCED_SPACING;
            str6 = (String) ((Lazy) pVar.H.f69688c).getF87262a();
            if (str6 == null) {
                str6 = str4;
            }
            linkedHashMap.put(xPKeys2, str6);
            XPKeys xPKeys3 = XPKeys.POCKET_HERO_4_XP;
            iFeatureFlags = pVar.B;
            if (g0.f(iFeatureFlags)) {
                str7 = str5;
            } else {
                str7 = str3;
            }
            linkedHashMap.put(xPKeys3, str7);
            XPKeys xPKeys4 = XPKeys.POCKET_HERO_3_XP;
            value = iFeatureFlags.getValue("pocket_hero_3_xp");
            if (value == null) {
                value = "no_phm3";
            }
            boolean zEquals = value.equals("ph_m3");
            value2 = iFeatureFlags.getValue("pocket_hero_3");
            if (value2 == null) {
                value2 = str5;
            }
            if (value2.equals(str5) || !zEquals) {
                str5 = str3;
            }
            linkedHashMap.put(xPKeys4, str5);
            linkedHashMap.put(XPKeys.ASYNCVIEWSTUB_ENABLED, (String) pVar.W.getF87262a());
            linkedHashMap.put(XPKeys.USE_OVERLAY2, String.valueOf(pVar.I.b()));
            swiggyOneInfo = restaurant.swiggyOneInfo;
            if (swiggyOneInfo != null) {
                badgeType = swiggyOneInfo.getBadgeType();
                int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType == null && badgeType.intValue() == badgeType2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            restaurantSla = restaurant.sla;
            if (restaurantSla != null) {
                iconType = restaurantSla.iconType;
            } else {
                iconType = null;
            }
            if (iconType == IconType.ICON_TYPE_EXPRESS) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || !restaurant.q()) {
                icon = null;
            } else {
                icon = Icon.ONE_BLCK_EXPRESS_12_DP;
            }
            if (z) {
                iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
            if (z || !z2) {
                textColor = textColor2;
            } else {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            }
            d0 d0Var = new d0(icon, iconColor, textColor);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = str4;
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.f87429a = str4;
            restaurantEntityExtraDetails = pVar.f78002g;
            if (restaurantEntityExtraDetails == null && restaurantEntityExtraDetails.f81834a) {
                String value4 = iFeatureFlags.getValue("android_blck_mnemonic_configs");
                if (value4 == null) {
                    value4 = "{\"enabled\":\"false\",\"days\":\"1\",\"times\":\"1\",\"lottieUrl\":\"https://media-assets.swiggy.com/express%20sla%20v1.09.json\",\"lottie_dynamic_key\":\"duration\"}";
                }
                try {
                    expressFrequencyCappingConfig = (ExpressFrequencyCappingConfig) in.swiggy.android.tejas.commons.utils.a.a().a(value4, ExpressFrequencyCappingConfig.class);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.d(e2.getMessage());
                    expressFrequencyCappingConfig = ExpressFrequencyCappingConfig.f81829f;
                }
                if (com.facebook.appevents.j.O(expressFrequencyCappingConfig.getEnabled(), false)) {
                    String lottieUrl = expressFrequencyCappingConfig.getLottieUrl();
                    if (lottieUrl == null) {
                        lottieUrl = str4;
                    }
                    String lottieDynamicKey = expressFrequencyCappingConfig.getLottieDynamicKey();
                    if (lottieDynamicKey == null) {
                        lottieDynamicKey = "duration";
                    }
                    ref$ObjectRef.f87429a = lottieUrl;
                    ref$ObjectRef2.f87429a = lottieDynamicKey;
                    File fileS = ((in.swiggy.android.commons.utils.contextservice.b) pVar.n).s();
                    String lottieUrl2 = expressFrequencyCappingConfig.getLottieUrl();
                    if (lottieUrl2 == null) {
                        lottieUrl2 = str4;
                    }
                    boolean zK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(fileS, lottieUrl2);
                    final String string2 = sharedPreferences2.getString("rx_lottie_last_shown_ts", str4);
                    try {
                        String days = expressFrequencyCappingConfig.getDays();
                        String times = expressFrequencyCappingConfig.getTimes();
                        linkedHashMap2 = linkedHashMap;
                        try {
                            Boolean bool = (Boolean) ((days == null || times == null) ? null : new Function2() { // from class: in.swiggy.android.widget.rxcards.viewmodels.n
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    String str13 = (String) obj;
                                    String str14 = (String) obj2;
                                    str13.getClass();
                                    str14.getClass();
                                    int iS = com.facebook.appevents.j.S(1, str14);
                                    int iS2 = com.facebook.appevents.j.S(0, str13);
                                    if (iS2 == 0 || iS == 0) {
                                        return Boolean.FALSE;
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    String str15 = string2;
                                    if (str15 != null && str15.length() != 0) {
                                        return Boolean.valueOf(jCurrentTimeMillis - Long.parseLong(str15) >= kotlin.time.f.e(com.google.android.play.core.appupdate.b.J0(iS2, DurationUnit.DAYS)) / ((long) iS));
                                    }
                                    String strValueOf = String.valueOf(jCurrentTimeMillis);
                                    kotlinx.coroutines.d0 d0VarA = in.swiggy.android.commons.utils.f.a();
                                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                    kotlinx.coroutines.n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new RestaurantItemViewModelV2$updateLastLottieShownTs$1(pVar, strValueOf, null), 2);
                                    return Boolean.TRUE;
                                }
                            }.invoke(days, times));
                            zBooleanValue = bool != null ? bool.booleanValue() : false;
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        linkedHashMap2 = linkedHashMap;
                    }
                    if (zBooleanValue && zK) {
                        z3 = true;
                    }
                } else {
                    linkedHashMap2 = linkedHashMap;
                }
                z3 = false;
            } else {
                linkedHashMap2 = linkedHashMap;
                z3 = false;
            }
            RestaurantItemExtras restaurantItemExtras = new RestaurantItemExtras(z3, (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, new m(pVar, 1));
            list = restaurant.widgetBadges;
            if (list == null && (gVar = pVar.f78004i) != null && restaurant.enableWidgetBadges && !list.isEmpty()) {
                aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(list, gVar);
            } else {
                aVar = null;
            }
            lazy = pVar.g1;
            str8 = pVar.r2;
            if (str8 != null || StringsKt.T(str8) || (str9 = pVar.s2) == null || StringsKt.T(str9)) {
                spannableString = (SpannableString) lazy.getF87262a();
                if (spannableString != null || (string = spannableString.toString()) == null) {
                    string = str4;
                }
                cVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.c(string);
            } else {
                SpannableString spannableString2 = (SpannableString) lazy.getF87262a();
                if (spannableString2 != null && !StringsKt.T(spannableString2)) {
                    str8 = str8 + " | " + ((Object) ((SpannableString) lazy.getF87262a()));
                }
                String strG2 = restaurant.g();
                strG2.getClass();
                cVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.b(new in.swiggy.android.dls.imageloading.e(strG2, in.swiggy.android.commonsui.utils.dls.j.b(pVar.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(pVar.y, 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 25)), str8);
            }
            in.swiggy.dls.componentkit.restaurantlist.datamodels.a aVar2 = new in.swiggy.dls.componentkit.restaurantlist.datamodels.a(pVar.m2, pVar.n2);
            if (observableBoolean.b || (orderabilityCommunication = restaurant.orderabilityCommunication) == null || (title = orderabilityCommunication.getTitle()) == null) {
                f0Var = null;
            } else {
                String color = title.getColor();
                String color2 = (color == null || color.length() == 0) ? "color_positive" : title.getColor();
                String text = title.getText();
                if (text == null) {
                    text = str4;
                }
                f0Var = new f0(text, in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis"));
            }
            in.swiggy.dls.componentkit.overlay.d dVar3 = (in.swiggy.dls.componentkit.overlay.d) pVar.q2.getF87262a();
            String strR0 = pVar.R0();
            in.swiggy.dls.componentkit.restaurantlist.datamodels.l lVar = (in.swiggy.dls.componentkit.restaurantlist.datamodels.l) pVar.x2.getF87262a();
            boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(iFeatureFlags);
            if (pVar.V0()) {
                hVarA = pVar.P0().a(in.swiggy.android.commonsui.ui.g.dimen_5dp, com.bumptech.glide.d.h0(pVar.I0()));
            } else {
                hVarA = null;
            }
            if (restaurant.restaurantDisplayType == RestaurantDisplayType.AspectRatioCard) {
                z4 = true;
            } else {
                z4 = false;
            }
            String str13 = restaurant.externalRatingsImageUrl;
            str13.getClass();
            appTypeI0 = pVar.I0();
            appTypeI0.getClass();
            if (in.swiggy.android.widget.rxcards.helper.a.f77946a[appTypeI0.ordinal()] == 1) {
                int i3 = in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_height_default_toing;
                iVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.i(i3, in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_disabled_image_height_toing, i3, true, RestaurantFreeDelCommsViewType.Toing);
            } else {
                iVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.i(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_height_increased, in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_disabled_image_height, in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_height_default, false, RestaurantFreeDelCommsViewType.Invalid);
            }
            boolean z6 = !com.bumptech.glide.d.h0(pVar.I0());
            if (aVar != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVar2 = new in.swiggy.dls.componentkit.restaurantlist.datamodels.m(pVar.c1, cVar, aVar2, e0Var, uVar, d0Var, f0Var, dVar3, Boolean.valueOf(pVar.o2), b0Var, strR0, pVar.x1, eVar, lVar, dVar2, cVar2, zA, hVarA, c0Var, new m(pVar, 16), z4, str13, linkedHashMap2, restaurantItemExtras, new l(pVar, 3), iVar, z6, aVar, z5, restaurant.enableWidgetBadges);
            this.z2 = mVar2;
            return mVar2;
        }
        eVar2 = new in.swiggy.android.dls.imageloading.e(K0(), in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, Integer.valueOf(this.U1), Integer.valueOf(this.V1), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25));
        eVar = eVar2;
        if (M0().length() == 0) {
            uVar = null;
        } else {
            if (restaurant.sla.a()) {
                tVar = new t(M0());
            } else {
                tVar = new t(M0());
            }
            uVar = tVar;
        }
        isDisabled = restaurant.disabledInfo.getIsDisabled();
        observableBoolean = this.C0;
        if (isDisabled) {
            a0Var = new z(restaurant.disabledInfo.getDisabledDescription());
        } else if (observableBoolean.b) {
            a0Var = new a0(new in.swiggy.dls.componentkit.restaurantlist.datamodels.n(this.C1, this.T1, this.A1));
        } else {
            a0Var = y.f81921a;
        }
        b0 b0Var2 = a0Var;
        in.swiggy.android.dls.c cVar3 = new in.swiggy.android.dls.c(this.f2.b, new RestaurantItemViewModelV2$asDataModel$1$favoriteInfo$1(0, this, p.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new m(this, 7), new m(this, 14));
        int i4 = 1;
        if (kVar != null) {
            dVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.e(kVar);
        } else {
            str = this.u2;
            if (str != null) {
                str2 = this.e1;
                if (str2 != null) {
                    dVar = null;
                } else {
                    dVar = null;
                }
            } else {
                str2 = this.e1;
                if (str2 != null) {
                    dVar = null;
                } else {
                    dVar = null;
                }
            }
        }
        in.swiggy.android.feature.egregiouscart.d dVar4 = dVar;
        showMoreOutletsData = restaurant.showMoreOutlets;
        sharedPreferences = this.q;
        if (showMoreOutletsData == null) {
            str3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            str4 = "";
            pVar = this;
            sharedPreferences2 = sharedPreferences;
            str5 = "true";
            e0Var = e0Var2;
            c0Var = null;
        } else {
            str3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            str4 = "";
            pVar = this;
            sharedPreferences2 = sharedPreferences;
            str5 = "true";
            e0Var = e0Var2;
            c0Var = null;
        }
        linkedHashMap = new LinkedHashMap();
        XPKeys xPKeys5 = XPKeys.SLA_FONT_MIGRATION_ENABLED;
        strV = pVar.G.v();
        if (strV == null) {
            strV = str4;
        }
        linkedHashMap.put(xPKeys5, strV);
        XPKeys xPKeys6 = XPKeys.RESTAURANT_LIST_ITEM_REDUCED_SPACING;
        str6 = (String) ((Lazy) pVar.H.f69688c).getF87262a();
        if (str6 == null) {
            str6 = str4;
        }
        linkedHashMap.put(xPKeys6, str6);
        XPKeys xPKeys7 = XPKeys.POCKET_HERO_4_XP;
        iFeatureFlags = pVar.B;
        if (g0.f(iFeatureFlags)) {
            str7 = str5;
        } else {
            str7 = str3;
        }
        linkedHashMap.put(xPKeys7, str7);
        XPKeys xPKeys8 = XPKeys.POCKET_HERO_3_XP;
        value = iFeatureFlags.getValue("pocket_hero_3_xp");
        if (value == null) {
            value = "no_phm3";
        }
        boolean zEquals2 = value.equals("ph_m3");
        value2 = iFeatureFlags.getValue("pocket_hero_3");
        if (value2 == null) {
            value2 = str5;
        }
        if (value2.equals(str5)) {
            str5 = str3;
        } else {
            str5 = str3;
        }
        linkedHashMap.put(xPKeys8, str5);
        linkedHashMap.put(XPKeys.ASYNCVIEWSTUB_ENABLED, (String) pVar.W.getF87262a());
        linkedHashMap.put(XPKeys.USE_OVERLAY2, String.valueOf(pVar.I.b()));
        swiggyOneInfo = restaurant.swiggyOneInfo;
        if (swiggyOneInfo != null) {
            badgeType = swiggyOneInfo.getBadgeType();
            int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType == null) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        restaurantSla = restaurant.sla;
        if (restaurantSla != null) {
            iconType = restaurantSla.iconType;
        } else {
            iconType = null;
        }
        if (iconType == IconType.ICON_TYPE_EXPRESS) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            icon = null;
        } else {
            icon = null;
        }
        if (z) {
            iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
        } else {
            iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (z) {
            textColor = textColor2;
        } else {
            textColor = textColor2;
        }
        d0 d0Var2 = new d0(icon, iconColor, textColor);
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        ref$ObjectRef3.f87429a = str4;
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        ref$ObjectRef4.f87429a = str4;
        restaurantEntityExtraDetails = pVar.f78002g;
        if (restaurantEntityExtraDetails == null) {
            linkedHashMap2 = linkedHashMap;
            z3 = false;
        } else {
            linkedHashMap2 = linkedHashMap;
            z3 = false;
        }
        RestaurantItemExtras restaurantItemExtras2 = new RestaurantItemExtras(z3, (String) ref$ObjectRef3.f87429a, (String) ref$ObjectRef4.f87429a, new m(pVar, 1));
        list = restaurant.widgetBadges;
        if (list == null) {
            aVar = null;
        } else {
            aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(list, gVar);
        }
        lazy = pVar.g1;
        str8 = pVar.r2;
        if (str8 != null) {
            spannableString = (SpannableString) lazy.getF87262a();
            if (spannableString != null) {
                string = str4;
            } else {
                string = str4;
            }
            cVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.c(string);
        } else {
            spannableString = (SpannableString) lazy.getF87262a();
            if (spannableString != null) {
                string = str4;
            } else {
                string = str4;
            }
            cVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.c(string);
        }
        in.swiggy.dls.componentkit.restaurantlist.datamodels.a aVar3 = new in.swiggy.dls.componentkit.restaurantlist.datamodels.a(pVar.m2, pVar.n2);
        if (observableBoolean.b) {
            f0Var = null;
        } else {
            f0Var = null;
        }
        in.swiggy.dls.componentkit.overlay.d dVar5 = (in.swiggy.dls.componentkit.overlay.d) pVar.q2.getF87262a();
        String strR1 = pVar.R0();
        in.swiggy.dls.componentkit.restaurantlist.datamodels.l lVar2 = (in.swiggy.dls.componentkit.restaurantlist.datamodels.l) pVar.x2.getF87262a();
        boolean zA2 = in.swiggy.android.perfmetrics.utils.b.f62146a.a(iFeatureFlags);
        if (pVar.V0()) {
            hVarA = pVar.P0().a(in.swiggy.android.commonsui.ui.g.dimen_5dp, com.bumptech.glide.d.h0(pVar.I0()));
        } else {
            hVarA = null;
        }
        if (restaurant.restaurantDisplayType == RestaurantDisplayType.AspectRatioCard) {
            z4 = true;
        } else {
            z4 = false;
        }
        String str14 = restaurant.externalRatingsImageUrl;
        str14.getClass();
        appTypeI0 = pVar.I0();
        appTypeI0.getClass();
        if (in.swiggy.android.widget.rxcards.helper.a.f77946a[appTypeI0.ordinal()] == 1) {
            int i5 = in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_height_default_toing;
            iVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.i(i5, in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_disabled_image_height_toing, i5, true, RestaurantFreeDelCommsViewType.Toing);
        } else {
            iVar = new in.swiggy.dls.componentkit.restaurantlist.datamodels.i(in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_height_increased, in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_disabled_image_height, in.swiggy.dls.componentkit.e.dls_ck_restaurant_list_image_height_default, false, RestaurantFreeDelCommsViewType.Invalid);
        }
        boolean z7 = !com.bumptech.glide.d.h0(pVar.I0());
        if (aVar != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVar3 = new in.swiggy.dls.componentkit.restaurantlist.datamodels.m(pVar.c1, cVar, aVar3, e0Var, uVar, d0Var2, f0Var, dVar5, Boolean.valueOf(pVar.o2), b0Var2, strR1, pVar.x1, eVar, lVar2, dVar4, cVar3, zA2, hVarA, c0Var, new m(pVar, 16), z4, str14, linkedHashMap2, restaurantItemExtras2, new l(pVar, 3), iVar, z7, aVar, z5, restaurant.enableWidgetBadges);
        this.z2 = mVar3;
        return mVar3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsDataL = l();
        cVar.n = in.swiggy.android.widget.grid.meals.view.di.a.N(analyticsDataL != null ? analyticsDataL.getContext() : null, this.f2.b);
        return cVar;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        return this.s;
    }

    public final AppType I0() {
        return (AppType) this.J.getF87262a();
    }

    public String K0() {
        String string = this.q.getString("disabled_image_id", "disabled_restaurant_default_image_quvpkf.svg");
        return string == null ? "" : string;
    }

    public final String M0() {
        String str = this.f78003h.mId;
        str.getClass();
        String strF = ((in.swiggy.android.discovery.datamanager.c) this.z).f(str);
        return strF == null ? this.l2 : strF;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final boolean N0() {
        return this.k2;
    }

    public final in.swiggy.android.widget.rxcards.explicitsignals.helper.c P0() {
        return (in.swiggy.android.widget.rxcards.explicitsignals.helper.c) this.h2.getF87262a();
    }

    public final String Q0() {
        Restaurant restaurant = this.f78003h;
        String str = restaurant.mTotalRatingsString;
        if (str == null || StringsKt.T(str)) {
            return "";
        }
        return defpackage.w.k(" ", this.o.d(in.swiggy.android.widget.rxcards.g.enclosing_brackets, restaurant.mTotalRatingsString));
    }

    public final String R0() {
        String str = this.p1;
        if (str.length() == 0) {
            Restaurant restaurant = this.f78003h;
            String str2 = restaurant.mName;
            str2.getClass();
            if (!StringsKt.T(str2)) {
                return androidx.camera.camera2.internal.l.o(restaurant.mName, " Restaurant");
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01a7  */
    public void T0() {
        RemoteLottieEntity remoteLotteEntity;
        RemoteLottieItem data;
        RemoteLottieProperties remoteLottieProperties;
        RemoteLottieEntity remoteLotteEntity2;
        RemoteLottieItem data2;
        RemoteLottieProperties remoteLottieProperties2;
        RemoteLottieEntity remoteLotteEntity3;
        RemoteLottieItem data3;
        String strF;
        RemoteLottieEntity remoteLotteEntity4;
        RemoteLottieItem data4;
        RemoteLottieEntity remoteLotteEntity5;
        RemoteLottieItem data5;
        ExpectationNotifier expectationNotifier;
        Restaurant restaurant = this.f78003h;
        RestaurantDisplayType restaurantDisplayType = restaurant.restaurantDisplayType;
        RestaurantDisplayType restaurantDisplayType2 = RestaurantDisplayType.AspectRatioCard;
        in.swiggy.android.mvvm.services.k kVar = this.o;
        if (restaurantDisplayType == restaurantDisplayType2) {
            this.V1 = 0;
            this.U1 = 0;
        } else {
            this.U1 = (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_92dp);
            this.V1 = (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_120dp);
        }
        this.Z.f(kVar.s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_6dp));
        ObservableInt observableInt = (ObservableInt) this.i2.getF87262a();
        AnalyticsData analyticsDataL = l();
        Integer numValueOf = null;
        observableInt.f(Intrinsics.e(analyticsDataL != null ? analyticsDataL.getScreenName() : null, "explore") ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.commonsui.ui.f.white);
        U0();
        List<ExpectationNotifier> list = restaurant.expectationNotifiers;
        int size = list != null ? list.size() : 0;
        ObservableField observableField = this.d2;
        if (size == 0) {
            observableField.f(8);
        } else {
            List<ExpectationNotifier> list2 = restaurant.expectationNotifiers;
            String enrichedText = (list2 == null || (expectationNotifier = list2.get(0)) == null) ? null : expectationNotifier.getEnrichedText();
            if (enrichedText == null || enrichedText.length() == 0) {
                observableField.f(8);
            } else {
                List<ExpectationNotifier> list3 = restaurant.expectationNotifiers;
                ExpectationNotifier expectationNotifier2 = list3 != null ? list3.get(0) : null;
                observableField.f(0);
                this.c2.f(expectationNotifier2 != null ? expectationNotifier2.getEnrichedText() : null);
                this.Z1.f((expectationNotifier2 == null || (remoteLotteEntity5 = expectationNotifier2.getRemoteLotteEntity()) == null || (data5 = remoteLotteEntity5.getData()) == null) ? null : data5.getLottieUrl());
                this.W1.f(Boolean.valueOf(this.E.a()));
                this.X1.f(in.swiggy.android.commonsui.utils.p.b(this.F, (expectationNotifier2 == null || (remoteLotteEntity4 = expectationNotifier2.getRemoteLotteEntity()) == null || (data4 = remoteLotteEntity4.getData()) == null) ? null : data4.getThumbnail(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_74dp), false, 120));
                String str = "";
                if (expectationNotifier2 != null && (remoteLotteEntity3 = expectationNotifier2.getRemoteLotteEntity()) != null && (data3 = remoteLotteEntity3.getData()) != null) {
                    String fallbackImage = data3.getFallbackImage();
                    if (fallbackImage != null) {
                        if (fallbackImage.length() > 0) {
                            String id = data3.getId();
                            HashMap map = this.X;
                            map.put("id", id);
                            strF = in.swiggy.android.commons.utils.contextservice.c.f(this.n, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_74dp), fallbackImage, null, map, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        } else {
                            strF = "";
                        }
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        str = strF;
                    }
                }
                this.Y1.f(str);
                RemoteLottieRepeatMode repeatMode = (expectationNotifier2 == null || (remoteLotteEntity2 = expectationNotifier2.getRemoteLotteEntity()) == null || (data2 = remoteLotteEntity2.getData()) == null || (remoteLottieProperties2 = data2.getRemoteLottieProperties()) == null) ? null : remoteLottieProperties2.getRepeatMode();
                this.b2.f(Integer.valueOf((repeatMode == null ? -1 : o.f77994a[repeatMode.ordinal()]) == 1 ? 2 : 1));
                if (expectationNotifier2 != null && (remoteLotteEntity = expectationNotifier2.getRemoteLotteEntity()) != null && (data = remoteLotteEntity.getData()) != null && (remoteLottieProperties = data.getRemoteLottieProperties()) != null) {
                    numValueOf = Integer.valueOf(remoteLottieProperties.getRepeatCount());
                }
                this.a2.f(numValueOf);
            }
        }
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f78008m;
        io.reactivex.subjects.b bVar = iVar.f77250j;
        s sVar = this.T;
        io.reactivex.j jVarSubscribeOn = bVar.subscribeOn(sVar);
        io.reactivex.android.schedulers.e eVar = this.S;
        io.reactivex.disposables.b bVarSubscribe = jVarSubscribeOn.observeOn(eVar).subscribe(new h(7, new l(this, 4)), new h(4, new in.swiggy.android.widget.rig.compose.p0(11)));
        io.reactivex.internal.disposables.a aVar = this.A;
        aVar.b(bVarSubscribe);
        aVar.b(iVar.f77246f.subscribeOn(sVar).observeOn(eVar).subscribe(new h(5, new l(this, 0)), new h(6, new in.swiggy.android.widget.rig.compose.p0(10))));
    }

    public final void U0() {
        ObservableBoolean observableBoolean = this.f2;
        boolean z = observableBoolean.b;
        boolean z2 = this.R;
        in.swiggy.android.rx.favorite.usecase.a aVarN = this.O.n(this.c1, z, z2);
        this.P.f(aVarN.f62957a);
        this.Q.f(aVarN.b);
        this.R = observableBoolean.b;
    }

    public boolean V0() {
        return this.y1;
    }

    public final String X0() {
        StringBuilder sb = new StringBuilder();
        Restaurant restaurant = this.f78003h;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
        String subHeader = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getSubHeader() : null;
        if (subHeader != null && subHeader.length() != 0) {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
            sb.append(aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getSubHeader() : null);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
            String secondaryDiscountCallout = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getSecondaryDiscountCallout() : null;
            if (secondaryDiscountCallout != null && secondaryDiscountCallout.length() != 0) {
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                sb.append("\n" + (aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getSecondaryDiscountCallout() : null));
            }
        }
        return sb.toString();
    }

    public final void Y0(in.swiggy.android.tejas.commons.error.s sVar) {
        if (sVar instanceof in.swiggy.android.tejas.commons.error.d) {
            in.swiggy.android.listingkit.interfaces.k.v(this.s, "login", null, null, 6);
        }
        P0().u.f(RestoNetworkState.LOADED);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c Y1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        RequestContextMetadata contextMetadata = this.f77997a.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        this.A2.getClass();
        return v.n(cVar, highPriorityMetaData, this.f78003h);
    }

    public void a() {
        Restaurant restaurant;
        OrderabilityCommunication orderabilityCommunication;
        String str;
        if (!this.C0.b || (orderabilityCommunication = (restaurant = this.f78003h).orderabilityCommunication) == null || orderabilityCommunication.getTitle() == null || this.f78006k) {
            return;
        }
        RestaurantDisplayType restaurantDisplayType = restaurant.restaurantDisplayType;
        int i2 = restaurantDisplayType == null ? -1 : o.f77996d[restaurantDisplayType.ordinal()];
        if (i2 != 1) {
            str = i2 != 2 ? null : "impression-preorder-bigcard-comm";
        } else {
            str = "impression-preorder-comm";
        }
        String str2 = str;
        if (str2 != null) {
            this.t.a(this.t.q(this.f77998c, str2, restaurant.mId, null, this.f77997a.getWidgetId()));
            this.f78006k = true;
        }
    }

    public final void a1() {
        String screenName;
        Integer position;
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.p).T();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f78008m;
        Restaurant restaurant = this.f78003h;
        ObservableBoolean observableBoolean = this.f2;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            observableBoolean.b();
            in.swiggy.android.listingkit.interfaces.k.v(this.s, "login", null, null, 6);
            return;
        }
        observableBoolean.f(!observableBoolean.b);
        P0().w = true;
        CollectionMetadata collectionMetadata = this.f77997a.getCollectionMetadata();
        String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
        String strD = (theme == null || StringsKt.T(theme)) ? "" : defpackage.w.D("t=", theme, "~");
        if (!StringsKt.T("VERTICAL_LISTING")) {
            strD = strD.concat("collid=VERTICAL_LISTING");
        }
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null) {
            analyticsDataL.addExtraParam(new Pair("Favorite", String.valueOf(observableBoolean.b)), new Pair("collid", "VERTICAL_LISTING"));
        }
        AnalyticsData analyticsDataL2 = l();
        if (analyticsDataL2 == null || (screenName = analyticsDataL2.getScreenName()) == null) {
            screenName = "-";
        }
        String str2 = screenName;
        String str3 = restaurant.mId;
        AnalyticsData analyticsDataL3 = l();
        int iIntValue = (analyticsDataL3 == null || (position = analyticsDataL3.getPosition()) == null) ? 9999 : position.intValue();
        String str4 = strD + "~Favorite=" + observableBoolean.b;
        AnalyticsData analyticsDataL4 = l();
        this.t.d(this.t.s(str2, "click-favorite-button-item", str3, iIntValue, str4, analyticsDataL4 != null ? analyticsDataL4.getExtraData() : null));
        U0();
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(observableBoolean.b, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    public void c() {
        com.google.android.material.datepicker.c cVar;
        if (this.j2 >= 5 || (cVar = P0().x) == null) {
            return;
        }
        PopupWindow popupWindow = (PopupWindow) cVar.f22073d;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        cVar.f22073d = null;
    }

    public final void d1(in.swiggy.android.apputils.models.d dVar) {
        dVar.getClass();
        String str = dVar.f30364a;
        boolean z = dVar.b;
        if (Intrinsics.e(str, this.f78003h.mId)) {
            P0().b = z;
            P0().w = false;
            ObservableBoolean observableBoolean = this.f2;
            boolean z2 = observableBoolean.b;
            if (z != z2) {
                observableBoolean.f(!z2);
                U0();
            }
        }
    }

    public void e(int i2) {
        this.j2 = i2;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        return this.w;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        return this.f77997a;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        P0().u.f(RestoNetworkState.LOADED);
        this.g2.f(null);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.f77999d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.t;
    }

    public AnalyticsData l() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (!this.o2 && in.swiggy.android.network.interceptors.v.t(this.q, "vertical_listing_per_load_impression", "true") && this.f78005j) {
            return;
        }
        super.n();
        this.f78005j = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    @Override // in.swiggy.android.menucommons.intefaces.f, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String type;
        Restaurant restaurant;
        OrderabilityCommunication orderabilityCommunication;
        String str;
        String str2;
        boolean z = this.C0.b;
        RestaurantEntity restaurantEntity = this.f77997a;
        String link = null;
        if (z && (orderabilityCommunication = (restaurant = this.f78003h).orderabilityCommunication) != null && orderabilityCommunication.getTitle() != null) {
            RestaurantDisplayType restaurantDisplayType = restaurant.restaurantDisplayType;
            int i2 = restaurantDisplayType == null ? -1 : o.f77996d[restaurantDisplayType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    str2 = null;
                } else {
                    str = "click-preorder-bigcard-comm";
                }
                if (str2 != null) {
                    this.t.d(this.t.q(this.f77998c, str2, restaurant.mId, null, restaurantEntity.getWidgetId()));
                }
            } else {
                str = "click-preorder-comm";
            }
            str2 = str;
            if (str2 != null) {
                this.t.d(this.t.q(this.f77998c, str2, restaurant.mId, null, restaurantEntity.getWidgetId()));
            }
        }
        super.onClick();
        super.onClick();
        CTA cta = restaurantEntity.getCta();
        CTA cta2 = restaurantEntity.getCta();
        if (cta2 == null || (type = cta2.getType()) == null) {
            type = "deeplink";
        }
        if (type.equalsIgnoreCase("deeplink")) {
            link = in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a(restaurantEntity, this.f77999d), cta != null ? cta.getLink() : null);
        } else if (cta != null) {
            link = cta.getLink();
        }
        checkForRelevanceWidgetApplicable(type, link);
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.a
    public final void q0(boolean z, boolean z2) {
        com.facebook.appevents.f fVar;
        com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
        com.facebook.appevents.f lVar2 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar3 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar4 = new com.google.android.material.shape.l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
        AppType appTypeI0 = I0();
        appTypeI0.getClass();
        int[] iArr = in.swiggy.android.widget.rxcards.helper.a.f77946a;
        int i2 = iArr[appTypeI0.ordinal()] == 1 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_8dp;
        in.swiggy.android.mvvm.services.k kVar = this.o;
        float fS = kVar.s(i2);
        AppType appTypeI1 = I0();
        appTypeI1.getClass();
        float fS2 = kVar.s(iArr[appTypeI1.ordinal()] == 1 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_24dp);
        if (z) {
            com.facebook.appevents.f fVarL = com.facebook.appevents.internal.e.l(0);
            aVar = new com.google.android.material.shape.a(fS2);
            com.facebook.appevents.f fVarL2 = com.facebook.appevents.internal.e.l(0);
            com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a(fS2);
            this.p0.f(fS);
            fVar = fVarL;
            lVar2 = fVarL2;
            aVar2 = aVar5;
        } else {
            fVar = lVar;
        }
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = fVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar3;
        oVar.f22345h = aVar4;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        this.Y.f(oVar);
        this.c0.f(!this.f78003h.disabledInfo.getIsDisabled());
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Restaurant s() {
        return this.f78003h;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        return this.u;
    }

    public int y0() {
        return this.o.n(in.swiggy.android.commonsui.ui.g.dimen_196dp);
    }
}
