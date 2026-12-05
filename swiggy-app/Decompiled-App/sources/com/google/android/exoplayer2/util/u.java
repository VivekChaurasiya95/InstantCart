package com.google.android.exoplayer2.util;

import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Message f19754a;

    public final void a() {
        this.f19754a = null;
        ArrayList arrayList = v.b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        Message message = this.f19754a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
