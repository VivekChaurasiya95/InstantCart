package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.l;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/DineCashOfferItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/d;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class DineCashOfferItem extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f83142a;
    public in.swiggy.dls.do_component_kit.offerwidget.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f83143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f83144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f83145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ShapeableImageView f83146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f83147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f83148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g f83149i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineCashOfferItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = q.C;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        q qVar = (q) z.s(layoutInflaterFrom, in.swiggy.dls.do_component_kit.g.dls_ck_dine_cash_in_offer_widget_v3, this, true, null);
        qVar.getClass();
        this.f83142a = qVar;
        DlsTextView dlsTextView = qVar.A;
        dlsTextView.getClass();
        this.f83143c = dlsTextView;
        DlsTextView dlsTextView2 = qVar.z;
        dlsTextView2.getClass();
        this.f83144d = dlsTextView2;
        AppCompatImageView appCompatImageView = qVar.y;
        appCompatImageView.getClass();
        this.f83145e = appCompatImageView;
        ShapeableImageView shapeableImageView = qVar.x;
        shapeableImageView.getClass();
        this.f83146f = shapeableImageView;
        View view = qVar.w;
        view.getClass();
        this.f83147g = view;
        setOnClickListener(this);
        this.f83148h = new in.swiggy.android.dls.titleBar.delegate.f(this, 29);
        this.f83149i = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 18);
    }

    public final void l(boolean z) {
        LinearLayout.LayoutParams layoutParams;
        View view = this.f83147g;
        if (z) {
            view.setBackground(null);
        } else {
            view.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_background_tertiary_corner_12dp);
        }
        q qVar = this.f83142a;
        LinearLayout linearLayout = qVar.B;
        linearLayout.getClass();
        DlsTextView dlsTextView = qVar.z;
        dlsTextView.getClass();
        AppCompatImageView appCompatImageView = qVar.y;
        appCompatImageView.getClass();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
        androidx.constraintlayout.widget.q qVar2 = new androidx.constraintlayout.widget.q();
        qVar2.g(this);
        if (z) {
            int id = linearLayout.getId();
            qVar2.i(id, 3, 0, 3, 0);
            qVar2.i(id, 4, 0, 4, 0);
            l lVar = (l) qVar2.f9543g.get(Integer.valueOf(id));
            if (lVar != null) {
                lVar.f9491e.y = 0.5f;
            }
            qVar2.w(appCompatImageView.getId(), 6, dimensionPixelSize3);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
            layoutParams = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams != null) {
                layoutParams.setMarginStart(dimensionPixelSize);
            }
        } else {
            qVar2.h(linearLayout.getId(), 3, 0, 3);
            qVar2.e(linearLayout.getId(), 4);
            qVar2.w(appCompatImageView.getId(), 6, dimensionPixelSize2);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(0);
            ViewGroup.LayoutParams layoutParams3 = dlsTextView.getLayoutParams();
            layoutParams = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams != null) {
                layoutParams.setMarginStart(0);
            }
        }
        qVar2.b(this);
        dlsTextView.requestLayout();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    public void setDataModel(in.swiggy.dls.do_component_kit.offerwidget.model.d model) {
        this.b = model;
        int i2 = 8;
        if (model == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        DoTextInfoV2 doTextInfoV2 = model.b;
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 == null && (textStyleV2 = model.f82972m) == null) {
            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
        }
        DlsTextView dlsTextView = this.f83143c;
        dlsTextView.setTextStyleV2(textStyleV2);
        TextColor textColor = doTextInfoV2.b;
        if (textColor == null) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        dlsTextView.setTextColor(textColor);
        dlsTextView.setText(doTextInfoV2.f79601a);
        String str = model.f82963d;
        DlsTextView dlsTextView2 = this.f83144d;
        dlsTextView2.setText(str);
        TextStyleV2 textStyleV3 = model.n;
        if (textStyleV3 == null) {
            textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        }
        dlsTextView2.setTextStyleV2(textStyleV3);
        in.swiggy.android.dls.imageloading.e eVar = model.f82965f;
        String str2 = eVar.f45173a;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_widget_dineCashInfo_icon);
        if (str2.length() > 0) {
            eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, str2), this.f83145e, this.f83149i);
        }
        in.swiggy.android.dls.imageloading.e eVar2 = model.f82968i;
        String str3 = eVar2.f45173a;
        int length = str3.length();
        ShapeableImageView shapeableImageView = this.f83146f;
        if (length <= 0) {
            shapeableImageView.setVisibility(8);
            return;
        }
        shapeableImageView.setVisibility(0);
        if (!shapeableImageView.isLaidOut() || shapeableImageView.isLayoutRequested()) {
            shapeableImageView.addOnLayoutChangeListener(new com.google.android.material.tabs.j(i2, eVar2, this));
        } else {
            if (shapeableImageView.getWidth() <= 0 || shapeableImageView.getHeight() <= 0) {
                return;
            }
            eVar2.f45174c.a(eVar2.b.b(shapeableImageView.getHeight(), -1, str3), shapeableImageView, this.f83148h);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.d m457getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DineCashOfferItem(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DineCashOfferItem(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
