package androidx.compose.ui.text.android.selection;

import android.text.SegmentFinder;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends SegmentFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f8341a;

    public a(j jVar) {
        this.f8341a = jVar;
    }

    public final int nextEndBoundary(int i2) {
        return this.f8341a.k(i2);
    }

    public final int nextStartBoundary(int i2) {
        return this.f8341a.g(i2);
    }

    public final int previousEndBoundary(int i2) {
        return this.f8341a.n(i2);
    }

    public final int previousStartBoundary(int i2) {
        return this.f8341a.i(i2);
    }
}
