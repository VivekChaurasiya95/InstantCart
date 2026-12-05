package in.swiggy.android.dish.pdp.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dish.g;
import in.swiggy.android.dish.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/dish/pdp/views/RxBasicInfoRowView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "model", "", "setDataModel", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;)V", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RxBasicInfoRowView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsTextView f43780a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f43781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f43782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f43783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Restaurant f43784f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RxBasicInfoRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(h.view_rx_basic_info_row, this);
        View viewFindViewById = findViewById(g.aip_restaurant_name);
        viewFindViewById.getClass();
        this.f43780a = (DlsTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(g.aip_rating_icon);
        viewFindViewById2.getClass();
        this.b = viewFindViewById2;
        View viewFindViewById3 = findViewById(g.aip_rating);
        viewFindViewById3.getClass();
        this.f43781c = (DlsTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(g.aip_duration);
        viewFindViewById4.getClass();
        this.f43782d = (DlsTextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(g.aip_separator);
        viewFindViewById5.getClass();
        this.f43783e = viewFindViewById5;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    public void setDataModel(Restaurant model) {
        RestaurantAvailability restaurantAvailability;
        if (model == null) {
            return;
        }
        this.f43784f = model;
        String str = model.mName;
        if (str == null) {
            str = "";
        }
        this.f43780a.setText(str);
        String strL = model.l();
        if (strL == null) {
            strL = "";
        }
        DlsTextView dlsTextView = this.f43781c;
        dlsTextView.setText(strL);
        int i2 = !StringsKt.T(strL) ? 0 : 8;
        this.b.setVisibility(i2);
        dlsTextView.setVisibility(i2);
        String strO = model.o();
        if (strO == null || StringsKt.T(strO)) {
            strO = null;
        } else {
            RestaurantSla restaurantSla = model.sla;
            if (!Intrinsics.e(restaurantSla != null ? restaurantSla.serviceability : null, "SERVICEABLE") || (restaurantAvailability = model.availability) == null || !restaurantAvailability.isOpen) {
                strO = null;
            }
        }
        String str2 = strO != null ? strO : "";
        String string = StringsKt.u0(str2).toString();
        DlsTextView dlsTextView2 = this.f43782d;
        dlsTextView2.setText(string);
        int i3 = StringsKt.T(str2) ? 8 : 0;
        this.f43783e.setVisibility(i3);
        dlsTextView2.setVisibility(i3);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public Restaurant m282getDataModel() {
        return this.f43784f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RxBasicInfoRowView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ RxBasicInfoRowView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
