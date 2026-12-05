package in.swiggy.android.mxn.feature.home.offer;

import android.content.SharedPreferences;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.menucommons.datamodel.y;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.h;
import in.swiggy.android.mxn.n;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.operators.flowable.f0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public class d extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements in.swiggy.android.mvvm.recyclerview.adapter.f {
    public k A;
    public final Lazy A0;
    public SharedPreferences B;
    public f C;
    public final Lazy C0;
    public in.swiggy.android.menu.impl.a D;
    public in.swiggy.android.instamart.repository.k E;
    public dagger.a F;
    public final ObservableField G;
    public final ObservableField H;
    public final in.swiggy.android.tejas.feature.menu.offer.model.b I;
    public boolean J;
    public boolean K;
    public final ObservableField L;
    public final String M;
    public final String N;
    public final ObservableBoolean O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final ObservableField S;
    public final Lazy T;
    public long U;
    public final boolean V;
    public final boolean W;
    public final ObservableField X;
    public final ObservableBoolean Y;
    public final ObservableInt Z;
    public final CTA c0;
    public final Lazy c1;
    public final Lazy e1;
    public final ObservableField g1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f58990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f58991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.offer.model.c f58992m;
    public final int n;
    public final int o;
    public final int p;
    public LambdaSubscriber p0;
    public final ObservableField p1;
    public final String q;
    public final io.reactivex.internal.disposables.a r;
    public final WidgetVariant s;
    public final String t;
    public final String u;
    public final BusinessLine v;
    public final in.swiggy.android.widget.instamart.item.kit.b w;
    public final GridItemOrdering x;
    public final Lazy x1;
    public final Function0 y;
    public in.swiggy.android.commons.utils.contextservice.c z;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public d(in.swiggy.android.analytics.interfaces.a aVar, p pVar, int i2, in.swiggy.android.tejas.feature.menu.offer.model.c cVar, int i3, int i4, int i5, String str, io.reactivex.internal.disposables.a aVar2, WidgetVariant widgetVariant, String str2, String str3, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, GridItemOrdering gridItemOrdering, Function0 function0) {
        String context;
        String clickObjectName;
        String context2;
        String impressionObjectName;
        aVar.getClass();
        pVar.getClass();
        cVar.getClass();
        str.getClass();
        aVar2.getClass();
        str2.getClass();
        businessLine.getClass();
        AnalyticsData analyticsDataA = cVar.a().a();
        String str4 = (analyticsDataA == null || (impressionObjectName = analyticsDataA.getImpressionObjectName()) == null) ? "impression-bxgy-coupon" : impressionObjectName;
        String strO = cVar.a().o();
        String str5 = strO == null ? "" : strO;
        AnalyticsData analyticsDataA2 = cVar.a().a();
        String strValueOf = (analyticsDataA2 == null || (context2 = analyticsDataA2.getContext()) == null) ? String.valueOf(cVar.a().d()) : context2;
        AnalyticsData analyticsDataA3 = cVar.a().a();
        String str6 = (analyticsDataA3 == null || (clickObjectName = analyticsDataA3.getClickObjectName()) == null) ? "click-bxgy-coupon" : clickObjectName;
        String strO2 = cVar.a().o();
        String str7 = strO2 == null ? "" : strO2;
        AnalyticsData analyticsDataA4 = cVar.a().a();
        super(aVar, str4, str5, strValueOf, str6, str7, (analyticsDataA4 == null || (context = analyticsDataA4.getContext()) == null) ? String.valueOf(cVar.a().d()) : context, i2);
        this.f58990k = pVar;
        this.f58991l = i2;
        this.f58992m = cVar;
        this.n = i3;
        this.o = i4;
        this.p = i5;
        this.q = str;
        this.r = aVar2;
        this.s = widgetVariant;
        this.t = str2;
        this.u = str3;
        this.v = businessLine;
        this.w = bVar;
        this.x = gridItemOrdering;
        this.y = function0;
        final int i6 = 1;
        this.G = new ObservableField(1);
        this.H = new ObservableField(Boolean.FALSE);
        in.swiggy.android.tejas.feature.menu.offer.model.b bVarA = cVar.a();
        this.I = bVarA;
        this.J = true;
        bVarA.getClass();
        String strL = bVarA.l();
        j.C(Boolean.valueOf(strL == null || strL.length() == 0));
        this.L = new ObservableField();
        String strO3 = bVarA.o();
        this.M = (strO3 == null || StringsKt.T(strO3)) ? "" : l.o(bVarA.o(), " ");
        this.N = l.o(bVarA.q(), " ");
        this.O = new ObservableBoolean(com.google.android.play.core.appupdate.b.v0(bVarA.q()));
        final Object[] objArr = null == true ? 1 : 0;
        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = objArr;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI = bVar2.i();
                        int iN2 = (strI == null || strI.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i8 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i9 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i9);
                        int iN4 = dVar.R0().n(i8);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        this.Q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI = bVar2.i();
                        int iN2 = (strI == null || strI.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i8 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i9 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i9);
                        int iN4 = dVar.R0().n(i8);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        final int i7 = 2;
        this.R = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                d dVar = this.b;
                switch (i8) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI = bVar2.i();
                        int iN2 = (strI == null || strI.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i9 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i10 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i10);
                        int iN4 = dVar.R0().n(i9);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        this.S = new ObservableField("");
        final int i8 = 3;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                d dVar = this.b;
                switch (i9) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI = bVar2.i();
                        int iN2 = (strI == null || strI.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i10 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i11 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i11);
                        int iN4 = dVar.R0().n(i10);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        com.facebook.appevents.internal.e.Q(bVarA.m(), h.offers_orange_text);
        this.U = bVarA.d();
        this.V = bVarA.r();
        String strB = bVarA.b();
        this.W = j.C(Boolean.valueOf(strB == null || strB.length() == 0)) && this.U <= 0;
        this.X = new ObservableField();
        this.Y = new ObservableBoolean(this.U > 0);
        this.Z = new ObservableInt();
        String strI = bVarA.i();
        j.C(Boolean.valueOf(strI == null || strI.length() == 0));
        this.c0 = cVar.getCta();
        final int i9 = 4;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI2 = bVar2.i();
                        int iN2 = (strI2 == null || strI2.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i11 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i12 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i12);
                        int iN4 = dVar.R0().n(i11);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        final int i10 = 5;
        this.C0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                d dVar = this.b;
                switch (i11) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI2 = bVar2.i();
                        int iN2 = (strI2 == null || strI2.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i12 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i13 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i13);
                        int iN4 = dVar.R0().n(i12);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        final int i11 = 6;
        this.c1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                d dVar = this.b;
                switch (i12) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI2 = bVar2.i();
                        int iN2 = (strI2 == null || strI2.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i13 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i14 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i14);
                        int iN4 = dVar.R0().n(i13);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        final int i12 = 7;
        this.e1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                d dVar = this.b;
                switch (i13) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI2 = bVar2.i();
                        int iN2 = (strI2 == null || strI2.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i14 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i15 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i15);
                        int iN4 = dVar.R0().n(i14);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
        this.g1 = new ObservableField(0);
        this.p1 = new ObservableField(0);
        final int i13 = 8;
        this.x1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.offer.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                d dVar = this.b;
                switch (i14) {
                    case 0:
                        return dVar.O.b ? dVar.N : dVar.M;
                    case 1:
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return dVar.f58992m.a().f();
                        }
                        return null;
                    case 2:
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get())).a())) {
                            return LabelFont.V2Body1NeutralBold;
                        }
                        LabelFont labelFontG = dVar.f58992m.a().g();
                        return labelFontG == null ? LabelFont.V2Body1NeutralBold : labelFontG;
                    case 3:
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(dVar.I.c(), dVar.R0().a(h.description_default_color)));
                    case 4:
                        int iN = dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, iN, iN, dVar.I.i(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 5:
                        in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = dVar.I;
                        String strI2 = bVar2.i();
                        int iN2 = (strI2 == null || strI2.length() == 0) ? dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : dVar.R0().n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar.z;
                        if (cVar3 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.l(cVar3, iN2, iN2, bVar2.h(), null, 56);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 6:
                        int i15 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        int i16 = dVar.U0() ? in.swiggy.android.commonsui.ui.g.dimen_40dp : in.swiggy.android.commonsui.ui.g.dimen_36dp;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar.z;
                        if (cVar4 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iN3 = dVar.R0().n(i16);
                        int iN4 = dVar.R0().n(i15);
                        String strK = dVar.I.k();
                        if (strK == null) {
                            strK = "";
                        }
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN3, iN4, strK, null, 56);
                    case 7:
                        return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.P0().get()));
                    default:
                        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5 = dVar.f58992m;
                        String str8 = dVar.t;
                        String str9 = dVar.u;
                        AnalyticsData analyticsDataA5 = cVar5.a().a();
                        Map<String, String> extraData = analyticsDataA5 != null ? analyticsDataA5.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str8);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analyticsDataA6 = cVar5.a().a();
                        Map<String, String> extraData2 = analyticsDataA6 != null ? analyticsDataA6.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str9, str8, extraData2);
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return false;
    }

    public final void M0(AnalyticsData analyticsData) {
        int iR;
        boolean z;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        analyticsData.getClass();
        in.swiggy.android.tejas.feature.menu.offer.model.c cVar = this.f58992m;
        OfferHalfCardInfo offerHalfCardInfoB = cVar.b();
        BusinessLine businessLine = this.v;
        if (offerHalfCardInfoB != null) {
            OfferHalfCardInfo offerHalfCardInfoB2 = cVar.b();
            if (offerHalfCardInfoB2 != null) {
                offerHalfCardInfoB2.j(businessLine);
                this.f58990k.v(offerHalfCardInfoB2);
            }
        } else {
            CTA cta = this.c0;
            String link = cta != null ? cta.getLink() : null;
            if (link == null || link.length() == 0) {
                in.swiggy.android.menu.impl.a aVar = this.D;
                if (aVar != null) {
                    in.swiggy.android.tejas.feature.menu.offer.model.b bVar = this.I;
                    aVar.f56022a.setValue(new in.swiggy.android.commons.utils.l(new y(new PostableOfferRequest(bVar.j(), bVar.n(), this.M, bVar.p()))));
                }
            } else {
                String link2 = cta != null ? cta.getLink() : null;
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) P0().get())).a()) && link2 != null && (iR = StringsKt.R(link2, "webview_url=", 0, false, 6)) != -1) {
                    int i2 = iR + 12;
                    String strSubstring = link2.substring(i2);
                    try {
                        z = !Intrinsics.e(URLDecoder.decode(strSubstring, StandardCharsets.UTF_8.toString()), strSubstring);
                    } catch (Exception unused) {
                        z = false;
                    }
                    if (!z) {
                        link2 = l.o(link2.substring(0, i2), URLEncoder.encode(strSubstring, StandardCharsets.UTF_8.toString()));
                    }
                }
                in.swiggy.android.menu.impl.a aVar2 = this.D;
                if (aVar2 != null) {
                    aVar2.c(link2);
                }
            }
        }
        if (businessLine == BusinessLine.Instamart) {
            extraData = p0.s((Map) this.x1.getF87262a());
            in.swiggy.android.instamart.repository.k kVar = this.E;
            if (kVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strF = kVar.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            extraData.put("storeId", strF);
            extraData.put("bl", "IM");
            int iIntValue = getPosition().intValue();
            in.swiggy.android.widget.instamart.item.kit.b bVar2 = this.w;
            int i3 = bVar2.b;
            int i4 = bVar2.f74365a;
            GridItemOrdering gridItemOrdering = GridItemOrdering.ROW_WISE;
            businessLine.getClass();
            gridItemOrdering.getClass();
            in.swiggy.android.dovoucher.di.a.C(extraData, null, businessLine, iIntValue, i3, i4, gridItemOrdering, this.y);
        } else {
            AnalyticsData analyticsData2 = cVar.getAnalyticsData();
            if (analyticsData2 == null || (extraData2 = analyticsData2.getExtraData()) == null) {
                extraData = analyticsData.getExtraData();
                if (extraData == null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    extraData = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(this.u, this.t);
                }
            } else {
                extraData = extraData2;
            }
        }
        Map mapK = u.k(extraData);
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) P0().get())).a())) {
            mapK.put("rId", cVar.a().p());
            mapK.put(EntityTileTextContainer.TITLE, cVar.a().e());
            mapK.put("subTitle", cVar.a().b());
        }
        super.Z0(mapK);
    }

    public final dagger.a P0() {
        dagger.a aVar = this.F;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    public final String Q0() {
        return (String) this.P.getF87262a();
    }

    public final k R0() {
        k kVar = this.A;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void T0() {
        String strE;
        String strO;
        this.H.z(new in.swiggy.android.mvvm.viewmodels.j(this, 7));
        this.Z.f(R0().a(in.swiggy.android.commonsui.ui.f.blackGrape50));
        SharedPreferences sharedPreferences = this.B;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        long jU = j.U(3600L, sharedPreferences.getString("start_expiry_time_slot", "3600"));
        long j2 = this.U;
        ObservableField observableField = this.X;
        String str = this.M;
        if (this.V) {
            long j3 = j2 / 3600;
            long j4 = (j2 % 3600) / 60;
            long j5 = j2 % 60;
            if (StringsKt.T(str)) {
                observableField.f(String.format(R0().getString(n.new_loud_offer_expiry_string), Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3)));
            } else {
                observableField.f(String.format(R0().getString(n.cd_loud_offer_expiry_string), Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3)));
            }
            V0(true);
        } else if (1 > j2 || j2 > jU) {
            long j6 = jU + 1;
            if (j6 <= j2 && j2 < 86400) {
                observableField.f(R0().getString(n.expires_today));
            } else if (j6 > j2 || j2 >= 172800) {
                this.Y.f(false);
            } else {
                observableField.f(R0().getString(n.expires_in_one_today));
            }
        } else {
            V0(false);
        }
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_V3;
        WidgetVariant widgetVariant2 = this.s;
        in.swiggy.android.tejas.feature.menu.offer.model.b bVar = this.I;
        if (widgetVariant2 != widgetVariant || U0()) {
            strE = bVar.e();
        } else {
            String strE2 = bVar.e();
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase = strE2.toLowerCase(locale);
            lowerCase.getClass();
            strE = x.i(lowerCase);
        }
        this.L.f(strE);
        if (widgetVariant2 == widgetVariant) {
            strO = l.o((StringsKt.T(str) && StringsKt.T(this.N)) ? "" : " |  ", bVar.b());
        } else {
            strO = l.o(StringsKt.T(str) ? "" : " | ", bVar.b());
        }
        this.S.f(strO);
        boolean zU0 = U0();
        ObservableField observableField2 = this.p1;
        ObservableField observableField3 = this.g1;
        if (zU0) {
            observableField3.f(Integer.valueOf(R0().n(in.swiggy.android.commonsui.ui.g.dimen_32dp)));
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(R0(), in.swiggy.android.commonsui.ui.g.dimen_40dp, observableField2);
        } else {
            int iN = R0().n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
            observableField3.f(Integer.valueOf(iN));
            observableField2.f(Integer.valueOf(iN));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    public final boolean U0() {
        return ((Boolean) this.e1.getF87262a()).booleanValue();
    }

    public final void V0(boolean z) {
        this.Z.f(R0().a(h.orange_peel));
        int i2 = io.reactivex.d.f86431a;
        io.reactivex.disposables.b bVarK = new f0(io.reactivex.d.q(1L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b).i(io.reactivex.android.schedulers.b.a())).k(new in.swiggy.android.menupage.provider.c(new androidx.activity.compose.h(this, z, 2), 5));
        this.p0 = (LambdaSubscriber) bVarK;
        this.r.b(bVarK);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public Integer getPosition() {
        return Integer.valueOf(this.f58991l);
    }

    public String j() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        BusinessLine businessLine = BusinessLine.Instamart;
        String str = this.b;
        BusinessLine businessLine2 = this.v;
        boolean z = (businessLine2 == businessLine || str == null || !(StringsKt.T(str) ^ true)) ? false : true;
        boolean z2 = businessLine2 == businessLine;
        if (z || z2) {
            Lazy lazy = this.x1;
            Map map2 = (Map) lazy.getF87262a();
            if (map != null) {
                map2.putAll(map);
            }
            in.swiggy.android.instamart.repository.k kVar = this.E;
            if (kVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strF = kVar.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            map2.put("storeId", strF);
            if (businessLine2 == businessLine) {
                map2.put("bl", "IM");
            }
            int iIntValue = getPosition().intValue();
            in.swiggy.android.widget.instamart.item.kit.b bVar = this.w;
            int i2 = bVar.b;
            int i3 = bVar.f74365a;
            GridItemOrdering gridItemOrdering = this.x;
            if (gridItemOrdering == null) {
                gridItemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            GridItemOrdering gridItemOrdering2 = gridItemOrdering;
            businessLine2.getClass();
            gridItemOrdering2.getClass();
            in.swiggy.android.dovoucher.di.a.C(map2, null, businessLine2, iIntValue, i2, i3, gridItemOrdering2, this.y);
            String strJ = j();
            String str2 = str == null ? "-" : str;
            String str3 = this.f69571c;
            String str4 = str3 == null ? "-" : str3;
            int iIntValue2 = getPosition().intValue() + 1;
            String str5 = this.f69572d;
            in.swiggy.android.analytics.gtm.c cVarS = this.f69570a.s(strJ, str2, str4, iIntValue2, str5 != null ? str5 : "-", map2);
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) P0().get())).a())) {
                Map map3 = (Map) lazy.getF87262a();
                in.swiggy.android.tejas.feature.menu.offer.model.c cVar = this.f58992m;
                map3.put("rId", cVar.a().p());
                ((Map) lazy.getF87262a()).put(EntityTileTextContainer.TITLE, cVar.a().e());
                ((Map) lazy.getF87262a()).put("subTitle", cVar.a().b());
            }
            this.f69570a.a(cVarS);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
    }
}
