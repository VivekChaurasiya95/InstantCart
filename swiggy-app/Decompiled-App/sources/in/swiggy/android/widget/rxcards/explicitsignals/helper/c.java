package in.swiggy.android.widget.rxcards.explicitsignals.helper;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.widget.restaurant.commons.services.d;
import in.swiggy.android.widget.restaurant.commons.services.e;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.android.widget.rxcards.g;
import in.swiggy.android.widget.rxcards.viewmodels.l;
import in.swiggy.dls.componentkit.icon.Icon;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.h;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f77934a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f77935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RestaurantEntity f77937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f77939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f77940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f77941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f77942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f77944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f77945m;
    public final in.swiggy.android.widget.restaurant.commons.services.a n;
    public final d o;
    public final in.swiggy.android.widget.restaurant.commons.services.b p;
    public final e q;
    public final in.swiggy.android.widget.restaurant.commons.services.c r;
    public final in.swiggy.android.tejas.feature.menu.explicitsignals.d s;
    public final in.swiggy.android.tejas.feature.menu.explicitsignals.d t;
    public final ObservableField u;
    public final ObservableBoolean v;
    public boolean w;
    public com.google.android.material.datepicker.c x;
    public final boolean y;

    public c(k kVar, boolean z, i iVar, in.swiggy.android.analytics.interfaces.a aVar, RestaurantEntity restaurantEntity, String str, int i2, SharedPreferences sharedPreferences, Function0 function0, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar2, Map map, l lVar) {
        String requestId;
        String requestId2;
        kVar.getClass();
        iVar.getClass();
        aVar.getClass();
        restaurantEntity.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        kVar2.getClass();
        this.f77934a = kVar;
        this.b = z;
        this.f77935c = iVar;
        this.f77936d = aVar;
        this.f77937e = restaurantEntity;
        this.f77938f = str;
        this.f77939g = i2;
        this.f77940h = sharedPreferences;
        this.f77941i = function0;
        this.f77942j = aVar2;
        this.f77943k = kVar2;
        this.f77944l = map;
        this.f77945m = lVar;
        this.n = new in.swiggy.android.widget.restaurant.commons.services.a(kVar.getString(g.favourite_tag), kVar.f(Icon.DLS_CK_HEART_UNFILLED_16_DP.getResId()), new in.swiggy.android.dls.a(kVar.getString(g.favourite_tag), kVar.getString(g.explicit_fav_action)));
        this.o = new d(kVar.getString(g.unfavourite_tag), kVar.f(Icon.DLS_CK_HEART_FILLED_16_DP.getResId()), new in.swiggy.android.dls.a(kVar.getString(g.unfavourite_tag), kVar.getString(g.explicit_unfav_action)));
        this.p = new in.swiggy.android.widget.restaurant.commons.services.b(kVar.getString(g.hide_tag), kVar.f(Icon.DLS_CK_HIDE_16_DP.getResId()), new in.swiggy.android.dls.a(kVar.getString(g.hide_tag), kVar.getString(g.explicit_hide_action)));
        this.q = new e(kVar.getString(g.unhide_tag), kVar.f(Icon.DLS_CK_UNHIDE_16_DP.getResId()), new in.swiggy.android.dls.a(kVar.getString(g.unhide_tag), kVar.getString(g.explicit_unhide_action)));
        this.r = new in.swiggy.android.widget.restaurant.commons.services.c(kVar.getString(g.show_more_like_this_tag), kVar.f(Icon.DLS_CK_SMLT_16_DP.getResId()), new in.swiggy.android.dls.a(kVar.getString(g.show_more_like_this_tag), kVar.getString(g.explicit_smlt_action)));
        String str2 = restaurantEntity.getData().parentId;
        str2 = str2 == null ? "" : str2;
        String str3 = restaurantEntity.getData().mId;
        str3.getClass();
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        String str4 = "null";
        this.s = new in.swiggy.android.tejas.feature.menu.explicitsignals.d(str2, str3, true, new in.swiggy.android.tejas.feature.menu.explicitsignals.a((contextMetadata == null || (requestId2 = contextMetadata.getRequestId()) == null) ? "null" : requestId2, restaurantEntity.getWidgetId(), str));
        String str5 = restaurantEntity.getData().parentId;
        String str6 = str5 != null ? str5 : "";
        String str7 = restaurantEntity.getData().mId;
        str7.getClass();
        RequestContextMetadata contextMetadata2 = restaurantEntity.getContextMetadata();
        if (contextMetadata2 != null && (requestId = contextMetadata2.getRequestId()) != null) {
            str4 = requestId;
        }
        this.t = new in.swiggy.android.tejas.feature.menu.explicitsignals.d(str6, str7, false, new in.swiggy.android.tejas.feature.menu.explicitsignals.a(str4, restaurantEntity.getWidgetId(), str));
        this.u = new ObservableField(RestoNetworkState.LOADED);
        this.v = new ObservableBoolean(false);
        this.y = Intrinsics.e(str, "food-page");
    }

    public final h a(int i2, boolean z) {
        in.swiggy.android.apputils.models.a aVarA = this.f77935c.a();
        if ((aVarA != null ? aVarA.getHiddenCard() : null) != null) {
            String str = this.f77938f;
            if (!Intrinsics.e(str, "explore") && this.f77937e.getData().restaurantDisplayType != RestaurantDisplayType.WithoutPslaAndRating) {
                boolean zE = Intrinsics.e(str, "collection-hidden");
                int i3 = 0;
                Boolean boolValueOf = Boolean.valueOf((zE || z) ? false : true);
                int i4 = g.extra_action_content_description;
                k kVar = this.f77934a;
                return new h(boolValueOf, new in.swiggy.android.dls.a(kVar.getString(i4), kVar.getString(g.extra_action_icon_action_text)), new a(this, i2), new b(this, i3));
            }
        }
        return null;
    }
}
