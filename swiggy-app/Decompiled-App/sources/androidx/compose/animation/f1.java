package androidx.compose.animation;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        l0 l0Var = (l0) obj;
        l0 l0Var2 = (l0) obj2;
        return Float.valueOf((l0Var.a() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (l0Var instanceof y0) && ((y0) l0Var).f2882k == null) ? -1.0f : l0Var.a()).compareTo(Float.valueOf((l0Var2.a() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (l0Var2 instanceof y0) && ((y0) l0Var2).f2882k == null) ? -1.0f : l0Var2.a()));
    }
}
