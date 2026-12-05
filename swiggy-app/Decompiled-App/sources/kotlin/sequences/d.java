package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Sequence, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87510a;
    public final Sequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87511c;

    public d(Sequence sequence, int i2, int i3) {
        this.f87510a = i3;
        switch (i3) {
            case 1:
                this.b = sequence;
                this.f87511c = i2;
                if (i2 >= 0) {
                    return;
                }
                com.google.gson.internal.c.g(i2, 46, "count must be non-negative, but was ");
                throw null;
            default:
                sequence.getClass();
                this.b = sequence;
                this.f87511c = i2;
                if (i2 >= 0) {
                    return;
                }
                com.google.gson.internal.c.g(i2, 46, "count must be non-negative, but was ");
                throw null;
        }
    }

    @Override // kotlin.sequences.e
    public final Sequence a(int i2) {
        int i3 = this.f87510a;
        Sequence sequence = this.b;
        int i4 = this.f87511c;
        switch (i3) {
            case 0:
                int i5 = i4 + i2;
                return i5 < 0 ? new d(this, i2, 0) : new d(sequence, i5, 0);
            default:
                return i2 >= i4 ? h.f87518a : new t(sequence, i2, i4);
        }
    }

    @Override // kotlin.sequences.e
    public final Sequence b(int i2) {
        int i3 = this.f87510a;
        Sequence sequence = this.b;
        int i4 = this.f87511c;
        switch (i3) {
            case 0:
                int i5 = i4 + i2;
                return i5 < 0 ? new d(this, i2, 1) : new t(sequence, i4, i5);
            default:
                return i2 >= i4 ? this : new d(sequence, i2, 1);
        }
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.f87510a) {
            case 0:
                return new c(this);
            default:
                return new c(this, (byte) 0);
        }
    }
}
