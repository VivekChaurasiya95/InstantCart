package androidx.compose.ui.node;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7789a;

    public d0(String str) {
        this.f7789a = str;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        throw new IllegalStateException(this.f7789a.toString());
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        throw new IllegalStateException(this.f7789a.toString());
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        throw new IllegalStateException(this.f7789a.toString());
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        throw new IllegalStateException(this.f7789a.toString());
    }
}
