package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.ButtonType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ButtonType buttonType = (ButtonType) obj;
        buttonType.getClass();
        if ((buttonType instanceof ButtonType.Unrecognized) || Intrinsics.e(buttonType, ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            return in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType.BUTTON_TYPE_INVALID;
        }
        if (Intrinsics.e(buttonType, ButtonType.BUTTON_TYPE_POSITIVE.INSTANCE)) {
            return in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType.BUTTON_TYPE_POSITIVE;
        }
        if (Intrinsics.e(buttonType, ButtonType.BUTTON_TYPE_PRIMARY.INSTANCE)) {
            return in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType.BUTTON_TYPE_PRIMARY;
        }
        if (Intrinsics.e(buttonType, ButtonType.BUTTON_TYPE_SECONDARY.INSTANCE)) {
            return in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType.BUTTON_TYPE_SECONDARY;
        }
        if (Intrinsics.e(buttonType, ButtonType.BUTTON_TYPE_TERTIARY.INSTANCE)) {
            return in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType.BUTTON_TYPE_TERTIARY;
        }
        p.j();
        return null;
    }
}
