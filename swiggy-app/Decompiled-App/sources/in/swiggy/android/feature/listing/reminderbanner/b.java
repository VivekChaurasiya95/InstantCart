package in.swiggy.android.feature.listing.reminderbanner;

import androidx.databinding.ObservableInt;
import androidx.transition.o;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {
    public final int C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar, BusinessLine businessLine, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, AnalyticsData analyticsData, dagger.a aVar2, IFeatureFlags iFeatureFlags, Function0 function0) {
        String value;
        super(aVar, businessLine, kVar, cVar, analyticsData, aVar2, function0);
        aVar.getClass();
        businessLine.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.C0 = (businessLine == BusinessLine.Instamart && (value = iFeatureFlags.getValue("im_home_bg_white_flag")) != null && j.O(value, true)) ? -1 : 0;
    }

    @Override // in.swiggy.android.feature.listing.reminderbanner.a
    public final void k4() {
        boolean z = this.X.b;
        ObservableInt observableInt = this.p0;
        ObservableInt observableInt2 = this.c0;
        if (z) {
            int iS = (int) f4().s(g.dimen_66dp);
            observableInt2.f(iS);
            observableInt.f(iS);
        } else {
            int iS2 = (int) f4().s(g.dimen_72dp);
            int iS3 = (int) f4().s(g.dimen_76dp);
            observableInt2.f(iS2);
            observableInt.f(iS3);
        }
    }

    @Override // in.swiggy.android.feature.listing.reminderbanner.a
    public final void onClick() {
        ArrayList arrayListH4;
        String engagementEntityType;
        Map<String, String> mapC;
        in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar = this.v;
        if (o.A(aVar.a().getLink())) {
            if (this.X.b) {
                Function0 function0 = this.B;
                ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
                AnalyticsData analyticsData = this.z;
                if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                    mapC = p0.c();
                }
                arrayListH4 = a.h4(this.w, arrayList, mapC, analyticsData != null ? analyticsData.getScreenName() : null);
            } else {
                arrayListH4 = null;
            }
            in.swiggy.android.listingkit.interfaces.k kVar = this.E;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            String type = aVar.a().getType();
            in.swiggy.android.listingkit.interfaces.k.q(kVar, type == null ? "" : type, aVar.a().getLink(), null, arrayListH4, 4);
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar.e();
            if (bVarE == null || (engagementEntityType = bVarE.getEngagementEntityType()) == null) {
                engagementEntityType = "";
            }
            if (engagementEntityType.equals(in.swiggy.android.tejas.feature.listing.timernudge.transformer.b.EXPIRY_CASH_ENGAGEMENT_TYPE)) {
                j4("");
            } else {
                i4();
            }
        }
    }
}
