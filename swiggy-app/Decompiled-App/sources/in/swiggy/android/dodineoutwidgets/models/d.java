package in.swiggy.android.dodineoutwidgets.models;

import com.swiggy.gandalf.widgets.v2.Tag;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final TagDisplayType a(Tag tag, int i2) {
        return (Intrinsics.e(tag.getDisplay_type(), Tag.DisplayType.DISPLAY_TYPE_FLIP.INSTANCE) || (Intrinsics.e(tag.getDisplay_type(), Tag.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE) && i2 > 1)) ? TagDisplayType.FLIP : TagDisplayType.SEQUENCE;
    }
}
