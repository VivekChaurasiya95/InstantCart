package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import androidx.collection.z0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.facebook.appevents.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Class f9784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Constructor f9785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f9786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Method f9787g;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            cls = null;
            method = null;
            method2 = null;
        }
        f9785e = constructor;
        f9784d = cls;
        f9786f = method2;
        f9787g = method;
    }

    public static boolean K0(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) f9786f.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface L0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f9784d, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f9787g.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean M0() {
        Method method = f9786f;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    @Override // com.facebook.appevents.c
    public final Typeface k(Context context, androidx.core.content.res.e eVar, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f9785e.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (androidx.core.content.res.f fVar : eVar.f9720a) {
                int i3 = fVar.f9725f;
                File fileB = kotlin.jvm.internal.m.B(context);
                if (fileB != null) {
                    try {
                        if (kotlin.jvm.internal.m.g(fileB, resources, i3)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileB);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileB.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileB.delete();
                        }
                        if (map != null && K0(objNewInstance, map, fVar.f9724e, fVar.b, fVar.f9722c)) {
                        }
                    } catch (Throwable th3) {
                        fileB.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return L0(objNewInstance);
        }
        return null;
    }

    @Override // com.facebook.appevents.c
    public final Typeface l(Context context, androidx.core.provider.h[] hVarArr, int i2) {
        Object objNewInstance;
        try {
            objNewInstance = f9785e.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            z0 z0Var = new z0(0);
            for (androidx.core.provider.h hVar : hVarArr) {
                Uri uri = hVar.f9828a;
                ByteBuffer byteBufferM = (ByteBuffer) z0Var.get(uri);
                if (byteBufferM == null) {
                    byteBufferM = kotlin.jvm.internal.m.M(context, uri);
                    z0Var.put(uri, byteBufferM);
                }
                if (byteBufferM != null && K0(objNewInstance, byteBufferM, hVar.b, hVar.f9829c, hVar.f9830d)) {
                }
            }
            Typeface typefaceL0 = L0(objNewInstance);
            if (typefaceL0 != null) {
                return Typeface.create(typefaceL0, i2);
            }
        }
        return null;
    }
}
