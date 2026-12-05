package krrvc;

import androidx.camera.camera2.internal.l;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes8.dex */
public final class gcmjh implements jmjou.rmqfk {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public cqqlq f88726irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f88726irjuc = (cqqlq) jmjouVar.irjuc(cqqlq.class);
    }

    public final void irjuc(String str, String str2) {
        rcibs.cqqlq(str, str2);
        if (rmqfk.gcmjh.irjuc(1, 2)) {
            this.f88726irjuc.cqqlq(this.f88726irjuc.irjuc("RUNTIME_ERROR").irjuc("errorMessage", l.q("tag = {", str, "}, errorMessage = {", str2, "}")));
            a.s(str2);
        }
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }
}
