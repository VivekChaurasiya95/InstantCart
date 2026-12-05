package kotlin.io;

import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends h {
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(File file) {
        super(file);
        file.getClass();
    }

    @Override // kotlin.io.h
    public final File a() {
        if (this.b) {
            return null;
        }
        this.b = true;
        return this.f87408a;
    }
}
