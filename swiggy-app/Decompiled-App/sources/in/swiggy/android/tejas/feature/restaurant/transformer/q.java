package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Usage;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Usage usage = (Usage) obj;
        usage.getClass();
        if (new Usage(null, null, false, false, null, null, 63, null).equals(usage)) {
            return null;
        }
        return new in.swiggy.android.tejas.superV2.collection.i(Boolean.valueOf(usage.getText_icon_required()), usage.getText(), usage.getSub_text(), usage.getTag(), usage.getIs_colored_subtext());
    }
}
