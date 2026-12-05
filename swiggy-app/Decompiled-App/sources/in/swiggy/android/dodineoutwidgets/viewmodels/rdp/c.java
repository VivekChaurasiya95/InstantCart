package in.swiggy.android.dodineoutwidgets.viewmodels.rdp;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantHighlightsData f46869a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f46870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f46871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f46872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f46873f;

    public c(RestaurantHighlightsData restaurantHighlightsData, BusinessLine businessLine) {
        restaurantHighlightsData.getClass();
        businessLine.getClass();
        this.f46869a = restaurantHighlightsData;
        this.b = businessLine;
    }

    public final in.swiggy.android.commons.utils.contextservice.c F0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f46872e;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }
}
