package in.swiggy.android.widget_item_entity_tile.factories;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.g;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f79369a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.b f79370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.b f79371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.b f79372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f79373f;

    public b(d0 d0Var, in.swiggy.android.analytics.interfaces.a aVar, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, String str) {
        d0Var.getClass();
        aVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        str.getClass();
        this.f79369a = d0Var;
        this.b = aVar;
        this.f79370c = bVar;
        this.f79371d = bVar2;
        this.f79372e = bVar3;
        this.f79373f = str;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        EntityTileListingCardEntity entityTileListingCardEntity = (EntityTileListingCardEntity) listingCardEntity;
        entityTileListingCardEntity.getClass();
        businessLine.getClass();
        EntityTileV1 data = entityTileListingCardEntity.getData();
        ThemeType themeTypeE = this.f79369a.e(businessLine, null, this.f79373f);
        TileTypeV1 tileType = data.getTileType();
        int i3 = tileType == null ? -1 : a.f79368a[tileType.ordinal()];
        String str = this.f79373f;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (i3 == 1) {
            k kVar = new k(-1, -1, i2, aVar, businessLine, themeTypeE, entityTileListingCardEntity, null, str);
            this.f79370c.injectMembers(kVar);
            kVar.init();
            return kVar;
        }
        if (i3 != 2) {
            o oVar = new o(-1, -1, i2, aVar, businessLine, themeTypeE, entityTileListingCardEntity, null, str);
            this.f79372e.injectMembers(oVar);
            oVar.init();
            return oVar;
        }
        n nVar = new n(-1, -1, i2, aVar, businessLine, themeTypeE, entityTileListingCardEntity, null, str);
        this.f79371d.injectMembers(nVar);
        nVar.init();
        return nVar;
    }
}
