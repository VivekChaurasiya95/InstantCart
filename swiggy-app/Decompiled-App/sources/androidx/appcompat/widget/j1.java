package androidx.appcompat.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f721a;
    public static final Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f725f;

    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField("left");
                try {
                    field2 = cls.getField(ComposeSessionReplayConstants.CSS.TOP);
                    try {
                        field3 = cls.getField(ComposeSessionReplayConstants.CSS.RIGHT);
                        try {
                            field4 = cls.getField("bottom");
                            z = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        b = method;
                        f722c = field;
                        f723d = field2;
                        f724e = field3;
                        f725f = field4;
                        f721a = true;
                        return;
                    }
                    b = null;
                    f722c = null;
                    f723d = null;
                    f724e = null;
                    f725f = null;
                    f721a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        b = method;
                        f722c = field;
                        f723d = field2;
                        f724e = field3;
                        f725f = field4;
                        f721a = true;
                        return;
                    }
                    b = null;
                    f722c = null;
                    f723d = null;
                    f724e = null;
                    f725f = null;
                    f721a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        b = method;
                        f722c = field;
                        f723d = field2;
                        f724e = field3;
                        f725f = field4;
                        f721a = true;
                        return;
                    }
                    b = null;
                    f722c = null;
                    f723d = null;
                    f724e = null;
                    f725f = null;
                    f721a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    b = method;
                    f722c = field;
                    f723d = field2;
                    f724e = field3;
                    f725f = field4;
                    f721a = true;
                    return;
                }
                b = null;
                f722c = null;
                f723d = null;
                f724e = null;
                f725f = null;
                f721a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    b = method;
                    f722c = field;
                    f723d = field2;
                    f724e = field3;
                    f725f = field4;
                    f721a = true;
                    return;
                }
                b = null;
                f722c = null;
                f723d = null;
                f724e = null;
                f725f = null;
                f721a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    b = method;
                    f722c = field;
                    f723d = field2;
                    f724e = field3;
                    f725f = field4;
                    f721a = true;
                    return;
                }
                b = null;
                f722c = null;
                f723d = null;
                f724e = null;
                f725f = null;
                f721a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z) {
            b = method;
            f722c = field;
            f723d = field2;
            f724e = field3;
            f725f = field4;
            f721a = true;
            return;
        }
        b = null;
        f722c = null;
        f723d = null;
        f724e = null;
        f725f = null;
        f721a = false;
    }

    public static Rect a(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29 && f721a) {
            try {
                Object objInvoke = b.invoke(drawable, null);
                if (objInvoke != null) {
                    return new Rect(f722c.getInt(objInvoke), f723d.getInt(objInvoke), f724e.getInt(objInvoke), f725f.getInt(objInvoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return l1.f738c;
    }
}
