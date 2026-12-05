package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3557a;

    @Override // androidx.compose.foundation.layout.j
    public final void a(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        switch (this.f3557a) {
            case 0:
                int i4 = 0;
                for (int i5 : iArr) {
                    i4 += i5;
                }
                int length = iArr.length;
                int i6 = i2 - i4;
                int i7 = 0;
                while (i3 < length) {
                    int i8 = iArr[i3];
                    iArr2[i7] = i6;
                    i6 += i8;
                    i3++;
                    i7++;
                }
                break;
            default:
                int length2 = iArr.length;
                int i9 = 0;
                int i10 = 0;
                while (i3 < length2) {
                    int i11 = iArr[i3];
                    iArr2[i9] = i10;
                    i10 += i11;
                    i3++;
                    i9++;
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f3557a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
