package in.swiggy.android.dls.icon;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.r;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class DlsIcon extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Icon f45156a;
    public IconColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Resources.Theme f45157c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsIcon(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        a aVar = Icon.Companion;
        aVar.getClass();
        this.f45156a = Icon.VALUES[0];
        b bVar = IconColor.Companion;
        bVar.getClass();
        this.b = IconColor.VALUES[0];
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        this.f45157c = theme;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r.DlsIcon, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        int i3 = typedArrayObtainStyledAttributes.getInt(r.DlsIcon_dlsIcon, 0);
        aVar.getClass();
        this.f45156a = Icon.VALUES[i3];
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, r.DlsIcon, 0, 0);
        typedArrayObtainStyledAttributes2.getClass();
        int i4 = typedArrayObtainStyledAttributes2.getInt(r.DlsIcon_dlsIconTint, 0);
        bVar.getClass();
        IconColor iconColor = IconColor.VALUES[i4];
        this.b = iconColor;
        setIconTint(iconColor);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void c() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(getContext().getColor(m.O(this.f45157c, this.b.getColorAttr())));
        colorStateListValueOf.getClass();
        setImageTintList(colorStateListValueOf);
    }

    public final void d(ThemeType themeType) {
        themeType.getClass();
        Context context = getContext();
        context.getClass();
        this.f45157c = u.k0(themeType, context);
        super.setImageResource(this.f45156a.getResId());
        c();
    }

    public final void setIcon(@NotNull Icon icon) {
        icon.getClass();
        this.f45156a = icon;
        super.setImageResource(icon.getResId());
        c();
    }

    public final void setIconTint(@NotNull IconColor iconColor) {
        iconColor.getClass();
        this.b = iconColor;
        super.setImageResource(this.f45156a.getResId());
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    @d
    public /* synthetic */ void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    @d
    public /* synthetic */ void setImageResource(int i2) {
        super.setImageResource(i2);
        c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ DlsIcon(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsIcon(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
