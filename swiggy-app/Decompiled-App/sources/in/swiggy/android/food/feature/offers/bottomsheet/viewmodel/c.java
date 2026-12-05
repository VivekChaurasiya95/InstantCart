package in.swiggy.android.food.feature.offers.bottomsheet.viewmodel;

import android.content.Context;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.discovery.utils.PrimaryFilterSource;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.f;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.g;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.h;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.android.widget.primaryfilters.internal.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.commonsui.ui.base.b implements in.swiggy.android.listingkit.handlers.c {
    public final j0 A;
    public final MutableLiveData B;
    public final MutableLiveData C;
    public e D;
    public final l E;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f50808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f50810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0 f50811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f50812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f50813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.primaryfilter.c f50814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f50815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f50816m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final GridLayoutOrientation t;
    public final ObservableInt u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final Lazy y;
    public int z;

    public c(k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, c0 c0Var, in.swiggy.android.commons.utils.a aVar2) {
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        c0Var.getClass();
        aVar2.getClass();
        this.f50808e = kVar;
        this.f50809f = aVar;
        this.f50810g = cVar;
        this.f50811h = c0Var;
        this.f50812i = aVar2;
        this.f50813j = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 19));
        this.f50815l = new ObservableArrayList();
        this.f50816m = new ObservableField(new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15));
        this.n = new ObservableField();
        TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
        this.o = new ObservableField(textStyleV2);
        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
        this.p = new ObservableField(textColor);
        this.q = new ObservableField();
        this.r = new ObservableField(textStyleV2);
        this.s = new ObservableField(textColor);
        this.t = GridLayoutOrientation.HORIZONTAL_VERTICAL;
        this.u = new ObservableInt(2);
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.v = new ObservableField(fValueOf);
        this.w = new ObservableField(fValueOf);
        this.x = new ObservableField(new a(2, 0, 0));
        this.y = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(24));
        this.z = -1;
        this.A = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.B = mutableLiveData;
        this.C = mutableLiveData;
        this.E = new l(this, 2);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if (aVar instanceof e) {
            e eVar = (e) aVar;
            int i2 = eVar.f76437l;
            boolean z = i2 <= this.z;
            this.B.setValue(new in.swiggy.android.commons.utils.l(new b(cVar, eVar, z, z ? PrimaryFilterSource.SELECTED_PRIMARY_FILTER_SOURCE_HALFCARD_INLINE_MODE.toString() : PrimaryFilterSource.SELECTED_PRIMARY_FILTER_SOURCE_HALFCARD_MODE.toString(), String.valueOf(i2))));
            e eVar2 = this.D;
            if (eVar2 != null) {
                eVar2.t();
            }
            eVar.s();
            n.w(ViewModelKt.getViewModelScope(this), null, null, new PCFilterSeeAllViewModel$onItemAction$1(this, null), 3);
        }
    }

    public final MutableLiveData U3() {
        return this.C;
    }

    public final float V3() {
        return ((Number) this.f50813j.getF87262a()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:200:0x030f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0405  */
    /* JADX WARN: Code duplicated, block: B:213:0x040a  */
    /* JADX WARN: Code duplicated, block: B:216:0x0410  */
    /* JADX WARN: Code duplicated, block: B:218:0x0414  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r33v2 */
    public final void W3(in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar) {
        String screenName;
        ?? r33;
        Throwable th;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar2;
        Object objF;
        boolean z;
        e fVar;
        AnalyticsData analyticsDataB;
        Map<String, String> extraData;
        AnalyticsData analyticsDataB2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVarA;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.b bVarC;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVarE;
        f fVarA;
        LabelFont labelFontC;
        DlsFontV2 dlsFontV2B0;
        LabelFont labelFontE;
        DlsFontV2 dlsFontV2B1;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarD;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarD2;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarD3;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC;
        PaddingInfo paddingInfoA;
        Float start;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC2;
        PaddingInfo paddingInfoA2;
        Float top;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.b bVarC2;
        GridLayout gridLayoutB;
        ContainerStyle containerStyle;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVarE2;
        f fVarA2;
        g gVarH;
        f fVarA3;
        g gVarH2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVarA2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.b bVarC3;
        GridLayout gridLayoutB2;
        this.f50814k = cVar;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVarE3 = cVar.e();
        int columns = (dVarE3 == null || (fVarA3 = dVarE3.a()) == null || (gVarH2 = fVarA3.h()) == null || (cVarA2 = gVarH2.a()) == null || (bVarC3 = cVarA2.c()) == null || (gridLayoutB2 = bVarC3.b()) == null) ? 2 : gridLayoutB2.getColumns();
        ObservableInt observableInt = this.u;
        observableInt.f(columns);
        int i3 = observableInt.b;
        int i4 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
        k kVar = this.f50808e;
        this.x.f(new a(i3, kVar.n(i4), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar3 = this.f50814k;
        Throwable th2 = null;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVarA3 = (cVar3 == null || (dVarE2 = cVar3.e()) == null || (fVarA2 = dVarE2.a()) == null || (gVarH = fVarA2.h()) == null) ? null : gVarH.a();
        Padding containerPadding = (cVarA3 == null || (bVarC2 = cVarA3.c()) == null || (gridLayoutB = bVarC2.b()) == null || (containerStyle = gridLayoutB.getContainerStyle()) == null) ? null : containerStyle.getContainerPadding();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) this.f50810g).f31949a;
        this.f50816m.f(new in.swiggy.dls.common_component_kit.model.l(com.google.android.play.core.appupdate.b.Q(left, context), com.google.android.play.core.appupdate.b.Q(containerPadding != null ? containerPadding.getTop() : 0.0f, context), com.google.android.play.core.appupdate.b.Q(containerPadding != null ? containerPadding.getRight() : 0.0f, context), com.google.android.play.core.appupdate.b.Q(containerPadding != null ? containerPadding.getBottom() : 0.0f, context)));
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarD4 = cVarA3 != null ? cVarA3.d() : null;
        this.w.f(Float.valueOf(com.google.android.play.core.appupdate.b.Q((cVarD4 == null || (dVarC2 = cVarD4.c()) == null || (paddingInfoA2 = dVarC2.a()) == null || (top = paddingInfoA2.getTop()) == null) ? 0.0f : top.floatValue(), context)));
        if (cVarD4 != null && (dVarC = cVarD4.c()) != null && (paddingInfoA = dVarC.a()) != null && (start = paddingInfoA.getStart()) != null) {
            fFloatValue = start.floatValue();
        }
        this.v.f(Float.valueOf(com.google.android.play.core.appupdate.b.Q(fFloatValue, context)));
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar4 = this.f50814k;
        this.n.f((cVar4 == null || (cVarD3 = cVar4.d()) == null) ? null : cVarD3.h());
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar5 = this.f50814k;
        this.q.f((cVar5 == null || (cVarD2 = cVar5.d()) == null) ? null : cVarD2.g());
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar6 = this.f50814k;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC3 = (cVar6 == null || (cVarD = cVar6.d()) == null) ? null : cVarD.c();
        this.o.f((dVarC3 == null || (labelFontE = dVarC3.e()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontE, null)) == null) ? null : i.l0(dlsFontV2B1));
        String strD = dVarC3 != null ? dVarC3.d() : null;
        if (strD == null || StringsKt.T(strD)) {
            strD = "text_color_high_emphasis";
        }
        int iF = in.swiggy.android.dlsutils.e.f(strD, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.p.f(in.swiggy.android.dlsutils.e.g(iF, textColor));
        this.r.f((dVarC3 == null || (labelFontC = dVarC3.c()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontC, null)) == null) ? null : i.l0(dlsFontV2B0));
        String strB = dVarC3 != null ? dVarC3.b() : null;
        if (strB == null || StringsKt.T(strB)) {
            strB = "text_color_med_emphasis";
        }
        this.s.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strB, "button_background_primary"), textColor));
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar7 = this.f50814k;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVarE4 = cVar7 != null ? cVar7.e() : null;
        if (dVarE4 == null) {
            return;
        }
        this.z = dVarE4.a().e();
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar8 = this.f50814k;
        List listC = (cVar8 == null || (dVarE = cVar8.e()) == null || (fVarA = dVarE.a()) == null) ? null : fVarA.c();
        h hVarJ = dVarE4.a().j();
        String id = hVarJ != null ? hVarJ.getId() : null;
        int i5 = ((id == null || id.length() == 0) ? 1 : 0) ^ 1;
        ArrayList arrayList3 = new ArrayList();
        g gVarH3 = dVarE4.a().h();
        FavouriteItemStyle favouriteItemStyleA = (gVarH3 == null || (cVarA = gVarH3.a()) == null || (bVarC = cVarA.c()) == null) ? null : bVarC.a();
        Dimension width = favouriteItemStyleA != null ? favouriteItemStyleA.getWidth() : null;
        Dimension height = favouriteItemStyleA != null ? favouriteItemStyleA.getHeight() : null;
        if (listC != null) {
            int i6 = 0;
            for (Object obj : listC) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    Throwable th3 = th2;
                    a0.p();
                    throw th3;
                }
                in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj;
                in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar9 = this.f50814k;
                if (cVar9 == null || (analyticsDataB2 = cVar9.b()) == null || (screenName = analyticsDataB2.getScreenName()) == null) {
                    screenName = "";
                }
                String str = screenName;
                String strG = eVar2.g();
                int i8 = i5 + i6;
                String strN = eVar2.n();
                in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar10 = this.f50814k;
                if (cVar10 == null || (analyticsDataB = cVar10.b()) == null || (extraData = analyticsDataB.getExtraData()) == null) {
                    r33 = th2;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
                    linkedHashMap.put("visible_on", "halfcard");
                    r33 = linkedHashMap;
                }
                AnalyticsData analyticsData = new AnalyticsData(str, strG, strN, "impression-primary-filter-item", "click-primary-filter-item", Integer.valueOf(i8), null, r33, 64, null);
                in.swiggy.android.listingkit.utils.c cVar11 = new in.swiggy.android.listingkit.utils.c(this.f50810g, width, height, dVarE4.a().l(), dVarE4.a().g(), true, 64);
                Dimension dimension = width;
                Dimension dimension2 = height;
                if (eVar2.d() == FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE || eVar2.c()) {
                    th = th2;
                    arrayList = arrayList3;
                    i2 = i7;
                } else {
                    in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar12 = this.f50814k;
                    if ((cVar12 != null ? cVar12.f() : th2) == ViewType.VIEW_TYPE_SQUARE_WITH_TICK) {
                        arrayList2 = arrayList3;
                        i2 = i7;
                        th = th2;
                        eVar = eVar2;
                        int iV3 = (int) (V3() * cVar11.d());
                        int iV4 = (int) (V3() * cVar11.c());
                        boolean zN = dVarE4.a().n();
                        String strF = dVarE4.a().f();
                        String strG2 = eVar.g();
                        WidgetTheme widgetThemeM = dVarE4.a().m();
                        cVar2 = this.f50814k;
                        if (cVar2 != null) {
                            objF = cVar2.f();
                        } else {
                            objF = th;
                        }
                        if (objF == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fVar = new in.swiggy.android.widget.primaryfilters.internal.f(eVar, this.f50810g, this.f50808e, this.f50809f, iV3, iV4, this, analyticsData, zN, false, false, i2, strF, strG2, this.f50812i, 1, widgetThemeM, z, 1024);
                    } else {
                        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar13 = this.f50814k;
                        if ((cVar13 != null ? cVar13.f() : th2) == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED) {
                            arrayList2 = arrayList3;
                            i2 = i7;
                            th = th2;
                            eVar = eVar2;
                            int iV5 = (int) (V3() * cVar11.d());
                            int iV6 = (int) (V3() * cVar11.c());
                            boolean zN2 = dVarE4.a().n();
                            String strF2 = dVarE4.a().f();
                            String strG3 = eVar.g();
                            WidgetTheme widgetThemeM2 = dVarE4.a().m();
                            cVar2 = this.f50814k;
                            if (cVar2 != null) {
                                objF = cVar2.f();
                            } else {
                                objF = th;
                            }
                            if (objF == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED) {
                                z = true;
                            } else {
                                z = false;
                            }
                            fVar = new in.swiggy.android.widget.primaryfilters.internal.f(eVar, this.f50810g, this.f50808e, this.f50809f, iV5, iV6, this, analyticsData, zN2, false, false, i2, strF2, strG3, this.f50812i, 1, widgetThemeM2, z, 1024);
                        } else {
                            in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar14 = this.f50814k;
                            Object objF2 = cVar14 != null ? cVar14.f() : th2;
                            Object obj2 = ViewType.VIEW_TYPE_TABBED_UI;
                            ArrayList arrayList4 = arrayList3;
                            in.swiggy.android.commons.utils.contextservice.c cVar15 = this.f50810g;
                            Throwable th4 = th2;
                            eVar = eVar2;
                            k kVar2 = this.f50808e;
                            if (objF2 == obj2) {
                                i2 = i7;
                                th = th4;
                                arrayList2 = arrayList4;
                                fVar = new in.swiggy.android.widget.primaryfilters.internal.c(eVar, cVar15, kVar2, this.f50809f, (int) (V3() * cVar11.d()), (int) (V3() * cVar11.c()), this, analyticsData, dVarE4.a().n(), false, false, i2, dVarE4.a().f(), eVar.g(), this.f50812i, 1, dVarE4.a().m(), 263168);
                            } else {
                                i2 = i7;
                                arrayList2 = arrayList4;
                                th = th4;
                                fVar = new e(eVar, cVar15, kVar2, this.f50809f, (int) (V3() * cVar11.d()), (int) (V3() * cVar11.c()), this, analyticsData, dVarE4.a().n(), false, false, i2, dVarE4.a().f(), eVar.g(), this.f50812i, 1, dVarE4.a().m(), 263168);
                            }
                        }
                    }
                    arrayList = arrayList2;
                    arrayList.add(fVar);
                    if (eVar.p()) {
                        this.D = fVar;
                    }
                }
                i6 = i2;
                arrayList3 = arrayList;
                th2 = th;
                width = dimension;
                height = dimension2;
            }
        }
        ObservableArrayList observableArrayList = this.f50815l;
        observableArrayList.clear();
        observableArrayList.addAll(arrayList3);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
    }
}
