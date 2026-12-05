package in.swiggy.android.dish.dishviewmodels;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43521a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f43521a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.f43521a;
        boolean z = false;
        d dVar = this.b;
        switch (i2) {
            case 0:
                d dVar2 = this.b;
                boolean z2 = dVar2.z;
                d0 d0Var = dVar2.O;
                String string = z2 ? d0Var.f43522a.d().getString(in.swiggy.android.commonsui.ui.n.customization_available) : "";
                c cVar = new c(dVar2, 3);
                c cVar2 = new c(dVar2, 4);
                DODishFavoriteViewModelV1$addButtonDataModelV2$2$1 dODishFavoriteViewModelV1$addButtonDataModelV2$2$1 = new DODishFavoriteViewModelV1$addButtonDataModelV2$2$1(0, dVar2, d.class, "goToCart", "goToCart()V", 0);
                int i3 = dVar2.x.b;
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                if (d0Var.f43533m != null) {
                    return new in.swiggy.android.dls.addbutton.g(qVar, cVar, cVar2, dODishFavoriteViewModelV1$addButtonDataModelV2$2$1, string, i3, null, null, null, null, ThemeType.DEFAULT, null, null, null, null, null, TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE, 128960);
                }
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            case 1:
                d0 d0Var2 = dVar.O;
                in.swiggy.android.dish.badge.d dVar3 = d0Var2.n;
                if (dVar3 == null) {
                    Intrinsics.l("dynamicWidgetBadgeProviderFactory");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.i iVarB = d0Var2.b();
                in.swiggy.android.analytics.interfaces.a aVarK = dVar.k();
                in.swiggy.android.listingkit.interfaces.k kVar = d0Var2.b;
                if (kVar != null) {
                    return dVar3.a(iVarB, aVarK, kVar, d0Var2.d());
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 2:
                d0 d0Var3 = dVar.O;
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) d0Var3.f43522a.a()).b.d();
                int iC = ((in.swiggy.android.commons.utils.contextservice.b) d0Var3.f43522a.a()).b.c();
                in.swiggy.android.commons.utils.contextservice.c cVarA = d0Var3.f43522a.a();
                MenuItem menuItem = dVar.f43692j;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).y(iC, iD, menuItem.mImagePath, (menuItem.mIsInStock || (str = menuItem.outOfStockImageId) == null || str.length() == 0) ? false : true, ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r(), dVar.y1);
            case 3:
                int i4 = dVar.x.b;
                Lazy lazy = dVar.a2;
                if (i4 == 0) {
                    ((t) lazy.getF87262a()).a();
                } else {
                    ((t) lazy.getF87262a()).c();
                }
                return Unit.f87273a;
            case 4:
                ((t) dVar.a2.getF87262a()).b();
                return Unit.f87273a;
            case 5:
                return Boolean.valueOf(!com.facebook.appevents.j.O(dVar.O.f43522a.e().getString("image_decoding_rgb_565_enabled", "true"), true));
            case 6:
                if (dVar.r && dVar.s.length() == 0 && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) dVar.O.a()).a())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                if (dVar.r && dVar.s.length() > 0 && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) dVar.O.a()).a())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                MenuItemV2Entity menuItemV2Entity = dVar.L;
                RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = menuItemV2Entity.getWidgetId();
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            case 9:
                return Boolean.valueOf(com.facebook.appevents.j.O(dVar.O.d().getValue("consumer_android_badges_framework_enabled"), true));
            case 10:
                if (((Boolean) dVar.X1.getF87262a()).booleanValue() && dVar.f43692j.enableWidgetBadges) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return new t(dVar, 0);
        }
    }
}
