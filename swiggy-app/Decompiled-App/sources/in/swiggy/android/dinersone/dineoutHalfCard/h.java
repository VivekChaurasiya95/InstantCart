package in.swiggy.android.dinersone.dineoutHalfCard;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f41549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f41550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41551f = new ObservableField(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f41552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f41553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnalyticsDataModel f41554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HalfCardDisplayType f41555j;

    public h() {
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.f41552g = mutableLiveData;
        this.f41553h = mutableLiveData;
    }

    public final String R3() {
        String str;
        AnalyticsDataModel analyticsDataModel = this.f41554i;
        if (analyticsDataModel == null || (str = analyticsDataModel.f81590a) == null) {
            return "DO-Event-Detail";
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        return str == null ? "DO-Event-Detail" : str;
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f41549d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void T3() {
        String str = this.f41555j == HalfCardDisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT ? "location_details_close" : "date_time_close";
        in.swiggy.android.analytics.interfaces.a aVarS3 = S3();
        String strR3 = R3();
        AnalyticsDataModel analyticsDataModel = this.f41554i;
        S3().d(aVarS3.t(strR3, str, analyticsDataModel != null ? analyticsDataModel.f81592d : null, 0));
    }
}
