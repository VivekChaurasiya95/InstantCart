package in.swiggy.android.mxn.grid.viewmodels.remotelottie;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends e implements in.swiggy.android.listingkit.interfaces.g {
    public final String s2;
    public final String t2;
    public final long u2;
    public final ObservableBoolean v2;
    public boolean w2;
    public int x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(RemoteLottieEntity remoteLottieEntity, int i2, int i3, kotlin.jvm.functions.d dVar, String str, String str2, int i4, String str3, in.swiggy.android.analytics.interfaces.a aVar, k kVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, String str4, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commons.utils.contextservice.c cVar, String str5, BusinessLine businessLine, int i5, int i6, Map map, GridItemOrdering gridItemOrdering, Function0 function0, ThemeInfo themeInfo, CornerRadius cornerRadius) {
        Long lS0;
        super(remoteLottieEntity, i2, i3, dVar, str, str2, i4, str3, aVar, kVar, bVar, sharedPreferences, str4, bVar2, cVar, businessLine, i5, i6, map, gridItemOrdering, function0, themeInfo, cornerRadius, 8421376);
        dVar.getClass();
        str.getClass();
        str3.getClass();
        iFeatureFlags.getClass();
        str4.getClass();
        cVar.getClass();
        businessLine.getClass();
        this.s2 = str4;
        this.t2 = str5;
        String value = iFeatureFlags.getValue("minimum_viewport_visibility_for_lottie");
        this.u2 = (value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong("50") : lS0.longValue();
        this.v2 = new ObservableBoolean(false);
        this.w2 = true;
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.e
    public final ObservableBoolean R0() {
        return this.v2;
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.e
    public final String U0() {
        return this.t2;
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.e
    public final String V0() {
        return this.s2;
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.e
    public final void Y0() {
        io.reactivex.d dVar = this.I;
        if (dVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        this.U.b(dVar.k(new in.swiggy.android.menupage.provider.c(new in.swiggy.android.menupage.service.a(this, 18), 13)));
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.x2 = i2;
        this.v2.f(this.w2 && ((long) i2) > this.u2);
    }
}
