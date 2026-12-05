package in.swiggy.android.commonsui.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.network.FileExtension;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f32681a = new ConcurrentHashMap();

    public static String a(String str) {
        FileExtension fileExtension = FileExtension.JSON;
        str.getClass();
        fileExtension.getClass();
        return defpackage.w.D("lottie_cache_", new Regex("\\W+").replace(str, ""), fileExtension.extension);
    }

    public static void b(String str, Context context, final String str2, final kotlin.jvm.functions.c cVar) {
        context.getClass();
        if (StringsKt.T(str)) {
            cVar.invoke(Boolean.FALSE, 0L, null);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            d0 d0VarK = com.airbnb.lottie.n.k(context, str);
            d0VarK.b(new s(jCurrentTimeMillis, cVar, 0));
            d0VarK.a(new com.airbnb.lottie.z() { // from class: in.swiggy.android.commonsui.utils.t
                @Override // com.airbnb.lottie.z
                public final void onResult(Object obj) {
                    Throwable th = (Throwable) obj;
                    ConcurrentHashMap concurrentHashMap = v.f32681a;
                    th.getClass();
                    in.swiggy.android.commons.utils.w.l(str2, th);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    cVar.invoke(Boolean.FALSE, Long.valueOf(jCurrentTimeMillis2), null);
                }
            });
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l(str2, th);
            cVar.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), null);
        }
    }

    public static Set c(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        return sharedPreferences.getStringSet("remote_lottie_url_set", new LinkedHashSet());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:16:0x004c, B:18:0x0050, B:20:0x0059, B:37:0x008e, B:39:0x00a6, B:44:0x00ba, B:43:0x00b6, B:33:0x0080, B:23:0x0060, B:25:0x0064, B:27:0x006f, B:29:0x0077), top: B:60:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:16:0x004c, B:18:0x0050, B:20:0x0059, B:37:0x008e, B:39:0x00a6, B:44:0x00ba, B:43:0x00b6, B:33:0x0080, B:23:0x0060, B:25:0x0064, B:27:0x006f, B:29:0x0077), top: B:60:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static void d(Context context, LottieAnimationView lottieAnimationView, String str, String str2, int i2, int i3, float f2, in.swiggy.android.commonsui.bindingadapters.b0 b0Var, androidx.compose.foundation.lazy.j jVar, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, int i4) {
        String name;
        com.bumptech.glide.l lVar;
        com.bumptech.glide.l lVar2;
        com.bumptech.glide.l lVar3;
        if ((i4 & 256) != 0) {
            b0Var = null;
        }
        if ((i4 & 512) != 0) {
            jVar = null;
        }
        if ((i4 & 1024) != 0) {
            bucketKey$BucketKeyValue = null;
        }
        context.getClass();
        lottieAnimationView.getClass();
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("_");
        sb.append(i2);
        sb.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
        sb.append(i3);
        String strU = androidx.camera.camera2.internal.l.u(sb, "_r", (int) f2);
        Bitmap bitmap = (Bitmap) f32681a.get(strU);
        if (bitmap == null || !h(lottieAnimationView, str, bitmap)) {
            try {
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (!activity.isDestroyed() && !activity.isFinishing()) {
                        lVar = (com.bumptech.glide.l) com.bumptech.glide.c.b(context).f(context).k().X(str2).u(i2, i3);
                        if (bucketKey$BucketKeyValue != null || (lVar3 = (com.bumptech.glide.l) lVar.C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))) == null) {
                            lVar.getClass();
                            lVar2 = lVar;
                        } else {
                            lVar2 = lVar3;
                        }
                        lVar2.Q(new u(i2, i3, f2, strU, lottieAnimationView, str, b0Var, jVar, str2), null, lVar2, com.bumptech.glide.util.f.f15609a);
                    }
                    if (jVar != null) {
                        jVar.invoke(new IllegalStateException("Context is not valid"));
                        return;
                    }
                    return;
                }
                if (context instanceof ContextWrapper) {
                    Context baseContext = ((ContextWrapper) context).getBaseContext();
                    if (baseContext instanceof Activity) {
                        Activity activity2 = (Activity) baseContext;
                        if (!activity2.isDestroyed() && !activity2.isFinishing()) {
                        }
                        if (jVar != null) {
                            jVar.invoke(new IllegalStateException("Context is not valid"));
                            return;
                        }
                        return;
                    }
                }
                lVar = (com.bumptech.glide.l) com.bumptech.glide.c.b(context).f(context).k().X(str2).u(i2, i3);
                if (bucketKey$BucketKeyValue != null) {
                    lVar.getClass();
                    lVar2 = lVar;
                } else {
                    lVar.getClass();
                    lVar2 = lVar;
                }
                lVar2.Q(new u(i2, i3, f2, strU, lottieAnimationView, str, b0Var, jVar, str2), null, lVar2, com.bumptech.glide.util.f.f15609a);
            } catch (Exception e2) {
                if (v.class.isAnonymousClass()) {
                    name = v.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = v.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
                if (jVar != null) {
                    jVar.invoke(e2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static void e(final LottieAnimationView lottieAnimationView, String str, final int i2, final int i3, Drawable drawable, final boolean z, String str2, final boolean z2, final Function2 function2, f fVar) {
        Throwable th;
        Function2 function3;
        long jCurrentTimeMillis;
        final f fVar2 = fVar;
        lottieAnimationView.getClass();
        str2.getClass();
        lottieAnimationView.setTag(-321, str);
        Context applicationContext = lottieAnimationView.getContext().getApplicationContext();
        if (applicationContext == null) {
            applicationContext = lottieAnimationView.getContext();
        }
        applicationContext.getClass();
        lottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(applicationContext));
        if (str == null || StringsKt.T(str)) {
            str = null;
        }
        final String str3 = str;
        if (str3 == null) {
            return;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (fVar2 != null) {
            try {
                fVar2.a(AssetType.LOTTIE, str3, d.f32564d);
            } catch (Throwable th2) {
                th = th2;
                function3 = function2;
                if (fVar2 != null) {
                    fVar2.a(AssetType.LOTTIE, str3, new c(th));
                }
                in.swiggy.android.commons.utils.w.l(str2, th);
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (function3 != null) {
                    function3.invoke(Boolean.FALSE, Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        try {
            File cacheDir = lottieAnimationView.getContext().getCacheDir();
            cacheDir.getClass();
            boolean zR = in.swiggy.android.widget.list.label.di.a.r(cacheDir, str3);
            if (Build.VERSION.SDK_INT >= 26 && !z && !zR) {
                lottieAnimationView.setImageDrawable(drawable);
            }
            d0 d0VarK = com.airbnb.lottie.n.k(lottieAnimationView.getContext(), str3);
            try {
                com.airbnb.lottie.z zVar = new com.airbnb.lottie.z() { // from class: in.swiggy.android.commonsui.utils.q
                    @Override // com.airbnb.lottie.z
                    public final void onResult(Object obj) {
                        String name;
                        com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                        boolean z3 = z;
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        if (z3) {
                            try {
                                Context context = lottieAnimationView2.getContext();
                                ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
                                Context baseContext = contextWrapper != null ? contextWrapper.getBaseContext() : null;
                                Activity activity = baseContext instanceof Activity ? (Activity) baseContext : null;
                                if (!(activity != null ? activity.isDestroyed() : false)) {
                                    com.bumptech.glide.c.e(lottieAnimationView2).m(lottieAnimationView2);
                                }
                            } catch (Exception e2) {
                                if (v.class.isAnonymousClass()) {
                                    name = v.class.getName();
                                    if (name.length() > 23) {
                                        name = name.substring(name.length() - 23, name.length());
                                    }
                                } else {
                                    name = v.class.getSimpleName();
                                    if (name.length() > 23) {
                                        name = name.substring(0, 23);
                                    }
                                }
                                in.swiggy.android.commons.utils.w.l(name, e2);
                            }
                        }
                        f fVar3 = fVar2;
                        if (fVar3 != null) {
                            fVar3.a(AssetType.LOTTIE, str3, e.f32599d);
                        }
                        lottieAnimationView2.setComposition(jVar);
                        lottieAnimationView2.setImageAssetsFolder("remote_lottie_images/");
                        lottieAnimationView2.setRepeatCount(i2);
                        lottieAnimationView2.setRepeatMode(i3);
                        if (z2) {
                            lottieAnimationView2.j();
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                        Function2 function4 = function2;
                        if (function4 != null) {
                            function4.invoke(Boolean.TRUE, Long.valueOf(jCurrentTimeMillis3));
                        }
                    }
                };
                str3 = str3;
                try {
                    d0VarK.b(zVar);
                    function3 = function2;
                    fVar2 = fVar;
                    try {
                        r rVar = new r(fVar2, str3, jCurrentTimeMillis2, str2, function3);
                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                        try {
                            d0VarK.a(rVar);
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            if (fVar2 != null) {
                                fVar2.a(AssetType.LOTTIE, str3, new c(th));
                            }
                            in.swiggy.android.commons.utils.w.l(str2, th);
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                            if (function3 != null) {
                                function3.invoke(Boolean.FALSE, Long.valueOf(jCurrentTimeMillis));
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    function3 = function2;
                    fVar2 = fVar;
                }
            } catch (Throwable th6) {
                th = th6;
                fVar2 = fVar2;
                str3 = str3;
                function3 = function2;
            }
        } catch (Throwable th7) {
            th = th7;
            function3 = function2;
        }
    }

    public static void g(SharedPreferences sharedPreferences, LinkedHashSet linkedHashSet) {
        sharedPreferences.getClass();
        Set setC = c(sharedPreferences);
        if (setC != null) {
            ArrayList arrayList = new ArrayList(setC);
            arrayList.removeAll(linkedHashSet);
            i(sharedPreferences, CollectionsKt.H0(arrayList));
        }
    }

    public static boolean h(LottieAnimationView lottieAnimationView, String str, Bitmap bitmap) {
        Boolean boolValueOf;
        String name;
        com.airbnb.lottie.j composition;
        if (lottieAnimationView != null) {
            try {
                boolValueOf = Boolean.valueOf(lottieAnimationView.isAttachedToWindow());
            } catch (Exception e2) {
                if (v.class.isAnonymousClass()) {
                    name = v.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = v.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
                return false;
            }
        } else {
            boolValueOf = null;
        }
        if (!com.facebook.appevents.j.C(boolValueOf) && lottieAnimationView != null && (composition = lottieAnimationView.getComposition()) != null && ((HashMap) composition.c()).containsKey(str)) {
            lottieAnimationView.p(bitmap, str);
            return true;
        }
        return false;
    }

    public static void i(SharedPreferences sharedPreferences, LinkedHashSet linkedHashSet) {
        sharedPreferences.getClass();
        sharedPreferences.edit().putStringSet("remote_lottie_url_set", linkedHashSet).apply();
    }
}
