package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    public static PaddingInfo a(Padding padding) {
        padding.getClass();
        return new PaddingInfo(Float.valueOf(padding.getTop()), Float.valueOf(padding.getBottom()), Float.valueOf(padding.getLeft()), Float.valueOf(padding.getRight()));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Padding) obj);
    }
}
