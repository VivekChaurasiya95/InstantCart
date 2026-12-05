package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends j0 implements p0 {
    public v(int i2) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        a(Integer.valueOf(i2));
    }

    @Override // kotlinx.coroutines.flow.p0
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f88047h;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f88048i + ((long) ((int) ((p() + ((long) this.f88050k)) - this.f88048i)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i2) {
        synchronized (this) {
            Object[] objArr = this.f88047h;
            objArr.getClass();
            a(Integer.valueOf(((Number) objArr[((int) ((this.f88048i + ((long) ((int) ((p() + ((long) this.f88050k)) - this.f88048i)))) - 1)) & (objArr.length - 1)]).intValue() + i2));
        }
    }
}
