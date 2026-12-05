package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class i extends com.facebook.appevents.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Class f9779d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Constructor f9780e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f9781f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Method f9782g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9783h = false;

    public static boolean K0(String str, boolean z, int i2, Object obj) throws NoSuchMethodException {
        L0();
        try {
            return ((Boolean) f9781f.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            kotlinx.io.a.n(e2);
            return false;
        }
    }

    public static void L0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f9783h) {
            return;
        }
        f9783h = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        f9780e = constructor;
        f9779d = cls;
        f9781f = method2;
        f9782g = method;
    }

    @Override // com.facebook.appevents.c
    public Typeface k(Context context, androidx.core.content.res.e eVar, Resources resources, int i2) throws NoSuchMethodException {
        L0();
        try {
            Object objNewInstance = f9780e.newInstance(null);
            for (androidx.core.content.res.f fVar : eVar.f9720a) {
                File fileB = kotlin.jvm.internal.m.B(context);
                if (fileB == null) {
                    return null;
                }
                try {
                    if (!kotlin.jvm.internal.m.g(fileB, resources, fVar.f9725f)) {
                        return null;
                    }
                    if (!K0(fileB.getPath(), fVar.f9722c, fVar.b, objNewInstance)) {
                        return null;
                    }
                    fileB.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileB.delete();
                }
            }
            L0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f9779d, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f9782g.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                kotlinx.io.a.n(e2);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            kotlinx.io.a.n(e3);
            return null;
        }
    }

    @Override // com.facebook.appevents.c
    public Typeface l(Context context, androidx.core.provider.h[] hVarArr, int i2) {
        File file;
        Typeface typefaceCreateFromFile;
        if (hVarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(com.facebook.appevents.c.s(hVarArr, i2).f9828a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileB = kotlin.jvm.internal.m.B(context);
                        if (fileB == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (kotlin.jvm.internal.m.h(fileInputStream, fileB)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileB.getPath());
                                    fileB.delete();
                                } else {
                                    fileB.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileB.delete();
                                throw th3;
                            }
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
