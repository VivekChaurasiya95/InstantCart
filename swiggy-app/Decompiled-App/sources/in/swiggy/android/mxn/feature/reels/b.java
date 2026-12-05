package in.swiggy.android.mxn.feature.reels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.exoplayer2.r;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d implements in.swiggy.android.mvvm.recyclerview.adapter.f {
    public in.swiggy.android.mxn.feature.home.video.d A0;
    public boolean C0;
    public final int F;
    public final ObservableBoolean G;
    public final k H;
    public final SharedPreferences I;
    public final int J;
    public final int K;
    public final r L;
    public final boolean M;
    public final p N;
    public final int O;
    public final in.swiggy.android.repositories.interfaces.b P;
    public final in.swiggy.android.analytics.newrelic.b Q;
    public final ObservableBoolean R;
    public final ThemeType S;
    public final in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.a T;
    public in.swiggy.android.widget.commons.helpers.a U;
    public final ObservableBoolean V;
    public final ObservableField W;
    public int X;
    public final ObservableBoolean Y;
    public final int Z;
    public final ObservableBoolean c0;
    public final String c1;
    public in.swiggy.android.mxn.feature.home.video.e p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ReelListingEntity reelListingEntity, int i2, int i3, in.swiggy.android.mxn.feature.reels.usecase.a aVar, String str, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.listingkit.handlers.a aVar2, io.reactivex.internal.disposables.a aVar3, ObservableBoolean observableBoolean, in.swiggy.android.mxn.feature.reels.analytics.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar2, in.swiggy.android.cartkit.interfaces.a aVar4, SharedPreferences sharedPreferences, int i4, int i5, r rVar, p pVar, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.analytics.newrelic.b bVar3, ObservableBoolean observableBoolean2, ThemeType themeType, in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.a aVar5) {
        super(reelListingEntity, i2, aVar, str, kVar, aVar2, aVar3, observableBoolean, bVar, cVar, kVar2, aVar4);
        reelListingEntity.getClass();
        str.getClass();
        aVar3.getClass();
        cVar.getClass();
        kVar2.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        themeType.getClass();
        this.F = i3;
        this.G = observableBoolean;
        this.H = kVar2;
        this.I = sharedPreferences;
        this.J = i4;
        this.K = i5;
        this.L = rVar;
        this.M = true;
        this.N = pVar;
        this.O = 4;
        this.P = bVar2;
        this.Q = bVar3;
        this.R = observableBoolean2;
        this.S = themeType;
        this.T = aVar5;
        this.V = new ObservableBoolean(false);
        this.W = new ObservableField(new in.swiggy.android.widget.commons.bindingadapters.a(false, i2, i3));
        this.X = i2;
        this.Y = new ObservableBoolean(false);
        this.Z = in.swiggy.android.mxn.k.video_player_view_container;
        this.c0 = new ObservableBoolean(false);
        this.c1 = reelListingEntity.getData().q();
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mxn.feature.reels.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        u();
    }

    @Override // in.swiggy.android.mxn.feature.reels.d
    public final k m() {
        return this.H;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        in.swiggy.android.discovery.b.x(this.V, false);
        in.swiggy.android.discovery.b.y(this.W, new in.swiggy.android.widget.commons.bindingadapters.a(false, this.f59127j, this.F));
        in.swiggy.android.discovery.b.x(this.Y, false);
        ObservableBoolean observableBoolean = this.c0;
        in.swiggy.android.discovery.b.x(observableBoolean, false);
        in.swiggy.android.discovery.b.x(this.f59119e, true);
        x();
        in.swiggy.android.widget.commons.helpers.a aVar = this.U;
        if (aVar != null) {
            aVar.f69579a.stop();
        }
        in.swiggy.android.discovery.b.x(observableBoolean, false);
        r rVar = this.L;
        if (rVar != null) {
            rVar.g();
        }
        this.p0 = null;
        this.A0 = null;
    }

    @Override // in.swiggy.android.mxn.feature.reels.d
    public final ObservableBoolean p() {
        return this.G;
    }

    @Override // in.swiggy.android.mxn.feature.reels.d
    public final void q(ThemeType themeType) {
        themeType.getClass();
        super.q(this.S);
    }

    @Override // in.swiggy.android.mxn.feature.reels.d
    public final void s(ThemeType themeType) {
        themeType.getClass();
        super.s(this.S);
        in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.a aVar = this.T;
        if (aVar != null) {
            aVar.invoke(Boolean.TRUE);
        }
    }

    public final void u() {
        r rVar = this.L;
        if (rVar != null) {
            this.V.f(true);
            this.U = new in.swiggy.android.widget.commons.helpers.a(rVar);
            this.C0 = false;
        }
    }

    public final void v() {
        in.swiggy.android.discovery.b.y(this.W, new in.swiggy.android.widget.commons.bindingadapters.a(false, this.f59127j, this.F));
        ObservableBoolean observableBoolean = this.c0;
        if (observableBoolean.b) {
            d();
            y(false);
            in.swiggy.android.discovery.b.x(observableBoolean, false);
            x();
            in.swiggy.android.discovery.b.x(this.f59119e, true);
            in.swiggy.android.discovery.b.x(this.Y, false);
        }
    }

    public final void w(int i2) {
        String str;
        String str2;
        String str3;
        String requestId;
        String str4;
        String str5;
        this.X = i2;
        h();
        j(false);
        ObservableBoolean observableBoolean = this.c0;
        if (observableBoolean.b || this.R.b) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        i(bool);
        f();
        r();
        if (this.U == null) {
            u();
        }
        int i3 = 1;
        in.swiggy.android.discovery.b.x(observableBoolean, true);
        x();
        in.swiggy.android.mxn.feature.home.video.e eVar = new in.swiggy.android.mxn.feature.home.video.e(this, i3);
        this.p0 = eVar;
        r rVar = this.L;
        if (rVar != null) {
            rVar.W(eVar);
        }
        SharedPreferences sharedPreferences = this.I;
        sharedPreferences.getClass();
        if (Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true"))) {
            in.swiggy.android.mxn.feature.home.video.d dVar = new in.swiggy.android.mxn.feature.home.video.d(this, i3);
            this.A0 = dVar;
            if (rVar != null) {
                rVar.k0(dVar);
            }
        }
        int i4 = this.F;
        in.swiggy.android.widget.commons.bindingadapters.a aVar = new in.swiggy.android.widget.commons.bindingadapters.a(false, i2, i4);
        ObservableField observableField = this.W;
        in.swiggy.android.discovery.b.y(observableField, aVar);
        in.swiggy.android.discovery.b.y(observableField, new in.swiggy.android.widget.commons.bindingadapters.a(true, i2, i4));
        y(true);
        if (rVar != null && rVar.a0()) {
            in.swiggy.android.discovery.b.x(this.Y, true);
        }
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.q;
        if (bVar != null) {
            ReelListingEntity reelListingEntity = this.f59126i;
            Restaurant restaurantJ = reelListingEntity.getData().j();
            String str6 = (restaurantJ == null || (str5 = restaurantJ.mId) == null) ? "" : str5;
            MenuItem menuItemG = reelListingEntity.getData().g();
            String str7 = (menuItemG == null || (str4 = menuItemG.mId) == null) ? "" : str4;
            String strB = reelListingEntity.getData().b();
            long jB = Intrinsics.e(this.f59120f, bool) ? b() : 0L;
            long duration = rVar != null ? rVar.getDuration() : 0L;
            RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
            String str8 = (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? "" : requestId;
            RequestContextMetadata contextMetadata2 = reelListingEntity.getContextMetadata();
            String str9 = (contextMetadata2 == null || (str3 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) ? "" : str3;
            RequestContextMetadata contextMetadata3 = reelListingEntity.getContextMetadata();
            String str10 = (contextMetadata3 == null || (str2 = contextMetadata3.getMetaData().get("filter_applied")) == null) ? "" : str2;
            RequestContextMetadata contextMetadata4 = reelListingEntity.getContextMetadata();
            bVar.c(str6, str7, this.f59127j, strB, jB, duration, this.f59129l, str8, str9, str10, (contextMetadata4 == null || (str = contextMetadata4.getMetaData().get("filter_state")) == null) ? "" : str);
        }
    }

    public final void x() {
        in.swiggy.android.mxn.feature.home.video.d dVar;
        in.swiggy.android.mxn.feature.home.video.e eVar = this.p0;
        r rVar = this.L;
        if (eVar != null && rVar != null) {
            rVar.l(eVar);
        }
        SharedPreferences sharedPreferences = this.I;
        sharedPreferences.getClass();
        if (!Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true")) || (dVar = this.A0) == null || rVar == null) {
            return;
        }
        rVar.Q(dVar);
    }

    public final void y(boolean z) {
        if (!z) {
            in.swiggy.android.widget.commons.helpers.a aVar = this.U;
            if (aVar != null) {
                aVar.a(false);
                return;
            }
            return;
        }
        this.C0 = false;
        if (((in.swiggy.android.commons.utils.contextservice.b) this.r).H()) {
            return;
        }
        if (this.U == null) {
            u();
        }
        in.swiggy.android.widget.commons.helpers.a aVar2 = this.U;
        if (aVar2 != null) {
            aVar2.a(true);
        }
    }
}
