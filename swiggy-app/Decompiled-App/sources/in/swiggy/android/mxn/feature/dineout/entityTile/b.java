package in.swiggy.android.mxn.feature.dineout.entityTile;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;
import in.swiggy.android.tejas.commons.feature.events.grid.model.GridEntityTile;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridEntityTile f58473a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f58474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f58475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f58477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f58478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.swiggy.mxn_kit.common.d f58479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f58480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f58481j;

    public b(GridEntityTile gridEntityTile, GridLayout gridLayout, BusinessLine businessLine, e eVar, String str) {
        gridEntityTile.getClass();
        gridLayout.getClass();
        businessLine.getClass();
        eVar.getClass();
        str.getClass();
        this.f58473a = gridEntityTile;
        this.b = gridLayout;
        this.f58474c = businessLine;
        this.f58475d = eVar;
        this.f58476e = str;
        this.f58479h = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, gridEntityTile.getStyle().getWidth(), gridEntityTile.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        this.f58480i = new ArrayList();
        this.f58481j = LazyKt.lazy(new x(this, 4));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        in.swiggy.android.mvvm.lifecycle.a kVar;
        this.f58475d.g(this.f58479h);
        d dVar = new d(g(), h(), this.b.getContainerStyle().getContainerCornerRadius(), this.f58474c, this.f58476e);
        this.f58478g = dVar;
        dagger.b bVar = this.f58477f;
        if (bVar == null) {
            Intrinsics.l("entityTileViewModelFactoryMemberInjector");
            throw null;
        }
        bVar.injectMembers(dVar);
        int i2 = 0;
        for (Object obj : this.f58473a.getEntityTiles()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            EntityTileListingCardEntity entityTileListingCardEntity = (EntityTileListingCardEntity) obj;
            d dVar2 = this.f58478g;
            if (dVar2 == null) {
                Intrinsics.l("factory");
                throw null;
            }
            BusinessLine businessLine = dVar2.f58485d;
            String str = dVar2.f58486e;
            entityTileListingCardEntity.getClass();
            TileTypeV1 tileType = entityTileListingCardEntity.getData().getTileType();
            int i4 = tileType == null ? -1 : c.f58482a[tileType.ordinal()];
            if (i4 == 1) {
                int i5 = dVar2.f58483a;
                int i6 = dVar2.b;
                CornerRadius cornerRadius = dVar2.f58484c;
                BusinessLine businessLine2 = dVar2.f58485d;
                String str2 = dVar2.f58486e;
                in.swiggy.android.analytics.interfaces.a aVar = dVar2.f58488g;
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                d0 d0Var = dVar2.f58487f;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                kVar = new k(i5, i6, i2, aVar, businessLine2, d0Var.e(businessLine, null, str), entityTileListingCardEntity, cornerRadius, str2);
                dagger.b bVar2 = dVar2.f58489h;
                if (bVar2 == null) {
                    Intrinsics.l("largeEntityTileViewModelMembersInjector");
                    throw null;
                }
                bVar2.injectMembers(kVar);
                kVar.init();
            } else if (i4 == 2) {
                int i7 = dVar2.f58483a;
                int i8 = dVar2.b;
                CornerRadius cornerRadius2 = dVar2.f58484c;
                d0 d0Var2 = dVar2.f58487f;
                if (d0Var2 == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                ThemeType themeTypeE = d0Var2.e(businessLine, null, str);
                BusinessLine businessLine3 = dVar2.f58485d;
                String str3 = dVar2.f58486e;
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar2.f58488g;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                kVar = new o(i7, i8, i2, aVar2, businessLine3, themeTypeE, entityTileListingCardEntity, cornerRadius2, str3);
                dagger.b bVar3 = dVar2.f58490i;
                if (bVar3 == null) {
                    Intrinsics.l("smallEntityTileViewModelMembersInjector");
                    throw null;
                }
                bVar3.injectMembers(kVar);
                kVar.init();
            } else if (i4 != 3) {
                kVar = null;
            } else {
                int i9 = dVar2.f58483a;
                int i10 = dVar2.b;
                CornerRadius cornerRadius3 = dVar2.f58484c;
                d0 d0Var3 = dVar2.f58487f;
                if (d0Var3 == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                ThemeType themeTypeE2 = d0Var3.e(businessLine, null, str);
                BusinessLine businessLine4 = dVar2.f58485d;
                String str4 = dVar2.f58486e;
                in.swiggy.android.analytics.interfaces.a aVar3 = dVar2.f58488g;
                if (aVar3 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                kVar = new n(i9, i10, i2, aVar3, businessLine4, themeTypeE2, entityTileListingCardEntity, cornerRadius3, str4);
                dagger.b bVar4 = dVar2.f58491j;
                if (bVar4 == null) {
                    Intrinsics.l("smallEntityTileV2ViewModelMembersInjector");
                    throw null;
                }
                bVar4.injectMembers(kVar);
                kVar.init();
            }
            if (kVar != null) {
                this.f58480i.add(kVar);
            }
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.f58479h;
        int iE = dVar.e();
        return !((Boolean) this.f58481j.getF87262a()).booleanValue() ? iE : com.facebook.appevents.c.c(iE, dVar.c());
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.f58479h;
        int iE = dVar.e();
        int iD = dVar.d();
        return !((Boolean) this.f58481j.getF87262a()).booleanValue() ? iD : in.swiggy.android.commons.utils.c.V(iE, iD, g(), dVar.c());
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f58480i;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.b.getRows() * h();
    }
}
