package kotlinx.collections.immutable.implementations.immutableMap;

import androidx.collection.x;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87654d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f87654d) {
            case 0:
                int i2 = this.f87653c;
                this.f87653c = i2 + 2;
                Object[] objArr = this.f87652a;
                return new x(1, objArr[i2], objArr[i2 + 1]);
            case 1:
                int i3 = this.f87653c;
                this.f87653c = i3 + 2;
                return this.f87652a[i3];
            default:
                int i4 = this.f87653c;
                this.f87653c = i4 + 2;
                return this.f87652a[i4 + 1];
        }
    }
}
