package in.swiggy.android.mxn.feature.reels;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.swiggy.gandalf.widgets.v2.Media;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.g;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class d extends a {
    public BoltMenuItemEntity A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final ObservableInt E;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReelListingEntity f59126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.usecase.a f59128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f59129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f59130m;
    public final in.swiggy.android.listingkit.handlers.a n;
    public final io.reactivex.internal.disposables.a o;
    public final ObservableBoolean p;
    public final in.swiggy.android.mxn.feature.reels.analytics.b q;
    public final in.swiggy.android.commons.utils.contextservice.c r;
    public final in.swiggy.android.mvvm.services.k s;
    public final in.swiggy.android.cartkit.interfaces.a t;
    public boolean u;
    public dagger.a v;
    public LambdaSubscriber w;
    public final Lazy x;
    public final MenuItem y;
    public final Restaurant z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ReelListingEntity reelListingEntity, int i2, in.swiggy.android.mxn.feature.reels.usecase.a aVar, String str, k kVar, in.swiggy.android.listingkit.handlers.a aVar2, io.reactivex.internal.disposables.a aVar3, ObservableBoolean observableBoolean, in.swiggy.android.mxn.feature.reels.analytics.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.cartkit.interfaces.a aVar4) {
        super(reelListingEntity);
        reelListingEntity.getClass();
        str.getClass();
        kVar.getClass();
        aVar3.getClass();
        observableBoolean.getClass();
        cVar.getClass();
        kVar2.getClass();
        this.f59126i = reelListingEntity;
        this.f59127j = i2;
        this.f59128k = aVar;
        this.f59129l = str;
        this.f59130m = kVar;
        this.n = aVar2;
        this.o = aVar3;
        this.p = observableBoolean;
        this.q = bVar;
        this.r = cVar;
        this.s = kVar2;
        this.t = aVar4;
        this.x = LazyKt.lazy(new c(this, 2));
        MenuItem menuItemG = reelListingEntity.getData().g();
        this.y = menuItemG == null ? new MenuItem() : menuItemG;
        Restaurant restaurantJ = reelListingEntity.getData().j();
        this.z = restaurantJ == null ? new Restaurant() : restaurantJ;
        this.B = LazyKt.lazy(new c(this, 3));
        this.C = LazyKt.lazy(new c(this, 4));
        this.D = LazyKt.lazy(new p(17));
        this.E = new ObservableInt(0);
    }

    @Override // in.swiggy.android.mxn.feature.reels.a
    public final ReelListingEntity a() {
        return this.f59126i;
    }

    @Override // in.swiggy.android.mxn.feature.reels.a
    public final void h() {
        if (this.u || this.f59120f == null) {
            return;
        }
        r();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        String type;
        CTA cta;
        ReelListingEntity reelListingEntity = this.f59126i;
        String strB = reelListingEntity.getData().b();
        RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
        String link = null;
        new AnalyticsData(this.f59129l, strB, contextMetadata != null ? contextMetadata.getRequestId() : null, null, null, Integer.valueOf(this.f59127j), null, null, 216, null);
        BoltMenuItemEntity boltMenuItemEntity = new BoltMenuItemEntity(new ListingMenuItem(this.y, this.z, null, null, null, 28, null), null, null);
        RestaurantEntity restaurantEntity = (RestaurantEntity) this.B.getF87262a();
        CTA cta2 = restaurantEntity != null ? restaurantEntity.getCta() : null;
        if (restaurantEntity == null || (cta = restaurantEntity.getCta()) == null || (type = cta.getType()) == null) {
            type = "deeplink";
        }
        boolean zEqualsIgnoreCase = type.equalsIgnoreCase("deeplink");
        MenuItem menuItem = this.y;
        if (zEqualsIgnoreCase && restaurantEntity != null) {
            HashMap map = new HashMap();
            map.put("menu_item_id", menuItem.mId);
            in.swiggy.android.menucommons.generator.b bVar = (in.swiggy.android.menucommons.generator.b) this.D.getF87262a();
            in.swiggy.android.menucommons.generator.a aVar = new in.swiggy.android.menucommons.generator.a(restaurantEntity, map);
            link = cta2 != null ? cta2.getLink() : null;
            bVar.getClass();
            link = in.swiggy.android.menucommons.generator.b.a(aVar, link);
        } else if (cta2 != null) {
            link = cta2.getLink();
        }
        if (link == null) {
            link = "";
        }
        boltMenuItemEntity.setDeeplink(link);
        this.A = boltMenuItemEntity;
        Object f87262a = this.x.getF87262a();
        f87262a.getClass();
        this.E.f(((in.swiggy.android.repositories.cart.interfaces.cart.a) f87262a).c0(menuItem));
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.w);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) n().subscribeMenuItemChanged(menuItem.mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.menupage.provider.c(new in.swiggy.android.menupage.service.a(this, 11), 6), new in.swiggy.android.menupage.provider.c(new q(25), 7));
        this.w = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.o);
    }

    public final in.swiggy.dls.componentkit.reels.v2.c j(boolean z) {
        String str;
        boolean z2;
        String str2;
        String str3;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) this.C.getF87262a();
        dagger.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        j jVar = (j) obj;
        dagger.a aVar2 = this.f59116a;
        if (aVar2 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        g gVarJ = h0.J(this.z, aggregatedDiscountInfoV3, jVar, (i) obj2);
        in.swiggy.dls.componentkit.reels.v2.c cVar = (in.swiggy.dls.componentkit.reels.v2.c) this.f59121g;
        if (cVar != null) {
            return cVar;
        }
        ReelListingEntity reelListingEntity = this.f59126i;
        MenuItem menuItemG = reelListingEntity.getData().g();
        String str4 = menuItemG != null ? menuItemG.mName : null;
        String str5 = str4 == null ? "" : str4;
        MenuItem menuItemG2 = reelListingEntity.getData().g();
        int i2 = Intrinsics.e(menuItemG2 != null ? Boolean.valueOf(menuItemG2.mIsVeg) : null, Boolean.TRUE) ? in.swiggy.android.dls.i.dls_ic_veg_12dp : in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
        String strM = reelListingEntity.getData().m();
        MenuItem menuItem = this.y;
        String str6 = str5;
        String strH = menuItem.h();
        String strF = menuItem.f();
        boolean zU = menuItem.u();
        Restaurant restaurantJ = reelListingEntity.getData().j();
        if (restaurantJ == null || (str3 = restaurantJ.averageRating) == null) {
            str = "";
            z2 = zU;
            str2 = str;
        } else {
            str2 = str3;
            str = "";
            z2 = zU;
        }
        String strD = reelListingEntity.getData().d();
        Integer numP = reelListingEntity.getData().p();
        boolean z3 = numP != null && numP.intValue() == Media.BytesVideoSource.BYTES_VIDEO_SOURCE_AI.INSTANCE.f26765a;
        String strN = reelListingEntity.getData().n();
        dagger.a aVar3 = this.b;
        if (aVar3 == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        j jVar2 = (j) obj3;
        BusinessLine businessLine = BusinessLine.Food;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.r;
        String str7 = str;
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar2, businessLine, Integer.valueOf(bVar.b.d()), Integer.valueOf(bVar.b.c()), false, false, 898);
        dagger.a aVar4 = this.f59116a;
        if (aVar4 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj4 = aVar4.get();
        obj4.getClass();
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strN, aVarA, i.c((i) obj4, in.swiggy.android.mxn.j.transparent_drawable, false, null, false, 30));
        String str8 = gVarJ != null ? gVarJ.b : null;
        if (str8 != null) {
            str7 = str8;
        }
        in.swiggy.dls.componentkit.reels.v2.c cVar2 = new in.swiggy.dls.componentkit.reels.v2.c(str6, i2, strM, strH, strF, z2, str2, strD, z3, eVar, str7, this.f59119e, this.E, m().n(in.swiggy.android.commonsui.ui.g.dimen_16dp) + bVar.u().z().intValue(), m().n(in.swiggy.android.commonsui.ui.g.dimen_48dp), z, new FoodBytesViewModel$asDataModel$1(0, this, d.class, "onShareClick", "onShareClick()V", 0), new FoodBytesViewModel$asDataModel$2(0, this, d.class, "onAudioButtonClick", "onAudioButtonClick()V", 0), new c(this, 0), new c(this, 1), new FoodBytesViewModel$asDataModel$5(0, this, d.class, "onTitleClick", "onTitleClick()V", 0), new FoodBytesViewModel$asDataModel$6(0, this, d.class, "onTitleClick", "onTitleClick()V", 0));
        this.f59121g = cVar2;
        return cVar2;
    }

    public final int k() {
        return this.f59127j;
    }

    public in.swiggy.android.mvvm.services.k m() {
        return this.s;
    }

    public final ICartService n() {
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        String str = this.z.mId;
        str.getClass();
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant((ICartServiceProvider) obj, str);
    }

    public final in.swiggy.android.mxn.feature.reels.usecase.a o() {
        return this.f59128k;
    }

    public ObservableBoolean p() {
        return this.p;
    }

    public void q(ThemeType themeType) {
        String str;
        String str2;
        String str3;
        String requestId;
        themeType.getClass();
        in.swiggy.android.cartkit.interfaces.a aVar = this.t;
        if (aVar != null) {
            aVar.i(this.y, this.z, themeType);
        }
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.q;
        if (bVar != null) {
            ReelListingEntity reelListingEntity = this.f59126i;
            Restaurant restaurantJ = reelListingEntity.getData().j();
            String str4 = "";
            if (restaurantJ == null || (str = restaurantJ.mId) == null) {
                str = "";
            }
            MenuItem menuItemG = reelListingEntity.getData().g();
            if (menuItemG == null || (str2 = menuItemG.mId) == null) {
                str2 = "";
            }
            String strB = reelListingEntity.getData().b();
            in.swiggy.android.mxn.feature.reels.usecase.a aVar2 = this.f59128k;
            if (aVar2 == null || (str3 = aVar2.f59134a) == null) {
                str3 = "";
            }
            RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
            if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
                str4 = requestId;
            }
            strB.getClass();
            in.swiggy.android.analytics.interfaces.a aVar3 = bVar.b;
            aVar3.d(aVar3.s(bVar.f59124a, "click-item-decrement", w.m(str, "~", str2), this.f59127j, "-", p0.g(new Pair("video_id", strB), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str4))));
        }
    }

    public final void r() {
        String str;
        String str2;
        String str3;
        String requestId;
        String str4;
        String str5;
        String str6;
        this.u = true;
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.q;
        if (bVar != null) {
            ReelListingEntity reelListingEntity = this.f59126i;
            Restaurant restaurantJ = reelListingEntity.getData().j();
            String str7 = "";
            if (restaurantJ == null || (str = restaurantJ.mId) == null) {
                str = "";
            }
            MenuItem menuItemG = reelListingEntity.getData().g();
            if (menuItemG == null || (str2 = menuItemG.mId) == null) {
                str2 = "";
            }
            String strB = reelListingEntity.getData().b();
            in.swiggy.android.mxn.feature.reels.usecase.a aVar = this.f59128k;
            if (aVar == null || (str3 = aVar.f59134a) == null) {
                str3 = "";
            }
            RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "";
            }
            RequestContextMetadata contextMetadata2 = reelListingEntity.getContextMetadata();
            if (contextMetadata2 == null || (str4 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) {
                str4 = "";
            }
            RequestContextMetadata contextMetadata3 = reelListingEntity.getContextMetadata();
            if (contextMetadata3 == null || (str5 = contextMetadata3.getMetaData().get("filter_applied")) == null) {
                str5 = "";
            }
            RequestContextMetadata contextMetadata4 = reelListingEntity.getContextMetadata();
            if (contextMetadata4 != null && (str6 = contextMetadata4.getMetaData().get("filter_state")) != null) {
                str7 = str6;
            }
            strB.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = bVar.b;
            aVar2.a(aVar2.s(bVar.f59124a, "impression-swiggy-bites-page", w.m(str, "~", str2), this.f59127j, "-", p0.g(new Pair("video_id", strB), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId), new Pair("veg_mode_state", str4), new Pair("filter_applied", str5), new Pair("filter_state", str7))));
        }
    }

    public void s(ThemeType themeType) {
        String str;
        String str2;
        String str3;
        String requestId;
        String str4;
        String str5;
        String str6;
        String requestId2;
        String str7;
        String str8;
        String str9;
        themeType.getClass();
        in.swiggy.android.cartkit.interfaces.a aVar = this.t;
        if (aVar != null) {
            aVar.f(this.y, this.z, themeType);
        }
        int i2 = this.E.b;
        in.swiggy.android.mxn.feature.reels.usecase.a aVar2 = this.f59128k;
        ReelListingEntity reelListingEntity = this.f59126i;
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.q;
        if (i2 != 0) {
            if (bVar != null) {
                Restaurant restaurantJ = reelListingEntity.getData().j();
                if (restaurantJ == null || (str = restaurantJ.mId) == null) {
                    str = "";
                }
                MenuItem menuItemG = reelListingEntity.getData().g();
                if (menuItemG == null || (str2 = menuItemG.mId) == null) {
                    str2 = "";
                }
                String strB = reelListingEntity.getData().b();
                if (aVar2 == null || (str3 = aVar2.f59134a) == null) {
                    str3 = "";
                }
                RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
                if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                    requestId = "";
                }
                strB.getClass();
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.b;
                aVar3.d(aVar3.s(bVar.f59124a, "click-item-increment", w.m(str, "~", str2), this.f59127j, "-", p0.g(new Pair("video_id", strB), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId))));
                return;
            }
            return;
        }
        if (bVar != null) {
            Restaurant restaurantJ2 = reelListingEntity.getData().j();
            if (restaurantJ2 == null || (str4 = restaurantJ2.mId) == null) {
                str4 = "";
            }
            MenuItem menuItemG2 = reelListingEntity.getData().g();
            if (menuItemG2 == null || (str5 = menuItemG2.mId) == null) {
                str5 = "";
            }
            String strB2 = reelListingEntity.getData().b();
            if (aVar2 == null || (str6 = aVar2.f59134a) == null) {
                str6 = "";
            }
            RequestContextMetadata contextMetadata2 = reelListingEntity.getContextMetadata();
            if (contextMetadata2 == null || (requestId2 = contextMetadata2.getRequestId()) == null) {
                requestId2 = "";
            }
            RequestContextMetadata contextMetadata3 = reelListingEntity.getContextMetadata();
            if (contextMetadata3 == null || (str7 = contextMetadata3.getMetaData().get("veg_mode_state")) == null) {
                str7 = "";
            }
            RequestContextMetadata contextMetadata4 = reelListingEntity.getContextMetadata();
            if (contextMetadata4 == null || (str8 = contextMetadata4.getMetaData().get("filter_applied")) == null) {
                str8 = "";
            }
            RequestContextMetadata contextMetadata5 = reelListingEntity.getContextMetadata();
            if (contextMetadata5 == null || (str9 = contextMetadata5.getMetaData().get("filter_state")) == null) {
                str9 = "";
            }
            strB2.getClass();
            String str10 = str9;
            in.swiggy.android.analytics.interfaces.a aVar4 = bVar.b;
            aVar4.d(aVar4.s(bVar.f59124a, "click-item-add", w.m(str4, "~", str5), this.f59127j, "-", p0.g(new Pair("video_id", strB2), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str6), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId2), new Pair("veg_mode_state", str7), new Pair("filter_applied", str8), new Pair("filter_state", str10))));
        }
    }

    public final void t() {
        String strP;
        String str;
        String str2;
        String str3;
        String requestId;
        String str4;
        String str5;
        String str6;
        ReelListingEntity reelListingEntity = this.f59126i;
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.q;
        if (bVar != null) {
            Restaurant restaurantJ = reelListingEntity.getData().j();
            if (restaurantJ == null || (str = restaurantJ.mId) == null) {
                str = "";
            }
            MenuItem menuItemG = reelListingEntity.getData().g();
            if (menuItemG == null || (str2 = menuItemG.mId) == null) {
                str2 = "";
            }
            String strB = reelListingEntity.getData().b();
            in.swiggy.android.mxn.feature.reels.usecase.a aVar = this.f59128k;
            if (aVar == null || (str3 = aVar.f59134a) == null) {
                str3 = "";
            }
            RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "";
            }
            RequestContextMetadata contextMetadata2 = reelListingEntity.getContextMetadata();
            if (contextMetadata2 == null || (str4 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) {
                str4 = "";
            }
            RequestContextMetadata contextMetadata3 = reelListingEntity.getContextMetadata();
            if (contextMetadata3 == null || (str5 = contextMetadata3.getMetaData().get("filter_applied")) == null) {
                str5 = "";
            }
            RequestContextMetadata contextMetadata4 = reelListingEntity.getContextMetadata();
            if (contextMetadata4 == null || (str6 = contextMetadata4.getMetaData().get("filter_state")) == null) {
                str6 = "";
            }
            strB.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = bVar.b;
            aVar2.d(aVar2.s(bVar.f59124a, "click-swiggy-bites-menu", w.m(str, "~", str2), this.f59127j, "-", p0.g(new Pair("video_id", strB), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId), new Pair("veg_mode_state", str4), new Pair("filter_applied", str5), new Pair("filter_state", str6))));
        }
        String link = reelListingEntity.getData().c().getLink();
        if (link == null) {
            link = "";
        }
        String str7 = this.f59129l;
        try {
            Uri uri = Uri.parse(link);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            for (String str8 : queryParameterNames) {
                if (!Intrinsics.e(str8, "source")) {
                    builderClearQuery.appendQueryParameter(str8, uri.getQueryParameter(str8));
                }
            }
            builderClearQuery.appendQueryParameter("source", str7);
            strP = builderClearQuery.build().toString();
            strP.getClass();
        } catch (Exception unused) {
            strP = l.p(link, StringsKt.K(link, "?", false) ? "&" : "?", "source=", str7);
        }
        k.v(this.f59130m, "deeplink", strP, null, 4);
    }
}
