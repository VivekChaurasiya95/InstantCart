package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.bumptech.glide.d.L(context, g.preferenceCategoryStyle, R.attr.preferenceCategoryStyle), 0);
    }
}
