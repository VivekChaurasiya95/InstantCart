package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.collection.g;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f12220a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f12221c;

    public a(g gVar, g gVar2, g gVar3) {
        this.f12220a = gVar;
        this.b = gVar2;
        this.f12221c = gVar3;
    }

    public abstract b a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        g gVar = this.f12221c;
        Class cls2 = (Class) gVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(l.p(cls.getPackage().getName(), CLConstants.DOT_SALT_DELIMETER, cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        gVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        g gVar = this.f12220a;
        Method method = (Method) gVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
        gVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        g gVar = this.b;
        Method method = (Method) gVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, a.class);
        gVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i2);

    public final int f(int i2, int i3) {
        return !e(i3) ? i2 : ((b) this).f12223e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i2) {
        if (!e(i2)) {
            return parcelable;
        }
        return ((b) this).f12223e.readParcelable(b.class.getClassLoader());
    }

    public final c h() {
        String string = ((b) this).f12223e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (c) c(string).invoke(null, a());
        } catch (ClassNotFoundException e2) {
            retrofit2.b.c("VersionedParcel encountered ClassNotFoundException", e2);
            return null;
        } catch (IllegalAccessException e3) {
            retrofit2.b.c("VersionedParcel encountered IllegalAccessException", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            retrofit2.b.c("VersionedParcel encountered NoSuchMethodException", e4);
            return null;
        } catch (InvocationTargetException e5) {
            if (e5.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e5.getCause());
            }
            retrofit2.b.c("VersionedParcel encountered InvocationTargetException", e5);
            return null;
        }
    }

    public abstract void i(int i2);

    public final void j(int i2, int i3) {
        i(i3);
        ((b) this).f12223e.writeInt(i2);
    }

    public final void k(Parcelable parcelable, int i2) {
        i(i2);
        ((b) this).f12223e.writeParcelable(parcelable, 0);
    }

    public final void l(c cVar) {
        if (cVar == null) {
            ((b) this).f12223e.writeString(null);
            return;
        }
        try {
            ((b) this).f12223e.writeString(b(cVar.getClass()).getName());
            b bVarA = a();
            try {
                d(cVar.getClass()).invoke(null, cVar, bVarA);
                Parcel parcel = bVarA.f12223e;
                int i2 = bVarA.f12227i;
                if (i2 >= 0) {
                    int i3 = bVarA.f12222d.get(i2);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i3);
                    parcel.writeInt(iDataPosition - i3);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e2) {
                retrofit2.b.c("VersionedParcel encountered ClassNotFoundException", e2);
            } catch (IllegalAccessException e3) {
                retrofit2.b.c("VersionedParcel encountered IllegalAccessException", e3);
            } catch (NoSuchMethodException e4) {
                retrofit2.b.c("VersionedParcel encountered NoSuchMethodException", e4);
            } catch (InvocationTargetException e5) {
                if (e5.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e5.getCause());
                }
                retrofit2.b.c("VersionedParcel encountered InvocationTargetException", e5);
            }
        } catch (ClassNotFoundException e6) {
            retrofit2.b.c(cVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e6);
        }
    }
}
