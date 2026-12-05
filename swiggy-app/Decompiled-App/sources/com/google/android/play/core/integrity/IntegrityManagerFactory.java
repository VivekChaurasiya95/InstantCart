package com.google.android.play.core.integrity;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class IntegrityManagerFactory {
    @NonNull
    public static IntegrityManager create(Context context) {
        androidx.appcompat.app.v vVar;
        synchronized (a0.class) {
            try {
                if (a0.f22676a == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    a0.f22676a = new androidx.appcompat.app.v(context, 27);
                }
                vVar = a0.f22676a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (IntegrityManager) ((com.google.android.play.integrity.internal.h) vVar.b).a();
    }
}
