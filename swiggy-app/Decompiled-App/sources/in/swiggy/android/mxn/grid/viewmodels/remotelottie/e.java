package in.swiggy.android.mxn.grid.viewmodels.remotelottie;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.swiggy.gandalf.widgets.v2.GradientType;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.multicreative.LottieBehaviour;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class e extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements h, in.swiggy.dls.componentkit.scenes.b {
    public final Function0 A;
    public final Lazy A0;
    public final boolean A1;
    public final AnalyticsData B;
    public final float C;
    public final Lazy C0;
    public final ThemeType C1;
    public final float D;
    public final float E;
    public final float F;
    public final String G;
    public d0 H;
    public io.reactivex.d I;
    public in.swiggy.android.cappingsdk.b J;
    public w K;
    public IFeatureFlags L;
    public in.swiggy.android.listingkit.handlers.c M;
    public in.swiggy.android.mxn_common.helpers.d N;
    public p O;
    public j P;
    public i Q;
    public final String R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy T1;
    public final io.reactivex.disposables.a U;
    public final ObservableField U1;
    public final ObservableField V;
    public final ObservableField V1;
    public final Lazy W;
    public final ObservableField W1;
    public final io.reactivex.disposables.a X;
    public final ObservableField X1;
    public boolean Y;
    public final ObservableField Y1;
    public final boolean Z;
    public final boolean Z1;
    public final a a2;
    public final ObservableField b2;
    public final ObservableBoolean c0;
    public final HashMap c1;
    public final String c2;
    public final String d2;
    public final String e1;
    public final int e2;
    public final int f2;
    public final String g1;
    public final ObservableInt g2;
    public final ObservableInt h2;
    public final ObservableField i2;
    public final ObservableField j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RemoteLottieEntity f59694k;
    public final String k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59695l;
    public final String l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59696m;
    public final int m2;
    public final kotlin.jvm.functions.d n;
    public final String n2;
    public final String o;
    public final Lazy o2;
    public final String p;
    public final Lazy p0;
    public final String p1;
    public final Lazy p2;
    public final in.swiggy.android.analytics.newrelic.b q;
    public final in.swiggy.android.dogallery.ui.a q2;
    public final SharedPreferences r;
    public final in.swiggy.android.mvvm.viewmodels.address.e r2;
    public final String s;
    public final in.swiggy.android.commons.utils.contextservice.c t;
    public final String u;
    public final BusinessLine v;
    public final int w;
    public final int x;
    public final String x1;
    public final Map y;
    public final boolean y1;
    public final GridItemOrdering z;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v65, types: [in.swiggy.android.mxn.grid.viewmodels.remotelottie.a] */
    public e(RemoteLottieEntity remoteLottieEntity, int i2, int i3, kotlin.jvm.functions.d dVar, String str, String str2, int i4, String str3, in.swiggy.android.analytics.interfaces.a aVar, k kVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, String str4, in.swiggy.android.commons.utils.contextservice.c cVar, String str5, BusinessLine businessLine, int i5, int i6, Map map, GridItemOrdering gridItemOrdering, Function0 function0, AnalyticsData analyticsData, CornerRadius cornerRadius) {
        String clickObjectName;
        String upperCase;
        int i7;
        CTA cta;
        String link;
        CTA cta2;
        String text;
        String value;
        String context;
        String value2;
        String impressionObjectName;
        dVar.getClass();
        str.getClass();
        str3.getClass();
        aVar.getClass();
        kVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        str4.getClass();
        cVar.getClass();
        businessLine.getClass();
        String str6 = (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? "impression-image-card-item" : impressionObjectName;
        String id = (analyticsData == null || (value2 = analyticsData.getValue()) == null) ? remoteLottieEntity.getData().getId() : value2;
        String str7 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? str2 : context;
        if (businessLine != BusinessLine.Instamart) {
            clickObjectName = "click-image-card-item";
        } else if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "click-banner";
        }
        super(aVar, str6, id, str7, clickObjectName, (analyticsData == null || (value = analyticsData.getValue()) == null) ? remoteLottieEntity.getData().getId() : value, str2, i4);
        this.f59694k = remoteLottieEntity;
        this.f59695l = i2;
        this.f59696m = i3;
        this.n = dVar;
        this.o = str;
        this.p = str3;
        this.q = bVar;
        this.r = sharedPreferences;
        this.s = str4;
        this.t = cVar;
        this.u = str5;
        this.v = businessLine;
        this.w = i5;
        this.x = i6;
        this.y = map;
        this.z = gridItemOrdering;
        this.A = function0;
        this.B = analyticsData;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.C = cornerRadius != null ? in.swiggy.android.utils.k.d(cornerRadius.getTopLeft(), cVar) : 0.0f;
        this.D = cornerRadius != null ? in.swiggy.android.utils.k.d(cornerRadius.getTopRight(), cVar) : 0.0f;
        this.E = cornerRadius != null ? in.swiggy.android.utils.k.d(cornerRadius.getBottomLeft(), cVar) : 0.0f;
        this.F = cornerRadius != null ? in.swiggy.android.utils.k.d(cornerRadius.getBottomRight(), cVar) : f2;
        this.G = "GridItemRemoteLottieViewModel";
        this.R = remoteLottieEntity.getData().getFallbackImage();
        final Object[] objArr = 0 == true ? 1 : 0;
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i8 = objArr;
                e eVar = this.b;
                switch (i8) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str8 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str8, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str9 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str9);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str9, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        final int i8 = 3;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i9 = i8;
                e eVar = this.b;
                switch (i9) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str8 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str8, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str9 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str9);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str9, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.U = new io.reactivex.disposables.a();
        this.V = new ObservableField();
        final int i9 = 4;
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i10 = i9;
                e eVar = this.b;
                switch (i10) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str8 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str8, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str9 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str9);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str9, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.X = new io.reactivex.disposables.a();
        final int i10 = 1;
        boolean z = remoteLottieEntity.getData().getLottieBehaviour() != LottieBehaviour.PLAY_ON_CLICK;
        this.Z = z;
        this.c0 = new ObservableBoolean(z);
        this.p0 = LazyKt.lazy(new c(kVar, this));
        final int i11 = 5;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i12 = i11;
                e eVar = this.b;
                switch (i12) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str8 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str8, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str9 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str9);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str9, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        final int i12 = 6;
        this.C0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i13 = i12;
                e eVar = this.b;
                switch (i13) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str8 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str8, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str9 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str9);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str9, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.c1 = p0.e(new Pair("widgetId", str), new Pair("bannerId", remoteLottieEntity.getData().getId()));
        BottomOverlay bottomOverlay = remoteLottieEntity.getData().getBottomOverlay();
        String str8 = "";
        String title = (bottomOverlay == null || (title = bottomOverlay.getTitle()) == null) ? "" : title;
        this.e1 = title;
        BottomOverlay bottomOverlay2 = remoteLottieEntity.getData().getBottomOverlay();
        String subtitle = (bottomOverlay2 == null || (subtitle = bottomOverlay2.getSubtitle()) == null) ? "" : subtitle;
        this.g1 = subtitle;
        BottomOverlay bottomOverlay3 = remoteLottieEntity.getData().getBottomOverlay();
        if (bottomOverlay3 == null || (cta2 = bottomOverlay3.getCta()) == null || (text = cta2.getText()) == null) {
            upperCase = "";
        } else {
            upperCase = text.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        this.p1 = upperCase;
        BottomOverlay bottomOverlay4 = remoteLottieEntity.getData().getBottomOverlay();
        if (bottomOverlay4 != null && (cta = bottomOverlay4.getCta()) != null && (link = cta.getLink()) != null) {
            str8 = link;
        }
        this.x1 = str8;
        this.y1 = upperCase.length() > 0 && str8.length() > 0 && title.length() > 0;
        this.A1 = subtitle.length() > 0;
        BottomOverlay bottomOverlay5 = remoteLottieEntity.getData().getBottomOverlay();
        this.C1 = (bottomOverlay5 != null ? bottomOverlay5.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK ? ThemeType.DARK : ThemeType.LIGHT;
        this.T1 = LazyKt.lazy(new c(this, kVar));
        this.U1 = new ObservableField();
        this.V1 = new ObservableField();
        this.W1 = new ObservableField();
        this.X1 = new ObservableField();
        this.Y1 = new ObservableField(Boolean.FALSE);
        this.Z1 = remoteLottieEntity.getData().getClusterThemeType() != ClusterThemeType.THEME_TYPE_INVALID;
        final int i13 = 7;
        this.a2 = new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i14 = i13;
                e eVar = this.b;
                switch (i14) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str9 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str9, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str10 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str10);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str10, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        };
        this.b2 = new ObservableField();
        AccessibilityData accessibility = remoteLottieEntity.getData().getAccessibility();
        this.c2 = accessibility != null ? accessibility.getAltText() : null;
        AccessibilityData accessibility2 = remoteLottieEntity.getData().getAccessibility();
        this.d2 = accessibility2 != null ? accessibility2.getAltTextCta() : null;
        int i14 = d.f59693a[remoteLottieEntity.getData().getRemoteLottieProperties().getRepeatMode().ordinal()];
        final int i15 = 2;
        if (i14 == 1) {
            i7 = 2;
        } else {
            if (i14 != 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            i7 = 1;
        }
        this.e2 = i7;
        this.f2 = remoteLottieEntity.getData().getRemoteLottieProperties().getRepeatCount();
        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.g2 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(115.0f, context2));
        this.h2 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(165.0f, context2));
        this.i2 = new ObservableField();
        this.j2 = new ObservableField();
        this.k2 = "image_card";
        this.l2 = remoteLottieEntity.getData().getId();
        this.m2 = i4;
        this.n2 = "collection";
        this.o2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i16 = i10;
                e eVar = this.b;
                switch (i16) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str9 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str9, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str10 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str10);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str10, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.p2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.remotelottie.a
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Uri uri;
                String queryParameter;
                int i16 = i15;
                e eVar = this.b;
                switch (i16) {
                    case 0:
                        j jVar = eVar.P;
                        if (jVar != null) {
                            return j.a(jVar, eVar.v, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 1:
                        in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = eVar.Q0();
                        List<DynamicInfoV2> dynamicInfoV2 = eVar.f59694k.getData().getDynamicInfoV2();
                        BusinessLine businessLine2 = eVar.v;
                        dVarQ0.getClass();
                        return in.swiggy.android.widget.multisizemxn.item.d.b(dynamicInfoV2, businessLine2);
                    case 2:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strV0 = eVar.V0();
                        String str9 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f59694k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(strV0, str9, extraData);
                    case 3:
                        i iVar = eVar.Q;
                        if (iVar != null) {
                            return i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 4:
                        return eVar.X0().e(eVar.v, null, eVar.p);
                    case 5:
                        String lottieUrl = eVar.f59694k.getData().getLottieUrl();
                        if (StringsKt.T(lottieUrl) || (uri = Uri.parse(lottieUrl)) == null || (queryParameter = uri.getQueryParameter("dark")) == null || StringsKt.T(queryParameter)) {
                            return lottieUrl;
                        }
                        if (eVar.v == BusinessLine.Dineout && eVar.X0().i()) {
                            return queryParameter;
                        }
                        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!Intrinsics.e((String) obj, "dark")) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str10 : arrayList) {
                            List<String> queryParameters = uri.getQueryParameters(str10);
                            queryParameters.getClass();
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderClearQuery.appendQueryParameter(str10, (String) it.next());
                            }
                        }
                        String string = builderClearQuery.build().toString();
                        string.getClass();
                        return string;
                    case 6:
                        if (eVar.v != BusinessLine.Instamart) {
                            return null;
                        }
                        return new in.swiggy.android.analytics.newrelic.c(eVar.q, "mxn_grid_lottie", eVar.o, eVar.p, eVar.f59694k.getData().getId());
                    default:
                        RemoteLottieEntity remoteLottieEntity2 = eVar.f59694k;
                        if (remoteLottieEntity2.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            eVar.Y = false;
                            eVar.P0(remoteLottieEntity2.getData().getCtaAction());
                        }
                        return Unit.f87273a;
                }
            }
        });
        this.q2 = new in.swiggy.android.dogallery.ui.a(this, 21);
        this.r2 = new in.swiggy.android.mvvm.viewmodels.address.e(this, i9);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final Integer F() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.k2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    public final void M0() {
        Q0().a();
    }

    public final void P0(CTA cta) {
        String type;
        String strN;
        String pixelClickUrl;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData;
        String strU0 = U0();
        Lazy lazy = this.p2;
        if (strU0 != null) {
            ((Map) lazy.getF87262a()).putAll(o0.b(new Pair("order_id", strU0)));
        }
        AnalyticsData analyticsData = this.B;
        Map linkedHashMap = (analyticsData == null || (analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams((Map) lazy.getF87262a())) == null || (extraData = analyticsDataCopyWithExtraParams.getExtraData()) == null) ? (Map) lazy.getF87262a() : new LinkedHashMap(extraData);
        GridItemOrdering gridItemOrdering = this.z;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        linkedHashMap.getClass();
        BusinessLine businessLine = this.v;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMap, this.y, businessLine, this.f69576h, this.w, this.x, gridItemOrdering2, this.A);
        linkedHashMap.putAll((Map) this.o2.getF87262a());
        super.Z0(linkedHashMap);
        String str = this.o;
        super.p3(str, null, null, linkedHashMap);
        RemoteLottieEntity remoteLottieEntity = this.f59694k;
        ThirdPartyAdsTracker thirdPartyAdsTracker = remoteLottieEntity.getData().getThirdPartyAdsTracker();
        String str2 = this.p;
        if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
            in.swiggy.android.mxn_common.helpers.d dVar = this.N;
            if (dVar == null) {
                Intrinsics.l("thirdPartyAdsTrackerManager");
                throw null;
            }
            dVar.b(pixelClickUrl, remoteLottieEntity.getData().getId(), str2);
        }
        if (cta != null && (type = cta.getType()) != null) {
            CTA ctaAction = remoteLottieEntity.getData().getCtaAction();
            if (ctaAction == null || (strN = ctaAction.getLink()) == null) {
                strN = "";
            }
            if (StringsKt.K(strN, "SWIGGY_ONE", false)) {
                strN = com.airbnb.lottie.compose.a.n(strN.concat(StringsKt.K(strN, "?", false) ? "&" : "?"), "source_widget_type=", str, "&source_banner_id=", remoteLottieEntity.getData().getId());
            }
            this.n.invoke(type, strN, null, in.swiggy.android.widget.instamart.item.kit.a.a(businessLine, null, linkedHashMap, str2));
        }
        in.swiggy.android.cappingsdk.b bVar = this.J;
        if (bVar == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        bVar.c(CappingMode.CLICK, x());
        if (remoteLottieEntity.getData().getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
            this.b2.f(null);
            if (remoteLottieEntity.getData().getClusterThemeType() != ClusterThemeType.THEME_TYPE_INVALID) {
                Boolean bool = Boolean.FALSE;
                ObservableField observableField = this.Y1;
                observableField.f(bool);
                observableField.f(Boolean.TRUE);
            }
        }
    }

    public in.swiggy.android.widget.multisizemxn.item.d Q0() {
        return (in.swiggy.android.widget.multisizemxn.item.d) this.T1.getF87262a();
    }

    public ObservableBoolean R0() {
        return this.c0;
    }

    public final RemoteLottieEntity T0() {
        return this.f59694k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.n2;
    }

    public String U0() {
        return this.u;
    }

    public String V0() {
        return this.s;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.m2);
    }

    public final d0 X0() {
        d0 d0Var = this.H;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public void Y0() {
        io.reactivex.d dVar = this.I;
        if (dVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        this.U.b(dVar.k(new in.swiggy.android.menupage.provider.c(new b(this, 0), 12)));
    }

    public final void a1(GradientStyle gradientStyle, boolean z) {
        GradientDrawable.Orientation orientation;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.t;
        if (z) {
            this.g2.f(gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), cVar) : 0);
        } else {
            this.h2.f(gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), cVar) : 0);
        }
        List colors = gradientStyle != null ? gradientStyle.getColors() : null;
        Integer numValueOf = gradientStyle != null ? Integer.valueOf(gradientStyle.getAngle()) : null;
        ArrayList arrayList = new ArrayList();
        if (colors != null) {
            Iterator it = colors.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        }
        int iIntValue = (((numValueOf != null ? numValueOf.intValue() : 270) % 360) + 360) % 360;
        if (iIntValue == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (iIntValue == 45) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (iIntValue == 90) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (iIntValue == 135) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if (iIntValue == 180) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (iIntValue == 225) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (iIntValue != 270) {
            orientation = iIntValue != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayList));
        gradientDrawable.setShape(0);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        if (z) {
            this.i2.f(layerDrawable);
        } else {
            this.j2.f(layerDrawable);
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        String strW;
        super.init();
        Y0();
        w wVar = this.K;
        if (wVar == null) {
            Intrinsics.l("lowEndDeviceLottieFallbackUtils");
            throw null;
        }
        this.U1.f(Boolean.valueOf(wVar.a()));
        IFeatureFlags iFeatureFlags = this.L;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        this.V1.f(Boolean.valueOf(in.swiggy.android.perfmetrics.utils.b.f62146a.a(iFeatureFlags)));
        RemoteLottieEntity remoteLottieEntity = this.f59694k;
        String fallbackImage = remoteLottieEntity.getData().getFallbackImage();
        String str = "";
        if (fallbackImage != null) {
            if (fallbackImage.length() > 0) {
                BusinessLine businessLine = BusinessLine.Dineout;
                BusinessLine businessLine2 = this.v;
                strW = ((in.swiggy.android.commons.utils.contextservice.b) this.t).w(this.f59696m, this.f59695l, businessLine2, fallbackImage, this.c1, businessLine2 == businessLine && X0().i(), false);
            } else {
                strW = "";
            }
            if (strW != null) {
                str = strW;
            }
        }
        this.W1.f(str);
        BusinessLine businessLine3 = BusinessLine.Dineout;
        BusinessLine businessLine4 = this.v;
        boolean z = businessLine4 == businessLine3 && X0().i();
        p pVar = this.O;
        if (pVar == null) {
            Intrinsics.l("lottieThumbnailUtils");
            throw null;
        }
        this.X1.f(pVar.a(remoteLottieEntity.getData().getThumbnail(), this.f59696m, this.f59695l, remoteLottieEntity.getData().getShouldShowThumbnail(), this.v, z, z && X0().h()));
        if (remoteLottieEntity.getData().getOverlay() != null) {
            this.V.f(in.swiggy.android.listingkit.e.A(remoteLottieEntity.getData().getOverlay()));
        }
        String fallbackImage2 = remoteLottieEntity.getData().getFallbackImage();
        if (fallbackImage2 == null || StringsKt.T(fallbackImage2)) {
            in.swiggy.android.analytics.newrelic.d.b(this.q, "mxn_grid_lottie", remoteLottieEntity.getData().getLottieUrl(), this.o, this.p, businessLine4.name(), remoteLottieEntity.getData().getId());
        }
        Map<Integer, GradientStyle> mapOfGradientStyle = remoteLottieEntity.getData().getMapOfGradientStyle();
        a1(mapOfGradientStyle != null ? mapOfGradientStyle.get(Integer.valueOf(GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a)) : null, true);
        Map<Integer, GradientStyle> mapOfGradientStyle2 = remoteLottieEntity.getData().getMapOfGradientStyle();
        a1(mapOfGradientStyle2 != null ? mapOfGradientStyle2.get(Integer.valueOf(GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a)) : null, false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        String str;
        if ((!this.f69577i || this.f69578j) && (str = this.b) != null && (!StringsKt.T(str))) {
            Map map2 = (Map) this.p2.getF87262a();
            if (map != null) {
                map2.putAll(map);
            }
            GridItemOrdering gridItemOrdering = this.z;
            if (gridItemOrdering == null) {
                gridItemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            GridItemOrdering gridItemOrdering2 = gridItemOrdering;
            map2.getClass();
            BusinessLine businessLine = this.v;
            businessLine.getClass();
            gridItemOrdering2.getClass();
            in.swiggy.android.dovoucher.di.a.C(map2, this.y, businessLine, this.f69576h, this.w, this.x, gridItemOrdering2, this.A);
            map2.putAll((Map) this.o2.getF87262a());
            String str2 = this.f69571c;
            String str3 = str2 == null ? "-" : str2;
            int i2 = this.f69576h + 1;
            String str4 = this.f69572d;
            this.f69570a.a(this.f69570a.s(this.p, str, str3, i2, str4 == null ? "-" : str4, map2));
            this.f69577i = true;
        }
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final ThemeType n0() {
        return (ThemeType) this.W.getF87262a();
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final ObservableField o0() {
        return this.V;
    }

    public final void onClick() {
        RemoteLottieEntity remoteLottieEntity = this.f59694k;
        if (remoteLottieEntity.getData().getLottieBehaviour() != LottieBehaviour.PLAY_ON_CLICK) {
            P0(remoteLottieEntity.getData().getCtaAction());
        } else {
            this.b2.f(Boolean.TRUE);
            this.Y = true;
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        this.X.dispose();
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.h
    public final void r0() {
        io.reactivex.disposables.a aVar = this.U;
        if (aVar == null) {
            aVar = null;
        }
        if (aVar != null) {
            aVar.dispose();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.l2;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        RemoteLottieEntity remoteLottieEntity = this.f59694k;
        String id = remoteLottieEntity.getData().getId();
        String entityType = remoteLottieEntity.getData().getEntityType();
        if (entityType == null) {
            entityType = "";
        }
        return new in.swiggy.android.cappingsdk.a(id, entityType, remoteLottieEntity.getData().getFrequencyCapping(), false);
    }

    public /* synthetic */ e(RemoteLottieEntity remoteLottieEntity, int i2, int i3, kotlin.jvm.functions.d dVar, String str, String str2, int i4, String str3, in.swiggy.android.analytics.interfaces.a aVar, k kVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, String str4, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, int i5, int i6, Map map, GridItemOrdering gridItemOrdering, Function0 function0, ThemeInfo themeInfo, CornerRadius cornerRadius, int i7) {
        this(remoteLottieEntity, i2, i3, dVar, str, str2, i4, str3, aVar, kVar, bVar, sharedPreferences, (i7 & 4096) != 0 ? "null" : str4, cVar, null, businessLine, i5, i6, map, gridItemOrdering, function0, null, (i7 & 33554432) != 0 ? null : cornerRadius);
    }
}
