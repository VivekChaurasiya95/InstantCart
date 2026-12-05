package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.content.res.Resources;
import android.widget.CompoundButton;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements CompoundButton.OnCheckedChangeListener {
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        compoundButton.getClass();
        if (z) {
            Resources.Theme theme = compoundButton.getContext().getTheme();
            theme.getClass();
            compoundButton.setTextAppearance(m.O(theme, in.swiggy.android.dls.f.textAppearanceBody1Medium));
        } else {
            Resources.Theme theme2 = compoundButton.getContext().getTheme();
            theme2.getClass();
            compoundButton.setTextAppearance(m.O(theme2, in.swiggy.android.dls.f.textAppearanceBody1Regular));
        }
    }
}
