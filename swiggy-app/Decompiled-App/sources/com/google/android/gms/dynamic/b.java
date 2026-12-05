package com.google.android.gms.dynamic;

import android.os.IBinder;
import android.os.IInterface;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.common.zzb;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class b extends zzb implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20920a;

    public b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper");
        this.f20920a = obj;
    }

    public static a d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new h(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
    }

    public static Object k(a aVar) {
        if (aVar instanceof b) {
            return ((b) aVar).f20920a;
        }
        IBinder iBinderAsBinder = aVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i2 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i2++;
                field = field2;
            }
        }
        if (i2 != 1) {
            int length = declaredFields.length;
            com.google.gson.internal.c.t(l.u(new StringBuilder(String.valueOf(length).length() + 53), "Unexpected number of IObjectWrapper declared fields: ", length));
            return null;
        }
        c0.i(field);
        if (field.isAccessible()) {
            com.google.gson.internal.c.t("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e2) {
            kotlinx.io.a.t("Could not access the field in remoteBinder.", e2);
            return null;
        } catch (NullPointerException e3) {
            kotlinx.io.a.t("Binder object is null.", e3);
            return null;
        }
    }
}
