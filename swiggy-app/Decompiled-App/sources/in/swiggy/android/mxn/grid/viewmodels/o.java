package in.swiggy.android.mxn.grid.viewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ImageWidgetType;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {
    public final dagger.b A;
    public final in.swiggy.android.mxn.grid.helpers.h B;
    public final ThemeCategories C;
    public final AnalyticsData D;
    public final in.swiggy.swiggy.mxn_kit.common.d E;
    public final ArrayList F;
    public final int G;
    public final boolean H;
    public final boolean I;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridImageSection f59652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GridLayout f59657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59660m;
    public final String n;
    public final in.swiggy.android.mvvm.e o;
    public final BusinessLine p;
    public final boolean q;
    public final String r;
    public final String s;
    public final Map t;
    public final Function0 u;
    public final in.swiggy.address.formV2.ui.buildingPhoto.e v;
    public final IFeatureFlags w;
    public final in.swiggy.android.listingkit.interfaces.k x;
    public final ThemeInfo y;
    public final in.swiggy.android.listingkit.handlers.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(GridImageSection gridImageSection, String str, int i2, int i3, int i4, GridLayout gridLayout, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mxn.grid.basevm.c cVar2, String str2, in.swiggy.android.mvvm.e eVar, BusinessLine businessLine, boolean z, String str3, String str4, Map map, Function0 function0, in.swiggy.address.formV2.ui.buildingPhoto.e eVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.listingkit.interfaces.k kVar2, int i5, ThemeInfo themeInfo, in.swiggy.android.listingkit.handlers.c cVar3, dagger.b bVar, in.swiggy.android.mxn.grid.helpers.h hVar, float f2, ThemeCategories themeCategories, AnalyticsData analyticsData) {
        super(gridLayout, i3, i4, cVar);
        str.getClass();
        gridLayout.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str2.getClass();
        eVar.getClass();
        businessLine.getClass();
        bVar.getClass();
        themeCategories.getClass();
        this.f59652e = gridImageSection;
        this.f59653f = str;
        this.f59654g = i2;
        this.f59655h = i3;
        this.f59656i = i4;
        this.f59657j = gridLayout;
        this.f59658k = cVar;
        this.f59659l = kVar;
        this.f59660m = aVar;
        this.n = str2;
        this.o = eVar;
        this.p = businessLine;
        this.q = z;
        this.r = str3;
        this.s = str4;
        this.t = map;
        this.u = function0;
        this.v = eVar2;
        this.w = iFeatureFlags;
        this.x = kVar2;
        this.y = themeInfo;
        this.z = cVar3;
        this.A = bVar;
        this.B = hVar;
        this.C = themeCategories;
        this.D = analyticsData;
        this.E = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, gridImageSection.getStyle().getWidth(), gridImageSection.getStyle().getHeight(), i5, f2);
        this.F = new ArrayList();
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        bVar2.o(gridLayout.getItemSpacing());
        this.G = com.google.android.play.core.appupdate.b.Q(gridLayout.getLineSpacing(), bVar2.f31949a);
        AutoscrollConfig autoscrollConfig = gridLayout.getAutoscrollConfig();
        boolean z2 = false;
        this.H = Intrinsics.e(autoscrollConfig != null ? Boolean.valueOf(autoscrollConfig.isEnabled()) : null, Boolean.TRUE) && gridImageSection.getInfo().size() > 1 && ((Boolean) bVar2.f31957j.getF87262a()).booleanValue();
        List<GridImageItem> info = gridImageSection.getInfo();
        if (!(info instanceof Collection) || !info.isEmpty()) {
            for (GridImageItem gridImageItem : info) {
                if (this.f59652e.getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION || (this.f59652e.getType() == ImageWidgetType.IMAGE_WITH_TEXT && com.google.android.play.core.appupdate.b.v0(gridImageItem.getDescription()))) {
                    z2 = true;
                    break;
                }
            }
        }
        this.I = z2;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        int iE = this.E.e();
        int size = this.f59652e.getInfo().size();
        BusinessLine businessLine = this.p;
        businessLine.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59658k;
        cVar.getClass();
        return (businessLine != BusinessLine.Food || size == 1) ? iE : com.facebook.appevents.c.c(iE, cVar);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        int iD = this.E.d();
        int size = this.f59652e.getInfo().size();
        BusinessLine businessLine = this.p;
        businessLine.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59658k;
        cVar.getClass();
        return (businessLine != BusinessLine.Food || size == 1) ? iD : com.facebook.appevents.c.c(iD, cVar);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.F;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59657j.getRows() * h();
    }
}
