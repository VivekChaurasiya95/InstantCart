package in.swiggy.android.menu.category;

import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeparatorStyle f55675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f55676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SearchLabel f55679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f55680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f55681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f55682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f55683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f55684m;
    public final Lazy n;

    /* JADX WARN: Type inference failed for: r2v8, types: [in.swiggy.android.menu.category.c] */
    public d(FooterEntity footerEntity, SeparatorStyle separatorStyle) {
        CTA cta;
        String text;
        this.f55675d = separatorStyle;
        LabelEntity label = footerEntity.getLabel();
        SearchLabel data = label != null ? label.getData() : null;
        this.f55679h = data;
        LabelEntity label2 = footerEntity.getLabel();
        this.f55680i = label2 != null ? label2.getAnalyticsData() : null;
        this.f55681j = (data == null || (cta = data.getCta()) == null || (text = cta.getText()) == null) ? "" : text;
        final int i2 = 0;
        this.f55682k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelSpacing margin;
                LabelSpacing margin2;
                LabelSpacing margin3;
                LabelSpacing margin4;
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        SeparatorStyle separatorStyle2 = dVar.f55675d;
                        if (separatorStyle2 == null) {
                            separatorStyle2 = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        return new in.swiggy.android.widget.commons.i(separatorStyle2, dVar.S3());
                    case 1:
                        SearchLabel searchLabel = dVar.f55679h;
                        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fD2 = (searchLabel == null || (margin4 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin4.getLeft(), dVar.S3());
                        float fD3 = (searchLabel == null || (margin3 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin3.getRight(), dVar.S3());
                        float fD4 = (searchLabel == null || (margin2 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin2.getTop(), dVar.S3());
                        if (searchLabel != null && (margin = searchLabel.getMargin()) != null) {
                            fD = in.swiggy.android.utils.k.d(margin.getBottom(), dVar.S3());
                        }
                        return new LabelSpacing(fD2, fD3, fD4, fD);
                    case 2:
                        return d.R3(dVar);
                    default:
                        return new in.swiggy.android.dls.button.c(ButtonType.Tertiary, dVar.f55681j, null, null, true, null, 224);
                }
            }
        });
        final int i3 = 1;
        this.f55683l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelSpacing margin;
                LabelSpacing margin2;
                LabelSpacing margin3;
                LabelSpacing margin4;
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        SeparatorStyle separatorStyle2 = dVar.f55675d;
                        if (separatorStyle2 == null) {
                            separatorStyle2 = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        return new in.swiggy.android.widget.commons.i(separatorStyle2, dVar.S3());
                    case 1:
                        SearchLabel searchLabel = dVar.f55679h;
                        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fD2 = (searchLabel == null || (margin4 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin4.getLeft(), dVar.S3());
                        float fD3 = (searchLabel == null || (margin3 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin3.getRight(), dVar.S3());
                        float fD4 = (searchLabel == null || (margin2 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin2.getTop(), dVar.S3());
                        if (searchLabel != null && (margin = searchLabel.getMargin()) != null) {
                            fD = in.swiggy.android.utils.k.d(margin.getBottom(), dVar.S3());
                        }
                        return new LabelSpacing(fD2, fD3, fD4, fD);
                    case 2:
                        return d.R3(dVar);
                    default:
                        return new in.swiggy.android.dls.button.c(ButtonType.Tertiary, dVar.f55681j, null, null, true, null, 224);
                }
            }
        });
        final int i4 = 2;
        this.f55684m = new Function0(this) { // from class: in.swiggy.android.menu.category.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelSpacing margin;
                LabelSpacing margin2;
                LabelSpacing margin3;
                LabelSpacing margin4;
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        SeparatorStyle separatorStyle2 = dVar.f55675d;
                        if (separatorStyle2 == null) {
                            separatorStyle2 = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        return new in.swiggy.android.widget.commons.i(separatorStyle2, dVar.S3());
                    case 1:
                        SearchLabel searchLabel = dVar.f55679h;
                        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fD2 = (searchLabel == null || (margin4 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin4.getLeft(), dVar.S3());
                        float fD3 = (searchLabel == null || (margin3 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin3.getRight(), dVar.S3());
                        float fD4 = (searchLabel == null || (margin2 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin2.getTop(), dVar.S3());
                        if (searchLabel != null && (margin = searchLabel.getMargin()) != null) {
                            fD = in.swiggy.android.utils.k.d(margin.getBottom(), dVar.S3());
                        }
                        return new LabelSpacing(fD2, fD3, fD4, fD);
                    case 2:
                        return d.R3(dVar);
                    default:
                        return new in.swiggy.android.dls.button.c(ButtonType.Tertiary, dVar.f55681j, null, null, true, null, 224);
                }
            }
        };
        final int i5 = 3;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.category.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LabelSpacing margin;
                LabelSpacing margin2;
                LabelSpacing margin3;
                LabelSpacing margin4;
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        SeparatorStyle separatorStyle2 = dVar.f55675d;
                        if (separatorStyle2 == null) {
                            separatorStyle2 = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                        }
                        return new in.swiggy.android.widget.commons.i(separatorStyle2, dVar.S3());
                    case 1:
                        SearchLabel searchLabel = dVar.f55679h;
                        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fD2 = (searchLabel == null || (margin4 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin4.getLeft(), dVar.S3());
                        float fD3 = (searchLabel == null || (margin3 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin3.getRight(), dVar.S3());
                        float fD4 = (searchLabel == null || (margin2 = searchLabel.getMargin()) == null) ? 0.0f : in.swiggy.android.utils.k.d(margin2.getTop(), dVar.S3());
                        if (searchLabel != null && (margin = searchLabel.getMargin()) != null) {
                            fD = in.swiggy.android.utils.k.d(margin.getBottom(), dVar.S3());
                        }
                        return new LabelSpacing(fD2, fD3, fD4, fD);
                    case 2:
                        return d.R3(dVar);
                    default:
                        return new in.swiggy.android.dls.button.c(ButtonType.Tertiary, dVar.f55681j, null, null, true, null, 224);
                }
            }
        });
    }

    public static Unit R3(d dVar) {
        String type;
        String link;
        super.onClick();
        SearchLabel searchLabel = dVar.f55679h;
        CTA cta = searchLabel != null ? searchLabel.getCta() : null;
        in.swiggy.android.listingkit.interfaces.k kVar = dVar.f55676e;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        String str = "";
        if (cta == null || (type = cta.getType()) == null) {
            type = "";
        }
        if (cta != null && (link = cta.getLink()) != null) {
            str = link;
        }
        in.swiggy.android.listingkit.interfaces.k.v(kVar, type, str, null, 4);
        return Unit.f87273a;
    }

    public final in.swiggy.android.commons.utils.contextservice.c S3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f55678g;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f55677f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f55680i;
    }
}
