package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58523a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i2) {
        this.f58523a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.analytics.gtm.c cVarP0;
        TimingsInfoData timingsInfo;
        LocationInfo locationInfo;
        int i2 = this.f58523a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                AdditionalInfo additionalInfo = (AdditionalInfo) obj;
                if (additionalInfo != null) {
                    HalfCardDisplayType halfCardDisplayType = additionalInfo.f81585d;
                    HalfCardDisplayType halfCardDisplayType2 = HalfCardDisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT;
                    EntityInfoWithMastheadData entityInfoWithMastheadData = gVar.f58526a;
                    AnalyticsData analytics = null;
                    if (halfCardDisplayType == halfCardDisplayType2) {
                        EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
                        if (info != null && (locationInfo = info.getLocationInfo()) != null) {
                            analytics = locationInfo.getAnalytics();
                        }
                        cVarP0 = gVar.P0(analytics, false);
                    } else {
                        EntityShortInfoData info2 = entityInfoWithMastheadData.getInfo();
                        if (info2 != null && (timingsInfo = info2.getTimingsInfo()) != null) {
                            analytics = timingsInfo.getAnalytics();
                        }
                        cVarP0 = gVar.P0(analytics, false);
                    }
                    gVar.Q0().d(cVarP0);
                    gVar.I0().a(additionalInfo, gVar.f58529e, gVar.f58528d);
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                ObservableBoolean observableBoolean = gVar.B;
                bool.getClass();
                observableBoolean.f(bool.booleanValue());
                break;
        }
        return Unit.f87273a;
    }
}
