package in.swiggy.dls.toing.componentkit.addButton;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dinersone.dineoutHalfCard.f;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.c;
import in.swiggy.android.dls.addbutton.p;
import in.swiggy.android.dls.addbutton.q;
import in.swiggy.android.dls.addbutton.r;
import in.swiggy.android.dls.addbutton.s;
import in.swiggy.android.dls.addbutton.t;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.toing.componentkit.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/dls/toing/componentkit/addButton/AddItemButtonV2ToingVariant;", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;", "buttonV2Variant", "", "setButtonBackground", "(Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;)V", "toing_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddItemButtonV2ToingVariant extends AddItemButtonV2 {
    public AnimatorSet H;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddItemButtonV2ToingVariant(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
        attributeSet.getClass();
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public final void C(int i2, int i3) {
        super.C(i2, i3);
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ConstraintLayout constraintLayout = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b;
        Property property = View.SCALE_X;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, 1.0f, 0.9f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(constraintLayout, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.0f, 0.9f));
        objectAnimatorOfPropertyValuesHolder.setDuration(85L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.9f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.9f, 1.0f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(150L);
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet2.addListener(new a(0, this));
        animatorSet2.start();
        this.H = animatorSet2;
    }

    public final void D(boolean z) {
        if (z) {
            ConstraintLayout constraintLayout = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b;
            constraintLayout.setOutlineProvider(new f(1, constraintLayout.getResources().getDimension(h.dimen_8dp), false));
            constraintLayout.setClipToOutline(true);
            constraintLayout.setElevation(constraintLayout.getContext().getResources().getDimension(h.spacing_x_small));
            return;
        }
        ConstraintLayout constraintLayout2 = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b;
        constraintLayout2.setOutlineProvider(new f(1, constraintLayout2.getResources().getDimension(h.dimen_0dp), false));
        constraintLayout2.setClipToOutline(false);
        constraintLayout2.setElevation(constraintLayout2.getContext().getResources().getDimension(h.spacing_0));
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public final void n(w wVar) {
        c cVar;
        if (wVar == null) {
            wVar = u.f43985c;
        }
        if (wVar instanceof v) {
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_small), b.toing_ck_ic_add_icon_compact, b.toing_ck_ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(getResources().getDimensionPixelSize(h.spacing_x_small)));
        } else if (wVar instanceof s) {
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_medium), b.toing_ck_ic_add_icon_compact, b.toing_ck_ic_sub_icon_large, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON1, null);
        } else if (wVar.equals(p.f43980c)) {
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_medium), b.toing_ck_ic_add_icon_small, b.toing_ck_ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
        } else if (wVar.equals(q.f43981c)) {
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_small), b.toing_ck_ic_add_icon_large, b.toing_ck_ic_sub_icon_large, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON1, null);
        } else if (wVar.equals(r.f43982c)) {
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_small), b.toing_ck_ic_add_icon_small, b.toing_ck_ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(getResources().getDimensionPixelSize(h.spacing_x_small)));
        } else if (wVar.equals(t.f43984c)) {
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_small), b.toing_ck_ic_add_icon_small, b.toing_ck_ic_sub_icon_small, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
        } else {
            if (!wVar.equals(u.f43985c)) {
                androidx.work.impl.model.p.j();
                return;
            }
            cVar = new c(getResources().getDimensionPixelSize(h.spacing_small), b.toing_ck_ic_add_icon_small, b.toing_ck_ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(getResources().getDimensionPixelSize(h.spacing_x_small)));
        }
        p(cVar);
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.H = null;
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public void setButtonBackground(AddItemButtonV2Variant buttonV2Variant) {
        if (getQuantity() != 0) {
            D(false);
            setButtonContainerBackground(Integer.valueOf(b.toing_ck_add_button_quantity_selector));
        } else if ((getButtonSize() instanceof v) || (getButtonSize() instanceof s)) {
            D(true);
            setButtonContainerBackground(Integer.valueOf(b.toing_ck_add_button_compact_selector));
        } else {
            D(false);
            setButtonContainerBackground(Integer.valueOf(b.toing_ck_add_button_default_selector));
        }
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public final void x(int i2, w wVar) {
        wVar.getClass();
        setPadding(0, 0, getResources().getDimensionPixelSize(h.shadow_offset), 0);
        if (i2 != 0) {
            setButtonContainerBackground(Integer.valueOf(b.toing_ck_add_button_quantity_selector));
            D(false);
        } else if ((wVar instanceof v) || (wVar instanceof s)) {
            D(true);
            setButtonContainerBackground(Integer.valueOf(b.toing_ck_add_button_compact_selector));
        } else {
            D(false);
            setButtonContainerBackground(Integer.valueOf(b.toing_ck_add_button_default_selector));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddItemButtonV2ToingVariant(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public /* synthetic */ AddItemButtonV2ToingVariant(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
