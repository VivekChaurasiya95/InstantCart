package in.swiggy.android.dash.orderdetails.viewmodels;

import android.text.Html;
import android.text.Spanned;
import in.swiggy.android.tejas.feature.orderdetails.DashPricingDetails;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spanned f40928a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40930d;

    public y(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, DashPricingDetails dashPricingDetails) {
        cVar.getClass();
        kVar.getClass();
        dashPricingDetails.getClass();
        this.f40928a = Html.fromHtml(dashPricingDetails.getName());
        this.b = dashPricingDetails.getPrice();
        String icon = dashPricingDetails.getIcon();
        if (icon == null || icon.length() == 0) {
            this.f40929c = "";
            this.f40930d = 8;
        } else {
            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            this.f40929c = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, dashPricingDetails.getIcon(), null, 56);
            this.f40930d = 0;
        }
    }
}
