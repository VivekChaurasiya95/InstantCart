package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class k extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f9788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Constructor f9789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f9790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f9791l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f9792m;
    public final Method n;
    public final Method o;

    public k() throws NoSuchMethodException {
        Method methodQ0;
        Constructor<?> constructor;
        Method methodP0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodP0 = P0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodQ0 = Q0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e2.getClass().getName()), e2);
            methodQ0 = null;
            constructor = null;
            methodP0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f9788i = cls;
        this.f9789j = constructor;
        this.f9790k = methodP0;
        this.f9791l = method;
        this.f9792m = method2;
        this.n = method3;
        this.o = methodQ0;
    }

    public static Method P0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public final boolean M0(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f9790k.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface N0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f9788i, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.o.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean O0(Object obj) {
        try {
            return ((Boolean) this.f9792m.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method Q0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // androidx.core.graphics.i, com.facebook.appevents.c
    public final Typeface k(Context context, androidx.core.content.res.e eVar, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f9790k;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.k(context, eVar, resources, i2);
        }
        try {
            objNewInstance = this.f9789j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            androidx.core.content.res.f[] fVarArr = eVar.f9720a;
            int length = fVarArr.length;
            int i3 = 0;
            while (i3 < length) {
                androidx.core.content.res.f fVar = fVarArr[i3];
                String str = fVar.f9721a;
                int i4 = fVar.f9724e;
                int i5 = fVar.b;
                boolean z = fVar.f9722c;
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(fVar.f9723d);
                k kVar = this;
                Context context2 = context;
                if (kVar.M0(context2, objNewInstance, str, i4, i5, z ? 1 : 0, fontVariationAxisArrFromFontVariationSettings)) {
                    i3++;
                    this = kVar;
                    context = context2;
                } else {
                    try {
                        kVar.n.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            k kVar2 = this;
            if (kVar2.O0(objNewInstance)) {
                return kVar2.N0(objNewInstance);
            }
        }
        return null;
    }

    @Override // androidx.core.graphics.i, com.facebook.appevents.c
    public final Typeface l(Context context, androidx.core.provider.h[] hVarArr, int i2) throws IOException {
        Object objNewInstance;
        Typeface typefaceN0;
        boolean zBooleanValue;
        if (hVarArr.length >= 1) {
            Method method = this.f9790k;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (androidx.core.provider.h hVar : hVarArr) {
                        if (hVar.f9832f == 0) {
                            Uri uri = hVar.f9828a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, kotlin.jvm.internal.m.M(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f9789j.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = hVarArr.length;
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            Method method2 = this.n;
                            if (i3 >= length) {
                                if (!z) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!O0(objNewInstance) || (typefaceN0 = N0(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceN0, i2);
                            }
                            androidx.core.provider.h hVar2 = hVarArr[i3];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(hVar2.f9828a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f9791l.invoke(objNewInstance, byteBuffer, Integer.valueOf(hVar2.b), null, Integer.valueOf(hVar2.f9829c), Integer.valueOf(hVar2.f9830d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z = true;
                            }
                            i3++;
                            z = z;
                        }
                    }
                } else {
                    androidx.core.provider.h hVarS = com.facebook.appevents.c.s(hVarArr, i2);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(hVarS.f9828a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(hVarS.f9829c).setItalic(hVarS.f9830d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // com.facebook.appevents.c
    public final Typeface n(Context context, Resources resources, int i2, String str, int i3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f9790k;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.n(context, resources, i2, str, i3);
        }
        try {
            objNewInstance = this.f9789j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!M0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.n.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (O0(objNewInstance)) {
                return N0(objNewInstance);
            }
        }
        return null;
    }
}
