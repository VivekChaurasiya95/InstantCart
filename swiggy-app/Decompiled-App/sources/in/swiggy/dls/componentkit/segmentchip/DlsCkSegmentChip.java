package in.swiggy.dls.componentkit.segmentchip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.o0;
import androidx.work.impl.model.p;
import com.google.firebase.messaging.Constants;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.g;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.i;
import in.swiggy.android.dls.cardcontainer.j;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.databinding.v0;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.componentkit.n;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.m;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010\u0010J\u0019\u0010(\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)R\"\u0010-\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lin/swiggy/dls/componentkit/segmentchip/DlsCkSegmentChip;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/segmentchip/b;", "Landroid/widget/Checkable;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/segmentchip/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/segmentchip/b;)V", "", "color", "setBackgroundOverlay", "(I)V", "", "alpha", "setBackgroundOverlayAlpha", "(F)V", "Landroid/view/View$OnClickListener;", "listener", "setChipClickListener", "(Landroid/view/View$OnClickListener;)V", "Lin/swiggy/android/dls/cardcontainer/j;", "elevationConfig", "setElevation", "(Lin/swiggy/android/dls/cardcontainer/j;)V", "", "checked", "setChecked", "(Z)V", "setIcon", "", Constants.ScionAnalytics.PARAM_LABEL, "setLabel", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function1;", "onSelectionChanged", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DlsCkSegmentChip extends ConstraintLayout implements Checkable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f82035d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f82036a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Haptic f82037c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkSegmentChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DlsCkSegmentChip$binding$1.b);
        aVarO.getClass();
        this.f82036a = (v0) aVarO;
        Haptic haptic = Haptic.Weak;
        this.f82037c = haptic;
        this.f82037c = m.v(context, attributeSet, haptic);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, n.DlsCkSegmentChip, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        setSelected(typedArrayObtainStyledAttributes.getBoolean(n.DlsCkSegmentChip_dls_ck_selected, false));
        typedArrayObtainStyledAttributes.recycle();
        m(isSelected());
        setElevation(h.f44054a);
    }

    private final Function1<Boolean, Unit> getOnSelectionChanged() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.f82045d;
        }
        return null;
    }

    public static final GradientDrawable l(Ref$FloatRef ref$FloatRef, DlsCkSegmentChip dlsCkSegmentChip, String str, String str2) {
        Resources resources;
        GradientDrawable gradientDrawableD = x0.d(0);
        try {
            k kVar = Result.b;
            gradientDrawableD.setColor(Color.parseColor(str));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
        try {
            Context context = dlsCkSegmentChip.getContext();
            gradientDrawableD.setStroke((int) TypedValue.applyDimension(1, 1.5f, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics()), Color.parseColor(str2));
        } catch (Throwable th2) {
            k kVar3 = Result.b;
            new Result.Failure(th2);
        }
        gradientDrawableD.setCornerRadius(ref$FloatRef.f87426a);
        return gradientDrawableD;
    }

    private final void setIcon(b model) {
        model.getClass();
        v0 v0Var = this.f82036a;
        AppCompatImageView appCompatImageView = v0Var.b;
        appCompatImageView.setImageDrawable(null);
        appCompatImageView.setVisibility(8);
        AppCompatImageView appCompatImageView2 = v0Var.f80749c;
        appCompatImageView2.setImageDrawable(null);
        appCompatImageView2.setVisibility(8);
    }

    private final void setLabel(String label) {
        TextColor textColor;
        v0 v0Var = this.f82036a;
        v0Var.f80750d.setText(label);
        b bVar = this.b;
        if (bVar == null || (textColor = bVar.f82044c.f82040d) == null) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        v0Var.f80750d.setTextColor(textColor);
    }

    public final void m(boolean z) {
        TextColor textColor;
        TextColor textColor2;
        b bVar = this.b;
        if (bVar == null || (textColor = bVar.f82044c.f82039c) == null) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        }
        if (bVar == null || (textColor2 = bVar.f82044c.f82040d) == null) {
            textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (!z) {
            textColor = textColor2;
        }
        this.f82036a.f80750d.setTextColor(textColor);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b bVar = this.b;
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, bVar != null ? bVar.b.b : null));
        accessibilityNodeInfo.setClassName("");
    }

    public final void setBackgroundOverlay(int color) {
        View view = this.f82036a.f80751e;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(getContext().getColor(color));
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        o0.i(view, colorStateListValueOf);
    }

    public final void setBackgroundOverlayAlpha(float alpha) {
        this.f82036a.f80751e.setAlpha(alpha);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        String str;
        b bVar = this.b;
        if (bVar == null || (str = bVar.b.f43904a) == null) {
            str = "";
        }
        setContentDescription(str);
        setSelected(checked);
        boolean zIsSelected = isSelected();
        b bVar2 = this.b;
        if (bVar2 != null) {
            setIcon(bVar2);
            m(zIsSelected);
            Function1<Boolean, Unit> onSelectionChanged = getOnSelectionChanged();
            if (onSelectionChanged != null) {
                onSelectionChanged.invoke(Boolean.valueOf(zIsSelected));
            }
        }
    }

    public final void setChipClickListener(@NotNull View.OnClickListener listener) {
        listener.getClass();
        setOnClickListener(new d0(6, this, listener));
    }

    public void setDataModel(@NotNull b model) {
        CharSequence charSequence;
        Resources resources;
        model.getClass();
        this.b = model;
        a aVar = model.f82044c;
        String str = aVar.f82038a;
        CharSequence charSequence2 = "";
        if (str == null) {
            str = "";
        }
        String str2 = aVar.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = aVar.f82041e;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = aVar.f82042f;
        if (str4 == null) {
            str4 = "";
        }
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        Context context = getContext();
        ref$FloatRef.f87426a = TypedValue.applyDimension(1, 24.0f, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, l(ref$FloatRef, this, str, str3));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, l(ref$FloatRef, this, str, str3));
        stateListDrawable.addState(new int[0], l(ref$FloatRef, this, str2, str4));
        setBackground(stateListDrawable);
        setLabel(model.f82043a);
        setIcon(model);
        b bVar = this.b;
        if (bVar != null && (charSequence = bVar.b.f43904a) != null) {
            charSequence2 = charSequence;
        }
        setContentDescription(charSequence2);
    }

    public final void setElevation(@NotNull j elevationConfig) {
        float dimension;
        elevationConfig.getClass();
        if (elevationConfig instanceof h) {
            dimension = getResources().getDimension(e.dls_ck_dimen_0dp);
        } else if (elevationConfig instanceof i) {
            dimension = getContext().getResources().getDimension(in.swiggy.android.dls.h.elevation_lifted);
        } else {
            if (!(elevationConfig instanceof g)) {
                p.j();
                return;
            }
            dimension = getContext().getResources().getDimension(((g) elevationConfig).f44053a);
        }
        setElevation(dimension);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isSelected());
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m409getDataModel() {
        return this.b;
    }
}
