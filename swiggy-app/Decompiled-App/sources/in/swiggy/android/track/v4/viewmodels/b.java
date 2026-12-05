package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.RatingHalfCardInfo;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] o = {new MutablePropertyReference1Impl(b.class, "ratingHalfCardInfo", "getRatingHalfCardInfo()Lcom/swiggy/gandalf/widgets/v2/RatingHalfCardInfo;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(kotlin.jvm.internal.q.f87457a, b.class, "requestId", "getRequestId()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f67459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f67460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f67461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f67462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f67463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f67464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f67465k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f67466l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f67467m;
    public final MutableLiveData n;

    public b(in.swiggy.android.track.v4.repository.e eVar) {
        eVar.getClass();
        this.f67458d = eVar;
        this.f67461g = new in.swiggy.android.commonapp.navigator.e(28);
        this.f67462h = new in.swiggy.android.commonapp.navigator.e(28);
        this.f67463i = new MutableLiveData(new in.swiggy.android.dls.span.e());
        this.f67464j = new MutableLiveData(new in.swiggy.android.dls.span.e());
        this.f67465k = new MutableLiveData(5);
        Boolean bool = Boolean.FALSE;
        this.f67466l = new MutableLiveData(bool);
        this.f67467m = new MutableLiveData(bool);
        this.n = new MutableLiveData();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Analytics analytics;
        String context;
        String body;
        kotlin.reflect.k[] kVarArr = o;
        kotlin.reflect.k kVar = kVarArr[0];
        in.swiggy.android.commonapp.navigator.e eVar = this.f67461g;
        RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) eVar.getValue(this, kVar);
        if (ratingHalfCardInfo != null) {
            in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
            this.f67463i.setValue(in.swiggy.android.track.utils.b.c(ratingHalfCardInfo.getTitle()));
            this.f67464j.setValue(in.swiggy.android.track.utils.b.c(ratingHalfCardInfo.getSubtitle()));
            StylizedText subtitle = ratingHalfCardInfo.getSubtitle();
            this.f67466l.setValue(Boolean.valueOf((subtitle == null || (body = subtitle.getBody()) == null || body.length() <= 0) ? false : true));
            this.f67465k.setValue(Integer.valueOf(ratingHalfCardInfo.getMax_rating() > 0 ? ratingHalfCardInfo.getMax_rating() : 5));
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f67459e;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String str = this.f67460f;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        String str2 = this.f67458d.f66964a;
        RatingHalfCardInfo ratingHalfCardInfo2 = (RatingHalfCardInfo) eVar.getValue(this, kVarArr[0]);
        String str3 = (ratingHalfCardInfo2 == null || (analytics = ratingHalfCardInfo2.getAnalytics()) == null || (context = analytics.getContext()) == null) ? "-" : context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str4 = (String) this.f67462h.getValue(this, kVarArr[1]);
        aVar.a(aVar.s(str, "impression-rating-halfcard", str2, 9999, str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar2, str4 != null ? str4 : "-", null, 2)));
    }
}
