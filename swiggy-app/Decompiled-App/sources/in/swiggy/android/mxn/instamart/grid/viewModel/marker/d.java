package in.swiggy.android.mxn.instamart.grid.viewModel.marker;

import android.text.Html;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.j0;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.marker.model.MarkerInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.widget.commons.d {
    public static final Regex B;
    public static final Regex C;
    public static final Regex D;
    public final f A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MarkerInfo f59842a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f59843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f59846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f59847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.jvm.functions.d f59848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f59849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f59850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f59851k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f59852l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59853m;
    public final boolean n;
    public final Lazy o;
    public j p;
    public i q;
    public k r;
    public in.swiggy.android.analytics.interfaces.a s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public int v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    static {
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        B = new Regex("<li\\b[^>]*>", regexOption);
        C = new Regex("</li>", regexOption);
        D = new Regex("</?(?:ul|ol)\\b[^>]*>", regexOption);
    }

    public d(MarkerInfo markerInfo, AnalyticsData analyticsData, Function0 function0, int i2, int i3, int i4, boolean z, ObservableInt observableInt, ObservableArrayList observableArrayList, kotlin.jvm.functions.d dVar, Function1 function1, boolean z2) {
        markerInfo.getClass();
        observableInt.getClass();
        this.f59842a = markerInfo;
        this.b = analyticsData;
        this.f59843c = function0;
        this.f59844d = i3;
        this.f59845e = i4;
        this.f59846f = observableInt;
        this.f59847g = observableArrayList;
        this.f59848h = dVar;
        this.f59849i = function1;
        this.f59850j = z2;
        this.f59851k = markerInfo.getText();
        this.f59852l = markerInfo.getSubText();
        this.f59853m = i2;
        this.n = z;
        final int i5 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.grid.viewModel.marker.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar2 = this.b;
                switch (i6) {
                    case 0:
                        return Integer.valueOf(dVar2.f59850j ? j0.transparent : in.swiggy.dls.componentkit.d.white);
                    case 1:
                        return dVar2.f59842a.getSelectedIcon();
                    case 2:
                        return dVar2.f59842a.getUnSelectedIcon();
                    case 3:
                        j jVar = dVar2.p;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar2.q;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i6 = 1;
        this.t = new ObservableBoolean(observableArrayList != null);
        this.u = new ObservableBoolean(false);
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.grid.viewModel.marker.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                d dVar2 = this.b;
                switch (i7) {
                    case 0:
                        return Integer.valueOf(dVar2.f59850j ? j0.transparent : in.swiggy.dls.componentkit.d.white);
                    case 1:
                        return dVar2.f59842a.getSelectedIcon();
                    case 2:
                        return dVar2.f59842a.getUnSelectedIcon();
                    case 3:
                        j jVar = dVar2.p;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar2.q;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i7 = 2;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.grid.viewModel.marker.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                d dVar2 = this.b;
                switch (i8) {
                    case 0:
                        return Integer.valueOf(dVar2.f59850j ? j0.transparent : in.swiggy.dls.componentkit.d.white);
                    case 1:
                        return dVar2.f59842a.getSelectedIcon();
                    case 2:
                        return dVar2.f59842a.getUnSelectedIcon();
                    case 3:
                        j jVar = dVar2.p;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar2.q;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i8 = 3;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.grid.viewModel.marker.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                d dVar2 = this.b;
                switch (i9) {
                    case 0:
                        return Integer.valueOf(dVar2.f59850j ? j0.transparent : in.swiggy.dls.componentkit.d.white);
                    case 1:
                        return dVar2.f59842a.getSelectedIcon();
                    case 2:
                        return dVar2.f59842a.getUnSelectedIcon();
                    case 3:
                        j jVar = dVar2.p;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar2.q;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i9 = 4;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.grid.viewModel.marker.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                d dVar2 = this.b;
                switch (i10) {
                    case 0:
                        return Integer.valueOf(dVar2.f59850j ? j0.transparent : in.swiggy.dls.componentkit.d.white);
                    case 1:
                        return dVar2.f59842a.getSelectedIcon();
                    case 2:
                        return dVar2.f59842a.getUnSelectedIcon();
                    case 3:
                        j jVar = dVar2.p;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar2.q;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        this.A = new f(this, 6);
    }

    public final ArrayList F0() {
        ArrayList arrayList = new ArrayList();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            Iterator it = C.i(this.f59842a.getDescription()).iterator();
            while (it.hasNext()) {
                String string = Html.fromHtml(D.replace(B.replace(x.t(x.t(x.t(x.t((String) it.next(), "<strong>", "{{", true), "</strong>", "}}", true), "<b>", "{{", true), "</b>", "}}", true), ""), ""), 63).toString();
                if (string.length() > 0) {
                    in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                    eVar.i(string);
                    e eVar2 = new e(eVar);
                    arrayList.add(eVar2);
                    ref$ObjectRef.f87429a = eVar2;
                }
            }
        } catch (Exception unused) {
        }
        in.swiggy.android.mvvm.aarch.a aVar = (in.swiggy.android.mvvm.aarch.a) ref$ObjectRef.f87429a;
        if (aVar != null) {
            e eVar3 = aVar instanceof e ? (e) aVar : null;
            if (eVar3 != null) {
                eVar3.f59855e.f(true);
            }
        }
        return arrayList;
    }

    public final void I0(Map map, boolean z) {
        ArrayList arrayList;
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            HashMap map2 = new HashMap();
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            map2.putAll(extraData);
            map2.remove(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            if (map != null) {
                map2.putAll(map);
            }
            map2.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, this.f59851k);
            int i2 = this.f59844d + 1;
            if (i2 >= 0) {
                map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i2));
            }
            int i3 = this.f59845e;
            if (i3 > 0) {
                map2.put("vposw", String.valueOf(i3));
            }
            Function0 function0 = this.f59843c;
            if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((HashMap) it.next()).remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.utils.a.a().c(arrayList));
            }
            in.swiggy.android.analytics.interfaces.a aVar = this.s;
            if (z) {
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarL = aVar.l(analyticsData.getScreenName(), analyticsData.getImpressionObjectName(), "", "", map2);
                in.swiggy.android.analytics.interfaces.a aVar2 = this.s;
                if (aVar2 != null) {
                    aVar2.a(cVarL);
                    return;
                } else {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
            }
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarL2 = aVar.l(analyticsData.getScreenName(), analyticsData.getClickObjectName(), "", "", map2);
            in.swiggy.android.analytics.interfaces.a aVar3 = this.s;
            if (aVar3 != null) {
                aVar3.d(cVarL2);
            } else {
                Intrinsics.l("eventHandler");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f59850j) {
            return;
        }
        I0(null, true);
    }
}
