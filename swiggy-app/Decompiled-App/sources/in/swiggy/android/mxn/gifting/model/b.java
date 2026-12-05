package in.swiggy.android.mxn.gifting.model;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.tejas.commons.gradient.c;
import in.swiggy.dls.giftstore_component_kit.product_item.model.e;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static e a(in.swiggy.android.tejas.commons.gradient.b bVar) {
        Float fValueOf = Float.valueOf(1.0f);
        return bVar != null ? new e(bVar.a(), bVar.c(), c.a(bVar.b())) : new e(a0.j("#F2F2F2", "#00F2F2F2"), a0.j(fValueOf, fValueOf), GradientDrawable.Orientation.TOP_BOTTOM);
    }
}
