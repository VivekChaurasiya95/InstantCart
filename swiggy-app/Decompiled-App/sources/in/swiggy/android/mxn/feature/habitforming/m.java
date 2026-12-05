package in.swiggy.android.mxn.feature.habitforming;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestoneState;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.g {
    public final ObservableField A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DiscoverMilestone f58907a;
    public final Callout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f58908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f58909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f58910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f58911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f58912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f58913h = p0.g(new Pair(1, "first"), new Pair(2, "second"), new Pair(3, "third"), new Pair(4, "fourth"), new Pair(5, "fifth"), new Pair(6, "sixth"), new Pair(7, "seventh"), new Pair(8, "eighth"), new Pair(9, "ninth"), new Pair(10, "tenth"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f58914i = new ObservableBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f58915j = new ObservableField();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f58916k = new ObservableInt(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f58917l = new ObservableField();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f58918m = new ObservableBoolean(false);
    public final ObservableField n = new ObservableField();
    public final ObservableField o = new ObservableField();
    public final ObservableField p = new ObservableField();
    public final ObservableBoolean q = new ObservableBoolean(false);
    public final ObservableField r = new ObservableField();
    public final ObservableField s = new ObservableField();
    public final ObservableField t = new ObservableField();
    public final ObservableField u;
    public final ObservableBoolean v;
    public final ObservableField w;
    public final ObservableField x;
    public final x y;
    public final ObservableField z;

    public m(DiscoverMilestone discoverMilestone, Callout callout, b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2) {
        CTA cta;
        String text;
        this.f58907a = discoverMilestone;
        this.b = callout;
        this.f58908c = bVar;
        this.f58909d = cVar;
        this.f58910e = kVar;
        this.f58911f = z;
        this.f58912g = z2;
        int i2 = 10;
        this.u = new ObservableField((callout == null || (cta = callout.getCta()) == null || (text = cta.getText()) == null) ? "" : text);
        this.v = new ObservableBoolean(false);
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new x(this, i2);
        this.z = new ObservableField(1);
        this.A = new ObservableField(Boolean.TRUE);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    public final void b(DiscoverMilestone discoverMilestone) {
        String heading;
        Callout calloutInfo;
        String description;
        Callout calloutInfo2;
        b bVar = this.f58908c;
        int i2 = bVar.f58888l;
        String str = "";
        if (discoverMilestone == null || (calloutInfo2 = discoverMilestone.getCalloutInfo()) == null || (heading = calloutInfo2.getHeading()) == null) {
            heading = "";
        }
        if (discoverMilestone != null && (calloutInfo = discoverMilestone.getCalloutInfo()) != null && (description = calloutInfo.getDescription()) != null) {
            str = description;
        }
        int i3 = bVar.f58887k;
        if (i2 >= 0) {
            if (StringsKt.T(heading) && StringsKt.T(str)) {
                return;
            }
            int i4 = (i3 - i2) - 1;
            Map map = this.f58913h;
            ObservableField observableField = this.x;
            if (i4 <= 0) {
                observableField.f(map.get(Integer.valueOf(i2 + 1)) + " milestone. " + heading + CLConstants.DOT_SALT_DELIMETER + str + CLConstants.DOT_SALT_DELIMETER);
                return;
            }
            observableField.f(map.get(Integer.valueOf(i2 + 1)) + " milestone. " + heading + CLConstants.DOT_SALT_DELIMETER + str + ". " + i4 + " more milestones to unlock");
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    public final void d(DiscoverMilestone discoverMilestone) {
        String description;
        TextColor textColor;
        Callout calloutInfo;
        if (this.f58912g) {
            this.z.f(2);
            this.A.f(Boolean.FALSE);
        }
        if (discoverMilestone == null || (calloutInfo = discoverMilestone.getCalloutInfo()) == null || (description = calloutInfo.getDescription()) == null) {
            description = "";
        }
        this.s.f(description);
        boolean z = this.f58911f;
        ObservableField observableField = this.t;
        if (z) {
            observableField.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
            return;
        }
        MilestoneState status = discoverMilestone != null ? discoverMilestone.getStatus() : null;
        int i2 = status == null ? -1 : l.f58906a[status.ordinal()];
        if (i2 == 1 || i2 == 2) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        } else {
            textColor = (i2 == 3 || i2 == 4) ? TextColor.COLOR_SWIGGY_ONE : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        }
        observableField.f(textColor);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.f58908c.e(i2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    public final void f(DiscoverMilestone discoverMilestone) {
        String heading;
        boolean z;
        Callout calloutInfo;
        in.swiggy.android.mvvm.services.k kVar = this.f58910e;
        this.f58916k.f((int) (((double) kVar.q()) * 0.7d));
        if (discoverMilestone == null || (calloutInfo = discoverMilestone.getCalloutInfo()) == null || (heading = calloutInfo.getHeading()) == null) {
            heading = "";
        }
        this.f58915j.f(heading);
        if ((discoverMilestone != null ? discoverMilestone.getStatus() : null) == MilestoneState.MILESTONE_STATE_UNLOCKED) {
            z = true;
        } else {
            if ((discoverMilestone != null ? discoverMilestone.getStatus() : null) == MilestoneState.MILESTONE_STATE_INTERMEDIATE) {
                z = true;
            } else {
                z = false;
            }
        }
        this.f58918m.f(z);
        MilestoneState status = discoverMilestone != null ? discoverMilestone.getStatus() : null;
        int i2 = status == null ? -1 : l.f58906a[status.ordinal()];
        TextColor textColor = (i2 == 1 || i2 == 2) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        if (this.f58911f) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        this.f58917l.f(textColor);
        MilestoneState status2 = discoverMilestone != null ? discoverMilestone.getStatus() : null;
        int i3 = status2 != null ? l.f58906a[status2.ordinal()] : -1;
        ObservableField observableField = this.r;
        ObservableBoolean observableBoolean = this.q;
        if (i3 == 1) {
            observableField.f(kVar.getString(in.swiggy.android.mxn.n.used));
            observableBoolean.f(true);
        } else if (i3 != 2) {
            observableField.f("");
            observableBoolean.f(false);
        } else {
            observableField.f(kVar.getString(in.swiggy.android.mxn.n.expired));
            observableBoolean.f(true);
        }
    }

    public final void g(DiscoverMilestone discoverMilestone) {
        String description;
        String screenName;
        String str;
        Map<String, String> extraData;
        Map<String, String> mapC;
        Integer position;
        Callout additionalCalloutInfo;
        Callout additionalCalloutInfo2;
        String description2 = (discoverMilestone == null || (additionalCalloutInfo2 = discoverMilestone.getAdditionalCalloutInfo()) == null) ? null : additionalCalloutInfo2.getDescription();
        ObservableBoolean observableBoolean = this.v;
        if (description2 == null || StringsKt.T(description2)) {
            observableBoolean.f(false);
            return;
        }
        if (discoverMilestone == null || (additionalCalloutInfo = discoverMilestone.getAdditionalCalloutInfo()) == null || (description = additionalCalloutInfo.getDescription()) == null) {
            description = "";
        }
        ObservableField observableField = this.w;
        observableField.f(description);
        observableBoolean.f(true);
        String strC = (String) observableField.b;
        if (strC == null) {
            strC = "";
        }
        b bVar = this.f58908c;
        in.swiggy.android.analytics.interfaces.a aVarT3 = bVar.T3();
        AnalyticsData analyticsData = bVar.f58882f;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "food-page";
        }
        String str2 = screenName;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        if (bVar.X3()) {
            try {
                HashMap mapE = p0.e(new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, strC));
                if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                    mapE.putAll(extraData);
                }
                strC = kotlin.jvm.internal.m.t().c(mapE);
                strC.getClass();
            } catch (Exception e2) {
                w.g(e2.toString());
                str = "";
            }
        }
        str = strC;
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = p0.c();
        }
        bVar.T3().a(aVarT3.s(str2, "habit_formation_order_indelivery_fyi", "", iIntValue, str, mapC));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
