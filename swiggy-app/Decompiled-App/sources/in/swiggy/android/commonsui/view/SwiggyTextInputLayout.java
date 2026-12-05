package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Keep;
import com.google.android.material.textfield.TextInputLayout;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class SwiggyTextInputLayout extends TextInputLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32749a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f32750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Method f32751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32752e;

    public SwiggyTextInputLayout(Context context) {
        super(context, null, com.google.android.material.k.Widget_Design_TextInputLayout);
        this.f32749a = -1.0f;
        a(null);
    }

    @Keep
    private void adjustBounds() {
        if (this.b == null) {
            return;
        }
        try {
            EditText editText = getEditText();
            if (editText != null) {
                this.f32750c.left = editText.getLeft() + editText.getPaddingLeft();
                this.f32751d.invoke(this.b, null);
            }
        } catch (Throwable th) {
            w.l("SwiggyTextInputLayout", th);
        }
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout_hintFont)) {
                setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(getContext(), Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout_hintFont, Font.Regular.ordinal())]));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout_overrideEditTextFontSize)) {
                this.f32749a = typedArrayObtainStyledAttributes.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout_overrideEditTextFontSize, (int) this.f32749a);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout_avoidDrawableMargins)) {
                this.f32752e = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyTextInputLayout_avoidDrawableMargins, false);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f32752e) {
            try {
                Field declaredField = TextInputLayout.class.getDeclaredField("collapsingTextHelper");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                this.b = obj;
                Field declaredField2 = obj.getClass().getDeclaredField("collapsedBounds");
                declaredField2.setAccessible(true);
                this.f32750c = (Rect) declaredField2.get(this.b);
                this.f32751d = this.b.getClass().getDeclaredMethod("recalculate", null);
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException e2) {
                this.b = null;
                this.f32750c = null;
                this.f32751d = null;
                e2.printStackTrace();
            }
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.f32749a == -1.0f || !(view instanceof EditText)) {
            super.addView(view, i2, layoutParams);
            return;
        }
        EditText editText = (EditText) view;
        float textSize = editText.getTextSize();
        editText.setTextSize(0, this.f32749a);
        super.addView(view, i2, layoutParams);
        editText.setTextSize(0, textSize);
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f32752e) {
            adjustBounds();
        }
    }

    public SwiggyTextInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.material.k.Widget_Design_TextInputLayout);
        this.f32749a = -1.0f;
        a(attributeSet);
    }

    public SwiggyTextInputLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, com.google.android.material.k.Widget_Design_TextInputLayout);
        this.f32749a = -1.0f;
        a(attributeSet);
    }
}
