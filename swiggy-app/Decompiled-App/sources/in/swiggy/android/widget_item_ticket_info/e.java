package in.swiggy.android.widget_item_ticket_info;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.m;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DinersoneRestaurantEntity f79418a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f79419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f79420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f79421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f79422f;

    public e(DinersoneRestaurantEntity dinersoneRestaurantEntity, String str, int i2) {
        dinersoneRestaurantEntity.getClass();
        str.getClass();
        this.f79418a = dinersoneRestaurantEntity;
        this.b = str;
        this.f79419c = i2;
    }

    public final in.swiggy.android.analytics.interfaces.a a() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f79421e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.analytics.interfaces.a aVarA = a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DinersoneRestaurantEntity dinersoneRestaurantEntity = this.f79418a;
        String id = dinersoneRestaurantEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        Boolean promoted = dinersoneRestaurantEntity.getData().getPromoted();
        d0 d0VarA = m.a(Boolean.valueOf(promoted != null ? promoted.booleanValue() : false));
        d0VarA.getClass();
        a().a(aVarA.f(this.f79419c, this.b, "restro-deal", "restro-view-deal", h.r(linkedHashMap)));
    }
}
