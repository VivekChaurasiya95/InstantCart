package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.z0 f10726a = new androidx.collection.z0(0);

    public static Class b(String str, ClassLoader classLoader) throws ClassNotFoundException {
        androidx.collection.z0 z0Var = f10726a;
        androidx.collection.z0 z0Var2 = (androidx.collection.z0) z0Var.get(classLoader);
        if (z0Var2 == null) {
            z0Var2 = new androidx.collection.z0(0);
            z0Var.put(classLoader, z0Var2);
        }
        Class cls = (Class) z0Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        z0Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(String str, ClassLoader classLoader) {
        try {
            return b(str, classLoader);
        } catch (ClassCastException e2) {
            throw new Fragment.InstantiationException(defpackage.w.D("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e2);
        } catch (ClassNotFoundException e3) {
            throw new Fragment.InstantiationException(defpackage.w.D("Unable to instantiate fragment ", str, ": make sure class name exists"), e3);
        }
    }

    public abstract Fragment a(String str);
}
