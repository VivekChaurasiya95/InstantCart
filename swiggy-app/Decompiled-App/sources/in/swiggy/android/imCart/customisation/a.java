package in.swiggy.android.imCart.customisation;

import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements IntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52158a;

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i2) {
        switch (this.f52158a) {
            case 0:
                int i3 = i2 - 1;
                if (i3 < 0) {
                    return 0;
                }
                return i3;
            default:
                int i4 = i2 - 1;
                if (i4 < 0) {
                    return 0;
                }
                return i4;
        }
    }
}
