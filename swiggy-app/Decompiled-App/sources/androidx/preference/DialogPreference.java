package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogPreference extends Preference {
    public DialogPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.DialogPreference, i2, 0);
        int i3 = j.DialogPreference_dialogTitle;
        int i4 = j.DialogPreference_android_dialogTitle;
        if (typedArrayObtainStyledAttributes.getString(i3) == null) {
            typedArrayObtainStyledAttributes.getString(i4);
        }
        int i5 = j.DialogPreference_dialogMessage;
        int i6 = j.DialogPreference_android_dialogMessage;
        if (typedArrayObtainStyledAttributes.getString(i5) == null) {
            typedArrayObtainStyledAttributes.getString(i6);
        }
        int i7 = j.DialogPreference_dialogIcon;
        int i8 = j.DialogPreference_android_dialogIcon;
        if (typedArrayObtainStyledAttributes.getDrawable(i7) == null) {
            typedArrayObtainStyledAttributes.getDrawable(i8);
        }
        int i9 = j.DialogPreference_positiveButtonText;
        int i10 = j.DialogPreference_android_positiveButtonText;
        if (typedArrayObtainStyledAttributes.getString(i9) == null) {
            typedArrayObtainStyledAttributes.getString(i10);
        }
        int i11 = j.DialogPreference_negativeButtonText;
        int i12 = j.DialogPreference_android_negativeButtonText;
        if (typedArrayObtainStyledAttributes.getString(i11) == null) {
            typedArrayObtainStyledAttributes.getString(i12);
        }
        typedArrayObtainStyledAttributes.getResourceId(j.DialogPreference_dialogLayout, typedArrayObtainStyledAttributes.getResourceId(j.DialogPreference_android_dialogLayout, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.bumptech.glide.d.L(context, g.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}
