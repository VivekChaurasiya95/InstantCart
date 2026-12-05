package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import com.bumptech.glide.e;
import com.facebook.appevents.cloudbridge.c;
import com.google.android.material.b;
import com.google.android.material.l;
import com.google.android.material.theme.overlay.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(a.a(context, attributeSet, i2, i3), attributeSet, i2);
        Context context2 = getContext();
        TypedValue typedValueT = c.T(context2, b.textAppearanceLineHeightEnabled);
        if (typedValueT != null && typedValueT.type == 18 && typedValueT.data == 0) {
            return;
        }
        Resources.Theme theme = context2.getTheme();
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, l.MaterialTextView, i2, i3);
        int[] iArr = {l.MaterialTextView_android_lineHeight, l.MaterialTextView_lineHeight};
        int iP = -1;
        for (int i4 = 0; i4 < 2 && iP < 0; i4++) {
            iP = e.p(context2, typedArrayObtainStyledAttributes, iArr[i4], -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (iP != -1) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, l.MaterialTextView, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(l.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, l.MaterialTextAppearance);
            Context context3 = getContext();
            int[] iArr2 = {l.MaterialTextAppearance_android_lineHeight, l.MaterialTextAppearance_lineHeight};
            int iP2 = -1;
            for (int i5 = 0; i5 < 2 && iP2 < 0; i5++) {
                iP2 = e.p(context3, typedArrayObtainStyledAttributes3, iArr2[i5], -1);
            }
            typedArrayObtainStyledAttributes3.recycle();
            if (iP2 >= 0) {
                setLineHeight(iP2);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        TypedValue typedValueT = c.T(context, b.textAppearanceLineHeightEnabled);
        if (typedValueT != null && typedValueT.type == 18 && typedValueT.data == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i2, l.MaterialTextAppearance);
        Context context2 = getContext();
        int[] iArr = {l.MaterialTextAppearance_android_lineHeight, l.MaterialTextAppearance_lineHeight};
        int iP = -1;
        for (int i3 = 0; i3 < 2 && iP < 0; i3++) {
            iP = e.p(context2, typedArrayObtainStyledAttributes, iArr[i3], -1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (iP >= 0) {
            setLineHeight(iP);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    public MaterialTextView(Context context) {
        this(context, null);
    }
}
