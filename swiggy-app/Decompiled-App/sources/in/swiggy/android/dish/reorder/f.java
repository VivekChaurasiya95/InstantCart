package in.swiggy.android.dish.reorder;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dish.dishviewmodels.f0;
import in.swiggy.android.dish.dishviewmodels.x;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.k0;
import in.swiggy.dls.componentkit.menuitem.q;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends c0 {
    public final io.reactivex.internal.disposables.a o3;
    public final AnalyticsData p3;
    public final String q3;
    public k0 r3;
    public final Lazy s3;
    public final Lazy t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MenuItemV2Entity menuItemV2Entity, io.reactivex.internal.disposables.a aVar, AnalyticsData analyticsData, String str, d0 d0Var) {
        super(menuItemV2Entity, d0Var, analyticsData, null, aVar, false, null, 232);
        aVar.getClass();
        this.o3 = aVar;
        this.p3 = analyticsData;
        this.q3 = str;
        this.s3 = LazyKt.lazy(new e(this, 1));
        this.t3 = LazyKt.lazy(new e(this, 2));
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.dish.dishviewmodels.u
    public final void a4() {
        LambdaSubscriber lambdaSubscriber = this.G;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        LambdaSubscriber lambdaSubscriber2 = (LambdaSubscriber) S3().subscribeMenuItemChanged(this.f43692j.mId).i(io.reactivex.android.schedulers.b.a()).l(new n(new in.swiggy.android.dinersone.ui.scenes.a(this, 21), 12), new n(new f0(7), 13));
        this.G = lambdaSubscriber2;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber2, this.o3);
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        h bVar;
        super.init();
        boolean zBooleanValue = ((Boolean) this.s3.getF87262a()).booleanValue();
        d0 d0Var = this.M;
        if ((!zBooleanValue || com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) d0Var.a()).a())) && !(((Boolean) this.t3.getF87262a()).booleanValue() && com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) d0Var.a()).a()))) {
            bVar = new in.swiggy.dls.componentkit.menuitem.b(this.s);
        } else {
            bVar = new in.swiggy.dls.componentkit.menuitem.a(new x(27, this), new x(26, this), new MenuVerticalItemViewModel$setDataModel$actionBtn$1(0, this, f.class, "goToCart", "goToCart()V", 0), (String) null, (ThemeType) null, (AddItemButtonV2Variant) null, 112);
        }
        h hVar = bVar;
        MenuItem menuItem = this.f43692j;
        String str = menuItem.mName;
        str.getClass();
        q qVar = new q(str, h4().f43657h, Intrinsics.e(menuItem.r(), MenuItem.VEG) ? DietaryClassification.VEG : DietaryClassification.NON_VEG, null, null, null, null, null, null, null, in.swiggy.android.accounts.utils.b.F(menuItem.offerCategory), menuItem.offerHeader, menuItem.offerSubHeader, null, 0, 102392);
        String str2 = menuItem.mImagePath;
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(j.b(d0Var.c(), false, null, null, false, false, 511), i.c(d0Var.b(), 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
        String str3 = h4().f43660k;
        int i2 = this.x.b;
        this.r3 = new k0(qVar, str2, dVar, str3, menuItem.dishPersonalisationMarker.getRatingText(), h4().q, hVar, Integer.valueOf(i2), new in.swiggy.android.dls.a("", ""), Boolean.valueOf(o4() || ((Boolean) this.a2.getF87262a()).booleanValue()));
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0
    public final Function0 k4() {
        return new e(this, 0);
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.p3;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0
    public final io.reactivex.internal.disposables.a n4() {
        return this.o3;
    }
}
