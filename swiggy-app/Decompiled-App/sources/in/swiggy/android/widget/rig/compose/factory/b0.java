package in.swiggy.android.widget.rig.compose.factory;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.animation.core.d1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.feature.freedel.FreeDeliveryLogo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardDeliveryIconType;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardDeliveryStyle;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardExplicitSignalAction;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardOfferLocalIcon;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardOfferType;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.a1;
import in.swiggy.android.widget.rig.compose.kit.b1;
import in.swiggy.android.widget.rig.compose.kit.c1;
import in.swiggy.android.widget.rig.compose.kit.r0;
import in.swiggy.android.widget.rig.compose.kit.s0;
import in.swiggy.android.widget.rig.compose.kit.u0;
import in.swiggy.android.widget.rig.compose.kit.w0;
import in.swiggy.android.widget.rig.compose.kit.x0;
import in.swiggy.android.widget.rig.compose.kit.y0;
import in.swiggy.android.widget.rig.compose.kit.z0;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 extends in.swiggy.android.widget.compose.kit.o {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public io.reactivex.disposables.b F;
    public io.reactivex.disposables.b G;
    public final kotlinx.coroutines.flow.q0 H;
    public final kotlinx.coroutines.flow.e0 I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RIGEntity f77454a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f77457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f77458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f77459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f77460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.apputils.usecase.d f77463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f77464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f77465m;
    public final io.reactivex.android.schedulers.e n;
    public final Function0 o;
    public final Restaurant p;
    public final String q;
    public final in.swiggy.android.listingkit.handlers.a r;
    public final in.swiggy.android.commonapp.search.compose.result.c0 s;
    public final ArrayList t;
    public final RestaurantEntity u;
    public final io.reactivex.disposables.a v;
    public int w;
    public float x;
    public d0 y;
    public c0 z;

    public b0(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, f0 f0Var, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.widget.restaurant.commons.services.i iVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar, Optional optional, Optional optional2, in.swiggy.android.apputils.usecase.d dVar, Map map, Map map2, io.reactivex.android.schedulers.e eVar, Function0 function0) {
        str.getClass();
        aVar.getClass();
        iVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        kVar.getClass();
        optional.getClass();
        optional2.getClass();
        this.f77454a = rIGEntity;
        this.b = analyticsData;
        this.f77455c = bVar;
        this.f77456d = str;
        this.f77457e = f0Var;
        this.f77458f = aVar;
        this.f77459g = iVar;
        this.f77460h = sharedPreferences;
        this.f77461i = aVar2;
        this.f77462j = kVar;
        this.f77463k = dVar;
        this.f77464l = map;
        this.f77465m = map2;
        this.n = eVar;
        this.o = function0;
        this.p = rIGEntity.getData().getRestaurant();
        this.q = analyticsData != null ? analyticsData.getScreenName() : null;
        this.r = (in.swiggy.android.listingkit.handlers.a) optional.orElse(null);
        this.s = (in.swiggy.android.commonapp.search.compose.result.c0) optional2.orElse(null);
        List menuItems = rIGEntity.getData().getMenuItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : menuItems) {
            String str2 = ((ListingMenuItem) obj).getMenuItem().mImagePath;
            if (str2 != null && str2.length() != 0) {
                arrayList.add(obj);
            }
        }
        this.t = arrayList;
        this.u = new RestaurantEntity(this.p, this.b, null, null, null, null, false, null, null, 508, null);
        this.v = new io.reactivex.disposables.a();
        boolean z = this.p.isFavourite;
        this.y = new d0(z, false, z);
        this.z = new c0(false, false, false, null, null);
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(o());
        this.H = q0VarA;
        this.I = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static String i(RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction) {
        int i2 = z.f77594a[rigRestaurantCardExplicitSignalAction.ordinal()];
        if (i2 == 1) {
            return "Favourite";
        }
        if (i2 == 2) {
            return "Unfavourite";
        }
        if (i2 == 3) {
            return "Hide";
        }
        if (i2 == 4) {
            return "Unhide";
        }
        if (i2 == 5) {
            return "SMLT";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static void z(b0 b0Var, String str) {
        Integer position;
        Restaurant restaurant = b0Var.p;
        AnalyticsData analyticsData = b0Var.b;
        in.swiggy.android.analytics.interfaces.a aVar = b0Var.f77461i;
        String str2 = b0Var.q;
        String str3 = restaurant.mId;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        b0Var.f77461i.a(aVar.v(iIntValue, str2, str, str3, extraData));
    }

    public final void A() {
        String str;
        if (this.E) {
            return;
        }
        Restaurant restaurant = this.p;
        if (restaurant.q()) {
            OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
            if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) == null) {
                return;
            }
            RestaurantDisplayType restaurantDisplayType = restaurant.restaurantDisplayType;
            int i2 = restaurantDisplayType == null ? -1 : z.f77595c[restaurantDisplayType.ordinal()];
            if (i2 == 1) {
                str = "impression-preorder-comm";
            } else if (i2 != 2) {
                return;
            } else {
                str = "impression-preorder-bigcard-comm";
            }
            String str2 = str;
            this.E = true;
            String str3 = restaurant.mId;
            String widgetId = this.u.getWidgetId();
            in.swiggy.android.analytics.interfaces.a aVar = this.f77461i;
            aVar.a(aVar.q(this.f77456d, str2, str3, null, widgetId));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.I;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String requestId;
        String collectionId;
        Integer position;
        Integer position2;
        Integer position3;
        String str;
        bVar.getClass();
        if (this.B || !((Boolean) this.o.invoke()).booleanValue()) {
            return;
        }
        boolean zEquals = bVar.equals(in.swiggy.android.widget.rig.compose.kit.b0.f77642a);
        RestaurantEntity restaurantEntity = this.u;
        in.swiggy.android.analytics.interfaces.a aVar = this.f77461i;
        AnalyticsData analyticsData = this.b;
        Restaurant restaurant = this.p;
        if (zEquals) {
            if (restaurant.q()) {
                OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                if ((orderabilityCommunication != null ? orderabilityCommunication.getTitle() : null) != null) {
                    RestaurantDisplayType restaurantDisplayType = restaurant.restaurantDisplayType;
                    int i2 = restaurantDisplayType == null ? -1 : z.f77595c[restaurantDisplayType.ordinal()];
                    if (i2 != 1) {
                        str = i2 == 2 ? "click-preorder-bigcard-comm" : "click-preorder-comm";
                    }
                    String str2 = str;
                    String str3 = restaurant.mId;
                    String widgetId = restaurantEntity.getWidgetId();
                    in.swiggy.android.analytics.interfaces.a aVar2 = this.f77461i;
                    aVar2.d(aVar2.q(this.f77456d, str2, str3, null, widgetId));
                }
            }
            w(analyticsData, analyticsData != null ? analyticsData.getClickObjectName() : null, false);
            in.swiggy.android.analytics.attribution.b bVar2 = this.f77455c;
            if (bVar2 != null) {
                aVar.k(bVar2);
            }
            new a0(this).onClick();
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.rig.compose.kit.l0.f77746a)) {
            s();
            return;
        }
        boolean zEquals2 = bVar.equals(r0.f77787a);
        kotlinx.coroutines.flow.q0 q0Var = this.H;
        if (zEquals2) {
            Object value = q0Var.getValue();
            value.getClass();
            if (((c1) value).f77663g.f77822a.size() <= 1 || this.A) {
                return;
            }
            this.A = true;
            h();
            return;
        }
        boolean zEquals3 = bVar.equals(in.swiggy.android.widget.rig.compose.kit.j0.f77731a);
        String str4 = this.q;
        if (zEquals3) {
            if (this.z.f77467a) {
                return;
            }
            Object value2 = q0Var.getValue();
            value2.getClass();
            if (((c1) value2).f77664h.f77734a) {
                boolean z = this.z.f77468c;
                boolean z2 = !z;
                io.reactivex.disposables.b bVar3 = this.G;
                if (bVar3 != null) {
                    bVar3.dispose();
                }
                this.G = null;
                this.z = c0.a(this.z, false, z2, z2, null, null, 1);
                h();
                if (z) {
                    y("click-close-explicit-half-card");
                    return;
                }
                y("click-explicit-icon");
                z(this, "impression-explicit-half-card");
                aVar.a(aVar.t(str4, "impression-explicit-half-card", restaurant.mId, (analyticsData == null || (position3 = analyticsData.getPosition()) == null) ? 0 : position3.intValue()));
                Object value3 = q0Var.getValue();
                value3.getClass();
                List list = ((c1) value3).f77664h.f77741i;
                ArrayList<RigRestaurantCardExplicitSignalAction> arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((in.swiggy.android.widget.rig.compose.kit.i0) it.next()).f77715a);
                }
                for (RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction : arrayList) {
                    String str5 = restaurant.mId;
                    int iIntValue = (analyticsData == null || (position2 = analyticsData.getPosition()) == null) ? 0 : position2.intValue();
                    String strI = i(rigRestaurantCardExplicitSignalAction);
                    in.swiggy.android.analytics.interfaces.a aVar3 = this.f77461i;
                    aVar3.a(aVar3.f(iIntValue, this.q, "impression-explicit-half-card-item", str5, strI));
                }
                return;
            }
            return;
        }
        if (!(bVar instanceof in.swiggy.android.widget.rig.compose.kit.h0)) {
            if (!bVar.equals(a1.f77637a)) {
                if (bVar instanceof in.swiggy.android.widget.rig.compose.kit.y) {
                    v(((in.swiggy.android.widget.rig.compose.kit.y) bVar).f77847a);
                    return;
                }
                return;
            } else {
                c0 c0Var = this.z;
                if (c0Var.f77469d == null) {
                    return;
                }
                this.z = c0.a(c0Var, false, false, false, null, null, 7);
                h();
                return;
            }
        }
        RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction2 = ((in.swiggy.android.widget.rig.compose.kit.h0) bVar).f77706a;
        if (this.z.f77467a) {
            return;
        }
        g();
        int i3 = z.f77594a[rigRestaurantCardExplicitSignalAction2.ordinal()];
        if (i3 == 1 || i3 == 2) {
            s();
            x(rigRestaurantCardExplicitSignalAction2);
            return;
        }
        if (i3 != 3 && i3 != 4) {
            if (i3 != 5) {
                androidx.work.impl.model.p.j();
                return;
            }
            RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction3 = RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS;
            x(rigRestaurantCardExplicitSignalAction3);
            in.swiggy.android.apputils.models.b bVarB = this.f77459g.b();
            if (bVarB == null || (collectionId = bVarB.getCollectionId()) == null) {
                collectionId = "75256";
            }
            aVar.k(new in.swiggy.android.analytics.attribution.b(this.q, "collection", collectionId, "image_card", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf((analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue()), null, "organic", "SMLT", restaurant.mId, null, null, null, null, null, null, null, 16267), 32));
            t(rigRestaurantCardExplicitSignalAction3, null, false);
            return;
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.f) this.f77458f).T()) {
            in.swiggy.android.listingkit.interfaces.k.v(this.f77462j, "login", null, null, 6);
            return;
        }
        x(rigRestaurantCardExplicitSignalAction2);
        RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction4 = RigRestaurantCardExplicitSignalAction.HIDE;
        z(this, rigRestaurantCardExplicitSignalAction2 == rigRestaurantCardExplicitSignalAction4 ? "impression-hide-comm" : "impression-unhide-comm");
        boolean z3 = rigRestaurantCardExplicitSignalAction2 == rigRestaurantCardExplicitSignalAction4;
        String str6 = restaurant.parentId;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = restaurant.mId;
        str7.getClass();
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        t(rigRestaurantCardExplicitSignalAction2, new in.swiggy.android.tejas.feature.menu.explicitsignals.d(str6, str7, z3, new in.swiggy.android.tejas.feature.menu.explicitsignals.a(requestId, restaurantEntity.getWidgetId(), str4)), true);
    }

    public final void g() {
        c0 c0Var = this.z;
        if (c0Var.f77468c) {
            this.z = c0.a(c0Var, false, false, false, null, null, 25);
            h();
            y("click-close-explicit-half-card");
        }
    }

    public final void h() {
        if (this.B) {
            return;
        }
        kotlinx.coroutines.flow.q0 q0Var = this.H;
        Object value = q0Var.getValue();
        value.getClass();
        long j2 = ((c1) value).f77667k;
        c1 c1VarO = o();
        String str = c1VarO.f77659c;
        in.swiggy.android.widget.rig.compose.kit.g0 g0Var = c1VarO.f77660d;
        in.swiggy.android.widget.rig.compose.kit.a0 a0Var = c1VarO.f77661e;
        in.swiggy.android.widget.rig.compose.kit.m0 m0Var = c1VarO.f77662f;
        u0 u0Var = c1VarO.f77663g;
        in.swiggy.android.widget.rig.compose.kit.k0 k0Var = c1VarO.f77664h;
        String str2 = c1VarO.f77665i;
        String str3 = c1VarO.f77666j;
        Function1 function1 = c1VarO.f77668l;
        str.getClass();
        g0Var.getClass();
        a0Var.getClass();
        m0Var.getClass();
        u0Var.getClass();
        k0Var.getClass();
        str2.getClass();
        str3.getClass();
        function1.getClass();
        c1 c1Var = new c1(str, g0Var, a0Var, m0Var, u0Var, k0Var, str2, str3, j2 + 1, function1);
        q0Var.getClass();
        q0Var.l(null, c1Var);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.B || this.C) {
            return;
        }
        final int i2 = 1;
        this.C = true;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f77459g;
        io.reactivex.subjects.b bVar = iVar.f77250j;
        io.reactivex.android.schedulers.e eVar = this.n;
        io.reactivex.j jVarObserveOn = bVar.observeOn(eVar);
        final RigRestaurantCardComposeViewModel$init$1 rigRestaurantCardComposeViewModel$init$1 = new RigRestaurantCardComposeViewModel$init$1(1, this, b0.class, "onLoggedInStatusChanged", "onLoggedInStatusChanged(Z)V", 0);
        final int i3 = 0;
        io.reactivex.disposables.b bVarSubscribe = jVarObserveOn.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.rig.compose.factory.x
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                Function1 function1 = rigRestaurantCardComposeViewModel$init$1;
                switch (i4) {
                    case 0:
                        ((RigRestaurantCardComposeViewModel$init$1) function1).invoke(obj);
                        break;
                    default:
                        ((RigRestaurantCardComposeViewModel$init$3) function1).invoke(obj);
                        break;
                }
            }
        }, new in.swiggy.android.widget.dish.compose.factory.d(19, new in.swiggy.android.widget.rig.compose.p0(5)));
        io.reactivex.disposables.a aVar = this.v;
        aVar.b(bVarSubscribe);
        io.reactivex.j jVarObserveOn2 = iVar.f77246f.observeOn(eVar);
        final RigRestaurantCardComposeViewModel$init$3 rigRestaurantCardComposeViewModel$init$3 = new RigRestaurantCardComposeViewModel$init$3(1, this, b0.class, "onFavoriteResponse", "onFavoriteResponse(Lin/swiggy/android/tejas/Response;)V", 0);
        aVar.b(jVarObserveOn2.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.rig.compose.factory.x
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i2;
                Function1 function1 = rigRestaurantCardComposeViewModel$init$3;
                switch (i4) {
                    case 0:
                        ((RigRestaurantCardComposeViewModel$init$1) function1).invoke(obj);
                        break;
                    default:
                        ((RigRestaurantCardComposeViewModel$init$3) function1).invoke(obj);
                        break;
                }
            }
        }, new in.swiggy.android.widget.dish.compose.factory.d(20, new in.swiggy.android.widget.rig.compose.p0(6))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.B || !((Boolean) this.o.invoke()).booleanValue()) {
            return;
        }
        if (!this.p.isPromoted && in.swiggy.android.network.interceptors.v.t(this.f77460h, "vertical_listing_per_load_impression", "true") && this.D) {
            return;
        }
        AnalyticsData analyticsData = this.b;
        w(analyticsData, analyticsData != null ? analyticsData.getImpressionObjectName() : null, true);
        this.D = true;
        A();
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02af  */
    /* JADX WARN: Code duplicated, block: B:139:0x02de  */
    /* JADX WARN: Code duplicated, block: B:152:0x030f  */
    /* JADX WARN: Code duplicated, block: B:187:0x039c  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:269:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:272:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:274:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:324:0x0593  */
    /* JADX WARN: Code duplicated, block: B:325:0x0598  */
    /* JADX WARN: Code duplicated, block: B:328:0x059d  */
    /* JADX WARN: Code duplicated, block: B:329:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:333:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:335:0x05af  */
    /* JADX WARN: Code duplicated, block: B:336:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:338:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:341:0x05be  */
    /* JADX WARN: Code duplicated, block: B:349:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:354:0x05db  */
    /* JADX WARN: Code duplicated, block: B:357:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:359:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:362:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:363:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:366:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:369:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:371:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:372:0x0606  */
    /* JADX WARN: Code duplicated, block: B:375:0x060c  */
    /* JADX WARN: Code duplicated, block: B:382:0x061e  */
    /* JADX WARN: Code duplicated, block: B:383:0x0621  */
    /* JADX WARN: Code duplicated, block: B:389:0x062f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x0631  */
    /* JADX WARN: Code duplicated, block: B:391:0x0634  */
    /* JADX WARN: Code duplicated, block: B:393:0x0639  */
    /* JADX WARN: Code duplicated, block: B:395:0x063e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:396:0x0640  */
    /* JADX WARN: Code duplicated, block: B:397:0x0643 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:398:0x0645  */
    /* JADX WARN: Code duplicated, block: B:399:0x0648  */
    /* JADX WARN: Code duplicated, block: B:405:0x0656  */
    /* JADX WARN: Code duplicated, block: B:407:0x065b  */
    /* JADX WARN: Code duplicated, block: B:409:0x0665 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:410:0x0667  */
    /* JADX WARN: Code duplicated, block: B:411:0x066f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:412:0x0671  */
    /* JADX WARN: Code duplicated, block: B:413:0x0679  */
    /* JADX WARN: Code duplicated, block: B:421:0x0690  */
    /* JADX WARN: Code duplicated, block: B:422:0x0695  */
    /* JADX WARN: Code duplicated, block: B:424:0x0699 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:427:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    /* JADX WARN: Code duplicated, block: B:500:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:534:0x086c  */
    /* JADX WARN: Code duplicated, block: B:550:0x0890  */
    /* JADX WARN: Code duplicated, block: B:561:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:665:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:671:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:674:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:675:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:678:0x0a92  */
    /* JADX WARN: Code duplicated, block: B:679:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:682:0x0a9b  */
    /* JADX WARN: Code duplicated, block: B:683:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:686:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:688:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:690:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:691:0x0ace A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:692:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:693:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:695:0x0ae6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:696:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:699:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:703:0x0aff  */
    /* JADX WARN: Code duplicated, block: B:707:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:711:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:713:0x0b40 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:714:0x0b42  */
    /* JADX WARN: Code duplicated, block: B:716:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:718:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:720:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:723:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:724:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:725:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:726:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:731:0x0bed  */
    /* JADX WARN: Code duplicated, block: B:734:0x0bf4  */
    /* JADX WARN: Code duplicated, block: B:736:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:737:0x0bfb  */
    /* JADX WARN: Code duplicated, block: B:740:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:742:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:743:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:745:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:746:0x0c16  */
    /* JADX WARN: Code duplicated, block: B:750:0x0c1d  */
    /* JADX WARN: Code duplicated, block: B:758:0x07e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:760:0x0b5f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final c1 o() {
        IFeatureFlags iFeatureFlags;
        RIGEntity rIGEntity;
        String str;
        float f2;
        ?? arrayList;
        List listC;
        Restaurant restaurant;
        f0 f0Var;
        String str2;
        List list;
        List listA;
        String strD;
        in.swiggy.android.widget.rig.compose.kit.d0 d0Var;
        String string;
        RatingAssetBracket ratingAssetBracket;
        in.swiggy.android.widget.rig.compose.kit.e0 e0Var;
        TextBadge textBadge;
        z0 z0Var;
        y0 y0Var;
        String footerText;
        String iconId;
        x0 x0Var;
        String strJ;
        in.swiggy.android.widget.rig.compose.kit.c0 c0Var;
        w0 w0Var;
        TextMessage message;
        TextMessage subTitle;
        TextMessage title;
        int i2;
        String string2;
        boolean z;
        boolean z2;
        String string3;
        String str3;
        String string4;
        String str4;
        String str5;
        b1 b1Var;
        boolean z3;
        ListBuilder listBuilderB;
        Collection collectionA;
        boolean z4;
        boolean z5;
        ArrayList<RigRestaurantCardExplicitSignalAction> arrayListG0;
        ArrayList arrayList2;
        List list2;
        int i3;
        Pair pair;
        String str6;
        String str7;
        String strConcat;
        String str8;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title2;
        ArrayList arrayList3;
        f0 f0Var2;
        in.swiggy.android.widget.rig.compose.kit.n0 n0Var;
        ArrayList arrayList4;
        String str9;
        String str10;
        String upperCase;
        DiscountCalloutInfo discountCalloutInfo;
        DiscountCalloutInfo discountCalloutInfo2;
        SwiggyOneInfo swiggyOneInfo;
        Integer badgeType;
        SwiggyOneInfo swiggyOneInfo2;
        String freeDelMessage;
        SwiggyOneInfo swiggyOneInfo3;
        String exclusiveOfferMessage;
        boolean z6;
        boolean z7;
        boolean z8;
        Integer num;
        RestaurantSla restaurantSla;
        IconType iconType;
        boolean z9;
        String strO;
        String strK;
        RigRestaurantCardDeliveryStyle rigRestaurantCardDeliveryStyle;
        TextColor textColor;
        in.swiggy.android.widget.rig.compose.kit.p0 p0Var;
        in.swiggy.android.widget.rig.compose.kit.p0 p0Var2;
        RigRestaurantCardSlaIcon rigRestaurantCardSlaIcon;
        TextColor textColor2;
        List list3;
        s0 s0Var;
        RigRestaurantCardOfferLocalIcon rigRestaurantCardOfferLocalIcon;
        s0 s0Var2;
        s0 s0Var3;
        s0 s0Var4;
        s0 s0Var5;
        String message2;
        String strJ2;
        List discountInfosList;
        Object next;
        DiscountCalloutInfo discountCalloutInfo3;
        s0 s0Var6;
        String exclusiveOfferMessage2;
        String strJ3;
        String strJ4;
        in.swiggy.android.widget.rig.compose.kit.e eVarA;
        f0 f0Var3 = this.f77457e;
        in.swiggy.android.mvvm.services.k kVar = f0Var3.f77491a;
        int i4 = this.w;
        float f3 = this.x;
        d0 d0Var2 = this.y;
        boolean z10 = this.A;
        in.swiggy.android.apputils.models.a aVarA = this.f77459g.a();
        boolean z11 = (aVarA != null ? aVarA.getHiddenCard() : null) != null;
        c0 c0Var2 = this.z;
        RigRestaurantCardComposeViewModel$map$1 rigRestaurantCardComposeViewModel$map$1 = new RigRestaurantCardComposeViewModel$map$1(1, this, b0.class, "onNestedImpression", "onNestedImpression(Lin/swiggy/android/widget/rig/compose/kit/RigImpressionAction;)V", 0);
        IFeatureFlags iFeatureFlags2 = f0Var3.f77493d;
        d0Var2.getClass();
        c0Var2.getClass();
        RIGEntity rIGEntity2 = this.f77454a;
        Restaurant restaurant2 = rIGEntity2.getData().getRestaurant();
        boolean isDisabled = restaurant2.disabledInfo.getIsDisabled();
        boolean zQ = restaurant2.q();
        boolean z12 = !zQ;
        String str11 = this.q;
        boolean z13 = (isDisabled || !z11 || Intrinsics.e(str11, "explore") || Intrinsics.e(str11, "collection-hidden") || restaurant2.restaurantDisplayType == RestaurantDisplayType.WithoutPslaAndRating) ? false : true;
        Restaurant restaurant3 = rIGEntity2.getData().getRestaurant();
        Object obj = "collection-hidden";
        if (isDisabled) {
            iFeatureFlags = iFeatureFlags2;
            String string5 = f0Var3.b.getString("disabled_image_id_vertical_listing", "mnd/rx/disable_rx.svg");
            if (string5 == null) {
                string5 = "";
            }
            rIGEntity = rIGEntity2;
            str = str11;
            f2 = f3;
            listC = kotlin.collections.z.c(f0Var3.b(defpackage.w.k("disabled-", restaurant3.mId), string5, null, true));
        } else {
            iFeatureFlags = iFeatureFlags2;
            List menuItems = rIGEntity2.getData().getMenuItems();
            ArrayList arrayList5 = new ArrayList();
            Iterator it = menuItems.iterator();
            while (it.hasNext()) {
                Object next2 = it.next();
                Iterator it2 = it;
                String str12 = ((ListingMenuItem) next2).getMenuItem().mImagePath;
                if (str12 != null && str12.length() != 0) {
                    arrayList5.add(next2);
                }
                it = it2;
            }
            rIGEntity = rIGEntity2;
            ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(arrayList5, 10));
            Iterator it3 = arrayList5.iterator();
            int i5 = 0;
            while (it3.hasNext()) {
                Object next3 = it3.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                MenuItem menuItem = ((ListingMenuItem) next3).getMenuItem();
                Iterator it4 = it3;
                String strI = menuItem.mId;
                if (strI == null) {
                    strI = androidx.camera.camera2.internal.l.i(i5, "dish-");
                } else {
                    if (StringsKt.T(strI)) {
                        strI = null;
                    }
                    if (strI == null) {
                        strI = androidx.camera.camera2.internal.l.i(i5, "dish-");
                    }
                }
                String str13 = menuItem.mImagePath;
                if (str13 == null) {
                    str13 = "";
                }
                String str14 = str11;
                String str15 = menuItem.mName;
                float f4 = f3;
                arrayList6.add(f0Var3.b(strI, str13, new in.swiggy.android.widget.rig.compose.kit.o0(str15 == null ? "" : str15, str15), z12));
                i5 = i6;
                it3 = it4;
                str11 = str14;
                f3 = f4;
            }
            str = str11;
            f2 = f3;
            boolean zIsEmpty = arrayList6.isEmpty();
            listC = arrayList6;
            if (zIsEmpty) {
                List<MediaItem> list4 = restaurant3.mediaItems;
                if (list4 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list4) {
                        if (obj2 instanceof MediaItem.ImageMediaItem) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = EmptyList.f87280a;
                }
                ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q((Iterable) arrayList, 10));
                int i7 = 0;
                for (Iterator it5 = r1.iterator(); it5.hasNext(); it5 = it5) {
                    Object next4 = it5.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    MediaItem.ImageMediaItem imageMediaItem = (MediaItem.ImageMediaItem) next4;
                    arrayList7.add(f0Var3.b(androidx.activity.a.i(i7, "restaurant-media-", "-", imageMediaItem.getAssetId()), imageMediaItem.getAssetId(), null, z12));
                    i7 = i8;
                }
                boolean zIsEmpty2 = arrayList7.isEmpty();
                List listC2 = arrayList7;
                if (zIsEmpty2) {
                    String strK2 = defpackage.w.k("restaurant-image-", restaurant3.mId);
                    String str16 = restaurant3.mImagePath;
                    if (str16 == null) {
                        str16 = "";
                    }
                    listC2 = kotlin.collections.z.c(f0Var3.b(strK2, str16, null, z12));
                }
                listC = listC2;
            }
        }
        List list5 = listC;
        int size = list5.size() - 1;
        if (size < 0) {
            size = 0;
        }
        int iD = kotlin.ranges.r.d(i4, 0, size);
        if (isDisabled || !zQ) {
            restaurant = restaurant2;
            z12 = z12;
            f0Var = f0Var3;
            iD = iD;
            z10 = z10;
            z13 = z13;
            obj = obj;
            iFeatureFlags = iFeatureFlags;
            str2 = "-";
            list = list5;
            str = str;
            listA = EmptyList.f87280a;
        } else {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3D = f0.d(restaurant2);
            if (aggregatedDiscountInfoV3D != null) {
                String strR = in.swiggy.android.dish.dishviewmodels.h0.R(restaurant2, aggregatedDiscountInfoV3D);
                if (StringsKt.T(strR)) {
                    strR = null;
                }
                if (strR == null || (strJ4 = in.swiggy.android.dodineoutwidgets.di.a.j(strR)) == null) {
                    restaurant = restaurant2;
                    z12 = z12;
                    f0Var = f0Var3;
                    iD = iD;
                    z10 = z10;
                    obj = obj;
                    iFeatureFlags = iFeatureFlags;
                    str2 = "-";
                    list3 = list5;
                    str = str;
                    s0Var = null;
                } else {
                    String logoImageId = aggregatedDiscountInfoV3D.getLogoImageId();
                    if (logoImageId == null || StringsKt.T(logoImageId)) {
                        logoImageId = null;
                    }
                    String header = aggregatedDiscountInfoV3D.getHeader();
                    if (header == null) {
                        header = "";
                    }
                    String subHeader = aggregatedDiscountInfoV3D.getSubHeader();
                    if (subHeader == null) {
                        subHeader = "";
                    }
                    String strN = defpackage.w.n("standard-", header, "-", subHeader);
                    RigRestaurantCardOfferType rigRestaurantCardOfferType = RigRestaurantCardOfferType.STANDARD;
                    if (logoImageId != null) {
                        f0Var = f0Var3;
                        restaurant = restaurant2;
                        str2 = "-";
                        eVarA = f0.a(f0Var, logoImageId, strJ4, false, Integer.valueOf(in.swiggy.android.dish.dishviewmodels.h0.Q(restaurant2)), null, false, 116);
                    } else {
                        restaurant = restaurant2;
                        f0Var = f0Var3;
                        str2 = "-";
                        eVarA = null;
                    }
                    s0Var = new s0(strN, strJ4, rigRestaurantCardOfferType, eVarA, logoImageId == null ? StringsKt.T(com.bumptech.glide.f.u(restaurant)) ? RigRestaurantCardOfferLocalIcon.STANDARD : RigRestaurantCardOfferLocalIcon.FLASH_DEAL : null, strJ4);
                    list3 = list5;
                }
            } else {
                restaurant = restaurant2;
                z12 = z12;
                f0Var = f0Var3;
                iD = iD;
                z10 = z10;
                obj = obj;
                iFeatureFlags = iFeatureFlags;
                str2 = "-";
                list3 = list5;
                str = str;
                s0Var = null;
            }
            SwiggyOneInfo swiggyOneInfo4 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo4 != null) {
                Integer badgeType2 = swiggyOneInfo4.getBadgeType();
                int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType2 != null && badgeType2.intValue() == badgeType3) {
                    rigRestaurantCardOfferLocalIcon = RigRestaurantCardOfferLocalIcon.ONE_BLACK;
                } else {
                    rigRestaurantCardOfferLocalIcon = RigRestaurantCardOfferLocalIcon.ONE;
                }
            } else {
                rigRestaurantCardOfferLocalIcon = RigRestaurantCardOfferLocalIcon.ONE;
            }
            RigRestaurantCardOfferLocalIcon rigRestaurantCardOfferLocalIcon2 = rigRestaurantCardOfferLocalIcon;
            SwiggyOneInfo swiggyOneInfo5 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo5 == null || (exclusiveOfferMessage2 = swiggyOneInfo5.getExclusiveOfferMessage()) == null) {
                s0Var2 = null;
            } else {
                if (StringsKt.T(exclusiveOfferMessage2)) {
                    exclusiveOfferMessage2 = null;
                }
                if (exclusiveOfferMessage2 == null || (strJ3 = in.swiggy.android.dodineoutwidgets.di.a.j(exclusiveOfferMessage2)) == null) {
                    s0Var2 = null;
                } else {
                    s0Var2 = new s0("loyalty-".concat(strJ3), strJ3, RigRestaurantCardOfferType.LOYALTY, null, rigRestaurantCardOfferLocalIcon2, strJ3);
                }
            }
            AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
            if (aggregatedDiscountInfoV4 == null || (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
                iFeatureFlags = iFeatureFlags;
                z13 = z13;
                s0Var = s0Var;
                s0Var2 = s0Var2;
                s0Var3 = null;
            } else {
                Iterator it6 = discountInfosList.iterator();
                do {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (((AggregatedDiscountInfoV3) next).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
                if (aggregatedDiscountInfoV3 == null) {
                    iFeatureFlags = iFeatureFlags;
                    z13 = z13;
                    s0Var = s0Var;
                    s0Var2 = s0Var2;
                    s0Var3 = null;
                } else {
                    if (!in.swiggy.android.apputils.g0.d(iFeatureFlags)) {
                        aggregatedDiscountInfoV3 = null;
                    }
                    if (aggregatedDiscountInfoV3 == null || (discountCalloutInfo3 = aggregatedDiscountInfoV3.getDiscountCalloutInfo()) == null) {
                        iFeatureFlags = iFeatureFlags;
                        z13 = z13;
                        s0Var = s0Var;
                        s0Var2 = s0Var2;
                        s0Var3 = null;
                    } else {
                        String message3 = discountCalloutInfo3.getMessage();
                        if (message3 == null) {
                            s0Var6 = null;
                        } else {
                            if (StringsKt.T(message3)) {
                                message3 = null;
                            }
                            if (message3 != null) {
                                String strK3 = com.google.android.play.core.appupdate.b.K(message3);
                                String strConcat2 = "cashback-".concat(strK3);
                                RigRestaurantCardOfferType rigRestaurantCardOfferType2 = RigRestaurantCardOfferType.CASHBACK;
                                FreeDeliveryLogo logoCtx = discountCalloutInfo3.getLogoCtx();
                                String logo = logoCtx != null ? logoCtx.getLogo() : null;
                                if (logo == null) {
                                    logo = "";
                                }
                                s0Var6 = new s0(strConcat2, strK3, rigRestaurantCardOfferType2, f0.a(f0Var, logo, strK3, false, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new), null, false, 116), null, strK3);
                            } else {
                                s0Var6 = null;
                            }
                        }
                        s0Var3 = s0Var6;
                    }
                }
            }
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3C = f0.c(restaurant);
            if (aggregatedDiscountInfoV3C != null) {
                DiscountCalloutInfo discountCalloutInfo4 = aggregatedDiscountInfoV3C.getDiscountCalloutInfo();
                if (discountCalloutInfo4 == null || (message2 = discountCalloutInfo4.getMessage()) == null) {
                    s0Var5 = null;
                } else {
                    if (StringsKt.T(message2)) {
                        message2 = null;
                    }
                    if (message2 == null || (strJ2 = in.swiggy.android.dodineoutwidgets.di.a.j(message2)) == null) {
                        s0Var5 = null;
                    } else {
                        s0Var5 = new s0("pocket-hero-".concat(strJ2), strJ2, RigRestaurantCardOfferType.POCKET_HERO, null, RigRestaurantCardOfferLocalIcon.POCKET_HERO, strJ2);
                    }
                }
                s0Var4 = s0Var5;
            } else {
                s0Var4 = null;
            }
            ListBuilder listBuilderB2 = kotlin.collections.z.b();
            if (s0Var3 == null) {
                if (s0Var != null) {
                    listBuilderB2.add(s0Var);
                }
                if (s0Var2 != null) {
                    listBuilderB2.add(s0Var2);
                }
                if (s0Var4 != null) {
                    listBuilderB2.add(s0Var4);
                }
            } else if (s0Var2 == null || s0Var == null) {
                if (s0Var2 != null) {
                    listBuilderB2.add(s0Var2);
                }
                if (s0Var != null) {
                    listBuilderB2.add(s0Var);
                }
                listBuilderB2.add(s0Var3);
            } else {
                listBuilderB2.add(s0Var2);
                listBuilderB2.add(s0Var3);
                listBuilderB2.add(s0Var);
            }
            listA = kotlin.collections.z.a(listBuilderB2);
            list = list3;
        }
        List list6 = listA;
        boolean z14 = z13 && !Intrinsics.e(str, obj);
        String str17 = restaurant.mName;
        if (str17 == null) {
            str17 = "";
        }
        boolean z15 = str17.length() > 0;
        boolean z16 = d0Var2.f77476a;
        if (z16 && z15) {
            strD = kVar.d(b.rig_restaurant_card_remove_favourite_with_restaurant, str17);
        } else if (z16) {
            strD = kVar.getString(b.rig_restaurant_card_remove_favourite);
        } else {
            boolean z17 = d0Var2.f77477c;
            if (z17 && z15) {
                strD = kVar.d(b.rig_restaurant_card_removed_favourite_with_restaurant, str17);
            } else if (z17) {
                strD = kVar.getString(b.rig_restaurant_card_removed_favourite);
            } else {
                strD = z15 ? kVar.d(b.rig_restaurant_card_favourite_with_restaurant, str17) : kVar.getString(b.rig_restaurant_card_favourite);
            }
        }
        in.swiggy.android.widget.rig.compose.kit.m0 m0Var = new in.swiggy.android.widget.rig.compose.kit.m0(strD, z16 ? z15 ? kVar.d(b.rig_restaurant_card_remove_favourite_action, str17) : kVar.getString(b.rig_restaurant_card_remove_favourite_action_fallback) : z15 ? kVar.d(b.rig_restaurant_card_add_favourite_action, str17) : kVar.getString(b.rig_restaurant_card_add_favourite_action_fallback), z14, d0Var2.f77476a, d0Var2.b);
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = rIGEntity.getWidgetId();
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id == null) {
                id = defpackage.w.k("rig_big_card_", rIGEntity.getData().getRestaurant().mId);
            }
        } else {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id == null) {
                id = rIGEntity.getWidgetId();
                if (StringsKt.T(id)) {
                    id = null;
                }
                if (id == null) {
                    id = defpackage.w.k("rig_big_card_", rIGEntity.getData().getRestaurant().mId);
                }
            }
        }
        String str18 = id;
        String str19 = restaurant.mName;
        String str20 = str19 == null ? "" : str19;
        if (isDisabled || !zQ) {
            d0Var = null;
        } else {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3D2 = f0.d(restaurant);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3C2 = f0.c(restaurant);
            String strH = in.swiggy.android.dish.dishviewmodels.h0.H(restaurant);
            boolean zD = in.swiggy.android.apputils.g0.d(iFeatureFlags);
            SwiggyOneInfo swiggyOneInfo6 = restaurant.swiggyOneInfo;
            String freeDelMessage2 = swiggyOneInfo6 != null ? swiggyOneInfo6.getFreeDelMessage() : null;
            if (freeDelMessage2 == null || StringsKt.T(freeDelMessage2)) {
                String message4 = (aggregatedDiscountInfoV3D2 == null || (discountCalloutInfo2 = aggregatedDiscountInfoV3D2.getDiscountCalloutInfo()) == null) ? null : discountCalloutInfo2.getMessage();
                if (message4 == null || StringsKt.T(message4)) {
                    if (strH == null || StringsKt.T(strH) || !zD) {
                        str10 = null;
                    } else {
                        upperCase = strH.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    }
                    swiggyOneInfo = restaurant.swiggyOneInfo;
                    if (swiggyOneInfo != null) {
                        badgeType = swiggyOneInfo.getBadgeType();
                    } else {
                        badgeType = null;
                    }
                    swiggyOneInfo2 = restaurant.swiggyOneInfo;
                    if (swiggyOneInfo2 != null) {
                        freeDelMessage = swiggyOneInfo2.getFreeDelMessage();
                    } else {
                        freeDelMessage = null;
                    }
                    if (freeDelMessage != null || StringsKt.T(freeDelMessage)) {
                        swiggyOneInfo3 = restaurant.swiggyOneInfo;
                        if (swiggyOneInfo3 != null) {
                            exclusiveOfferMessage = swiggyOneInfo3.getExclusiveOfferMessage();
                        } else {
                            exclusiveOfferMessage = null;
                        }
                        if (exclusiveOfferMessage != null || StringsKt.T(exclusiveOfferMessage)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                    } else {
                        z6 = true;
                    }
                    int badgeType4 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                    if (badgeType == null && badgeType.intValue() == badgeType4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z6 || !z7) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    num = badgeType;
                    restaurantSla = restaurant.sla;
                    if (restaurantSla != null) {
                        iconType = restaurantSla.iconType;
                    } else {
                        iconType = null;
                    }
                    if (iconType == IconType.ICON_TYPE_EXPRESS) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    strO = restaurant.o();
                    if (strO == null) {
                        strK = null;
                    } else {
                        if (StringsKt.T(strO)) {
                            strO = null;
                        }
                        if (strO != null) {
                            strK = com.swiggy.assure.v1.x0.k(strO);
                        } else {
                            strK = null;
                        }
                    }
                    if (strK == null || str10 != null) {
                        if (!z8 || z6) {
                            rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.ONE;
                        } else if (aggregatedDiscountInfoV3C2 != null) {
                            rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.POCKET_HERO;
                        } else if (strH == null && !StringsKt.T(strH) && zD) {
                            rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.DYNAMIC_FREE_DELIVERY;
                        } else if (str10 != null) {
                            rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.SPECIAL_OFFER;
                        } else {
                            rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.DEFAULT;
                        }
                        RigRestaurantCardDeliveryStyle rigRestaurantCardDeliveryStyle2 = rigRestaurantCardDeliveryStyle;
                        if (z7) {
                            textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                        } else if (num != null) {
                            textColor = TextColor.SPECIAL_PRIMARY;
                        } else if (aggregatedDiscountInfoV3C2 != null) {
                            textColor = TextColor.COLOR_PRIMARY;
                        } else if (strH == null && !StringsKt.T(strH) && zD) {
                            textColor = TextColor.COLOR_PRIMARY;
                        } else {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        }
                        TextColor textColor3 = textColor;
                        if (z8) {
                            p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.ONE_BLACK);
                        } else if (z6) {
                            p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.ONE);
                        } else if (aggregatedDiscountInfoV3C2 != null) {
                            p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.POCKET_HERO);
                        } else {
                            if (strH == null && !StringsKt.T(strH) && zD) {
                                p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.DYNAMIC_FREE_DELIVERY);
                            } else {
                                p0Var = null;
                            }
                            if (z9) {
                                rigRestaurantCardSlaIcon = RigRestaurantCardSlaIcon.EXPRESS;
                            } else {
                                rigRestaurantCardSlaIcon = null;
                            }
                            if (z9 || !z8) {
                                textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                            } else {
                                textColor2 = TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                            d0Var = new in.swiggy.android.widget.rig.compose.kit.d0(strK, strK, textColor2, rigRestaurantCardSlaIcon, str10, str10, textColor3, p0Var, rigRestaurantCardDeliveryStyle2);
                        }
                        p0Var = p0Var2;
                        if (z9) {
                            rigRestaurantCardSlaIcon = RigRestaurantCardSlaIcon.EXPRESS;
                        } else {
                            rigRestaurantCardSlaIcon = null;
                        }
                        if (z9) {
                            textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        } else {
                            textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        }
                        d0Var = new in.swiggy.android.widget.rig.compose.kit.d0(strK, strK, textColor2, rigRestaurantCardSlaIcon, str10, str10, textColor3, p0Var, rigRestaurantCardDeliveryStyle2);
                    } else {
                        d0Var = null;
                    }
                } else {
                    String message5 = (aggregatedDiscountInfoV3D2 == null || (discountCalloutInfo = aggregatedDiscountInfoV3D2.getDiscountCalloutInfo()) == null) ? null : discountCalloutInfo.getMessage();
                    if (message5 == null) {
                        message5 = "";
                    }
                    upperCase = message5.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
            } else {
                SwiggyOneInfo swiggyOneInfo7 = restaurant.swiggyOneInfo;
                String freeDelMessage3 = swiggyOneInfo7 != null ? swiggyOneInfo7.getFreeDelMessage() : null;
                if (freeDelMessage3 == null) {
                    freeDelMessage3 = "";
                }
                upperCase = freeDelMessage3.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            }
            str10 = upperCase;
            swiggyOneInfo = restaurant.swiggyOneInfo;
            if (swiggyOneInfo != null) {
                badgeType = swiggyOneInfo.getBadgeType();
            } else {
                badgeType = null;
            }
            swiggyOneInfo2 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo2 != null) {
                freeDelMessage = swiggyOneInfo2.getFreeDelMessage();
            } else {
                freeDelMessage = null;
            }
            if (freeDelMessage != null) {
                swiggyOneInfo3 = restaurant.swiggyOneInfo;
                if (swiggyOneInfo3 != null) {
                    exclusiveOfferMessage = swiggyOneInfo3.getExclusiveOfferMessage();
                } else {
                    exclusiveOfferMessage = null;
                }
                if (exclusiveOfferMessage != null) {
                }
                z6 = false;
            } else {
                swiggyOneInfo3 = restaurant.swiggyOneInfo;
                if (swiggyOneInfo3 != null) {
                    exclusiveOfferMessage = swiggyOneInfo3.getExclusiveOfferMessage();
                } else {
                    exclusiveOfferMessage = null;
                }
                if (exclusiveOfferMessage != null) {
                }
                z6 = false;
            }
            int badgeType5 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType == null) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (z6) {
                z8 = false;
            } else {
                z8 = false;
            }
            num = badgeType;
            restaurantSla = restaurant.sla;
            if (restaurantSla != null) {
                iconType = restaurantSla.iconType;
            } else {
                iconType = null;
            }
            if (iconType == IconType.ICON_TYPE_EXPRESS) {
                z9 = true;
            } else {
                z9 = false;
            }
            strO = restaurant.o();
            if (strO == null) {
                strK = null;
            } else {
                if (StringsKt.T(strO)) {
                    strO = null;
                }
                if (strO != null) {
                    strK = com.swiggy.assure.v1.x0.k(strO);
                } else {
                    strK = null;
                }
            }
            if (strK == null) {
            }
            if (!z8) {
                rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.ONE;
            } else if (aggregatedDiscountInfoV3C2 != null) {
                rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.POCKET_HERO;
            } else if (strH == null) {
                if (str10 != null) {
                    rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.SPECIAL_OFFER;
                } else {
                    rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.DEFAULT;
                }
            } else if (str10 != null) {
                rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.SPECIAL_OFFER;
            } else {
                rigRestaurantCardDeliveryStyle = RigRestaurantCardDeliveryStyle.DEFAULT;
            }
            RigRestaurantCardDeliveryStyle rigRestaurantCardDeliveryStyle3 = rigRestaurantCardDeliveryStyle;
            if (z7) {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            } else if (num != null) {
                textColor = TextColor.SPECIAL_PRIMARY;
            } else if (aggregatedDiscountInfoV3C2 != null) {
                textColor = TextColor.COLOR_PRIMARY;
            } else if (strH == null) {
                textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            } else {
                textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            }
            TextColor textColor4 = textColor;
            if (z8) {
                p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.ONE_BLACK);
            } else if (z6) {
                p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.ONE);
            } else if (aggregatedDiscountInfoV3C2 != null) {
                p0Var2 = new in.swiggy.android.widget.rig.compose.kit.p0(RigRestaurantCardDeliveryIconType.POCKET_HERO);
            } else {
                if (strH == null) {
                }
                p0Var = null;
                if (z9) {
                    rigRestaurantCardSlaIcon = RigRestaurantCardSlaIcon.EXPRESS;
                } else {
                    rigRestaurantCardSlaIcon = null;
                }
                if (z9) {
                    textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                } else {
                    textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                d0Var = new in.swiggy.android.widget.rig.compose.kit.d0(strK, strK, textColor2, rigRestaurantCardSlaIcon, str10, str10, textColor4, p0Var, rigRestaurantCardDeliveryStyle3);
            }
            p0Var = p0Var2;
            if (z9) {
                rigRestaurantCardSlaIcon = RigRestaurantCardSlaIcon.EXPRESS;
            } else {
                rigRestaurantCardSlaIcon = null;
            }
            if (z9) {
                textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            } else {
                textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            }
            d0Var = new in.swiggy.android.widget.rig.compose.kit.d0(strK, strK, textColor2, rigRestaurantCardSlaIcon, str10, str10, textColor4, p0Var, rigRestaurantCardDeliveryStyle3);
        }
        in.swiggy.android.apputils.configurablerating.b bVar = f0Var.f77492c;
        if (isDisabled) {
            e0Var = null;
        } else {
            String strL = restaurant.l();
            if (strL == null || StringsKt.T(strL)) {
                string = "-- ";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(restaurant.l());
                String str21 = restaurant.mTotalRatingsString;
                if (str21 != null) {
                    if (StringsKt.T(str21)) {
                        str21 = null;
                    }
                    if (str21 != null) {
                        sb.append(SafeJsonPrimitive.NULL_CHAR);
                        sb.append(kVar.d(b.rig_restaurant_card_enclosing_brackets, str21));
                    }
                }
                string = sb.toString();
            }
            String strB = restaurant.b();
            if (strB == null) {
                strB = "";
            }
            String strH2 = restaurant.h();
            if (strH2 == null) {
                strH2 = "";
            }
            if (strB.length() == 0 && strH2.length() == 0) {
                strB = null;
            } else if (strB.length() == 0) {
                strB = strH2;
            } else if (strH2.length() != 0) {
                strB = defpackage.w.m(strB, ", ", strH2);
            }
            String strConcat3 = strB != null ? "• ".concat(strB) : null;
            String strD2 = strB == null ? string : kVar.d(b.rig_restaurant_card_dot_separated_strings, string, strB);
            RatingAssetBracket ratingAssetBracketA = restaurant.q() ? bVar.a(restaurant.l()) : RatingAssetBracket.GREY;
            if (restaurant.q()) {
                restaurant.l();
                ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
            } else {
                ratingAssetBracket = RatingAssetBracket.GREY;
            }
            e0Var = new in.swiggy.android.widget.rig.compose.kit.e0(string, strConcat3, strD2, new in.swiggy.android.widget.rig.compose.kit.l(ratingAssetBracketA, ratingAssetBracket, ConfigurableRatingType.FILLED, 12.0f));
        }
        List<ImageBadge> imageBadges = restaurant.restaurantBadges.getImageBadges();
        if (imageBadges == null) {
            imageBadges = EmptyList.f87280a;
        }
        ArrayList arrayList8 = new ArrayList();
        for (ImageBadge imageBadge : imageBadges) {
            String imageId = imageBadge.getImageId();
            if (imageId != null) {
                if (imageId.length() > 0) {
                    ArrayList arrayList9 = arrayList8;
                    str9 = imageId;
                    arrayList4 = arrayList9;
                } else {
                    arrayList4 = arrayList8;
                    str9 = null;
                }
                if (str9 != null) {
                    e0Var = e0Var;
                    arrayList3 = arrayList4;
                    f0Var2 = f0Var;
                    n0Var = new in.swiggy.android.widget.rig.compose.kit.n0(str9, f0.a(f0Var2, str9, imageBadge.getImageDesc(), false, null, null, false, 124), imageBadge.getImageDesc());
                } else {
                    arrayList3 = arrayList4;
                }
                if (n0Var != null) {
                    arrayList3.add(n0Var);
                }
                f0Var = f0Var2;
                arrayList8 = arrayList3;
                e0Var = e0Var;
                obj = obj;
            } else {
                arrayList3 = arrayList8;
            }
            f0Var2 = f0Var;
            n0Var = null;
            if (n0Var != null) {
                arrayList3.add(n0Var);
            }
            f0Var = f0Var2;
            arrayList8 = arrayList3;
            e0Var = e0Var;
            obj = obj;
        }
        Object obj3 = obj;
        in.swiggy.android.widget.rig.compose.kit.e0 e0Var2 = e0Var;
        f0 f0Var4 = f0Var;
        List listW0 = CollectionsKt.w0(arrayList8, 2);
        if (listW0.isEmpty()) {
            List textExtendedBadges = restaurant.restaurantBadges.getTextExtendedBadges();
            if (textExtendedBadges == null || (textBadge = (TextBadge) CollectionsKt.firstOrNull(textExtendedBadges)) == null) {
                listW0 = null;
            } else {
                String iconId2 = textBadge.getIconId();
                if (iconId2 == null) {
                    iconId2 = "";
                }
                String shortDesc = textBadge.getShortDesc();
                if (shortDesc == null) {
                    shortDesc = "";
                }
                if (iconId2.length() == 0 && shortDesc.length() == 0) {
                    z0Var = null;
                } else {
                    String strM = defpackage.w.m(iconId2, str2, shortDesc);
                    String str22 = iconId2.length() > 0 ? iconId2 : null;
                    z0Var = new z0(strM, shortDesc, str22 != null ? f0.a(f0Var4, str22, shortDesc, false, null, null, false, 92) : null, shortDesc.length() > 0 ? shortDesc : null);
                }
                if (z0Var != null) {
                    listW0 = kotlin.collections.z.c(z0Var);
                } else {
                    listW0 = null;
                }
            }
            if (listW0 == null) {
                listW0 = EmptyList.f87280a;
            }
        }
        List list7 = listW0;
        if (isDisabled || !zQ || (orderabilityCommunication = restaurant.orderabilityCommunication) == null || (title2 = orderabilityCommunication.getTitle()) == null) {
            y0Var = null;
        } else {
            String text = title2.getText();
            if (text == null) {
                text = "";
            }
            if (StringsKt.T(text)) {
                y0Var = null;
            } else {
                String color = title2.getColor();
                if (color == null || color.length() == 0) {
                    color = null;
                }
                if (color == null) {
                    color = "color_positive";
                }
                y0Var = new y0(text, in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis"), text);
            }
        }
        RestaurantFooterInfoDto restaurantFooterInfoDto = restaurant.restaurantFooterInfoDto;
        if (restaurantFooterInfoDto == null || (footerText = restaurantFooterInfoDto.getFooterText()) == null) {
            x0Var = null;
        } else {
            String str23 = !StringsKt.T(footerText) ? footerText : null;
            if (str23 == null || (iconId = restaurantFooterInfoDto.getIconId()) == null) {
                x0Var = null;
            } else {
                if (StringsKt.T(iconId)) {
                    iconId = null;
                }
                if (iconId == null) {
                    x0Var = null;
                } else {
                    x0Var = new x0(str23, f0.a(f0Var4, iconId, null, false, null, BucketKey$BucketKeyValue.PASSIVE, true, 12), str23);
                }
            }
        }
        in.swiggy.android.widget.rig.compose.kit.f0 f0Var5 = isDisabled ? new in.swiggy.android.widget.rig.compose.kit.f0(restaurant.disabledInfo.getDisabledDescription(), restaurant.disabledInfo.getDisabledDescription()) : null;
        if (isDisabled) {
            w0Var = new w0(false, null, null);
        } else {
            OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
            String text2 = (orderabilityCommunication2 == null || (title = orderabilityCommunication2.getTitle()) == null) ? null : title.getText();
            if (text2 == null) {
                text2 = "";
            }
            OrderabilityCommunication orderabilityCommunication3 = restaurant.orderabilityCommunication;
            String text3 = (orderabilityCommunication3 == null || (subTitle = orderabilityCommunication3.getSubTitle()) == null) ? null : subTitle.getText();
            if (text3 == null) {
                text3 = "";
            }
            if (text2.length() > 0) {
                String strJ5 = in.swiggy.android.dodineoutwidgets.di.a.j(text2);
                String lowerCase = text3.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                strJ = StringsKt.u0(strJ5 + " " + lowerCase).toString();
            } else {
                strJ = in.swiggy.android.dodineoutwidgets.di.a.j(text3);
            }
            OrderabilityCommunication orderabilityCommunication4 = restaurant.orderabilityCommunication;
            String text4 = (orderabilityCommunication4 == null || (message = orderabilityCommunication4.getMessage()) == null) ? null : message.getText();
            if (text4 == null) {
                text4 = "";
            }
            boolean z18 = restaurant.isPromoted;
            String string6 = kVar.getString(b.rig_restaurant_card_ad);
            if (!restaurant.isPromoted) {
                string6 = null;
            }
            if (zQ) {
                c0Var = null;
            } else {
                String str24 = !StringsKt.T(strJ) ? strJ : null;
                String str25 = !StringsKt.T(text4) ? text4 : null;
                List listJ = kotlin.collections.a0.j(strJ, text4);
                ArrayList arrayList10 = new ArrayList();
                for (Object obj4 : listJ) {
                    if (!StringsKt.T((String) obj4)) {
                        arrayList10.add(obj4);
                    }
                }
                String strB0 = CollectionsKt.b0(arrayList10, ", ", null, null, null, 62);
                if (StringsKt.T(strB0)) {
                    strB0 = null;
                }
                c0Var = new in.swiggy.android.widget.rig.compose.kit.c0(str24, str25, strB0);
            }
            w0Var = new w0(z18, string6, c0Var);
        }
        in.swiggy.android.widget.rig.compose.kit.g0 g0Var = new in.swiggy.android.widget.rig.compose.kit.g0(str20, d0Var, e0Var2, list7, y0Var, x0Var, f0Var5, w0Var, z12);
        IFeatureFlags iFeatureFlags3 = iFeatureFlags;
        float f5 = (Intrinsics.e(iFeatureFlags3.getValue("bigrx_thumbnail_height"), "increased_bigrx_thumbnail") ? 1.1f : 1.0f) * 0.4664723f;
        String value = iFeatureFlags3.getValue("enable_parallax_in_media_cards");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        in.swiggy.android.widget.rig.compose.kit.a0 a0Var = new in.swiggy.android.widget.rig.compose.kit.a0(list, iD, f5, com.facebook.appevents.j.O(value, false), f2 >= 0.7f, f2 >= 1.0f);
        if (z10) {
            i2 = 1;
            boolean z19 = list6.size() > 1;
            string2 = kVar.getString(b.rig_restaurant_card_expand_offers_a11y);
            if (list6.size() <= i2) {
                string2 = null;
            }
            u0 u0Var = new u0(string2, list6, z19);
            z = c0Var2.f77467a;
            if (z || d0Var2.b) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z20 = c0Var2.b;
            boolean z21 = c0Var2.f77468c;
            string3 = kVar.getString(b.rig_restaurant_card_explicit_menu_a11y);
            if (z13) {
                str3 = string3;
            } else {
                str3 = null;
            }
            string4 = kVar.getString(b.rig_restaurant_card_explicit_menu_action);
            if (z13) {
                str4 = string4;
            } else {
                str4 = null;
            }
            str5 = c0Var2.f77469d;
            if (str5 != null) {
                b1Var = new b1(c0Var2.f77470e, str5, kVar.getString(b.rig_restaurant_card_tooltip_a11y));
            } else {
                b1Var = null;
            }
            z3 = !c0Var2.f77467a;
            if (z13) {
                if (Intrinsics.e(str, obj3)) {
                    collectionA = kotlin.collections.z.c(RigRestaurantCardExplicitSignalAction.UNHIDE);
                } else if (z16) {
                    collectionA = kotlin.collections.z.c(RigRestaurantCardExplicitSignalAction.UNFAVORITE);
                } else {
                    listBuilderB = kotlin.collections.z.b();
                    listBuilderB.add(RigRestaurantCardExplicitSignalAction.FAVORITE);
                    if (Intrinsics.e(str, "food-page")) {
                        listBuilderB.add(RigRestaurantCardExplicitSignalAction.HIDE);
                    } else {
                        if (str != null) {
                            z4 = false;
                            z5 = true;
                            if (StringsKt.K(str, "collection", false)) {
                                listBuilderB.add(RigRestaurantCardExplicitSignalAction.HIDE);
                            }
                        } else {
                            z4 = false;
                            z5 = true;
                        }
                        if (str != null && StringsKt.K(str, "landing-page-", z4) == z5) {
                            listBuilderB.add(RigRestaurantCardExplicitSignalAction.HIDE);
                        }
                    }
                    collectionA = kotlin.collections.z.a(listBuilderB);
                }
                arrayListG0 = CollectionsKt.G0(collectionA);
                if (Intrinsics.e(str, "food-page")) {
                    arrayListG0.add(0, RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS);
                }
                arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListG0, 10));
                for (RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction : arrayListG0) {
                    i3 = e0.f77490a[rigRestaurantCardExplicitSignalAction.ordinal()];
                    if (i3 != 1) {
                        pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_favourite), Integer.valueOf(b.rig_restaurant_card_action_favourite_a11y));
                    } else if (i3 != 2) {
                        pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_unfavourite), Integer.valueOf(b.rig_restaurant_card_action_unfavourite_a11y));
                    } else if (i3 != 3) {
                        pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_hide), Integer.valueOf(b.rig_restaurant_card_action_hide_a11y));
                    } else if (i3 != 4) {
                        pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_unhide), Integer.valueOf(b.rig_restaurant_card_action_unhide_a11y));
                    } else {
                        if (i3 == 5) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_similar), Integer.valueOf(b.rig_restaurant_card_action_similar_a11y));
                    }
                    arrayList2.add(new in.swiggy.android.widget.rig.compose.kit.i0(rigRestaurantCardExplicitSignalAction, kVar.getString(((Number) pair.f87263a).intValue()), kVar.getString(((Number) pair.b).intValue()), z3));
                }
                list2 = arrayList2;
            } else {
                list2 = EmptyList.f87280a;
            }
            in.swiggy.android.widget.rig.compose.kit.k0 k0Var = new in.swiggy.android.widget.rig.compose.kit.k0(z13, z, z2, z20, z21, str3, str4, b1Var, list2);
            str6 = restaurant.contentDescription;
            if (str6 == null) {
                str7 = restaurant.mName;
                if (StringsKt.T(str7)) {
                    str7 = null;
                }
                if (str7 != null) {
                    strConcat = str7.concat(" Restaurant");
                } else {
                    strConcat = null;
                }
                if (strConcat == null) {
                    str8 = "";
                } else {
                    str8 = strConcat;
                }
            } else {
                if (str6.length() <= 0) {
                    str6 = null;
                }
                if (str6 != null) {
                    str8 = str6;
                } else {
                    str7 = restaurant.mName;
                    if (StringsKt.T(str7)) {
                        str7 = null;
                    }
                    if (str7 != null) {
                        strConcat = str7.concat(" Restaurant");
                    } else {
                        strConcat = null;
                    }
                    if (strConcat == null) {
                        str8 = "";
                    } else {
                        str8 = strConcat;
                    }
                }
            }
            String str26 = restaurant.actionContentDescription;
            return new c1(str18, g0Var, a0Var, m0Var, u0Var, k0Var, str8, str26 != null ? str26 : "", 0L, rigRestaurantCardComposeViewModel$map$1);
        }
        i2 = 1;
        string2 = kVar.getString(b.rig_restaurant_card_expand_offers_a11y);
        if (list6.size() <= i2) {
            string2 = null;
        }
        u0 u0Var2 = new u0(string2, list6, z19);
        z = c0Var2.f77467a;
        if (z) {
            z2 = false;
        } else {
            z2 = false;
        }
        boolean z22 = c0Var2.b;
        boolean z23 = c0Var2.f77468c;
        string3 = kVar.getString(b.rig_restaurant_card_explicit_menu_a11y);
        if (z13) {
            str3 = string3;
        } else {
            str3 = null;
        }
        string4 = kVar.getString(b.rig_restaurant_card_explicit_menu_action);
        if (z13) {
            str4 = string4;
        } else {
            str4 = null;
        }
        str5 = c0Var2.f77469d;
        if (str5 != null) {
            b1Var = new b1(c0Var2.f77470e, str5, kVar.getString(b.rig_restaurant_card_tooltip_a11y));
        } else {
            b1Var = null;
        }
        z3 = !c0Var2.f77467a;
        if (z13) {
            list2 = EmptyList.f87280a;
        } else {
            if (Intrinsics.e(str, obj3)) {
                collectionA = kotlin.collections.z.c(RigRestaurantCardExplicitSignalAction.UNHIDE);
            } else if (z16) {
                collectionA = kotlin.collections.z.c(RigRestaurantCardExplicitSignalAction.UNFAVORITE);
            } else {
                listBuilderB = kotlin.collections.z.b();
                listBuilderB.add(RigRestaurantCardExplicitSignalAction.FAVORITE);
                if (Intrinsics.e(str, "food-page")) {
                    listBuilderB.add(RigRestaurantCardExplicitSignalAction.HIDE);
                } else {
                    if (str != null) {
                        z4 = false;
                        z5 = true;
                        if (StringsKt.K(str, "collection", false)) {
                            listBuilderB.add(RigRestaurantCardExplicitSignalAction.HIDE);
                        }
                    } else {
                        z4 = false;
                        z5 = true;
                    }
                    if (str != null) {
                        listBuilderB.add(RigRestaurantCardExplicitSignalAction.HIDE);
                    }
                }
                collectionA = kotlin.collections.z.a(listBuilderB);
            }
            arrayListG0 = CollectionsKt.G0(collectionA);
            if (Intrinsics.e(str, "food-page")) {
                arrayListG0.add(0, RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS);
            }
            arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListG0, 10));
            while (r6.hasNext()) {
                i3 = e0.f77490a[rigRestaurantCardExplicitSignalAction.ordinal()];
                if (i3 != 1) {
                    pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_favourite), Integer.valueOf(b.rig_restaurant_card_action_favourite_a11y));
                } else if (i3 != 2) {
                    pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_unfavourite), Integer.valueOf(b.rig_restaurant_card_action_unfavourite_a11y));
                } else if (i3 != 3) {
                    pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_hide), Integer.valueOf(b.rig_restaurant_card_action_hide_a11y));
                } else if (i3 != 4) {
                    pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_unhide), Integer.valueOf(b.rig_restaurant_card_action_unhide_a11y));
                } else {
                    if (i3 == 5) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    pair = new Pair(Integer.valueOf(b.rig_restaurant_card_action_similar), Integer.valueOf(b.rig_restaurant_card_action_similar_a11y));
                }
                arrayList2.add(new in.swiggy.android.widget.rig.compose.kit.i0(rigRestaurantCardExplicitSignalAction, kVar.getString(((Number) pair.f87263a).intValue()), kVar.getString(((Number) pair.b).intValue()), z3));
            }
            list2 = arrayList2;
        }
        in.swiggy.android.widget.rig.compose.kit.k0 k0Var2 = new in.swiggy.android.widget.rig.compose.kit.k0(z13, z, z2, z22, z23, str3, str4, b1Var, list2);
        str6 = restaurant.contentDescription;
        if (str6 == null) {
            str7 = restaurant.mName;
            if (StringsKt.T(str7)) {
                str7 = null;
            }
            if (str7 != null) {
                strConcat = str7.concat(" Restaurant");
            } else {
                strConcat = null;
            }
            if (strConcat == null) {
                str8 = "";
            } else {
                str8 = strConcat;
            }
        } else {
            if (str6.length() <= 0) {
                str6 = null;
            }
            if (str6 != null) {
                str8 = str6;
            } else {
                str7 = restaurant.mName;
                if (StringsKt.T(str7)) {
                    str7 = null;
                }
                if (str7 != null) {
                    strConcat = str7.concat(" Restaurant");
                } else {
                    strConcat = null;
                }
                if (strConcat == null) {
                    str8 = "";
                } else {
                    str8 = strConcat;
                }
            }
        }
        String str27 = restaurant.actionContentDescription;
        return new c1(str18, g0Var, a0Var, m0Var, u0Var2, k0Var2, str8, str27 != null ? str27 : "", 0L, rigRestaurantCardComposeViewModel$map$1);
    }

    public final void p(RigRestaurantCardExplicitSignalResult rigRestaurantCardExplicitSignalResult) {
        if (this.B) {
            return;
        }
        this.z = c0.a(this.z, false, false, false, null, null, 30);
        h();
        int i2 = z.b[rigRestaurantCardExplicitSignalResult.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return;
        }
        if (i2 != 3) {
            androidx.work.impl.model.p.j();
        } else if (((Boolean) this.o.invoke()).booleanValue()) {
            in.swiggy.android.listingkit.interfaces.k.v(this.f77462j, "login", null, null, 6);
        }
    }

    public final void s() {
        Integer position;
        if (this.y.b) {
            return;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f77458f).T();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f77459g;
        Restaurant restaurant = this.p;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            in.swiggy.android.listingkit.interfaces.k.v(this.f77462j, "login", null, null, 6);
            return;
        }
        boolean z = this.y.f77476a;
        this.y = new d0(!z, true, z);
        this.z = c0.a(this.z, true, false, false, null, null, 30);
        h();
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            analyticsData.addExtraParam(new Pair("Favorite", String.valueOf(this.y.f77476a)), new Pair("collid", "VERTICAL_LISTING"));
        }
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        Map<String, String> map = extraData;
        String strConcat = "collid=VERTICAL_LISTING~".concat("Favorite=" + this.y.f77476a);
        String str2 = this.q;
        if (str2 == null) {
            str2 = "-";
        }
        String str3 = str2;
        String str4 = restaurant.mId;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        in.swiggy.android.analytics.interfaces.a aVar = this.f77461i;
        aVar.d(aVar.s(str3, "click-favorite-button-item", str4, iIntValue, strConcat, map));
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(this.y.f77476a, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    public final void t(RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction, in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, boolean z) {
        io.reactivex.disposables.b bVarE;
        String collectionId;
        if (z) {
            this.z = c0.a(this.z, true, false, false, null, null, 30);
            h();
        }
        io.reactivex.disposables.b bVar = this.F;
        if (bVar != null) {
            bVar.dispose();
        }
        in.swiggy.android.commonapp.search.compose.result.c0 c0Var = this.s;
        if (c0Var == null) {
            if (z) {
                p(RigRestaurantCardExplicitSignalResult.FAILURE);
                return;
            }
            return;
        }
        in.swiggy.android.accounts.components.ui.header.m mVar = c0Var.f31475c;
        in.swiggy.android.widget.restaurant.card.compose.factory.m mVar2 = c0Var.f31474a;
        rigRestaurantCardExplicitSignalAction.getClass();
        Function1 rigRestaurantCardComposeViewModel$performExplicitSignal$1 = z ? new RigRestaurantCardComposeViewModel$performExplicitSignal$1(1, this, b0.class, "onExplicitSignalResult", "onExplicitSignalResult(Lin/swiggy/android/widget/rig/compose/factory/RigRestaurantCardExplicitSignalResult;)V", 0) : new in.swiggy.android.widget.rig.compose.p0(7);
        in.swiggy.android.commonapp.search.compose.result.d0 d0Var = c0Var.b;
        RestaurantEntity restaurantEntity = new RestaurantEntity(this.f77454a.getData().getRestaurant(), this.b, null, null, null, null, false, null, null, 508, null);
        if (rigRestaurantCardExplicitSignalAction == RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS) {
            in.swiggy.android.commonapp.search.compose.result.t tVar = d0Var.f31485f;
            tVar.getClass();
            if (((Boolean) mVar.invoke()).booleanValue() && tVar.a()) {
                Uri.Builder builderAuthority = new Uri.Builder().scheme("swiggy").authority("collectionV2");
                in.swiggy.android.apputils.models.b bVarB = mVar2.f76890c.f76863e.b();
                if (bVarB == null || (collectionId = bVarB.getCollectionId()) == null) {
                    collectionId = "75256";
                }
                String string = builderAuthority.appendQueryParameter("collection_id", collectionId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_ANCHOR_REST_ID, restaurantEntity.getData().mId).appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, String.valueOf(restaurantEntity.getData().isPromoted)).build().toString();
                string.getClass();
                in.swiggy.android.listingkit.interfaces.k.v(tVar, "deeplink", string, null, 4);
            }
            bVarE = io.reactivex.disposables.c.c(io.reactivex.internal.functions.c.b);
        } else {
            if (dVar == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            bVarE = mVar2.e(restaurantEntity, dVar, c0Var.f31476d, d0Var.f31485f, mVar, new d1(20, rigRestaurantCardComposeViewModel$performExplicitSignal$1));
        }
        this.v.b(bVarE);
        this.F = bVarE;
    }

    public final void v(int i2) {
        int iD;
        Object value = this.H.getValue();
        value.getClass();
        int size = ((c1) value).f77661e.f77632a.size();
        if (size == 0 || (iD = kotlin.ranges.r.d(i2, 0, size - 1)) == this.w) {
            return;
        }
        this.w = iD;
        h();
    }

    public final void w(AnalyticsData analyticsData, String str, boolean z) {
        if ((analyticsData != null ? analyticsData.getScreenName() : null) == null || str == null) {
            return;
        }
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f77461i.s(screenName, str, value, iIntValue, context, extraData);
        cVarS.n = in.swiggy.android.widget.grid.meals.view.di.a.N(analyticsData.getContext(), this.y.f77476a);
        in.swiggy.android.analytics.interfaces.a aVar = this.f77461i;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    public final void x(RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction) {
        in.swiggy.android.analytics.gtm.c cVarS;
        Integer position;
        Integer position2;
        String strI = i(rigRestaurantCardExplicitSignalAction);
        RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction2 = RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS;
        int iIntValue = 0;
        Restaurant restaurant = this.p;
        AnalyticsData analyticsData = this.b;
        in.swiggy.android.analytics.interfaces.a aVar = this.f77461i;
        String str = this.q;
        if (rigRestaurantCardExplicitSignalAction == rigRestaurantCardExplicitSignalAction2) {
            String str2 = restaurant.mId;
            if (analyticsData != null && (position2 = analyticsData.getPosition()) != null) {
                iIntValue = position2.intValue();
            }
            cVarS = aVar.f(iIntValue, str, "click-explicit-half-card", str2, strI);
        } else {
            String str3 = restaurant.mId;
            if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
                iIntValue = position.intValue();
            }
            int i2 = iIntValue;
            Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
            if (extraData == null) {
                extraData = kotlin.collections.p0.c();
            }
            cVarS = aVar.s(str, "click-explicit-half-card", str3, i2, strI, extraData);
        }
        this.f77461i.d(cVarS);
    }

    public final void y(String str) {
        Integer position;
        String str2 = this.p.mId;
        AnalyticsData analyticsData = this.b;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f77461i;
        aVar.d(aVar.v(iIntValue, this.q, str, str2, extraData));
    }
}
