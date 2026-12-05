package androidx.appcompat.widget;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f739a;
    public static Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f740c;

    static {
        f740c = Build.VERSION.SDK_INT >= 27;
    }
}
