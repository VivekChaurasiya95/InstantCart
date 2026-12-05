package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends l1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f88534l;

    public j0(String str, f0 f0Var) {
        super(str, f0Var, 1);
        this.f88534l = true;
    }

    @Override // kotlinx.serialization.internal.l1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.e(this.f88543a, serialDescriptor.i())) {
                j0 j0Var = (j0) obj;
                if (j0Var.f88534l && Arrays.equals((SerialDescriptor[]) this.f88551j.getF87262a(), (SerialDescriptor[]) j0Var.f88551j.getF87262a())) {
                    int iE = serialDescriptor.e();
                    int i2 = this.f88544c;
                    if (i2 == iE) {
                        for (int i3 = 0; i3 < i2; i3++) {
                            if (Intrinsics.e(h(i3).i(), serialDescriptor.h(i3).i()) && Intrinsics.e(h(i3).d(), serialDescriptor.h(i3).d())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.internal.l1
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        return this.f88534l;
    }
}
