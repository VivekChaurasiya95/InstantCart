package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Copy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Copy copy = (Copy) obj;
        copy.getClass();
        if (Intrinsics.e(copy, new Copy(null, false, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.superV2.collection.f(copy.getText(), Boolean.valueOf(copy.getIs_icon_required()));
    }
}
