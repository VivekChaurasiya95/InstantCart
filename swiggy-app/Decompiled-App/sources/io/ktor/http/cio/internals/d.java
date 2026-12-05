package io.ktor.http.cio.internals;

import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements io.ktor.utils.io.pool.c {
    @Override // io.ktor.utils.io.pool.c
    public final void k1(Object obj) {
        obj.getClass();
    }

    @Override // io.ktor.utils.io.pool.c
    public final Object t0() {
        return new char[Barcode.FORMAT_PDF417];
    }

    @Override // io.ktor.utils.io.pool.c
    public final void dispose() {
    }
}
