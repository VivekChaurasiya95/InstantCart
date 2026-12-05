package in.swiggy.android.feature.scenes.viewmodel;

import android.content.Context;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.g;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ColumnConfigV2;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2Entity;
import in.swiggy.android.tejas.commons.feature.events.grid.model.GridEntityTile;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.widget.commons.d;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.dls.componentkit.util.c;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements j {
    public final int A;
    public final int B;
    public final int C;
    public final c D;
    public final ObservableField E;
    public final a F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ContainerWithElementsV2Entity f50048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f50050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f50051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f50052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f50053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.b f50054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f50055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f50056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.nativemxn.j f50057m;
    public in.swiggy.android.analytics.interfaces.a n;
    public in.swiggy.android.doutils.viewmodels.a o;
    public d0 p;
    public in.swiggy.android.mxn.feature.dineout.entityTile.b q;
    public final ObservableBoolean r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final ObservableArrayList u;
    public final ContainerWithElementsV2 v;
    public final int w;
    public final ThemeType x;
    public final GridLayoutOrientation y;
    public final Padding z;

    public b(ContainerWithElementsV2Entity containerWithElementsV2Entity, String str, BusinessLine businessLine, e eVar, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.mxn.grid.nativemxn.j jVar) {
        GridLayout layout;
        GridLayout layout2;
        Padding widgetPadding;
        GridLayout layout3;
        Padding widgetPadding2;
        GridLayout layout4;
        GridLayout layout5;
        ContainerStyle containerStyle;
        GridLayout layout6;
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        ThemeType themeType;
        GridLayout layout7;
        containerWithElementsV2Entity.getClass();
        str.getClass();
        businessLine.getClass();
        eVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f50048d = containerWithElementsV2Entity;
        this.f50049e = str;
        this.f50050f = businessLine;
        this.f50051g = eVar;
        this.f50052h = bVar;
        this.f50053i = bVar2;
        this.f50054j = bVar3;
        this.f50055k = cVar;
        this.f50056l = kVar;
        this.f50057m = jVar;
        int i2 = 0;
        this.r = new ObservableBoolean(false);
        this.s = new ObservableBoolean(false);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableArrayList();
        ContainerWithElementsV2 data = containerWithElementsV2Entity.getData();
        this.v = data;
        this.w = (data == null || (layout7 = data.getLayout()) == null) ? 2 : layout7.getRows();
        this.x = (data == null || (layout6 = data.getLayout()) == null || (widgetTheme = layout6.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? ThemeType.THEME_TYPE_DARK : themeType;
        this.y = GridLayoutOrientation.HORIZONTAL_VERTICAL;
        Padding padding = (data == null || (layout5 = data.getLayout()) == null || (containerStyle = layout5.getContainerStyle()) == null || (padding = containerStyle.getContainerPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        this.z = padding;
        float left = padding.getLeft();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.A = com.google.android.play.core.appupdate.b.Q(left, context);
        this.B = com.google.android.play.core.appupdate.b.Q(padding.getRight(), context);
        this.C = com.google.android.play.core.appupdate.b.Q(padding.getBottom(), context);
        int iQ = com.google.android.play.core.appupdate.b.Q((data == null || (layout4 = data.getLayout()) == null) ? 16.0f : layout4.getItemSpacing(), context);
        float bottom = 13.0f;
        float top = (data == null || (layout3 = data.getLayout()) == null || (widgetPadding2 = layout3.getWidgetPadding()) == null) ? 13.0f : widgetPadding2.getTop();
        if (data != null && (layout2 = data.getLayout()) != null && (widgetPadding = layout2.getWidgetPadding()) != null) {
            bottom = widgetPadding.getBottom();
        }
        this.D = new c(iQ, com.google.android.play.core.appupdate.b.Q(top + bottom, context));
        this.E = new ObservableField(Integer.valueOf(com.facebook.appevents.internal.e.Q((data == null || (layout = data.getLayout()) == null) ? null : layout.getBackgroundColor(), kVar.a(in.swiggy.android.commonapp.e.color_containerWithElements_bg))));
        this.F = new a(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final d W3(Ref$IntRef ref$IntRef, int i2, b bVar, int i3) {
        ObservableArrayList observableArrayList = bVar.u;
        int i4 = ref$IntRef.f87427a + i3;
        if (i3 < i2 && i4 < observableArrayList.size()) {
            T t = observableArrayList.get(i4);
            t.getClass();
            return (d) t;
        }
        EntityTileListingCardEntity entityTileListingCardEntity = new EntityTileListingCardEntity(EntityTileV1.INSTANCE.getDEFAULT());
        in.swiggy.android.mxn.feature.dineout.entityTile.b bVar2 = bVar.q;
        if (bVar2 == null) {
            Intrinsics.l("entityTileSectionViewModel");
            throw null;
        }
        int iG = bVar2.g();
        in.swiggy.android.mxn.feature.dineout.entityTile.b bVar3 = bVar.q;
        if (bVar3 == null) {
            Intrinsics.l("entityTileSectionViewModel");
            throw null;
        }
        int iH = bVar3.h();
        in.swiggy.android.mxn.feature.dineout.entityTile.b bVar4 = bVar.q;
        if (bVar4 == null) {
            Intrinsics.l("entityTileSectionViewModel");
            throw null;
        }
        CornerRadius containerCornerRadius = bVar4.b.getContainerStyle().getContainerCornerRadius();
        BusinessLine businessLine = bVar.f50050f;
        String str = bVar.f50049e;
        in.swiggy.android.analytics.interfaces.a aVar = bVar.n;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        d0 d0Var = bVar.p;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        n nVar = new n(iG, iH, i4, aVar, businessLine, d0Var.e(businessLine, null, str), entityTileListingCardEntity, containerCornerRadius, str);
        nVar.setFakeItem(true);
        bVar.f50053i.injectMembers(nVar);
        nVar.init();
        return nVar;
    }

    public final void R3(ContainerWithElementsV2 containerWithElementsV2) {
        Padding padding;
        GridLayout gridLayout;
        GridLayout layout;
        ColumnConfigV2 columnConfig;
        GridLayout layout2;
        ObservableArrayList observableArrayList = this.u;
        observableArrayList.clear();
        ArrayList<EntityTileListingCardEntity> entityTile = containerWithElementsV2 != null ? containerWithElementsV2.getEntityTile() : null;
        ContainerWithElementsV2Entity containerWithElementsV2Entity = this.f50048d;
        ContainerWithElementsV2 data = containerWithElementsV2Entity.getData();
        if (data == null || (layout2 = data.getLayout()) == null) {
            ContainerWithElementsV2 containerWithElementsV3 = this.v;
            if (containerWithElementsV3 == null || (layout = containerWithElementsV3.getLayout()) == null || (padding = layout.getWidgetPadding()) == null) {
                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            gridLayout = new GridLayout(2, 2, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding, null, new ContainerStyle(this.z, null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
        } else {
            gridLayout = layout2;
        }
        if (entityTile != null) {
            ContainerWithElementsV2 data2 = containerWithElementsV2Entity.getData();
            float f2 = 1.001f / ((data2 == null || (columnConfig = data2.getColumnConfig()) == null) ? 2 : columnConfig.getDefault());
            DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
            DimensionReference dimensionReference = DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH;
            in.swiggy.android.mxn.feature.dineout.entityTile.b bVar = new in.swiggy.android.mxn.feature.dineout.entityTile.b(new GridEntityTile(entityTile, new FavouriteItemStyle(new Dimension(dimensionType, f2, dimensionReference), new Dimension(dimensionType, f2 * 1.7f, dimensionReference), LayoutAlignment.LAYOUT_ALIGNMENT_LEFT, false), null), gridLayout, BusinessLine.Events, this.f50051g, this.f50049e);
            this.f50052h.injectMembers(bVar);
            bVar.a();
            this.q = bVar;
            observableArrayList.addAll(bVar.f58480i);
            boolean zIsEmpty = observableArrayList.isEmpty();
            ObservableBoolean observableBoolean = this.t;
            ObservableBoolean observableBoolean2 = this.r;
            ObservableBoolean observableBoolean3 = this.s;
            if (zIsEmpty) {
                observableBoolean3.f(true);
                observableBoolean2.f(false);
                observableBoolean.f(false);
            } else {
                observableBoolean3.f(false);
                observableBoolean.f(true);
                observableBoolean2.f(false);
            }
        }
    }

    public final void S3() {
        ArrayList<EntityTileListingCardEntity> entityTile;
        this.u.clear();
        ContainerWithElementsV2 data = this.f50048d.getData();
        if (data == null || (entityTile = data.getEntityTile()) == null) {
            return;
        }
        entityTile.clear();
    }

    public final void T3(m mVar) {
        while (mVar.R3()) {
            ObservableArrayList observableArrayList = this.u;
            d dVar = ((d) CollectionsKt.firstOrNull(observableArrayList)) != null ? (d) observableArrayList.remove(0) : null;
            if (dVar == null) {
                return;
            }
            int i2 = mVar.f58555h;
            if (mVar.f58551d.isFakeItem()) {
                mVar.f58551d = dVar;
            } else if (i2 >= 2 && mVar.f58552e.isFakeItem()) {
                mVar.f58552e = dVar;
            } else if (i2 >= 3 && mVar.f58553f.isFakeItem()) {
                mVar.f58553f = dVar;
            } else if (i2 < 4 || !mVar.f58554g.isFakeItem()) {
                return;
            } else {
                mVar.f58554g = dVar;
            }
        }
    }

    public final in.swiggy.android.doutils.viewmodels.a U3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    public final ArrayList V3() {
        boolean z;
        boolean z2;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f50055k;
        cVar.getClass();
        if (com.facebook.appevents.c.f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z2 = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z2 = l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        int i2 = 2;
        int i3 = z ? 4 : 2;
        ArrayList arrayList = new ArrayList();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        while (ref$IntRef.f87427a < this.u.size()) {
            d dVarW3 = W3(ref$IntRef, i3, this, 0);
            d dVarW4 = W3(ref$IntRef, i3, this, 1);
            d dVarW5 = W3(ref$IntRef, i3, this, i2);
            d dVarW6 = W3(ref$IntRef, i3, this, 3);
            ContainerWithElementsV2 containerWithElementsV2 = this.v;
            Ref$IntRef ref$IntRef2 = ref$IntRef;
            m mVar = new m(dVarW3, dVarW4, dVarW5, dVarW6, i3, containerWithElementsV2 != null ? containerWithElementsV2.getLayout() : null, this.f50049e, this.f50050f, this.f50055k, this.f50056l);
            this.f50054j.injectMembers(mVar);
            arrayList.add(mVar);
            ref$IntRef2.f87427a += i3;
            ref$IntRef = ref$IntRef2;
            i2 = 2;
        }
        return arrayList;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        U3().q.f("");
        U3().f47373h.f(in.swiggy.dls.componentkit.d.dls_ck_shimmer_bg_color);
        U3().p.f(false);
        ObservableInt observableInt = U3().n;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f50055k;
        observableInt.f(com.google.android.play.core.appupdate.b.Q(100.0f, bVar.f31949a));
        U3().f47374i.f(Integer.valueOf(bVar.b.c()));
        ObservableField observableField = U3().f47375j;
        int i2 = in.swiggy.android.commonapp.m.no_scenes_found_title;
        k kVar = this.f50056l;
        observableField.f(kVar.getString(i2));
        U3().f47377l.f(kVar.getString(in.swiggy.android.commonapp.m.no_scenes_found_desc));
        U3().o.f(g.scene_table_error);
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.x;
    }
}
