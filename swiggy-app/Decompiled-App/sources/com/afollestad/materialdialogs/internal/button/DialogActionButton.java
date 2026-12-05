package com.afollestad.materialdialogs.internal.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.afollestad.materialdialogs.e;
import com.afollestad.materialdialogs.f;
import com.afollestad.materialdialogs.utils.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogActionButton extends AppCompatButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13907e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setClickable(true);
        setFocusable(true);
    }

    public final void a(Context context, final Context context2, boolean z) {
        int iC;
        context2.getClass();
        TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(new int[]{e.md_button_casing});
        try {
            int i2 = typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
            setSupportAllCaps(i2 == 1);
            boolean zP = in.swiggy.android.widget.grid.meals.view.di.a.p(context2);
            this.f13906d = b.c(context2, null, Integer.valueOf(e.md_color_button_text), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.button.DialogActionButton$update$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(b.c(context2, null, Integer.valueOf(e.colorPrimary), null, 10));
                }
            }, 2);
            this.f13907e = b.c(context, Integer.valueOf(zP ? f.md_disabled_text_light_theme : f.md_disabled_text_dark_theme), null, null, 12);
            setTextColor(this.f13906d);
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{e.md_button_selector});
            try {
                Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
                typedArrayObtainStyledAttributes2.recycle();
                if ((drawable instanceof RippleDrawable) && (iC = b.c(context, null, Integer.valueOf(e.md_ripple_color), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.button.DialogActionButton$update$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int iC2 = b.c(context2, null, Integer.valueOf(e.colorPrimary), null, 10);
                        return Integer.valueOf(Color.argb(30, Color.red(iC2), Color.green(iC2), Color.blue(iC2)));
                    }
                }, 2)) != 0) {
                    ((RippleDrawable) drawable).setColor(ColorStateList.valueOf(iC));
                }
                setBackground(drawable);
                if (z) {
                    setTextAlignment(6);
                    setGravity(8388629);
                } else {
                    setGravity(17);
                }
                setEnabled(isEnabled());
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes2.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setTextColor(z ? this.f13906d : this.f13907e);
    }

    public /* synthetic */ DialogActionButton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
