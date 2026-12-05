package com.moengage.core.internal.logger;

import com.moengage.core.config.s;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f24175a;

    public f(s sVar) {
        sVar.getClass();
        this.f24175a = sVar;
    }

    @Override // com.moengage.core.internal.logger.d
    public final void a(int i2, String str, String str2, List list, Throwable th) {
        str.getClass();
        str2.getClass();
        list.getClass();
        try {
            e.c(i2, str, e.a(str2, list), th);
        } catch (Throwable unused) {
        }
    }

    @Override // com.moengage.core.internal.logger.d
    public final boolean b(int i2) {
        s sVar = this.f24175a;
        return (sVar.b || com.google.android.play.core.appupdate.b.f22620c) && sVar.f23971a >= i2;
    }
}
