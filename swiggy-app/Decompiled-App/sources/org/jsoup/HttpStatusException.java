package org.jsoup;

import androidx.camera.camera2.internal.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class HttpStatusException extends IOException {
    @Override // java.lang.Throwable
    public final String toString() {
        return l.v(new StringBuilder(), super.toString(), ". Status=0, URL=null");
    }
}
