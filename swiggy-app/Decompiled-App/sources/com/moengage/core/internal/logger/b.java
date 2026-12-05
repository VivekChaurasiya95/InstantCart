package com.moengage.core.internal.logger;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {
    @Override // com.moengage.core.internal.logger.d
    public final void a(int i2, String str, String str2, List list, Throwable th) {
        str.getClass();
        str2.getClass();
        list.getClass();
        try {
            e.c(i2, "", e.a(str2, list), th);
        } catch (Throwable unused) {
        }
    }

    @Override // com.moengage.core.internal.logger.d
    public final boolean b(int i2) {
        return com.google.android.play.core.appupdate.b.f22620c;
    }
}
