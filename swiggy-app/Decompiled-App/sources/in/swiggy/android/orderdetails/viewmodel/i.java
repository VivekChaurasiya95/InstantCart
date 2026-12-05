package in.swiggy.android.orderdetails.viewmodel;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import in.swiggy.android.tejas.oldapi.models.order.q;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f61226a = new ObservableField();
    public final ObservableField b = new ObservableField();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f61227c = new ObservableField();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f61228d = new ObservableField();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f61229e = new ObservableField();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f61230f = new ObservableInt(-1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f61231g = new ObservableInt(-1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f61232h = new ObservableBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f61233i = new ObservableField();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f61234j = new ObservableBoolean(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f61235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f61236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final OrderItem f61237m;

    public i(OrderItem orderItem, in.swiggy.android.mvvm.services.k kVar) {
        this.f61236l = kVar;
        this.f61237m = orderItem;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String textColor;
        String intermediateTextColor;
        boolean strikeOffEnabled;
        List<in.swiggy.android.tejas.oldapi.models.order.i> list;
        OrderItem orderItem = this.f61237m;
        String strP = orderItem.mMenuItemName;
        String strValueOf = String.valueOf(orderItem.mQuantity);
        in.swiggy.android.tejas.feature.order.legacy.model.g gVar = orderItem.meta;
        String strF = "";
        if (gVar != null) {
            strikeOffEnabled = gVar.getStrikeOffEnabled();
            textColor = orderItem.meta.getTextColor() != null ? orderItem.meta.getTextColor() : "";
            intermediateTextColor = orderItem.meta.getIntermediateTextColor() != null ? orderItem.meta.getIntermediateTextColor() : "";
        } else {
            textColor = "";
            intermediateTextColor = textColor;
            strikeOffEnabled = false;
        }
        if (!strValueOf.equals("") && !strValueOf.equals("0")) {
            strP = w.p(new StringBuilder(), orderItem.mMenuItemName, " x ", strValueOf);
        }
        this.f61233i.f(orderItem.d());
        this.f61226a.f(strP);
        String str = orderItem.mRewardType;
        ObservableField observableField = this.f61228d;
        ObservableField observableField2 = this.f61227c;
        in.swiggy.android.mvvm.services.k kVar = this.f61236l;
        if (str == null || !str.equalsIgnoreCase(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG)) {
            observableField2.f(s.q(orderItem.mSubtotal));
            if (strikeOffEnabled) {
                observableField.f(s.r(orderItem.finalPrice));
            } else {
                observableField.f(s.q(orderItem.mSubtotal));
            }
        } else {
            observableField2.f(kVar.getString(in.swiggy.android.orderdetails.i.free_text));
            observableField.f((String) observableField2.b);
        }
        ObservableInt observableInt = this.f61230f;
        ObservableInt observableInt2 = this.f61231g;
        ObservableField observableField3 = this.f61229e;
        if (strikeOffEnabled) {
            String strR = s.r(orderItem.basePrice);
            SpannableString spannableString = new SpannableString(strR);
            spannableString.setSpan(new StrikethroughSpan(), 0, strR.length(), 18);
            observableField3.f(spannableString);
            observableInt2.f(com.facebook.appevents.internal.e.Q(intermediateTextColor, -12303292));
            observableInt.f(com.facebook.appevents.internal.e.Q(textColor, -12303292));
        } else {
            observableField3.f(new SpannableString(""));
            observableInt2.f(com.facebook.appevents.internal.e.Q("", -12303292));
            observableInt.f(com.facebook.appevents.internal.e.Q("", -12303292));
        }
        List<q> list2 = orderItem.mVariants;
        if ((list2 != null && !list2.isEmpty()) || ((list = orderItem.mAddons) != null && !list.isEmpty())) {
            if (!orderItem.mAddons.isEmpty()) {
                Iterator<in.swiggy.android.tejas.oldapi.models.order.i> it = orderItem.mAddons.iterator();
                while (it.hasNext()) {
                    strF = androidx.camera.camera2.internal.l.v(androidx.camera.camera2.internal.l.y(strF), it.next().mName, ", ");
                }
                strF = w.f(2, 0, strF);
            }
            if (!orderItem.mVariants.isEmpty()) {
                if (!orderItem.mAddons.isEmpty()) {
                    strF = strF.concat("\n");
                }
                Iterator<q> it2 = orderItem.mVariants.iterator();
                while (it2.hasNext()) {
                    strF = androidx.camera.camera2.internal.l.v(androidx.camera.camera2.internal.l.y(strF), it2.next().mName, ", ");
                }
                strF = w.f(2, 0, strF);
            }
        }
        boolean zA0 = com.bumptech.glide.d.a0(strF);
        ObservableBoolean observableBoolean = this.f61232h;
        if (zA0) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(true);
        }
        this.b.f(strF);
        String strD = orderItem.d();
        if (MenuItem.NON_VEG.equals(strD)) {
            this.f61235k = kVar.f(in.swiggy.android.dls.i.dls_ic_non_veg_12dp);
            return;
        }
        if (MenuItem.EGG.equals(strD)) {
            this.f61235k = kVar.f(in.swiggy.android.dls.i.dls_ic_egg_12dp);
        } else if (MenuItem.VEG.equals(strD)) {
            this.f61235k = kVar.f(in.swiggy.android.dls.i.dls_ic_veg_12dp);
        } else {
            this.f61235k = kVar.f(in.swiggy.android.dls.i.dls_ic_veg_12dp);
            this.f61234j.f(false);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }
}
