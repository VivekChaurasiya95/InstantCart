package androidx.camera.core.streamsharing;

import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.q;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends l0 {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1919c;

    public i(u uVar) {
        super(uVar);
        this.b = "virtual-" + uVar.b() + "-" + UUID.randomUUID().toString();
    }

    @Override // androidx.camera.core.impl.l0, androidx.camera.core.impl.u
    public final int a() {
        return i(0);
    }

    @Override // androidx.camera.core.impl.l0, androidx.camera.core.impl.u
    public final String b() {
        return this.b;
    }

    @Override // androidx.camera.core.impl.l0, androidx.camera.core.impl.u
    public final int i(int i2) {
        return q.g(this.f1493a.i(i2) - this.f1919c);
    }
}
