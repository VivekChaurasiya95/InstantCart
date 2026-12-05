package in.swiggy.android.dash.orderdetails.viewmodels;

import android.text.SpannableString;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderItemDetails;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f40897a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SpannableString f40898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SpannableString f40900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f40901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SpannableString f40902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f40903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f40904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f40905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableFloat f40906k;

    public n(DashOrderItemDetails dashOrderItemDetails, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mvvm.services.k kVar) {
        dashOrderItemDetails.getClass();
        dVar.getClass();
        kVar.getClass();
        this.f40897a = dVar;
        this.b = kVar;
        String strF = "";
        this.f40898c = new SpannableString("");
        this.f40900e = new SpannableString("");
        this.f40902g = new SpannableString("");
        this.f40906k = new ObservableFloat();
        if (!dashOrderItemDetails.getAddsOns().isEmpty()) {
            Iterator it = dashOrderItemDetails.getAddsOns().iterator();
            while (it.hasNext()) {
                strF = ((Object) strF) + ((String) it.next()) + ", ";
            }
            strF = com.airbnb.lottie.compose.a.l(defpackage.w.f(2, 0, strF), "\n");
        }
        if (!dashOrderItemDetails.getVariants().isEmpty()) {
            Iterator it2 = dashOrderItemDetails.getVariants().iterator();
            while (it2.hasNext()) {
                strF = ((Object) strF) + ((String) it2.next()) + ", ";
            }
            strF = defpackage.w.f(2, 0, strF);
        }
        this.f40901f = strF.length() > 0;
        this.f40899d = strF;
        PaymentDetailUnit itemViewDetails = dashOrderItemDetails.getItemViewDetails();
        if (itemViewDetails != null) {
            if (itemViewDetails.getOriginalAmount() == null) {
                TextSpan amount = itemViewDetails.getAmount();
                if (amount != null) {
                    this.f40903h = amount.getStriked();
                    in.swiggy.android.commonsui.view.fonts.d dVar2 = this.f40897a;
                    dVar2.getClass();
                    this.f40902g = com.payu.crashlogger.e.x(amount, -16777216, dVar2);
                    this.f40906k.f(this.b.s(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                }
            } else {
                TextSpan originalAmount = itemViewDetails.getOriginalAmount();
                if (originalAmount != null) {
                    this.f40903h = originalAmount.getStriked();
                    in.swiggy.android.commonsui.view.fonts.d dVar3 = this.f40897a;
                    dVar3.getClass();
                    this.f40902g = com.payu.crashlogger.e.x(originalAmount, -16777216, dVar3);
                    this.f40906k.f(this.b.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                }
                TextSpan amount2 = itemViewDetails.getAmount();
                if (amount2 != null) {
                    this.f40904i = amount2.getStriked();
                    in.swiggy.android.commonsui.view.fonts.d dVar4 = this.f40897a;
                    dVar4.getClass();
                    this.f40900e = com.payu.crashlogger.e.x(amount2, -16777216, dVar4);
                }
            }
            TextSpan text = itemViewDetails.getText();
            if (text != null) {
                in.swiggy.android.commonsui.view.fonts.d dVar5 = this.f40897a;
                dVar5.getClass();
                this.f40898c = com.payu.crashlogger.e.x(text, -16777216, dVar5);
                this.f40905j = text.getStriked();
            }
        }
        if (dashOrderItemDetails.getItemViewDetails() == null) {
            String name = dashOrderItemDetails.getName();
            String strValueOf = String.valueOf(dashOrderItemDetails.getCount());
            this.f40898c = new SpannableString(strValueOf.length() > 0 ? defpackage.w.m(name, " x ", strValueOf) : name);
            Double subtotal = dashOrderItemDetails.getSubtotal();
            this.f40900e = new SpannableString(subtotal != null ? in.swiggy.android.dish.dishviewmodels.s.q(subtotal.doubleValue()) : "--");
        }
    }
}
