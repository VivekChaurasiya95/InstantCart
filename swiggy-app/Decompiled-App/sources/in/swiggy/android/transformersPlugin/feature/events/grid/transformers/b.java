package in.swiggy.android.transformersPlugin.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.dinersone.v1.EntityTile;
import com.swiggy.presentation.dinersone.v1.TileCaptionSection;
import com.swiggy.presentation.dinersone.v1.TileMediaSection;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileCaptionSectionV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileMediaSectionV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f67918a;
    public final in.swiggy.android.accounts.order.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.accounts.order.c f67919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f67920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f67921e;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.accounts.order.c cVar2, in.swiggy.android.accounts.order.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, d dVar) {
        cVar.getClass();
        cVar4.getClass();
        this.f67918a = cVar;
        this.b = cVar2;
        this.f67919c = cVar3;
        this.f67920d = cVar4;
        this.f67921e = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        EntityTile entityTile = (EntityTile) obj;
        entityTile.getClass();
        if (entityTile.equals(new EntityTile(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        TileTypeV1 tileTypeV1 = (TileTypeV1) this.f67921e.transform(entityTile.getTile_type());
        TileMediaSection media_section = entityTile.getMedia_section();
        if (media_section == null) {
            media_section = new TileMediaSection(null, null, null, 7, null);
        }
        TileMediaSectionV1 tileMediaSectionV1 = (TileMediaSectionV1) this.b.transform(media_section);
        Cta cta = entityTile.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) this.f67918a.transform(cta);
        Analytics analytics_info = entityTile.getAnalytics_info();
        if (analytics_info == null) {
            analytics_info = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) this.f67920d.transform(analytics_info);
        TileCaptionSection caption_section = entityTile.getCaption_section();
        if (caption_section == null) {
            caption_section = new TileCaptionSection(null, null, null, 7, null);
        }
        return new EntityTileV1(tileTypeV1, tileMediaSectionV1, (TileCaptionSectionV1) this.f67919c.transform(caption_section), cta2, analyticsData);
    }
}
