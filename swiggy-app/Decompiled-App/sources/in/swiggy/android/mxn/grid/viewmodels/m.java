package in.swiggy.android.mxn.grid.viewmodels;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.BlockPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIconPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends k {
    public final String f2;
    public final in.swiggy.android.listingkit.interfaces.k g2;
    public final float h2;
    public final float i2;
    public final int j2;
    public final int k2;
    public final boolean l2;
    public final HashMap m2;
    public final String n2;
    public final GradientDrawable o2;
    public final Lazy p2;
    public final Lazy q2;
    public final int r2;

    /* JADX WARN: Illegal instructions before constructor call */
    public m(GridImageItem gridImageItem, String str, int i2, int i3, int i4, int i5, int i6, int i7, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i8, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar, String str2, String str3, boolean z, String str4, String str5, BusinessLine businessLine, GridItemOrdering gridItemOrdering, Function0 function0, IFeatureFlags iFeatureFlags, in.swiggy.android.listingkit.interfaces.k kVar2, ThemeInfo themeInfo) {
        String str6;
        int color;
        OverlayIconPosition position;
        BlockPosition blockPosition;
        String string = UUID.randomUUID().toString();
        string.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        dVar.getClass();
        str2.getClass();
        str4.getClass();
        businessLine.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        super(gridImageItem, str, i2, i3, i4, i5, i6, i7, cVar, kVar, i8, aVar, dVar, str2, str3, businessLine, string, z, false, str4, str5, null, gridItemOrdering, null, null, null, function0, iFeatureFlags, themeInfo, null, null, null, null, -475791360, 1);
        this.f2 = str;
        this.g2 = kVar2;
        SlaDetails slaDetails = gridImageItem.getSlaDetails();
        this.k2 = 16777215;
        BlockPosition blockPosition2 = BlockPosition.INVALID;
        this.m2 = p0.e(new Pair("bannerId", gridImageItem.getId()), new Pair("widgetId", str));
        this.p2 = LazyKt.lazy(new c(cVar, 2));
        this.q2 = LazyKt.lazy(new g1(cVar, this, gridImageItem, businessLine, 3));
        int i9 = 0;
        try {
            Color.parseColor(slaDetails != null ? slaDetails.getBackgroundColor() : null);
            color = Color.parseColor(slaDetails != null ? slaDetails.getBackgroundColor() : null);
            str6 = "GridImageItemWithSlaViewModel";
        } catch (Exception e2) {
            str6 = "GridImageItemWithSlaViewModel";
            in.swiggy.android.commons.utils.w.l(str6, e2);
            this.l2 = true;
            color = 0;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{androidx.core.graphics.b.e(color, 217), androidx.core.graphics.b.e(color, 255)});
        gradientDrawable.setCornerRadius(this.t.s(in.swiggy.android.commonsui.ui.g.dimen_6dp));
        this.o2 = gradientDrawable;
        try {
            Color.parseColor(slaDetails != null ? slaDetails.getTextColor() : null);
            this.k2 = Color.parseColor(slaDetails != null ? slaDetails.getTextColor() : null);
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l(str6, e3);
            this.l2 = true;
        }
        String text = slaDetails != null ? slaDetails.getText() : null;
        if (text == null || StringsKt.T(text) || text.length() > 10) {
            this.n2 = new String();
            this.l2 = true;
        } else {
            String text2 = slaDetails != null ? slaDetails.getText() : null;
            text2.getClass();
            this.n2 = text2;
        }
        int i10 = this.p;
        if (slaDetails != null && (blockPosition = slaDetails.getBlockPosition()) != null) {
            blockPosition2 = blockPosition;
        }
        int i11 = l.b[blockPosition2.ordinal()];
        if (i11 == 1) {
            this.j2 = 53;
            this.i2 = i10 * 0.08f;
            this.h2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else if (i11 != 2) {
            this.l2 = true;
        } else {
            this.j2 = 81;
            this.i2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.h2 = i10 * 0.19f;
        }
        OverlayIcon overlayIcon = this.f59648k.getOverlayIcon();
        int i12 = l.f59651a[((overlayIcon == null || (position = overlayIcon.getPosition()) == null) ? OverlayIconPosition.POSITION_INVALID : position).ordinal()];
        if (i12 == 1) {
            i9 = 51;
        } else if (i12 == 2) {
            i9 = 53;
        } else if (i12 == 3) {
            i9 = 83;
        } else if (i12 == 4) {
            i9 = 85;
        } else if (i12 != 5) {
            androidx.work.impl.model.p.j();
            throw null;
        }
        this.r2 = i9;
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.k, in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) throws JSONException {
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        AnalyticsData analytics = this.f59648k.getAnalytics();
        Map<String, String> extraData = analytics != null ? analytics.getExtraData() : null;
        aVar.getClass();
        LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.z, this.f2, extraData);
        if (map != null) {
            linkedHashMapE.putAll(map);
        }
        linkedHashMapE.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(this.f59650m + 1))));
        if (!this.f69577i && Boolean.valueOf(!StringsKt.T(this.b)).equals(Boolean.TRUE) && !this.l2) {
            JSONObject jSONObject = new JSONObject();
            String str = this.n2;
            if (str == null) {
                Intrinsics.l("slaText");
                throw null;
            }
            jSONObject.put("SLA", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            in.swiggy.android.analytics.interfaces.a aVar2 = this.u;
            aVar2.a(aVar2.s(this.C0, "impression-SLA-badge", "-", 9999, string, linkedHashMapE));
        }
        super.m(linkedHashMapE);
    }
}
