package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6501d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6501d) {
            case 0:
                int i2 = this.f6500c;
                this.f6500c = i2 + 2;
                return this.f6499a[i2];
            default:
                int i3 = this.f6500c;
                this.f6500c = i3 + 2;
                return this.f6499a[i3 + 1];
        }
    }
}
