package in.swiggy.android.tejas.feature.home.transformers.multicreative;

import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LeftToRightLinearGradient leftToRightLinearGradient = (LeftToRightLinearGradient) obj;
        leftToRightLinearGradient.getClass();
        return new in.swiggy.android.tejas.commons.home.model.multicreative.LeftToRightLinearGradient(leftToRightLinearGradient.getStart_color_hexcode(), leftToRightLinearGradient.getEnd_color_hexcode(), leftToRightLinearGradient.getMid_color_hexcode());
    }
}
