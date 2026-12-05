package in.swiggy.android.widget.primaryfilters.vegmode;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import com.bumptech.glide.e;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widgets.primaryfilters.b;
import in.swiggy.android.widgets.primaryfilters.c;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/widget/primaryfilters/vegmode/DiscoveryVegToggle;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/primaryfilters/vegmode/VegModeState;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/widget/primaryfilters/vegmode/VegModeState;", "model", "", "setDataModel", "(Lin/swiggy/android/widget/primaryfilters/vegmode/VegModeState;)V", "", "scaleFactor", "setToggleScaleFactor", "(F)V", "widget-primaryfilters"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryVegToggle extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widgets.primaryfilters.databinding.a f76469a;
    public VegModeState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f76472e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryVegToggle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DiscoveryVegToggle$binding$1.b);
        aVarO.getClass();
        this.f76469a = (in.swiggy.android.widgets.primaryfilters.databinding.a) aVarO;
        this.f76470c = getResources().getDimensionPixelSize(b.discovery_toggle_indicator_size);
        this.f76471d = getResources().getDimensionPixelSize(g.dimen_40dp);
        this.f76472e = 1.0f;
    }

    public final void l(VegModeToggleState vegModeToggleState) {
        int i2 = a.f76476a[vegModeToggleState.ordinal()];
        in.swiggy.android.widgets.primaryfilters.databinding.a aVar = this.f76469a;
        if (i2 == 1) {
            aVar.f79563c.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            aVar.f79567g.setBackground(e.q(getContext(), c.toggle_parent_unselected_bg));
            aVar.f79569i.setVisibility(8);
            aVar.f79568h.setVisibility(0);
            aVar.f79570j.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
            return;
        }
        aVar.f79563c.setTranslationX(this.f76471d - this.f76470c);
        aVar.f79567g.setBackground(e.q(getContext(), c.toggle_parent_selected_bg));
        aVar.f79569i.setVisibility(0);
        aVar.f79568h.setVisibility(8);
        aVar.f79570j.setTextColor(TextColor.COLOR_POSITIVE);
    }

    public final void m(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f2 = this.f76472e;
        in.swiggy.android.widgets.primaryfilters.databinding.a aVar = this.f76469a;
        if (f2 >= 1.0f) {
            ViewGroup.LayoutParams layoutParams = aVar.f79567g.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, i2 + 4, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
            }
            ViewGroup.LayoutParams layoutParams2 = aVar.b.getLayoutParams();
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, getResources().getDimensionPixelSize(g.dimen_5dp) + i2, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                return;
            }
            return;
        }
        VegModeState vegModeState = this.b;
        if (vegModeState != null) {
            int dimensionPixelSize = (int) (((vegModeState.f76475d * f2) - getResources().getDimensionPixelSize(g.dimen_50dp)) / 2.0f);
            ViewGroup.LayoutParams layoutParams3 = aVar.f79567g.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, dimensionPixelSize + 4, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
            }
        }
        ViewGroup.LayoutParams layoutParams4 = aVar.b.getLayoutParams();
        marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (int) ((getResources().getDimensionPixelSize(g.dimen_5dp) + i2) * this.f76472e), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    public void setDataModel(@NotNull VegModeState model) {
        model.getClass();
        this.b = model;
        in.swiggy.android.widgets.primaryfilters.databinding.a aVar = this.f76469a;
        DlsTextView dlsTextView = aVar.f79570j;
        View view = aVar.f79566f;
        View view2 = aVar.f79565e;
        View view3 = aVar.f79564d;
        dlsTextView.setText(model.b);
        m(model.f76474c);
        VegModeToggleState vegModeToggleState = model.f76473a;
        int i2 = a.f76476a[vegModeToggleState.ordinal()];
        if (i2 == 1) {
            view3.setVisibility(0);
            view2.setVisibility(8);
            view.setVisibility(8);
            l(vegModeToggleState);
            return;
        }
        if (i2 == 2) {
            view3.setVisibility(8);
            view2.setVisibility(8);
            view.setVisibility(0);
            l(vegModeToggleState);
            return;
        }
        if (i2 != 3) {
            p.j();
            return;
        }
        view3.setVisibility(8);
        view2.setVisibility(0);
        view.setVisibility(8);
        l(vegModeToggleState);
    }

    public final void setToggleScaleFactor(float scaleFactor) {
        in.swiggy.android.widgets.primaryfilters.databinding.a aVar = this.f76469a;
        if (scaleFactor < 1.0f) {
            FrameLayout frameLayout = aVar.f79567g;
            View view = aVar.b;
            DlsTextView dlsTextView = aVar.f79570j;
            frameLayout.setScaleX(scaleFactor);
            aVar.f79567g.setScaleY(scaleFactor);
            view.setScaleX(scaleFactor);
            view.setScaleY(scaleFactor);
            if (this.b != null) {
                if (scaleFactor == -1.0f) {
                    return;
                }
                if (dlsTextView.getTag() == null) {
                    dlsTextView.setTag(Float.valueOf(dlsTextView.getTextSize()));
                }
                Object tag = dlsTextView.getTag();
                tag.getClass();
                dlsTextView.setTextSize(0, ((Float) tag).floatValue() * scaleFactor);
            }
        } else {
            FrameLayout frameLayout2 = aVar.f79567g;
            View view2 = aVar.b;
            frameLayout2.setScaleX(1.0f);
            aVar.f79567g.setScaleY(1.0f);
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            aVar.f79570j.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_BOLD);
        }
        this.f76472e = scaleFactor;
        VegModeState vegModeState = this.b;
        if (vegModeState != null) {
            m(vegModeState.f76474c);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public VegModeState m345getDataModel() {
        return this.b;
    }
}
