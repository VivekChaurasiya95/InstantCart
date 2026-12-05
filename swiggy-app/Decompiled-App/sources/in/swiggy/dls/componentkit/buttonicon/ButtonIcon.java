package in.swiggy.dls.componentkit.buttonicon;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.work.impl.model.p;
import com.bumptech.glide.e;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ButtonIcon extends MaterialButton {
    public NormalButtonSize t;
    public ButtonType u;
    public b v;
    public Position w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonIcon(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.t = NormalButtonSize.Medium;
        this.u = ButtonType.Primary;
        this.v = new a(e.q(context, f.dls_ck_one_benefits));
        this.w = Position.START;
    }

    private final void setButtonAssets(b bVar) {
        super.setIconPadding(getContext().getResources().getDimensionPixelSize(h.spacing_x_small));
        if (!(bVar instanceof a)) {
            p.j();
        } else {
            setIconSize(0);
            super.setIcon(((a) bVar).f80246a);
        }
    }

    private final void setIconPosition(Position position) {
        int i2 = c.f80247a[position.ordinal()];
        if (i2 == 1) {
            super.setIconGravity(1);
        } else if (i2 == 2) {
            super.setIconGravity(3);
        } else {
            p.j();
        }
    }

    @NotNull
    public final Position getAssetPosition() {
        return this.w;
    }

    @NotNull
    public final b getButtonAsset() {
        return this.v;
    }

    @NotNull
    public final NormalButtonSize getButtonSize() {
        return this.t;
    }

    @NotNull
    public final ButtonType getButtonType() {
        return this.u;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMeasuredDimension(getMeasuredWidth(), getResources().getDimensionPixelSize(this.t.getSizeDimen()));
    }

    public final void setAssetPosition(@NotNull Position position) {
        position.getClass();
        setIconPosition(position);
        this.w = position;
    }

    public final void setButtonAsset(@NotNull b bVar) {
        bVar.getClass();
        setButtonAssets(bVar);
        this.v = bVar;
    }

    public final void setButtonSize(@NotNull NormalButtonSize normalButtonSize) {
        normalButtonSize.getClass();
        this.t = normalButtonSize;
        requestLayout();
        invalidate();
    }

    public final void setButtonType(@NotNull ButtonType buttonType) {
        buttonType.getClass();
        int bgColorAttr = buttonType.getBgColorAttr();
        int colorAttr = buttonType.getTextColor().getColorAttr();
        Context context = getContext();
        context.getClass();
        int i2 = in.swiggy.android.dls.f.colorBackgroundButtonDisabled;
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_enabled}};
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{bgColorAttr});
        typedArrayObtainStyledAttributes2.getClass();
        int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
        typedArrayObtainStyledAttributes2.recycle();
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{color, color2});
        Context context2 = getContext();
        context2.getClass();
        int colorAttr2 = TextColor.TEXT_COLOR_BUTTON_DISABLED.getColorAttr();
        int[][] iArr2 = {new int[]{-16842910}, new int[]{R.attr.state_enabled}};
        TypedArray typedArrayObtainStyledAttributes3 = context2.getTheme().obtainStyledAttributes(new int[]{colorAttr2});
        typedArrayObtainStyledAttributes3.getClass();
        int color3 = typedArrayObtainStyledAttributes3.getColor(0, 0);
        typedArrayObtainStyledAttributes3.recycle();
        TypedArray typedArrayObtainStyledAttributes4 = context2.getTheme().obtainStyledAttributes(new int[]{colorAttr});
        typedArrayObtainStyledAttributes4.getClass();
        int color4 = typedArrayObtainStyledAttributes4.getColor(0, 0);
        typedArrayObtainStyledAttributes4.recycle();
        ColorStateList colorStateList2 = new ColorStateList(iArr2, new int[]{color3, color4});
        super.setBackgroundTintList(colorStateList);
        setTextColor(colorStateList2);
        this.u = buttonType;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ButtonIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ButtonIcon(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ButtonIcon(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? in.swiggy.android.dls.f.normalButtonStyle : i2);
    }
}
