package com.google.android.exoplayer2.util;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class v {
    public static final ArrayList b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f19755a;

    public v(Handler handler) {
        this.f19755a = handler;
    }

    public static u b() {
        u uVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                uVar = arrayList.isEmpty() ? new u() : (u) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    public final u a(int i2, Object obj) {
        u uVarB = b();
        uVarB.f19754a = this.f19755a.obtainMessage(i2, obj);
        return uVarB;
    }

    public final void c(int i2) {
        this.f19755a.sendEmptyMessage(i2);
    }
}
