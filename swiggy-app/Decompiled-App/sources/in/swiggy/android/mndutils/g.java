package in.swiggy.android.mndutils;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f57127a;
    public Response b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.koordinates.core.e f57128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.configs.a f57129d;

    public g(SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        sharedPreferences.getClass();
        this.f57127a = bVar;
    }

    public static Pair a(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof GridEntity) {
            return new Pair(((GridEntity) listingCardEntity).getData().getId(), "Grid");
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
            return new Pair(((in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity).a().d(), "Grid");
        }
        return null;
    }

    public final boolean b() {
        Response response = this.b;
        return (response == null || !response.isSuccessful() || response.body() == null) ? false : true;
    }
}
