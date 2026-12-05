package in.swiggy.android.instamart_widgets.inlinebanner;

import android.content.SharedPreferences;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.listeners.l;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_widgets.inlinebanner.usecase.h;
import in.swiggy.android.instamart_widgets.inlinebanner.usecase.i;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerEntity;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerWidgetType;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.searchresultskit.interfaces.c, in.swiggy.android.searchresultskit.interfaces.b, g, n, in.swiggy.android.instamart_widgets_kit.pdp.a, w {
    public final ObservableInt A;
    public final Lazy A0;
    public final boolean B;
    public final boolean C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public String O;
    public String P;
    public final String Q;
    public final String R;
    public Integer S;
    public Integer T;
    public final LinkedHashMap U;
    public boolean V;
    public boolean W;
    public f0 X;
    public final Lazy Y;
    public final ArrayList Z;
    public in.swiggy.android.commonsui.lifecycle.a c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InlineBannerEntity f54638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f54639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f54640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f54641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f54642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f54643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f54644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f54645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f54646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IFeatureFlags f54647m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public final Lazy p0;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public in.swiggy.android.listingkit.handlers.c v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public final in.swiggy.android.tejas.im.inlinebanner.data.a z;

    public d(InlineBannerEntity inlineBannerEntity, BusinessLine businessLine, String str, k kVar, AnalyticsData analyticsData, Function0 function0, HashMap map, HashMap map2, int i2, IFeatureFlags iFeatureFlags) {
        LinkedHashMap linkedHashMap;
        Map<String, String> extraData;
        inlineBannerEntity.getClass();
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f54638d = inlineBannerEntity;
        this.f54639e = businessLine;
        this.f54640f = str;
        this.f54641g = kVar;
        this.f54642h = analyticsData;
        this.f54643i = function0;
        this.f54644j = map;
        this.f54645k = map2;
        this.f54646l = i2;
        this.f54647m = iFeatureFlags;
        in.swiggy.android.tejas.im.inlinebanner.data.a data = inlineBannerEntity.getData();
        this.z = data;
        final int i3 = 0;
        this.A = new ObservableInt(0);
        final int i4 = 1;
        this.B = data.getViewType() == ItemWidgetType.VIEW_TYPE_HORIZONTAL_ITEM_TILE || data.getViewType() == ItemWidgetType.VIEW_TYPE_FULL_WIDTH_HORIZONTAL_ITEM;
        List items = inlineBannerEntity.getData().getItems();
        this.C = (items != null ? items.size() : 0) == 1;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i5 = i3;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i6 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i6 == 1) {
                            return new i(aVar10);
                        }
                        if (i6 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i5 = 9;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i7 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i7 == 1) {
                            return new i(aVar10);
                        }
                        if (i7 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i6 = 10;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i7 = i6;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i8 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i8 == 1) {
                            return new i(aVar10);
                        }
                        if (i8 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i7 = 11;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i8 = i7;
                d dVar = this.b;
                switch (i8) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i9 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i9 == 1) {
                            return new i(aVar10);
                        }
                        if (i9 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i8 = 12;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i9 = i8;
                d dVar = this.b;
                switch (i9) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i10 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i10 == 1) {
                            return new i(aVar10);
                        }
                        if (i10 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i9 = 13;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i10 = i9;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i11 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i11 == 1) {
                            return new i(aVar10);
                        }
                        if (i11 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i10 = i4;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i11 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i11 == 1) {
                            return new i(aVar10);
                        }
                        if (i11 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i10 = 2;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i11 = i10;
                d dVar = this.b;
                switch (i11) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i12 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i12 == 1) {
                            return new i(aVar10);
                        }
                        if (i12 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i11 = 3;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i12 = i11;
                d dVar = this.b;
                switch (i12) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i13 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i13 == 1) {
                            return new i(aVar10);
                        }
                        if (i13 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i12 = 4;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i13 = i12;
                d dVar = this.b;
                switch (i13) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i14 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i14 == 1) {
                            return new i(aVar10);
                        }
                        if (i14 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i13 = 5;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i14 = i13;
                d dVar = this.b;
                switch (i14) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i15 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i15 == 1) {
                            return new i(aVar10);
                        }
                        if (i15 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = 0;
        this.T = 0;
        if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap(extraData);
            linkedHashMap.put("widgetId", inlineBannerEntity.getWidgetId());
        }
        this.U = linkedHashMap;
        final int i14 = 6;
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i15 = i14;
                d dVar = this.b;
                switch (i15) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i16 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i16 == 1) {
                            return new i(aVar10);
                        }
                        if (i16 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        this.Z = new ArrayList();
        final int i15 = 7;
        this.p0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i16 = i15;
                d dVar = this.b;
                switch (i16) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i17 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i17 == 1) {
                            return new i(aVar10);
                        }
                        if (i17 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
        final int i16 = 8;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA action;
                String text;
                int i17 = i16;
                d dVar = this.b;
                switch (i17) {
                    case 0:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.HEADER_STRIP);
                    case 1:
                        return Boolean.valueOf((StringsKt.T(((in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a()).f59431a) && ((CTA) dVar.I.getF87262a()) == null) ? false : true);
                    case 2:
                        Lazy lazy = dVar.G;
                        dagger.a aVar = dVar.o;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        j jVar = (j) obj;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        dagger.a aVar2 = dVar.u;
                        if (aVar2 != null) {
                            return j.a(jVar, businessLine2, Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).b) - ((in.swiggy.android.mxn.grid.nativemxn.c) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54662f.getF87262a()).f59439d), Integer.valueOf(dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_144dp)), false, false, 992);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        int iN = dVar.f54641g.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                        dagger.a aVar3 = dVar.o;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return j.a((j) obj2, BusinessLine.Instamart, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 992);
                    case 4:
                        int iN2 = dVar.f54641g.n(in.swiggy.android.instamart_widgets.c.inline_banner_anchor_image_size);
                        dagger.a aVar4 = dVar.o;
                        if (aVar4 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        return j.a((j) obj3, BusinessLine.Instamart, Integer.valueOf(iN2), Integer.valueOf(iN2), false, false, 992);
                    case 5:
                        IFeatureFlags iFeatureFlags2 = dVar.f54647m;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 6:
                        dagger.a aVar5 = dVar.n;
                        if (aVar5 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        dagger.a aVar6 = dVar.q;
                        if (aVar6 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar6.get();
                        dagger.a aVar7 = dVar.r;
                        if (aVar7 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar7.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj5);
                    case 7:
                        dagger.a aVar8 = dVar.x;
                        if (aVar8 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar8.get()).f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 8:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(dVar.f54647m, dVar.Z));
                    case 9:
                        return Boolean.valueOf(dVar.S3().n() == InlineBannerWidgetType.SPONSORED);
                    case 10:
                        dagger.a aVar9 = dVar.y;
                        if (aVar9 == null) {
                            Intrinsics.l("inlineBannerWidgetUseCaseFactory");
                            throw null;
                        }
                        h hVar = (h) aVar9.get();
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar10 = dVar.z;
                        hVar.getClass();
                        aVar10.getClass();
                        int i18 = in.swiggy.android.instamart_widgets.inlinebanner.usecase.g.f54670a[aVar10.getWidgetType().ordinal()];
                        if (i18 == 1) {
                            return new i(aVar10);
                        }
                        if (i18 == 2) {
                            return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.b(aVar10, hVar.f54671a);
                        }
                        p.j();
                        return null;
                    case 11:
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar11 = dVar.z;
                        GridLayout layout = aVar11.getLayout();
                        ItemStyle itemStyle = aVar11.getItemStyle();
                        dagger.a aVar12 = dVar.u;
                        if (aVar12 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj6 = aVar12.get();
                        obj6.getClass();
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.e(layout, itemStyle, (in.swiggy.android.commons.utils.contextservice.c) obj6, dVar.f54641g);
                    case 12:
                        GridHeaderData gridHeaderDataP = dVar.S3().p();
                        dagger.a aVar13 = dVar.u;
                        if (aVar13 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Object obj7 = aVar13.get();
                        obj7.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataP, (in.swiggy.android.commons.utils.contextservice.c) obj7);
                    default:
                        GridHeaderData gridHeaderDataP2 = dVar.S3().p();
                        if (gridHeaderDataP2 == null || (action = gridHeaderDataP2.getAction()) == null || (text = action.getText()) == null || StringsKt.T(text)) {
                            return null;
                        }
                        return action;
                }
            }
        });
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void C(String str) {
        this.O = str;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String H1() {
        return this.Q;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String L0() {
        return this.R;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.b
    public final void M(Integer num) {
        this.T = num;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String Q() {
        return this.P;
    }

    public final void R3(AnalyticsData analyticsData) {
        String strValueOf;
        String strValueOf2;
        if (analyticsData == null) {
            return;
        }
        Map<String, String> extraData = analyticsData.getExtraData();
        Map linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new HashMap();
        Integer num = this.S;
        if (num == null || (strValueOf = String.valueOf(num.intValue())) == null) {
            strValueOf = "-";
        }
        linkedHashMap.put("absPos", strValueOf);
        Integer num2 = this.T;
        if (num2 == null || (strValueOf2 = String.valueOf(num2.intValue())) == null) {
            strValueOf2 = "-";
        }
        linkedHashMap.put("relPos", strValueOf2);
        linkedHashMap.put("widgetId", this.f54638d.getWidgetId());
        linkedHashMap.put("IM", "IM");
        dagger.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
        if (strF != null) {
        }
        HashMap map = this.f54644j;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Function0 function0 = this.f54643i;
        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
        if (arrayList != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
        }
        dagger.a aVar2 = this.p;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar2.get();
        String screenName = analyticsData.getScreenName();
        String str = screenName == null ? "-" : screenName;
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String str2 = impressionObjectName == null ? "-" : impressionObjectName;
        String str3 = this.P;
        String str4 = str3 == null ? "-" : str3;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        in.swiggy.android.analytics.gtm.c cVarS = aVar3.s(str, str2, str4, iIntValue, context == null ? "-" : context, linkedHashMap);
        dagger.a aVar4 = this.p;
        if (aVar4 != null) {
            ((in.swiggy.android.analytics.interfaces.a) aVar4.get()).a(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    public final in.swiggy.android.instamart_widgets.inlinebanner.usecase.c S3() {
        return (in.swiggy.android.instamart_widgets.inlinebanner.usecase.c) this.F.getF87262a();
    }

    public final void T3() {
        if (this.W) {
            return;
        }
        this.W = true;
        R3(S3().l());
        for (in.swiggy.android.mvvm.base.a aVar : this.Z) {
            in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar2 = aVar instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar : null;
            if (aVar2 != null) {
                aVar2.q();
            }
        }
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.b
    public final void U() {
        String strValueOf;
        String strValueOf2;
        String str = "-";
        LinkedHashMap linkedHashMap = this.U;
        if (linkedHashMap != null) {
            Integer num = this.T;
            if (num == null || (strValueOf2 = String.valueOf(num.intValue())) == null) {
                strValueOf2 = "-";
            }
        }
        if (linkedHashMap != null) {
            Integer num2 = this.S;
            if (num2 != null && (strValueOf = String.valueOf(num2.intValue())) != null) {
                str = strValueOf;
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        if (i2 < 50 || this.V) {
            return;
        }
        if (((Boolean) this.N.getF87262a()).booleanValue()) {
            in.swiggy.android.commonsui.lifecycle.a aVar = this.c0;
            if (!(aVar != null ? aVar.f32296a : true)) {
                return;
            }
        }
        this.V = true;
        R3(this.f54642h);
        T3();
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        dagger.a aVar = this.t;
        if (aVar == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        ((l) aVar.get()).getClass();
        l.a(this.Z, z);
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String i2() {
        return this.O;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.b
    public final void n0(Integer num) {
        this.S = num;
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.Z) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void o1(String str) {
        this.P = str;
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        if (this.V) {
            return;
        }
        this.V = true;
        R3(this.f54642h);
        T3();
    }
}
