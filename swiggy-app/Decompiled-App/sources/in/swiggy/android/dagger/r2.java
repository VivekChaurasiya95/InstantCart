package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class r2 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f40223a;
    public final j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f40224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40225d;

    public r2(w1 w1Var, j1 j1Var, androidx.constraintlayout.core.motion.utils.f fVar, int i2) {
        this.f40223a = w1Var;
        this.b = j1Var;
        this.f40224c = fVar;
        this.f40225d = i2;
    }

    @Override // javax.inject.a
    public final Object get() {
        androidx.constraintlayout.core.motion.utils.f fVar = this.f40224c;
        w1 w1Var = this.f40223a;
        int i2 = this.f40225d;
        if (i2 == 0) {
            GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) fVar.b;
            in.swiggy.android.compose.instamart.giftcard.orders.data.b bVar = new in.swiggy.android.compose.instamart.giftcard.orders.data.b((in.swiggy.android.compose.instamart.giftcard.orders.data.f) ((dagger.internal.e) fVar.f9032e).get(), new in.swiggy.android.compose.instamart.giftcard.orders.data.e());
            in.swiggy.android.compose.instamart.giftcard.orders.data.d dVar = new in.swiggy.android.compose.instamart.giftcard.orders.data.d(new AnalyticsTransformer());
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            w1 w1Var2 = (w1) fVar.f9031d;
            return new in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h(giftCardOrdersRoute, bVar, dVar, aVar, new androidx.compose.foundation.lazy.staggeredgrid.t((in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), (GiftCardOrdersRoute) fVar.b), dagger.internal.b.a((dagger.internal.e) fVar.f9033f), k9.u(w1Var.f40457a), (in.swiggy.android.commoninterfaces.l) w1Var.e1.get(), (dagger.b) ((dagger.internal.c) fVar.f9034g).f27364a);
        }
        if (i2 != 1) {
            j1 j1Var = this.b;
            if (i2 == 2) {
                return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (ComposeHostRoute) fVar.f9030c);
            }
            if (i2 == 3) {
                return i9.s(j1Var.B);
            }
            defpackage.e.d(i2);
            return null;
        }
        Retrofit.Builder builderF0 = w1Var.F0();
        in.swiggy.android.tejas.api.a aVar2 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
        aVar2.getClass();
        ((in.swiggy.android.dependencyconfig.b) aVar2).b.getClass();
        Retrofit retrofitBuild = builderF0.baseUrl("https://dash.swiggy.com").build();
        retrofitBuild.getClass();
        in.swiggy.android.compose.instamart.giftcard.orders.data.f fVar2 = (in.swiggy.android.compose.instamart.giftcard.orders.data.f) retrofitBuild.create(in.swiggy.android.compose.instamart.giftcard.orders.data.f.class);
        com.facebook.appevents.internal.e.i(fVar2);
        return fVar2;
    }
}
