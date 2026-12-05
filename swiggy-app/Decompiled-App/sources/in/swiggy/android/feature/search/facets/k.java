package in.swiggy.android.feature.search.facets;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.z;
import com.google.gson.JsonObject;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements in.swiggy.android.mvvm.base.a, in.swiggy.android.view.filtergroup.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f50306a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f50307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.c f50308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f50309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f50311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.facets.model.d f50312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f50313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f50314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f50315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f50316l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f50317m;
    public in.swiggy.android.filters.databinding.b n;

    public k(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, AnalyticsData analyticsData, BusinessLine businessLine, kotlin.jvm.functions.c cVar) {
        Facet facetA;
        String title;
        businessLine.getClass();
        this.f50306a = eVar;
        this.b = analyticsData;
        this.f50307c = businessLine;
        this.f50308d = cVar;
        this.f50314j = p0.e(new Pair("id", eVar.j()));
        this.f50315k = LazyKt.lazy(new j(this, 0));
        this.f50316l = LazyKt.lazy(new j(this, 1));
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = this.f50312h;
        this.f50317m = (dVar == null || (facetA = dVar.a()) == null || (title = facetA.getTitle()) == null) ? eVar.k() : title;
    }

    public final in.swiggy.android.filters.databinding.b a() {
        in.swiggy.android.filters.databinding.b bVar = this.n;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public final void b() {
        RequestContextMetadata contextMetadata;
        boolean z = this.f50313i;
        kotlin.jvm.functions.c cVar = this.f50308d;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.f50306a;
        if (!z) {
            in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) eVar.e().get(0);
            f(dVar, 1);
            cVar.invoke(dVar, a().f10142e, Boolean.FALSE);
            return;
        }
        cVar.invoke(null, a().f10142e, Boolean.TRUE);
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            if (!eVar.e().isEmpty() && (contextMetadata = ((in.swiggy.android.tejas.feature.listing.facets.model.d) eVar.e().get(0)).getContextMetadata()) != null) {
                contextMetadata.getRequestId();
            }
            if (iIntValue != 9999) {
                ((in.swiggy.android.tejas.feature.listing.facets.model.d) eVar.e().get(iIntValue)).getClass();
            }
            d().d(d().s(analyticsData.getScreenName(), analyticsData.getClickObjectName(), analyticsData.getValue(), iIntValue, analyticsData.getContext(), analyticsData.getExtraData()));
        }
    }

    public final in.swiggy.android.dls.filterchip.dropdown.f c(Context context) {
        String strK = this.f50306a.k();
        TextColor textColor = (this.f50313i && this.f50307c == BusinessLine.Dineout) ? TextColor.TEXT_COLOR_BUTTON_SELECTED : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextStyle textStyle = TextStyle.BODY2_MEDIUM;
        z zVarD = androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.filters.g.item_facet_group, null, false, null);
        zVarD.getClass();
        this.n = (in.swiggy.android.filters.databinding.b) zVarD;
        a().Z(this);
        a().x.setText(strK);
        a().x.setTextColor(textColor);
        a().x.setTextStyle(textStyle);
        boolean z = this.f50313i;
        View view = a().f10142e;
        view.getClass();
        return new in.swiggy.android.dls.filterchip.dropdown.f(z, view, new in.swiggy.android.dls.a(strK, e().getString(in.swiggy.android.filters.h.clearall)), true);
    }

    public final in.swiggy.android.analytics.interfaces.a d() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50310f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k e() {
        in.swiggy.android.mvvm.services.k kVar = this.f50309e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void f(in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2) {
        String string;
        AnalyticsData analyticsData = dVar.getAnalyticsData();
        if (analyticsData == null) {
            AnalyticsData analyticsData2 = this.b;
            if (analyticsData2 != null) {
                String string2 = e().getString(in.swiggy.android.filters.h.filter);
                String title = dVar.a().getTitle();
                string2.getClass();
                title.getClass();
                try {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("facetName", string2);
                    jsonObject.addProperty("facetValue", title);
                    string = jsonObject.toString();
                    string.getClass();
                } catch (JSONException e2) {
                    w.g(e2.getMessage());
                    string = "-";
                }
                analyticsData = analyticsData2.copyWithModifiedValue(string);
            } else {
                analyticsData = null;
            }
        }
        if (analyticsData != null) {
            d().d(d().s(analyticsData.getScreenName(), analyticsData.getClickObjectName(), analyticsData.getValue(), i2, analyticsData.getContext(), analyticsData.getExtraData()));
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        RequestContextMetadata contextMetadata;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.f50306a;
        Iterator it = eVar.e().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((in.swiggy.android.tejas.feature.listing.facets.model.d) next).a().getSelected());
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) next;
        this.f50312h = dVar;
        this.f50313i = dVar != null;
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            if (!eVar.e().isEmpty() && (contextMetadata = ((in.swiggy.android.tejas.feature.listing.facets.model.d) eVar.e().get(0)).getContextMetadata()) != null) {
                contextMetadata.getRequestId();
            }
            d().a(d().s(analyticsData.getScreenName(), analyticsData.getImpressionObjectName(), analyticsData.getValue(), iIntValue, analyticsData.getContext(), analyticsData.getExtraData()));
        }
    }
}
