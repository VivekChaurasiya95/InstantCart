package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class t2 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f817a = null;

    public static void a(Context context) {
        if (context.getResources() instanceof v2) {
            return;
        }
        context.getResources();
        int i2 = i3.f716a;
    }
}
