package androidx.text.emoji.flatbuffer;

import androidx.compose.ui.platform.k0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12075a;
    public ByteBuffer b;

    static {
        new k0(1);
        new k0(2);
        new ThreadLocal();
    }

    public final int a(int i2) {
        int i3 = this.f12075a;
        int i4 = i3 - this.b.getInt(i3);
        if (i2 < this.b.getShort(i4)) {
            return this.b.getShort(i4 + i2);
        }
        return 0;
    }
}
