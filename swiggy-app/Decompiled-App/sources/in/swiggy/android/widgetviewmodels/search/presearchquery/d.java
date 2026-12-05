package in.swiggy.android.widgetviewmodels.search.presearchquery;

import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends b {
    public final Function0 F;
    public final BusinessLine G;
    public IFeatureFlags H;
    public in.swiggy.android.commons.utils.contextservice.c I;
    public final ObservableInt J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final String N;
    public final int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(final PreSearchQueryItem preSearchQueryItem, k kVar, PreSearchQueryWidgetType preSearchQueryWidgetType, int i2, String str, AnalyticsData analyticsData, Function0 function0, String str2, BusinessLine businessLine) {
        super(preSearchQueryItem, kVar, preSearchQueryWidgetType, i2, str, analyticsData, null, false, null, str2, businessLine, 384);
        kVar.getClass();
        preSearchQueryWidgetType.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        this.F = function0;
        this.G = businessLine;
        final int i3 = 0;
        this.J = new ObservableInt(0);
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetviewmodels.search.presearchquery.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                PreSearchQueryItem preSearchQueryItem2 = preSearchQueryItem;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags = dVar.H;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("enable_images_in_recent_search");
                        if (value == null) {
                            value = "true";
                        }
                        boolean z = false;
                        if (j.O(value, false) && dVar.G == BusinessLine.Instamart && com.google.android.play.core.appupdate.b.t0(preSearchQueryItem2.getIconId())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!((Boolean) dVar.K.getF87262a()).booleanValue() || com.google.android.play.core.appupdate.b.t0(preSearchQueryItem2.getImageId())) {
                            return "";
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.I;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN = dVar.c().n(g.dimen_20dp);
                        String imageId = preSearchQueryItem2.getImageId();
                        return in.swiggy.android.commons.utils.contextservice.c.b(iN, 0, 224, cVar, null, imageId == null ? "" : imageId, false, true);
                }
            }
        });
        final int i4 = 1;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetviewmodels.search.presearchquery.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                PreSearchQueryItem preSearchQueryItem2 = preSearchQueryItem;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        IFeatureFlags iFeatureFlags = dVar.H;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("enable_images_in_recent_search");
                        if (value == null) {
                            value = "true";
                        }
                        boolean z = false;
                        if (j.O(value, false) && dVar.G == BusinessLine.Instamart && com.google.android.play.core.appupdate.b.t0(preSearchQueryItem2.getIconId())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (!((Boolean) dVar.K.getF87262a()).booleanValue() || com.google.android.play.core.appupdate.b.t0(preSearchQueryItem2.getImageId())) {
                            return "";
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.I;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN = dVar.c().n(g.dimen_20dp);
                        String imageId = preSearchQueryItem2.getImageId();
                        return in.swiggy.android.commons.utils.contextservice.c.b(iN, 0, 224, cVar, null, imageId == null ? "" : imageId, false, true);
                }
            }
        });
        this.M = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(this, 4));
        this.N = this.z;
        this.O = g.dimen_16dp;
    }

    @Override // in.swiggy.android.widgetviewmodels.search.presearchquery.b
    public final int a() {
        String str = this.z;
        in.swiggy.android.commonsui.view.fonts.d dVar = this.n;
        if (dVar != null) {
            return f.x(this.f79576c, true) + f.z(str, 14.0f, dVar.a(Font.DLSGilroyRegular), -0.35f);
        }
        Intrinsics.l("fontService");
        throw null;
    }

    @Override // in.swiggy.android.widgetviewmodels.search.presearchquery.b
    public final int b() {
        return this.O;
    }

    @Override // in.swiggy.android.widgetviewmodels.search.presearchquery.b, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.D = a();
        int i2 = this.x.b;
        boolean zT0 = com.google.android.play.core.appupdate.b.t0((String) this.L.getF87262a());
        Lazy lazy = this.M;
        if (zT0) {
            ((ObservableField) lazy.getF87262a()).f(c().f(i2));
        } else {
            ((ObservableField) lazy.getF87262a()).f(new ColorDrawable(0));
        }
        boolean zBooleanValue = ((Boolean) this.K.getF87262a()).booleanValue();
        ObservableInt observableInt = this.J;
        if (zBooleanValue) {
            observableInt.f(-2);
        } else {
            observableInt.f(c().n(g.dimen_16dp));
        }
    }
}
