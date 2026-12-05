package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.listing.grid.model.TextDecoration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ImageInfoLayoutCard.TextDecoration textDecoration = (ImageInfoLayoutCard.TextDecoration) obj;
        textDecoration.getClass();
        if (Intrinsics.e(textDecoration, ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_INVALID.INSTANCE)) {
            return TextDecoration.NONE;
        }
        if (Intrinsics.e(textDecoration, ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_STRIKE_THROUGH.INSTANCE)) {
            return TextDecoration.STRIKE_THROUGH;
        }
        if (Intrinsics.e(textDecoration, ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_UNDERLINE.INSTANCE)) {
            return TextDecoration.UNDERLINE;
        }
        if (textDecoration instanceof ImageInfoLayoutCard.TextDecoration.Unrecognized) {
            return TextDecoration.NONE;
        }
        androidx.work.impl.model.p.j();
        return null;
    }
}
