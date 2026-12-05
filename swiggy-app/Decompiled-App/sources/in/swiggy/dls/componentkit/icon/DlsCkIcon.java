package in.swiggy.dls.componentkit.icon;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.dls.componentkit.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkIcon extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Icon f80909a;
    public IconColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources.Theme f80910c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkIcon(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        a aVar = Icon.Companion;
        aVar.getClass();
        this.f80909a = Icon.VALUES[0];
        this.b = IconColor.values()[0];
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        this.f80910c = theme;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, n.DlsCkIcon, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        int i3 = typedArrayObtainStyledAttributes.getInt(n.DlsCkIcon_dls_ck_icon, 0);
        aVar.getClass();
        this.f80909a = Icon.VALUES[i3];
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, n.DlsCkIcon, 0, 0);
        typedArrayObtainStyledAttributes2.getClass();
        setIconTint(IconColor.values()[typedArrayObtainStyledAttributes2.getInt(n.DlsCkIcon_dls_ck_icon_tint, 0)]);
        setIconTint(this.b);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void c() {
        super.setImageResource(this.f80909a.getResId());
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(getContext().getColor(m.O(this.f80910c, this.b.getColorAttr())));
        colorStateListValueOf.getClass();
        setImageTintList(colorStateListValueOf);
    }

    public final void setIcon(@NotNull Icon icon) {
        icon.getClass();
        this.f80909a = icon;
        c();
    }

    public final void setIconTint(@NotNull IconColor iconColor) {
        iconColor.getClass();
        this.b = iconColor;
        c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkIcon(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DlsCkIcon(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
