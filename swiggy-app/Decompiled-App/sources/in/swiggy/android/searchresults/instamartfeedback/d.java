package in.swiggy.android.searchresults.instamartfeedback;

import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] w;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f64048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f64049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IMFeedback f64051h;
    public final ObservableField o;
    public final q0 p;
    public final q0 q;
    public final Lazy r;
    public final ObservableField s;
    public final c t;
    public final c u;
    public final c v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f64047d = new e(28);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f64052i = new ObservableInt(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f64053j = new ObservableField("");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f64054k = new ObservableField("");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f64055l = new ObservableField("");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f64056m = new ObservableBoolean(false);
    public final ObservableField n = new ObservableField("");

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(d.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        w = new k[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [in.swiggy.android.searchresults.instamartfeedback.c] */
    /* JADX WARN: Type inference failed for: r0v13, types: [in.swiggy.android.searchresults.instamartfeedback.c] */
    /* JADX WARN: Type inference failed for: r0v14, types: [in.swiggy.android.searchresults.instamartfeedback.c] */
    public d() {
        final int i2 = 0;
        Boolean bool = Boolean.FALSE;
        this.o = new ObservableField(bool);
        q0 q0VarA = i.a(bool);
        this.p = q0VarA;
        this.q = q0VarA;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchresults.instamartfeedback.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        j jVar = dVar.f64048e;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        dVar.n.f("");
                        return Unit.f87273a;
                    case 2:
                        k[] kVarArr = d.w;
                        AnalyticsData analytics = dVar.R3().getAnalytics();
                        if (analytics != null) {
                            String screenName = analytics.getScreenName();
                            String clickObjectName = analytics.getClickObjectName();
                            String value = analytics.getValue();
                            String context = analytics.getContext();
                            HashMap map = new HashMap();
                            Map<String, String> extraData = analytics.getExtraData();
                            if (extraData != null) {
                                map.putAll(extraData);
                            }
                            String str = (String) dVar.n.b;
                            map.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str != null ? str : "");
                            map.put("buttonText", "Send Suggestion");
                            in.swiggy.android.analytics.interfaces.a aVar = dVar.f64050g;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, clickObjectName, value, "", context, map);
                            in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f64050g;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            aVar2.d(cVarI);
                        }
                        dVar.f64056m.f(true);
                        String image = dVar.R3().getPostFeedbackCard().getImage();
                        if (image != null) {
                            dVar.s.f(image);
                        }
                        String title = dVar.R3().getPostFeedbackCard().getTitle();
                        if (title != null) {
                            dVar.f64053j.f(title);
                        }
                        String description = dVar.R3().getPostFeedbackCard().getDescription();
                        if (description != null) {
                            dVar.f64054k.f(description);
                        }
                        ObservableInt observableInt = dVar.f64052i;
                        in.swiggy.android.mvvm.services.k kVar = dVar.f64049f;
                        if (kVar != null) {
                            observableInt.f(kVar.n(g.dimen_130dp));
                            return Unit.f87273a;
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        q0 q0Var = dVar.p;
                        Boolean bool2 = Boolean.TRUE;
                        q0Var.getClass();
                        q0Var.l(null, bool2);
                        return Unit.f87273a;
                }
            }
        });
        this.s = new ObservableField("");
        final int i3 = 1;
        this.t = new Function0(this) { // from class: in.swiggy.android.searchresults.instamartfeedback.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        j jVar = dVar.f64048e;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        dVar.n.f("");
                        return Unit.f87273a;
                    case 2:
                        k[] kVarArr = d.w;
                        AnalyticsData analytics = dVar.R3().getAnalytics();
                        if (analytics != null) {
                            String screenName = analytics.getScreenName();
                            String clickObjectName = analytics.getClickObjectName();
                            String value = analytics.getValue();
                            String context = analytics.getContext();
                            HashMap map = new HashMap();
                            Map<String, String> extraData = analytics.getExtraData();
                            if (extraData != null) {
                                map.putAll(extraData);
                            }
                            String str = (String) dVar.n.b;
                            map.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str != null ? str : "");
                            map.put("buttonText", "Send Suggestion");
                            in.swiggy.android.analytics.interfaces.a aVar = dVar.f64050g;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, clickObjectName, value, "", context, map);
                            in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f64050g;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            aVar2.d(cVarI);
                        }
                        dVar.f64056m.f(true);
                        String image = dVar.R3().getPostFeedbackCard().getImage();
                        if (image != null) {
                            dVar.s.f(image);
                        }
                        String title = dVar.R3().getPostFeedbackCard().getTitle();
                        if (title != null) {
                            dVar.f64053j.f(title);
                        }
                        String description = dVar.R3().getPostFeedbackCard().getDescription();
                        if (description != null) {
                            dVar.f64054k.f(description);
                        }
                        ObservableInt observableInt = dVar.f64052i;
                        in.swiggy.android.mvvm.services.k kVar = dVar.f64049f;
                        if (kVar != null) {
                            observableInt.f(kVar.n(g.dimen_130dp));
                            return Unit.f87273a;
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        q0 q0Var = dVar.p;
                        Boolean bool2 = Boolean.TRUE;
                        q0Var.getClass();
                        q0Var.l(null, bool2);
                        return Unit.f87273a;
                }
            }
        };
        final int i4 = 2;
        this.u = new Function0(this) { // from class: in.swiggy.android.searchresults.instamartfeedback.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        j jVar = dVar.f64048e;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        dVar.n.f("");
                        return Unit.f87273a;
                    case 2:
                        k[] kVarArr = d.w;
                        AnalyticsData analytics = dVar.R3().getAnalytics();
                        if (analytics != null) {
                            String screenName = analytics.getScreenName();
                            String clickObjectName = analytics.getClickObjectName();
                            String value = analytics.getValue();
                            String context = analytics.getContext();
                            HashMap map = new HashMap();
                            Map<String, String> extraData = analytics.getExtraData();
                            if (extraData != null) {
                                map.putAll(extraData);
                            }
                            String str = (String) dVar.n.b;
                            map.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str != null ? str : "");
                            map.put("buttonText", "Send Suggestion");
                            in.swiggy.android.analytics.interfaces.a aVar = dVar.f64050g;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, clickObjectName, value, "", context, map);
                            in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f64050g;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            aVar2.d(cVarI);
                        }
                        dVar.f64056m.f(true);
                        String image = dVar.R3().getPostFeedbackCard().getImage();
                        if (image != null) {
                            dVar.s.f(image);
                        }
                        String title = dVar.R3().getPostFeedbackCard().getTitle();
                        if (title != null) {
                            dVar.f64053j.f(title);
                        }
                        String description = dVar.R3().getPostFeedbackCard().getDescription();
                        if (description != null) {
                            dVar.f64054k.f(description);
                        }
                        ObservableInt observableInt = dVar.f64052i;
                        in.swiggy.android.mvvm.services.k kVar = dVar.f64049f;
                        if (kVar != null) {
                            observableInt.f(kVar.n(g.dimen_130dp));
                            return Unit.f87273a;
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        q0 q0Var = dVar.p;
                        Boolean bool2 = Boolean.TRUE;
                        q0Var.getClass();
                        q0Var.l(null, bool2);
                        return Unit.f87273a;
                }
            }
        };
        final int i5 = 3;
        this.v = new Function0(this) { // from class: in.swiggy.android.searchresults.instamartfeedback.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        j jVar = dVar.f64048e;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        dVar.n.f("");
                        return Unit.f87273a;
                    case 2:
                        k[] kVarArr = d.w;
                        AnalyticsData analytics = dVar.R3().getAnalytics();
                        if (analytics != null) {
                            String screenName = analytics.getScreenName();
                            String clickObjectName = analytics.getClickObjectName();
                            String value = analytics.getValue();
                            String context = analytics.getContext();
                            HashMap map = new HashMap();
                            Map<String, String> extraData = analytics.getExtraData();
                            if (extraData != null) {
                                map.putAll(extraData);
                            }
                            String str = (String) dVar.n.b;
                            map.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str != null ? str : "");
                            map.put("buttonText", "Send Suggestion");
                            in.swiggy.android.analytics.interfaces.a aVar = dVar.f64050g;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, clickObjectName, value, "", context, map);
                            in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f64050g;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            aVar2.d(cVarI);
                        }
                        dVar.f64056m.f(true);
                        String image = dVar.R3().getPostFeedbackCard().getImage();
                        if (image != null) {
                            dVar.s.f(image);
                        }
                        String title = dVar.R3().getPostFeedbackCard().getTitle();
                        if (title != null) {
                            dVar.f64053j.f(title);
                        }
                        String description = dVar.R3().getPostFeedbackCard().getDescription();
                        if (description != null) {
                            dVar.f64054k.f(description);
                        }
                        ObservableInt observableInt = dVar.f64052i;
                        in.swiggy.android.mvvm.services.k kVar = dVar.f64049f;
                        if (kVar != null) {
                            observableInt.f(kVar.n(g.dimen_130dp));
                            return Unit.f87273a;
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        q0 q0Var = dVar.p;
                        Boolean bool2 = Boolean.TRUE;
                        q0Var.getClass();
                        q0Var.l(null, bool2);
                        return Unit.f87273a;
                }
            }
        };
    }

    public final IMFeedback R3() {
        IMFeedback iMFeedback = this.f64051h;
        if (iMFeedback != null) {
            return iMFeedback;
        }
        Intrinsics.l("data");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String subText;
        in.swiggy.android.mvvm.services.k kVar = this.f64049f;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        this.f64052i.f(kVar.n(g.dimen_105dp));
        Bundle bundle = (Bundle) this.f64047d.getValue(this, w[0]);
        IMFeedback iMFeedback = bundle != null ? (IMFeedback) bundle.getParcelable("im_feedback_data") : null;
        if (iMFeedback != null) {
            this.f64051h = iMFeedback;
        } else {
            Boolean bool = Boolean.TRUE;
            q0 q0Var = this.p;
            q0Var.getClass();
            q0Var.l(null, bool);
        }
        this.s.f(R3().getImage());
        String title = R3().getTitle();
        if (title != null) {
            this.f64053j.f(title);
        }
        String description = R3().getDescription();
        if (description != null) {
            this.f64054k.f(description);
        }
        CTA cta = R3().getCta();
        if (cta == null || (subText = cta.getSubText()) == null) {
            return;
        }
        this.f64055l.f(subText);
    }
}
