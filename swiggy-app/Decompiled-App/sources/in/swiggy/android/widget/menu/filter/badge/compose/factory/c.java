package in.swiggy.android.widget.menu.filter.badge.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75227a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f75228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f75229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f75230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f75231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f75232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f75233h;

    public c(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, k kVar, h1 h1Var, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences, j jVar, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        b2Var.getClass();
        kVar.getClass();
        h1Var.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        jVar.getClass();
        iFeatureFlags.getClass();
        this.f75227a = aVar;
        this.b = b2Var;
        this.f75228c = kVar;
        this.f75229d = h1Var;
        this.f75230e = aVar2;
        this.f75231f = sharedPreferences;
        this.f75232g = jVar;
        this.f75233h = iFeatureFlags;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.filter.model.b.class));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        boolean z;
        boolean zO;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.filter.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.filter.model.b ? (in.swiggy.android.tejas.feature.menu.filter.model.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        Restaurant restaurantA = this.f75229d.a();
        String str = restaurantA != null ? restaurantA.mId : null;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int i2 = d.menu_filter_badge_title;
        k kVar = this.f75228c;
        String string = kVar.getString(i2);
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.f75230e;
        boolean zH0 = com.bumptech.glide.d.h0(dVar.a());
        IFeatureFlags iFeatureFlags = this.f75233h;
        boolean z2 = false;
        if (zH0) {
            z = false;
        } else {
            boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("remove_menu_title_enabled"), com.facebook.appevents.j.O("true", false));
            boolean zO3 = com.facebook.appevents.j.O(iFeatureFlags.getValue("remove_menu_title"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            if (zO2 && zO3) {
                z = false;
            } else {
                z = true;
            }
        }
        String string2 = kVar.getString(d.menu_filter_badge_search_placeholder);
        if (restaurantA != null) {
            zO = (!com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_irctc_menu_search"), com.facebook.appevents.j.O("true", false)) || Intrinsics.e(restaurantA.disableSearch, Boolean.TRUE) || restaurantA.p()) ? false : true;
        } else {
            zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_irctc_menu_search"), com.facebook.appevents.j.O("true", false));
        }
        if (Intrinsics.e(iFeatureFlags.getValue("enable_menu_voice_search"), "true") && !com.bumptech.glide.d.h0(dVar.a())) {
            z2 = true;
        }
        b bVar2 = new b(bVar, hVar, str2, string, z, string2, zO, z2, kVar.getString(d.menu_filter_badge_pure_veg), kVar.getString(d.menu_filter_badge_include_eggs), this.f75227a, this.b, this.f75231f, this.f75233h, new in.swiggy.android.widget.faq.compose.a(this, 25));
        return new h0(bVar2.t, new MenuFilterBadgeWidgetFactory$toItemSlots$1$1(1, bVar2, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new MenuFilterBadgeWidgetFactory$toItemSlots$1$2(0, bVar2, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new MenuFilterBadgeWidgetFactory$toItemSlots$1$3(0, bVar2, b.class, "dispose", "dispose()V", 0), null, null, null, 61432);
    }
}
