package in.swiggy.android.widget.rxcards.viewmodels;

import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.DotIndicatorPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends p implements in.swiggy.android.widget.rxcards.kit.contracts.d, in.swiggy.android.listingkit.interfaces.j {
    public final String C2;
    public final boolean D2;
    public final DotIndicatorPosition E2;
    public final int F2;
    public final boolean G2;
    public final int H2;
    public final ObservableBoolean I2;
    public int J2;
    public final Lazy K2;
    public final Lazy L2;
    public final Lazy M2;
    public final Lazy N2;
    public final Lazy O2;
    public final Lazy P2;
    public final ObservableBoolean Q2;
    public final Lazy R2;
    public final Lazy S2;
    public int T2;
    public final Lazy U2;
    public final ThemeType V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(RestaurantEntity restaurantEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar, boolean z, DotIndicatorPosition dotIndicatorPosition, int i2, boolean z2, int i3, int i4) {
        ThemeInfo defaultMode;
        ThemeType themeType;
        super(restaurantEntity, analyticsData, bVar, str, null, false, 0L, null, null, aVar, 896);
        int i5 = (i4 & 1024) != 0 ? -1 : i2;
        boolean z3 = (i4 & 4096) != 0 ? false : z2;
        int i6 = (i4 & 8192) != 0 ? 16 : i3;
        restaurantEntity.getClass();
        str.getClass();
        aVar.getClass();
        dotIndicatorPosition.getClass();
        this.C2 = str;
        this.D2 = z;
        this.E2 = dotIndicatorPosition;
        this.F2 = i5;
        this.G2 = z3;
        this.H2 = i6;
        this.I2 = new ObservableBoolean(false);
        this.K2 = LazyKt.lazy(new c(this, 1));
        this.L2 = LazyKt.lazy(new c(this, 5));
        this.M2 = LazyKt.lazy(new c(this, 6));
        this.N2 = LazyKt.lazy(new c(this, 7));
        this.O2 = LazyKt.lazy(new c(this, 8));
        this.P2 = LazyKt.lazy(new c(this, 9));
        this.Q2 = new ObservableBoolean(false);
        this.R2 = LazyKt.lazy(new c(this, 10));
        this.S2 = LazyKt.lazy(new c(this, 0));
        this.U2 = LazyKt.lazy(new c(this, 11));
        WidgetTheme widgetTheme = restaurantEntity.getWidgetTheme();
        this.V2 = (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? ThemeType.THEME_TYPE_LIGHT : themeType;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p
    public final String K0() {
        String string = this.q.getString("disabled_image_id_vertical_listing", "mnd/rx/disable_rx.svg");
        return string == null ? "" : string;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p, in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        super.a();
        if (this.J2 == 100) {
            f1().f81791k.f(true);
            f1().f81791k.b();
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p, in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        super.c();
        f1().f81791k.f(false);
        f1().f81791k.b();
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p, in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.j2 = i2;
        this.J2 = i2;
        if (i2 >= 70) {
            f1().f81791k.f(true);
            f1().f81791k.b();
        } else {
            f1().f81791k.f(false);
            f1().f81791k.b();
        }
    }

    public final in.swiggy.dls.componentkit.restaurantcard.datamodel.l f1() {
        return (in.swiggy.dls.componentkit.restaurantcard.datamodel.l) this.S2.getF87262a();
    }

    public List h1() {
        return EmptyList.f87280a;
    }

    public List i1() {
        String assetId;
        List<MediaItem> list = this.f78003h.mediaItems;
        if (list == null) {
            return EmptyList.f87280a;
        }
        ArrayList<MediaItem.ImageMediaItem> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MediaItem.ImageMediaItem) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (MediaItem.ImageMediaItem imageMediaItem : arrayList) {
            if (imageMediaItem == null) {
                imageMediaItem = null;
            }
            if (imageMediaItem == null || (assetId = imageMediaItem.getAssetId()) == null) {
                assetId = "";
            }
            arrayList2.add(new in.swiggy.dls.componentkit.restaurantcard.datamodel.e(new in.swiggy.android.dls.imageloading.e(assetId, in.swiggy.android.commonsui.utils.dls.j.b(this.x, k1(), null, null, false, true, 494), in.swiggy.android.commonsui.utils.dls.i.c(this.y, in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24)), k1()));
        }
        return arrayList2;
    }

    public final boolean k1() {
        return ((Boolean) this.P2.getF87262a()).booleanValue();
    }

    public final boolean l1() {
        return ((Boolean) this.K2.getF87262a()).booleanValue();
    }

    public final boolean m1() {
        ThemeInfo defaultMode;
        WidgetTheme widgetTheme = this.f77997a.getWidgetTheme();
        return ((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK;
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.V2;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p, in.swiggy.android.widget.rxcards.kit.contracts.g
    public final int y0() {
        return this.o.n(in.swiggy.android.commonsui.ui.g.dimen_317dp);
    }
}
