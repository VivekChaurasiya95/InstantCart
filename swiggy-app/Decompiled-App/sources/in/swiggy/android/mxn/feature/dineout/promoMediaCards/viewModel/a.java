package in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mxn.grid.basevm.c;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedMediaCardsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatedMediaCardsSection f58627a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f58628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f58630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f58632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f58633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f58634i;

    public a(AnimatedMediaCardsSection animatedMediaCardsSection, GridLayout gridLayout, c cVar, String str, e eVar, BusinessLine businessLine, in.swiggy.android.analytics.interfaces.a aVar) {
        gridLayout.getClass();
        str.getClass();
        eVar.getClass();
        businessLine.getClass();
        aVar.getClass();
        this.f58627a = animatedMediaCardsSection;
        this.b = gridLayout;
        this.f58628c = cVar;
        this.f58629d = str;
        this.f58630e = businessLine;
        this.f58631f = aVar;
        this.f58633h = new ArrayList();
        this.f58634i = new d(gridLayout, animatedMediaCardsSection.getStyle().getWidth(), animatedMediaCardsSection.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f58634i.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f58634i.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f58633h;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.b.getRows() * this.f58634i.d();
    }
}
