package in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.moengage.pushbase.internal.r;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.container.model.ImageToolTip;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.search.suggestions.model.BadgeTypeV2;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.m;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends i {
    public static int B3 = -1;
    public final Lazy A2;
    public final Lazy A3;
    public final Lazy B2;
    public dagger.a C2;
    public in.swiggy.android.analytics.impl.a D2;
    public final ObservableInt E2;
    public final Lazy F2;
    public final ObservableInt G2;
    public final ObservableInt H2;
    public final ObservableInt I2;
    public final Lazy J2;
    public final Lazy K2;
    public final ObservableInt L2;
    public final ObservableInt M2;
    public final ObservableField N2;
    public final ObservableInt O2;
    public final ObservableInt P2;
    public final ObservableInt Q2;
    public final ObservableField R2;
    public final ObservableField S2;
    public final Boolean T2;
    public final ObservableField U2;
    public final ObservableField V2;
    public final ObservableField W2;
    public String X2;
    public final ObservableField Y2;
    public final ObservableField Z2;
    public final ObservableBoolean a3;
    public final ObservableField b3;
    public final ObservableField c3;
    public final ObservableField d3;
    public final ObservableInt e3;
    public final ObservableInt f3;
    public final ObservableInt g3;
    public final ObservableInt h3;
    public final ObservableInt i3;
    public final ObservableInt j3;
    public final ObservableInt k3;
    public final ObservableInt l3;
    public final ObservableBoolean m3;
    public final ObservableBoolean n3;
    public final long o3;
    public final long p3;
    public final Lazy q3;
    public final Lazy r3;
    public final Lazy s3;
    public final Lazy t3;
    public final Lazy u3;
    public boolean v3;
    public boolean w3;
    public final int x2;
    public boolean x3;
    public final String y2;
    public final Lazy y3;
    public final boolean z2;
    public final Lazy z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:18:0x018e  */
    public f(final in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, int i2, int i3, int i4, BusinessLine businessLine, String str) {
        long jLongValue;
        ContainerAnimation containerAnimationA;
        Long startDelay;
        ContainerAnimation containerAnimationA2;
        super(fVar, i4, businessLine, str, (Function0) null, 48);
        fVar.getClass();
        businessLine.getClass();
        str.getClass();
        this.x2 = i3;
        this.y2 = str;
        final int i5 = 1;
        final int i6 = 0;
        this.z2 = businessLine == BusinessLine.Dineout;
        this.A2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i7 = i6;
                boolean z = false;
                f fVar2 = this.b;
                switch (i7) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.f58703a.a().w();
                        if (eVarW != null && (containerBackgroundB = eVarW.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        final int i7 = 2;
        this.B2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i8 = i7;
                boolean z = false;
                f fVar2 = this.b;
                switch (i8) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.f58703a.a().w();
                        if (eVarW != null && (containerBackgroundB = eVarW.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        this.E2 = new ObservableInt(i2);
        final int i8 = 3;
        this.F2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i9 = i8;
                boolean z = false;
                f fVar2 = this.b;
                switch (i9) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.f58703a.a().w();
                        if (eVarW != null && (containerBackgroundB = eVarW.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        this.G2 = new ObservableInt(0);
        this.H2 = new ObservableInt(0);
        this.I2 = new ObservableInt(0);
        final int i9 = 4;
        this.J2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i10 = i9;
                boolean z = false;
                f fVar2 = this.b;
                switch (i10) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.f58703a.a().w();
                        if (eVarW != null && (containerBackgroundB = eVarW.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        final int i10 = 5;
        this.K2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i11 = i10;
                boolean z = false;
                f fVar2 = this.b;
                switch (i11) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.f58703a.a().w();
                        if (eVarW != null && (containerBackgroundB = eVarW.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        this.L2 = new ObservableInt(0);
        this.M2 = new ObservableInt(0);
        this.N2 = new ObservableField();
        int i11 = 8;
        this.O2 = new ObservableInt(8);
        this.P2 = new ObservableInt(8);
        this.Q2 = new ObservableInt(8);
        this.R2 = new ObservableField();
        this.S2 = new ObservableField(new in.swiggy.android.dls.cardcontainer.a(l.b, in.swiggy.android.dls.cardcontainer.f.f44052m, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        this.T2 = fVar.a().W();
        this.U2 = new ObservableField("");
        this.V2 = new ObservableField(TextColor.COLOR_POSITIVE);
        this.W2 = new ObservableField(Boolean.FALSE);
        this.X2 = "";
        this.Y2 = new ObservableField();
        this.Z2 = new ObservableField();
        this.a3 = new ObservableBoolean(false);
        this.b3 = new ObservableField();
        this.c3 = new ObservableField();
        this.d3 = new ObservableField();
        this.e3 = new ObservableInt(8);
        this.f3 = new ObservableInt(8);
        this.g3 = new ObservableInt(8);
        this.h3 = new ObservableInt(8);
        this.i3 = new ObservableInt(-2);
        this.j3 = new ObservableInt(8);
        this.k3 = new ObservableInt(8);
        this.l3 = new ObservableInt(8);
        this.m3 = new ObservableBoolean(false);
        this.n3 = new ObservableBoolean(false);
        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar.a().w();
        long jLongValue2 = 0;
        if (eVarW == null || (containerAnimationA2 = eVarW.a()) == null || (duration = containerAnimationA2.getDuration()) == null) {
            jLongValue = 0;
        } else {
            Long duration = duration.longValue() < 0 ? null : duration;
            if (duration != null) {
                jLongValue = duration.longValue();
            } else {
                jLongValue = 0;
            }
        }
        this.o3 = jLongValue;
        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW2 = fVar.a().w();
        if (eVarW2 != null && (containerAnimationA = eVarW2.a()) != null && (startDelay = containerAnimationA.getStartDelay()) != null) {
            Long l2 = startDelay.longValue() >= 0 ? startDelay : null;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            }
        }
        this.p3 = jLongValue2;
        this.q3 = LazyKt.lazy(new x(fVar, i11));
        final int i12 = 6;
        this.r3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i13 = i12;
                boolean z = false;
                f fVar2 = this.b;
                switch (i13) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW3 = fVar2.f58703a.a().w();
                        if (eVarW3 != null && (containerBackgroundB = eVarW3.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        this.s3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                ContainerBackground containerBackgroundB;
                ImageToolTip imageToolTip;
                ContainerBackground containerBackgroundB2;
                ImageToolTip imageToolTip2;
                int i13 = i6;
                float width = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = fVar;
                f fVar3 = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = fVar3.P0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW3 = fVar2.a().w();
                        if (eVarW3 != null && (containerBackgroundB = eVarW3.b()) != null && (imageToolTip = containerBackgroundB.getImageToolTip()) != null) {
                            width = imageToolTip.getWidth();
                        }
                        iQ = com.google.android.play.core.appupdate.b.Q(width, ((in.swiggy.android.commons.utils.contextservice.b) cVarP0).f31949a);
                        break;
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVarP1 = fVar3.P0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW4 = fVar2.a().w();
                        if (eVarW4 != null && (containerBackgroundB2 = eVarW4.b()) != null && (imageToolTip2 = containerBackgroundB2.getImageToolTip()) != null) {
                            width = imageToolTip2.getHeight();
                        }
                        iQ = com.google.android.play.core.appupdate.b.Q(width, ((in.swiggy.android.commons.utils.contextservice.b) cVarP1).f31949a);
                        break;
                }
                return Integer.valueOf(iQ);
            }
        });
        this.t3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                ContainerBackground containerBackgroundB;
                ImageToolTip imageToolTip;
                ContainerBackground containerBackgroundB2;
                ImageToolTip imageToolTip2;
                int i13 = i5;
                float width = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = fVar;
                f fVar3 = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = fVar3.P0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW3 = fVar2.a().w();
                        if (eVarW3 != null && (containerBackgroundB = eVarW3.b()) != null && (imageToolTip = containerBackgroundB.getImageToolTip()) != null) {
                            width = imageToolTip.getWidth();
                        }
                        iQ = com.google.android.play.core.appupdate.b.Q(width, ((in.swiggy.android.commons.utils.contextservice.b) cVarP0).f31949a);
                        break;
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVarP1 = fVar3.P0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW4 = fVar2.a().w();
                        if (eVarW4 != null && (containerBackgroundB2 = eVarW4.b()) != null && (imageToolTip2 = containerBackgroundB2.getImageToolTip()) != null) {
                            width = imageToolTip2.getHeight();
                        }
                        iQ = com.google.android.play.core.appupdate.b.Q(width, ((in.swiggy.android.commons.utils.contextservice.b) cVarP1).f31949a);
                        break;
                }
                return Integer.valueOf(iQ);
            }
        });
        this.u3 = LazyKt.lazy(new e(fVar, this, businessLine));
        this.y3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContainerBackground containerBackgroundB;
                int i13 = i5;
                boolean z = false;
                f fVar2 = this.b;
                switch (i13) {
                    case 0:
                        if (fVar2.z2 && fVar2.a1().i()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        return fVar2.U0().f(in.swiggy.android.searchsuggestion.commons.b.offers_round_green);
                    case 2:
                        if (((Boolean) fVar2.A2.getF87262a()).booleanValue() && fVar2.a1().h()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    case 4:
                        return new ObservableInt(fVar2.x2);
                    case 5:
                        return new ObservableInt(com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar2.P0()).f31949a));
                    default:
                        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW3 = fVar2.f58703a.a().w();
                        if (eVarW3 != null && (containerBackgroundB = eVarW3.b()) != null) {
                            String lottieUrl = containerBackgroundB.getLottieUrl();
                            if (!StringsKt.T(lottieUrl)) {
                                Uri uri = Uri.parse(lottieUrl);
                                String queryParameter = uri.getQueryParameter("dark");
                                if (queryParameter == null || StringsKt.T(queryParameter)) {
                                    return lottieUrl;
                                }
                                if (((Boolean) fVar2.A2.getF87262a()).booleanValue()) {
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
                                for (String str2 : arrayList) {
                                    List<String> queryParameters = uri.getQueryParameters(str2);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str2, (String) it.next());
                                    }
                                }
                                String string = builderClearQuery.build().toString();
                                string.getClass();
                                return string;
                            }
                        }
                        return "";
                }
            }
        });
        this.z3 = LazyKt.lazy(new e(fVar, businessLine, this));
        this.A3 = LazyKt.lazy(new r(fVar, this, i4, 15));
    }

    public static String F1(String str, String str2, String str3) {
        Object failure;
        if (str != null && !StringsKt.T(str)) {
            return str;
        }
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        try {
            k kVar = Result.b;
            String queryParameter = Uri.parse(str3).getQueryParameter("metaMap");
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            if (queryParameter == null) {
                queryParameter = "";
            }
            kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) m.j(aVar.e(queryParameter)).get(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
            failure = lVar != null ? m.f(m.k(lVar)) : null;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (String) (failure instanceof Result.Failure ? null : failure);
    }

    public final ObservableField A1() {
        return this.U2;
    }

    public final ObservableField B1() {
        return this.V2;
    }

    public final ObservableInt D1() {
        return this.O2;
    }

    public final Drawable E1() {
        return (Drawable) this.y3.getF87262a();
    }

    public final String J1() {
        return (String) this.z3.getF87262a();
    }

    public final ObservableBoolean K1() {
        return this.a3;
    }

    public final ObservableInt L1() {
        return this.L2;
    }

    public final ObservableField M1() {
        return this.Y2;
    }

    public final ObservableField N1() {
        return this.W2;
    }

    public final ObservableInt P1() {
        return this.H2;
    }

    public final ObservableField R1() {
        return this.S2;
    }

    public final Boolean S1() {
        return this.T2;
    }

    public final boolean T1() {
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = this.f58703a;
        return g0.c(fVar.a().Q()).f79603d && fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_OUTLETS;
    }

    public final boolean U1() {
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = this.f58703a;
        return g0.c(fVar.a().Q()).f79603d && fVar.a().T() != SuggestionsType.SUGGESTION_TYPE_DINEOUT_OUTLETS;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    public final void Z1() {
        boolean z;
        CTA ctaI;
        String link;
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = this.f58703a;
        CTA ctaI2 = fVar.a().I();
        String link2 = ctaI2 != null ? ctaI2.getLink() : null;
        if (link2 != null && !StringsKt.T(link2)) {
            try {
                String queryParameter = Uri.parse(link2).getQueryParameter("subPage");
                if (queryParameter != null) {
                    z = queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT");
                }
            } catch (Exception unused) {
            }
        }
        CTA ctaI3 = fVar.a().I();
        if (ctaI3 == null) {
            return;
        }
        f2(ctaI3.getAnalytics(), z ? "click-auto-suggest-scan-qr-paybill" : "click-auto-suggest-paybill", new SearchSuggestionItemViewModelDineout$onSecondaryCtaClick$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = this.s;
        String strS = bVar.s();
        if (strS == null) {
            String strH = bVar.H();
            String strM = bVar.M();
            ctaI = fVar.a().I();
            if (ctaI != null) {
                link = ctaI.getLink();
            } else {
                link = null;
            }
            strS = F1(strH, strM, link);
            if (strS == null) {
                strS = "";
            }
        } else {
            if (StringsKt.T(strS)) {
                strS = null;
            }
            if (strS == null) {
                String strH2 = bVar.H();
                String strM2 = bVar.M();
                ctaI = fVar.a().I();
                if (ctaI != null) {
                    link = ctaI.getLink();
                } else {
                    link = null;
                }
                strS = F1(strH2, strM2, link);
                if (strS == null) {
                    strS = "";
                }
            }
        }
        if (!StringsKt.T(strS) && !z) {
            in.swiggy.android.analytics.impl.a aVar = this.D2;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            aVar.e(strS);
        }
        dagger.a aVar2 = this.C2;
        if (aVar2 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "DEEPLINK", ctaI3.getLink(), null, 4);
    }

    public final void a2() {
        CTA ctaR;
        String clickObjectName;
        Object obj = this.Z2.b;
        String str = (String) obj;
        if (str == null || StringsKt.T(str)) {
            obj = null;
        }
        String strP = (String) obj;
        if (strP == null || (ctaR = this.f58703a.a().R()) == null) {
            return;
        }
        AnalyticsData analyticsDataL = l();
        AnalyticsData analytics = ctaR.getAnalytics();
        if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
            clickObjectName = "click-view-all-restaurants";
        }
        f2(analyticsDataL, clickObjectName, new SearchSuggestionItemViewModelDineout$onTertiaryCtaClick$2$1$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
        String str2 = this.n2;
        if (!StringsKt.K(strP, "swiggy://stores/go", false)) {
            strP = androidx.camera.camera2.internal.l.p(strP, StringsKt.K(strP, "?", false) ? "&" : "?", "randomTrackingId=", str2);
        }
        dagger.a aVar = this.C2;
        if (aVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj2 = aVar.get();
        obj2.getClass();
        in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj2, ctaR.getType(), strP, null, 4);
    }

    public final void b2(boolean z, boolean z2) {
        this.j3.f(8);
        this.f3.f(0);
        this.h3.f((z || z2) ? 0 : 8);
        this.l3.f((!z2 || StringsKt.T((String) this.r3.getF87262a())) ? 8 : 0);
        if (!z2) {
            ObservableBoolean observableBoolean = this.m3;
            if (!observableBoolean.b) {
                observableBoolean.f(true);
            }
        }
        this.g3.f(z ? 0 : 8);
        this.k3.f((z || z2) ? 0 : 8);
        this.e3.f(0);
        if (this.v3) {
            return;
        }
        this.v3 = true;
        this.n3.f(true);
    }

    public final boolean h1() {
        ObservableField observableField = this.d3;
        if (((b) observableField.b) != null) {
            return true;
        }
        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = this.f58703a.a().w();
        in.swiggy.android.tejas.feature.search.suggestions.model.d dVarC = eVarW != null ? eVarW.c() : null;
        if (dVarC == null || dVarC.b().isEmpty()) {
            return false;
        }
        int i2 = B3;
        dagger.a aVar = this.C2;
        if (aVar != null) {
            observableField.f(new b(dVarC, this.y2, i2, aVar, k(), P0(), U0(), this.f58704c, d1()));
            return true;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final ObservableInt i1() {
        return this.I2;
    }

    @Override // in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String context;
        Integer position;
        String strValueOf;
        String value;
        SwiggyOneLogo swiggyOneLogoA;
        SwiggyOneLogo swiggyOneLogoA2;
        WidgetMargin margin;
        Padding padding;
        BackgroundDetailsV2 background;
        BorderStyleV2 borderStyle;
        super.init();
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.f44050k;
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = this.f58703a;
        ContainerStyleV2 containerStyleV2N = fVar2.a().n();
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = this.s;
        ObservableField observableField = this.S2;
        ObservableInt observableInt = this.O2;
        if (containerStyleV2N == null) {
            observableInt.f(8);
            observableField.f(new in.swiggy.android.dls.cardcontainer.a(l.b, in.swiggy.android.dls.cardcontainer.f.f44052m, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 40));
        } else if (fVar2.a().n() != null) {
            ContainerStyleV2 containerStyleV2N2 = fVar2.a().n();
            String color = (containerStyleV2N2 == null || (borderStyle = containerStyleV2N2.getBorderStyle()) == null) ? null : borderStyle.getColor();
            ContainerStyleV2 containerStyleV2N3 = fVar2.a().n();
            this.N2.f(in.swiggy.android.dlsutils.e.c((containerStyleV2N3 == null || (background = containerStyleV2N3.getBackground()) == null) ? null : background.getBackgroundColor(), "text_color_high_emphasis"));
            observableInt.f(0);
            float fQ = com.google.android.play.core.appupdate.b.Q(1.0f, ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a);
            if (bVar.q()) {
                observableField.f(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dlsutils.e.d(color, null, fQ, 2), fVar, new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), CardThemeColor.COLOR_BACKGROUND_PRIMARY, -1.0f, false, 32));
            } else {
                observableField.f(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dlsutils.e.d(color, null, fQ, 2), fVar, new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), CardThemeColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, -1.0f, false, 32));
            }
            ContainerStyleV2 containerStyleV2N4 = fVar2.a().n();
            if (containerStyleV2N4 != null && (padding = containerStyleV2N4.getPadding()) != null) {
                ((ObservableInt) this.F2.getF87262a()).f(com.google.android.play.core.appupdate.b.Q(padding.getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
                this.G2.f(com.google.android.play.core.appupdate.b.Q(padding.getRight(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
                this.H2.f(com.google.android.play.core.appupdate.b.Q(padding.getTop(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
                this.I2.f(com.google.android.play.core.appupdate.b.Q(padding.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
            }
            ContainerStyleV2 containerStyleV2N5 = fVar2.a().n();
            if (containerStyleV2N5 != null && (margin = containerStyleV2N5.getMargin()) != null) {
                ((ObservableInt) this.J2.getF87262a()).f(com.google.android.play.core.appupdate.b.Q(margin.getTop(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
                ((ObservableInt) this.K2.getF87262a()).f(com.google.android.play.core.appupdate.b.Q(margin.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
                this.L2.f(com.google.android.play.core.appupdate.b.Q(margin.getStart(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
                this.M2.f(com.google.android.play.core.appupdate.b.Q(margin.getEnd(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a));
            }
        }
        List listB = bVar.B();
        in.swiggy.android.tejas.feature.search.suggestions.model.h hVar = listB != null ? (in.swiggy.android.tejas.feature.search.suggestions.model.h) CollectionsKt.firstOrNull(listB) : null;
        String logo = (hVar == null || (swiggyOneLogoA2 = hVar.a()) == null) ? null : swiggyOneLogoA2.getLogo();
        if (logo != null && logo.length() != 0) {
            this.U2.f(in.swiggy.android.commons.utils.contextservice.c.l(P0(), U0().n(in.swiggy.android.commonsui.ui.g.dimen_12dp), 0, (hVar == null || (swiggyOneLogoA = hVar.a()) == null) ? null : swiggyOneLogoA.getLogo(), this.f58704c, 48));
        }
        String strD = hVar != null ? hVar.d() : null;
        if (strD != null && strD.length() != 0) {
            this.V2.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(hVar != null ? hVar.d() : null, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
        }
        this.Y2.f(g0.c(fVar2.a().Q()));
        CTA ctaR = fVar2.a().R();
        String link = ctaR != null ? ctaR.getLink() : null;
        this.Z2.f(link);
        this.a3.f(!(link == null || StringsKt.T(link)));
        AnalyticsData analyticsDataC = fVar2.a().c();
        String impressionObjectName = analyticsDataC != null ? analyticsDataC.getImpressionObjectName() : null;
        Map<String, String> extraData = analyticsDataC != null ? analyticsDataC.getExtraData() : null;
        if (B3 != -1) {
            if (extraData == null) {
                extraData = p0.c();
            }
            extraData = p0.l(extraData, new Pair("vertical_position_of_widget", String.valueOf(B3)));
        }
        String str = impressionObjectName == null ? "" : impressionObjectName;
        if (str.length() != 0) {
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            if (analyticsDataC == null || (screenName = analyticsDataC.getScreenName()) == null) {
                screenName = this.y2;
            }
            String str2 = screenName;
            String str3 = (analyticsDataC == null || (value = analyticsDataC.getValue()) == null) ? "" : value;
            String str4 = (analyticsDataC == null || (position = analyticsDataC.getPosition()) == null || (strValueOf = String.valueOf(position.intValue())) == null) ? "" : strValueOf;
            String str5 = (analyticsDataC == null || (context = analyticsDataC.getContext()) == null) ? "" : context;
            if (extraData == null) {
                extraData = new LinkedHashMap<>();
            }
            in.swiggy.android.analytics.gtm.c cVarI = aVarK.i(str2, str, str3, str4, str5, extraData);
            if (!this.x3) {
                k().a(cVarI);
                this.x3 = true;
            }
        }
        List listF = fVar2.a().f();
        in.swiggy.android.tejas.feature.search.suggestions.model.a aVar = listF != null ? (in.swiggy.android.tejas.feature.search.suggestions.model.a) CollectionsKt.firstOrNull(listF) : null;
        String strA = aVar != null ? aVar.a() : null;
        BadgeTypeV2 badgeTypeV2B = aVar != null ? aVar.b() : null;
        BadgeTypeV2 badgeTypeV2 = BadgeTypeV2.BADGE_TYPE_OVERLAY;
        ObservableField observableField2 = this.R2;
        ObservableInt observableInt2 = this.Q2;
        if (badgeTypeV2B != badgeTypeV2 || strA == null || strA.length() == 0) {
            observableInt2.f(8);
            observableField2.f("");
        } else {
            observableInt2.f(0);
            observableField2.f(in.swiggy.android.commons.utils.contextservice.c.l(P0(), -1, U0().n(in.swiggy.android.commonsui.ui.g.dimen_26dp), strA, this.f58704c, 48));
        }
        if (this.b3.b == null && this.c3.b == null && !this.w3) {
            in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = fVar2.a().w();
            boolean zH1 = h1();
            boolean z = (eVarW == null || !eVarW.e() || StringsKt.T(eVarW.d())) ? false : true;
            this.w3 = true;
            if (zH1 && z) {
                this.i3.f(U0().n(in.swiggy.android.commonsui.ui.g.dimen_290dp));
                b2(false, !StringsKt.T((String) this.r3.getF87262a()));
            } else if (zH1) {
                b2(false, false);
            }
        }
        boolean zQ = bVar.q();
        ObservableField observableField3 = this.r;
        ObservableInt observableInt3 = this.P2;
        if (zQ) {
            observableInt3.f(0);
            observableField3.f(TextColor.TEXT_COLOR_DISABLED);
        } else {
            observableInt3.f(8);
            observableField3.f(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        }
    }

    @Override // in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i
    public final String j() {
        return this.y2;
    }

    public final ObservableField k1() {
        return this.N2;
    }

    @Override // in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return (AnalyticsData) this.A3.getF87262a();
    }

    public final ObservableInt l1() {
        return this.Q2;
    }

    public final ObservableField m1() {
        return this.R2;
    }

    public final ObservableInt p1() {
        return this.M2;
    }

    public final ObservableInt q1() {
        return this.G2;
    }

    public final ObservableInt s1() {
        return this.P2;
    }

    public final ObservableInt u1() {
        return this.e3;
    }

    public final ObservableInt x1() {
        return this.E2;
    }

    public final ObservableField y1() {
        return this.c3;
    }

    public final ObservableInt z1() {
        return this.j3;
    }
}
