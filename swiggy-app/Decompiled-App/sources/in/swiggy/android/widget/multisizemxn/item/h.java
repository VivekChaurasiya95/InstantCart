package in.swiggy.android.widget.multisizemxn.item;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.multisizemxn.view.b, s, in.swiggy.android.listingkit.interfaces.d, in.swiggy.android.mvvm.recyclerview.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DynamicCreativeConfig f75942a;
    public final in.swiggy.android.widget.multisizemxn.view.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f75944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f75945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f75946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f75947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.e f75948h;

    public h(DynamicCreativeConfig dynamicCreativeConfig, in.swiggy.android.dynamicwidget.common.theme.b bVar, in.swiggy.android.widget.multisizemxn.view.f fVar, String str, String str2, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar, String str3, int i2, int i3, String str4, BusinessLine businessLine, Map map, Function0 function0, CornerRadius cornerRadius, boolean z, in.swiggy.android.commons.utils.contextservice.c cVar, dagger.b bVar2) {
        str2.getClass();
        aVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        this.f75942a = dynamicCreativeConfig;
        this.b = fVar;
        this.f75943c = z;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f75944d = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f, cVar);
        this.f75945e = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getTopRight() : 0.0f, cVar);
        this.f75946f = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getBottomLeft() : 0.0f, cVar);
        this.f75947g = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getBottomRight() : f2, cVar);
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig, (int) fVar.f76010a, (int) fVar.b, str, str2, aVar, new in.swiggy.address.formV2.ui.buildingPhoto.e(dVar, 15), str3, i2, i3, false, str4, null, businessLine, 1, 1, map, null, function0, null, null, null, null, bVar.f47581a, bVar.b, 66325504);
        bVar2.injectMembers(eVar);
        eVar.init();
        this.f75948h = eVar;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return this.f75943c;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.widget.multisizemxn.view.b
    public final in.swiggy.android.widget.multisizemxn.view.f k2() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar = this.f75948h;
        eVar.C1(true);
        eVar.Y0(true);
        AnalyticsData analytics = this.f75942a.getAnalytics();
        eVar.m(analytics != null ? analytics.getExtraData() : null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        this.f75948h.R0();
    }
}
