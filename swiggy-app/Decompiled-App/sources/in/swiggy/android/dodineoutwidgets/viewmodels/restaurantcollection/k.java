package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import android.content.Context;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantExploreMoreCardData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantExploreMoreCardData f46935a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f46937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f46938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f46940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f46941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f46942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f46943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f46944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f46945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f46946m;
    public final Padding n;
    public final CornerRadius o;
    public final String p;
    public final float q;
    public final float r;
    public final String s;
    public final float t;
    public final float u;

    public k(DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardData, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, int i2, Function1 function1, d0 d0Var) {
        dineoutRestaurantExploreMoreCardData.getClass();
        businessLine.getClass();
        cVar.getClass();
        this.f46935a = dineoutRestaurantExploreMoreCardData;
        this.b = businessLine;
        this.f46936c = cVar;
        this.f46937d = function1;
        this.f46938e = d0Var;
        this.f46939f = i2;
        Integer numValueOf = i2 <= 0 ? null : Integer.valueOf(i2);
        this.f46940g = numValueOf != null ? kotlin.math.c.b(numValueOf.intValue() * 0.8f) : -2;
        float imageWidth = dineoutRestaurantExploreMoreCardData.getImageWidth();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.f46941h = com.google.android.play.core.appupdate.b.Q(imageWidth, context);
        this.f46942i = com.google.android.play.core.appupdate.b.Q(dineoutRestaurantExploreMoreCardData.getImageHeight(), context);
        this.f46943j = F0(dineoutRestaurantExploreMoreCardData.getPreviewImage());
        this.f46944k = F0(dineoutRestaurantExploreMoreCardData.getShadowPreviewImage());
        String text = dineoutRestaurantExploreMoreCardData.getCta().getText();
        this.f46945l = text == null ? "" : text;
        this.f46946m = dineoutRestaurantExploreMoreCardData.getBackgroundColor();
        this.n = dineoutRestaurantExploreMoreCardData.getContainerPadding();
        this.o = dineoutRestaurantExploreMoreCardData.getContainerCornerRadius();
        this.p = dineoutRestaurantExploreMoreCardData.getBorderStyle().getColor();
        this.q = dineoutRestaurantExploreMoreCardData.getBorderStyle().getHeight();
        this.r = dineoutRestaurantExploreMoreCardData.getBorderStyle().getOpacity();
        this.s = dineoutRestaurantExploreMoreCardData.getBackgroundColor();
        this.t = dineoutRestaurantExploreMoreCardData.getBorderStyle().getHeight();
        this.u = 4.0f;
    }

    public final String F0(String str) {
        BusinessLine businessLine = BusinessLine.Dineout;
        d0 d0Var = this.f46938e;
        BusinessLine businessLine2 = this.b;
        boolean z = businessLine2 == businessLine && d0Var != null && d0Var.i();
        boolean z2 = z && d0Var != null && d0Var.h();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f46936c;
        bVar.getClass();
        businessLine2.getClass();
        return in.swiggy.android.commons.utils.imageutil.g.j(bVar.f31949a, str, this.f46941h, this.f46942i, false, true, false, businessLine2, z, z2, 128);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
