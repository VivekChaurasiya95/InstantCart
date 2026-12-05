package com.facebook.appevents.iap;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.LocaleList;
import android.text.Html;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.DisplayMetrics;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.widget.ImageView;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.grid.h;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.foundation.o1;
import androidx.compose.foundation.text.i1;
import androidx.compose.material.c2;
import androidx.compose.material.w4;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.text.s0;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.u;
import com.airbnb.lottie.b0;
import com.facebook.internal.x;
import com.google.firebase.messaging.Constants;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.address.ui.editaddressV2.k;
import in.swiggy.address.ui.editaddressV2.l;
import in.swiggy.android.accounts.components.ui.screen.s;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;
import in.swiggy.android.services.ImageCachingUtilWorker;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.dish.compose.kit.MenuCategoryHeaderKind;
import in.swiggy.android.widget.dish.compose.kit.g0;
import in.swiggy.android.widget.dish.compose.kit.h0;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.android.widget.dish.compose.y;
import in.swiggy.android.widget.label.compose.LabelHorizontalPlacement;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.IntConsumer;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f16117a;
    public static u1 b;

    public static DineoutMenuFragment A() {
        return new DineoutMenuFragment();
    }

    public static androidx.appcompat.view.f B(Window window) {
        androidx.appcompat.view.f fVar;
        window.getClass();
        synchronized (curtains.internal.f.f27340g) {
            try {
                WeakHashMap weakHashMap = curtains.internal.f.f27339f;
                WeakReference weakReference = (WeakReference) weakHashMap.get(window);
                curtains.internal.f fVar2 = weakReference != null ? (curtains.internal.f) weakReference.get() : null;
                if (fVar2 != null) {
                    return fVar2.b;
                }
                Window.Callback callback = window.getCallback();
                if (callback == null) {
                    fVar = new androidx.appcompat.view.f(26);
                } else {
                    curtains.internal.f fVar3 = new curtains.internal.f(callback);
                    window.setCallback(fVar3);
                    weakHashMap.put(window, new WeakReference(fVar3));
                    fVar = fVar3.b;
                }
                return fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int C(in.swiggy.android.commons.utils.contextservice.c cVar) {
        double dC;
        double d2;
        cVar.getClass();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        in.swiggy.android.commons.utils.j jVar = bVar.b;
        float fC = jVar.c() / ((DisplayMetrics) bVar.u().f12685c).density;
        if (fC <= 700.0f) {
            dC = jVar.c();
            d2 = 0.35d;
        } else if (fC <= 700.0f || fC > 780.0f) {
            dC = jVar.c();
            d2 = 0.47d;
        } else {
            dC = jVar.c();
            d2 = 0.39999999999999997d;
        }
        return (int) (dC * d2);
    }

    public static final Method D(Class cls, String str, Class... clsArr) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(t.class)) {
            try {
                return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, t.class);
            }
        }
        return null;
    }

    public static final HashMap E() {
        return p0.e(new Pair(in.swiggy.android.mxn.instamart.shoppingList.search.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.instamart_shopping_list_variant_selection_item)), new Pair(in.swiggy.android.mxn.instamart.imageCard.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_basic_image_card)), new Pair(in.swiggy.android.mxn.instamart.shoppingList.shimmer.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.shopping_list_item_shimmer)), new Pair(in.swiggy.android.viewmodelfactoryutils.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout)), new Pair(in.swiggy.android.mxn.instamart.shoppingList.listing.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_shopping_list_unavailable_label)), new Pair(in.swiggy.android.mxn.instamart.shoppingList.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_text_suggestion_chip)));
    }

    public static final Object F(Method method, Class cls, Object obj, Object... objArr) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(t.class)) {
            try {
                cls.getClass();
                method.getClass();
                if (obj != null) {
                    obj = cls.cast(obj);
                }
                try {
                    return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, t.class);
                return null;
            }
        }
        return null;
    }

    public static boolean G() {
        return in.swiggy.android.nudgeFramework.d.f60512i;
    }

    public static final boolean H(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("track_warm_start_recreation_optimization_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static void I(Activity activity, boolean z) {
        Intent intent = new Intent(activity, (Class<?>) SettingsUpdateActivity.class);
        intent.putExtra("key_should_refresh_home", z);
        intent.addFlags(268435456);
        activity.startActivity(intent);
    }

    public static void J(i1 i1Var, androidx.compose.foundation.text.selection.p0 p0Var, HandwritingGesture handwritingGesture, r2 r2Var, Executor executor, IntConsumer intConsumer, o1 o1Var) {
        int iH = i1Var != null ? androidx.camera.core.imagecapture.g.h(i1Var, handwritingGesture, p0Var, r2Var, o1Var) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new androidx.camera.camera2.internal.m(intConsumer, iH, 2));
        } else {
            intConsumer.accept(iH);
        }
    }

    public static void K(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static boolean L(CancellationSignal cancellationSignal, PreviewableHandwritingGesture previewableHandwritingGesture, i1 i1Var, androidx.compose.foundation.text.selection.p0 p0Var) {
        if (i1Var != null) {
            return androidx.camera.core.imagecapture.g.i(cancellationSignal, previewableHandwritingGesture, i1Var, p0Var);
        }
        return false;
    }

    public static final void M(kotlinx.coroutines.m mVar, Object obj) {
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(obj);
        }
    }

    public static final void N(View view, int i2) {
        Resources resources;
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DisplayMetrics displayMetrics = null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        Context context = view.getContext();
        float f2 = i2;
        if (context != null && (resources = context.getResources()) != null) {
            displayMetrics = resources.getDisplayMetrics();
        }
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, f2, displayMetrics);
        view.setLayoutParams(marginLayoutParams);
    }

    public static void O(File[] fileArr) {
        ImageCachingUtilWorker.f64285h = fileArr;
    }

    public static final void P(ImageView imageView, boolean z) {
        imageView.getClass();
        if (!z) {
            imageView.clearColorFilter();
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static void Q(Object obj) {
        androidx.work.e eVar = new androidx.work.e(new androidx.work.impl.utils.k(null), NetworkType.NOT_REQUIRED, false, false, true, false, -1L, -1L, CollectionsKt.I0(new LinkedHashSet()));
        androidx.work.t tVar = (androidx.work.t) new androidx.work.t(ImageCachingUtilWorker.class).f(10L, TimeUnit.SECONDS);
        tVar.f12388c.f12662j = eVar;
        u uVar = (u) tVar.b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        existingWorkPolicy.getClass();
        if (obj instanceof androidx.work.multiprocess.p) {
            ((androidx.work.multiprocess.p) obj).b("ImageCachingUtilWorker", existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c("ImageCachingUtilWorker", existingWorkPolicy, uVar);
        }
    }

    public static final Bitmap R(Drawable drawable, int i2, int i3, Bitmap.Config config) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null) {
                com.google.gson.internal.c.t("bitmap is null");
                return null;
            }
            if (config == null || bitmapDrawable.getBitmap().getConfig() == config) {
                return (i2 == bitmapDrawable.getBitmap().getWidth() && i3 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i2, i3, true);
            }
        }
        Rect bounds = drawable.getBounds();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, config);
        drawable.setBounds(0, 0, i2, i3);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap S(Drawable drawable, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = drawable.getIntrinsicWidth();
        }
        if ((i4 & 2) != 0) {
            i3 = drawable.getIntrinsicHeight();
        }
        return R(drawable, i2, i3, null);
    }

    public static final long T(in.swiggy.android.widget.label.compose.c cVar, androidx.compose.runtime.m mVar) {
        if (cVar instanceof in.swiggy.android.widget.label.compose.a) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(1988266637);
            long jE = androidx.compose.ui.text.android.k.e(((in.swiggy.android.widget.label.compose.a) cVar).f74561a, i0Var);
            i0Var.s(false);
            return jE;
        }
        if (!Intrinsics.e(cVar, in.swiggy.android.widget.label.compose.b.f74562a)) {
            throw w.y(1988265292, (i0) mVar, false);
        }
        i0 i0Var2 = (i0) mVar;
        i0Var2.j0(1988268111);
        i0Var2.s(false);
        return a0.f7014j;
    }

    public static int U(int i2, int i3) {
        int i4 = i2 ^ i3;
        return ((~i4) & (i4 - 1)) >>> 63;
    }

    public static int V(int i2, int i3) {
        return (int) ((((long) i3) - ((long) i2)) >>> 63);
    }

    public static int W(int i2, int i3) {
        return (int) ((((long) i2) - ((long) i3)) >>> 63);
    }

    public static int X(int i2, int i3, int i4) {
        return ((i2 - 1) & (i4 ^ i3)) ^ i3;
    }

    public static final void Y(NormalButton normalButton) {
        normalButton.setPadding(normalButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.normal_button_shadow_offset), 0, normalButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.normal_button_shadow_offset), 0);
        Drawable drawable = normalButton.getModelTheme$lib_release().getDrawable(in.swiggy.android.dls.i.normal_button_background_default_shadow_selector);
        if (drawable != null) {
            normalButton.setBackground(drawable);
        }
    }

    public static final void a(androidx.compose.ui.q qVar, final in.swiggy.android.composer.feature.calendar.data.b bVar, final Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        qVar.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1183284049);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.i(bVar) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.lazy.grid.a aVar = new androidx.compose.foundation.lazy.grid.a(7);
            boolean zI = i0Var.i(bVar) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new Function1() { // from class: in.swiggy.android.composer.feature.calendar.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        h hVar = (h) obj;
                        hVar.getClass();
                        ArrayList arrayListE = kotlin.collections.a0.e("M", "T", "W", "T", "F", "S", "S");
                        hVar.n(arrayListE.size(), null, null, new s(3, arrayListE), new f(new l(arrayListE, 5), true, -1117249557));
                        in.swiggy.android.composer.feature.calendar.data.b bVar2 = bVar;
                        ArrayList arrayList = bVar2.f37844e;
                        hVar.n(arrayList.size(), null, null, new s(4, arrayList), new f(new k(arrayList, function2, bVar2, 2), true, -1117249557));
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar, qVar, null, null, null, null, null, false, null, (Function1) objU, i0Var, (i3 << 3) & 112, 1020);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(qVar, bVar, function2, i2, 0);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(178345805);
        int i3 = (i0Var.h(z) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.g(j2.a(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 1.0f), z ? "label_divider" : "spacing");
            if (z) {
                i0Var.j0(225672419);
                long j2 = in.swiggy.android.dls.compose.theme.a.Y;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarJ, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(a0.c(0.15f, j2, 14)), new a0(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(225978947);
                androidx.compose.foundation.layout.r.a(qVarJ, i0Var, 0);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.d(z, i2, 4);
        }
    }

    public static final void c(in.swiggy.android.widget.label.compose.f fVar, String str, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-467286994);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            LocaleList locales = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).getLocales();
            locales.getClass();
            Locale locale = locales.isEmpty() ? Locale.getDefault() : locales.get(0);
            boolean z = ((i4 & 112) == 32) | ((i4 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(14, fVar, str);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVar, (Function1) objU), Constants.ScionAnalytics.PARAM_LABEL);
            if (fVar.u > 0) {
                i0Var.j0(-956762912);
                x.e(false, androidx.compose.runtime.internal.g.d(2147340079, new in.swiggy.android.feature.landing.service.b(22, fVar, locale, qVarJ), i0Var), i0Var, 48, 1);
                i0Var.s(false);
            } else {
                i0Var.j0(-956299803);
                n1.a(i0Var, qVarJ);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(fVar, str, qVar2, i2, i3, 17);
        }
    }

    public static final void d(in.swiggy.android.widget.label.compose.f fVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        fVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(294074844);
        int i5 = (i0Var.g(fVar) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (i0Var.i(function0) ? 32 : 16);
        }
        int i7 = i4 | 384;
        if (i0Var.Z(i7 & 1, (i7 & 147) != 146)) {
            if (i6 != 0) {
                function0 = null;
            }
            e(fVar, function0, i0Var, i7 & 1022);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        Function0 function1 = function0;
        androidx.compose.ui.q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(fVar, function1, qVar2, i2, i3);
        }
    }

    public static final void e(in.swiggy.android.widget.label.compose.f fVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        String strA;
        androidx.compose.ui.q qVarF;
        androidx.compose.ui.q qVarB;
        boolean z;
        Function0 function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1700569207);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i2 & 384;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (i4 == 0) {
            i3 |= i0Var.g(nVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = fVar.A;
            in.swiggy.android.widget.label.compose.d dVar = fVar.o;
            boolean z3 = fVar.v;
            float f2 = fVar.s;
            if (z2) {
                i0Var.j0(-1776816367);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.label.compose.i.label_action_open);
                i0Var.s(false);
            } else {
                i0Var.j0(-1776754057);
                i0Var.s(false);
                strA = null;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(fVar.t);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), fVarB);
            long jT = T(fVar.q, i0Var);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, jT, u0Var);
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(-1776485349);
                qVarF = androidx.compose.foundation.p.f(nVar, f2, T(fVar.r, i0Var), fVarB);
                i0Var.s(false);
            } else {
                i0Var.j0(-1776278269);
                i0Var.s(false);
                qVarF = nVar;
            }
            androidx.compose.ui.q qVarThen = qVarD.then(qVarF);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "container_background"), T(fVar.p, i0Var), u0Var);
            if (function0 != null) {
                i0Var.j0(-1775506493);
                String str = fVar.f74567c;
                boolean z4 = (i3 & 112) == 32;
                Object objU = i0Var.U();
                if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                    function1 = function0;
                    objU = new c2(2, function1);
                    i0Var.t0(objU);
                } else {
                    function1 = function0;
                }
                qVarB = f0.b(nVar, str, function1, (PointerInputEventHandler) objU);
                i0Var.s(false);
            } else {
                i0Var.j0(-1775337605);
                i0Var.s(false);
                qVarB = nVar;
            }
            androidx.compose.ui.q qVarThen2 = qVarD2.then(qVarB);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            int i5 = i3;
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            String str2 = strA;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "container");
            in.swiggy.android.widget.label.compose.d dVar2 = fVar.n;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarJ, dVar2.f74563a, dVar2.b, dVar2.f74564c, dVar2.f74565d);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function7);
            if (fVar.f74577m != LabelHorizontalPlacement.CENTER || z3) {
                i0Var.j0(-312476047);
                androidx.compose.ui.q qVarE = n1.e(androidx.compose.foundation.layout.k.n(qVarThen, dVar.f74563a, dVar.b, dVar.f74564c, dVar.f74565d), IntrinsicSize.Min);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarE);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function7);
                f(fVar, i0Var, ((i5 << 3) & 112) | 6);
                c(fVar, str2, null, i0Var, i5 & 14, 4);
                b(6, i0Var, z3);
                z = true;
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(-313056832);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarThen);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function7);
                c(fVar, str2, androidx.compose.foundation.layout.k.n(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e), dVar.f74563a, dVar.b, dVar.f74564c, dVar.f74565d), i0Var, i5 & 14, 0);
                i0Var.s(true);
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(fVar, function0, i2);
        }
    }

    public static final void f(in.swiggy.android.widget.label.compose.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1409725518);
        if ((i2 & 48) == 0) {
            i3 = (i0Var.g(fVar) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 17) != 16)) {
            String str = fVar.w;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (str == null) {
                i0Var.j0(942810296);
                i0Var.s(false);
            } else {
                i0Var.j0(942810297);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
                float f2 = fVar.x;
                Float fValueOf = Float.valueOf(f2);
                if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 14.0f;
                coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(dVar.S(fFloatValue), dVar.S(fFloatValue), 240, fVar.f74568d, str, false, false, false, false), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), fFloatValue), null, null, androidx.compose.ui.layout.o.f7682e, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
            if (fVar.y) {
                i0Var.j0(943460956);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.c(n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2.0f), 1.0f), androidx.compose.ui.text.android.k.e(fVar.z, i0Var), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            } else {
                i0Var.j0(936438836);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(fVar, i2, 20);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final void g(j0 j0Var, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        Function0 function2;
        j0 j0Var2;
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        Object objA;
        Object objA2;
        int i3;
        int i4;
        j0 j0Var3;
        in.swiggy.android.widget.dish.compose.kit.f0 f0Var;
        Function2 function3;
        ?? r1;
        Function1 function4;
        Function2 function5;
        i0 i0Var2;
        androidx.compose.ui.n nVar;
        int i5;
        boolean z;
        j0Var.getClass();
        in.swiggy.android.widget.dish.compose.kit.f0 f0Var2 = j0Var.u;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(83436950);
        int i6 = i2 | (i0Var3.g(j0Var) ? 4 : 2) | 48 | (i0Var3.i(function0) ? 256 : 128) | (i0Var3.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var3.Z(i6 & 1, (i6 & 1171) != 1170)) {
            boolean z2 = j0Var.n;
            String str = j0Var.x;
            boolean z3 = j0Var.f70915m;
            int i7 = j0Var.y;
            y2 y2VarB = androidx.compose.animation.core.e.b(!z2 ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, "menu_category_chevron_rotation", null, i0Var3, 3072, 22);
            boolean zG = i0Var3.g(str);
            Object objU = i0Var3.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = w(str).b;
                i0Var3.t0(objU);
            }
            String strZ = (String) objU;
            if (i7 <= 0) {
                i0Var3.j0(-1421452345);
                i0Var3.s(false);
            } else if (j0Var.f70906d == MenuCategoryHeaderKind.CATEGORY) {
                i0Var3.j0(-1421449847);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(y.menu_category_header_content_description, new Object[]{strZ, Integer.valueOf(i7)}, i0Var3);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1421444596);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(y.menu_subcategory_header_content_description, new Object[]{strZ, Integer.valueOf(i7)}, i0Var3);
                i0Var3.s(false);
            }
            if (z2) {
                i0Var3.j0(-1114912974);
                objA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, y.action_menu_category_minimize_content_description);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1114817804);
                objA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, y.action_menu_category_expand_content_description);
                i0Var3.s(false);
            }
            if (z2) {
                i0Var3.j0(-1114688441);
                objA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, y.menu_category_expanded_state);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1114614010);
                objA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, y.menu_category_collapsed_state);
                i0Var3.s(false);
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            i0Var3.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var3.s(false);
            androidx.compose.ui.q qVarThen = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b).then(z3 ? in.swiggy.android.widget.compose.kit.e.e(nVar2, new androidx.compose.ui.semantics.k(0), function0) : nVar2);
            int i8 = i6 & 14;
            boolean zG2 = ((i6 & 896) == 256) | i0Var3.g(strZ) | (i8 == 4) | i0Var3.g(objA2) | i0Var3.g(objA);
            Object objU2 = i0Var3.U();
            if (zG2 || objU2 == obj) {
                Object obj2 = objA2;
                i3 = i8;
                String str2 = strZ;
                i4 = 0;
                Object cVar = new androidx.activity.compose.c(str2, (Object) j0Var, obj2, objA, (kotlin.f) function0, 18);
                j0Var3 = j0Var;
                i0Var3.t0(cVar);
                objU2 = cVar;
            } else {
                i3 = i8;
                i4 = 0;
                j0Var3 = j0Var;
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarThen, true, (Function1) objU2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var3, i4);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function6);
            } else {
                i0Var3.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function11);
            if (j0Var3.f70913k) {
                i0Var3.j0(-41511184);
                f0Var = f0Var2;
                i0 i0Var4 = i0Var3;
                function3 = function11;
                function4 = function10;
                function5 = function9;
                l(f0Var, Float.valueOf(1.0f), false, i0Var4, 432, 0);
                r1 = 0;
                i0Var2 = i0Var4;
            } else {
                f0Var = f0Var2;
                i0 i0Var5 = i0Var3;
                function3 = function11;
                r1 = 0;
                function4 = function10;
                function5 = function9;
                i0Var5.j0(-48272222);
                i0Var2 = i0Var5;
            }
            i0Var2.s(r1);
            in.swiggy.android.widget.dish.compose.kit.f0 f0Var3 = f0Var;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), j0Var3.f70910h, j0Var3.f70907e, j0Var3.f70911i, j0Var3.f70908f);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var2, r1);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function6);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function4);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function3);
            androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarE2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function6);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function8);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function4);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD3, function3, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA3 = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, r1VarH);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function6);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA3, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function8);
            androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function4);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function3);
            j0Var2 = j0Var;
            int i9 = i3;
            j(j0Var2, i0Var2, i9);
            function2 = function1;
            i(j0Var2, function2, i0Var2, ((i6 >> 6) & 112) | i9);
            i0Var2.s(true);
            if (z3) {
                i0Var2.j0(699721510);
                nVar = nVar2;
                androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.k.o(nVar2, 8.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), j0Var2.s);
                boolean zG3 = i0Var2.g(y2VarB);
                Object objU3 = i0Var2.U();
                if (zG3 || objU3 == obj) {
                    objU3 = new defpackage.r(y2VarB, 17);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU3);
                in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12125d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_16dp);
                    androidx.transition.o.f12125d = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                i5 = -48272222;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, qVarH, j0Var2.t, false, i0Var2, 48, 16);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 2.0f, i0Var2, false);
            } else {
                nVar = nVar2;
                i5 = -48272222;
                i0Var2.j0(692046716);
                i0Var2.s(false);
            }
            i0Var2.s(true);
            i0Var2.s(true);
            if (j0Var2.f70914l && z3 && !z2) {
                i0Var2.j0(-39915769);
                z = false;
                l(f0Var3, null, false, i0Var2, 0, 6);
            } else {
                z = false;
                i0Var2.j0(i5);
            }
            i0Var2.s(z);
            i0Var2.s(true);
            qVar2 = nVar;
            i0Var = i0Var2;
        } else {
            function2 = function1;
            i0 i0Var6 = i0Var3;
            j0Var2 = j0Var;
            i0Var6.c0();
            qVar2 = qVar;
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.v(j0Var2, qVar2, function0, function2, i2, 0);
        }
    }

    public static final void h(in.swiggy.android.widget.dish.compose.kit.e0 e0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1428290552);
        int i3 = (i0Var.g(e0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            coil.compose.l.a(e0Var.f70885a, null, n2.p(androidx.compose.ui.n.b, e0Var.b, e0Var.f70886c), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(e0Var, i2, 24);
        }
    }

    public static final void i(final j0 j0Var, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-542954132);
        final int i5 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(j0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i6 = 18;
        final int i7 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.dish.compose.kit.e0 e0Var = j0Var.w;
            float f2 = j0Var.f70912j;
            String str = j0Var.f70905c;
            androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
            if (e0Var != null) {
                i0Var.j0(-299576901);
                n1.a(i0Var, n2.g(qVarC, f2));
                h(e0Var, i0Var, 0);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = i7;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i8) {
                                case 0:
                                    com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-299576902);
            i0Var.s(false);
            String str2 = j0Var.b;
            if ((str2 == null || StringsKt.T(str2)) && (str == null || StringsKt.T(str))) {
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i8) {
                                case 0:
                                    com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            androidx.compose.ui.text.h hVarJ = coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(-1925270433, new in.swiggy.android.dogallery.ui.gallery.tab.a(j0Var, i6), i0Var), i0Var);
            n1.a(i0Var, n2.g(qVarC, f2));
            TextStyleV2 textStyleV2 = j0Var.q;
            TextColor textColor = j0Var.r;
            if (str != null && !StringsKt.T(str)) {
                qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarC, function0);
            }
            x.d(qVarC, hVarJ, textStyleV2, textColor, 2, null, 2, false, null, null, false, i0Var, 1597440, 1952);
            i4 = 0;
        } else {
            i4 = 0;
            i0Var.c0();
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            y1VarW3.f6839d = new Function2() { // from class: in.swiggy.android.widget.dish.compose.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i8) {
                        case 0:
                            com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 1:
                            com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            com.facebook.appevents.iap.t.i(j0Var, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void j(j0 j0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1924647850);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(j0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.widget.dish.compose.kit.i0 i0Var2 = j0Var.v;
            MenuCategoryHeaderKind menuCategoryHeaderKind = j0Var.f70906d;
            String str = j0Var.f70904a;
            if (i0Var2 instanceof g0) {
                i0Var.j0(629468784);
                g0 g0Var = (g0) i0Var2;
                coil.compose.l.a(g0Var.f70896a, null, n2.p(androidx.compose.ui.n.b, g0Var.b, g0Var.f70897c), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                i0Var.s(false);
            } else if (i0Var2 instanceof h0) {
                i0Var.j0(1544334871);
                k((h0) i0Var2, i0Var, 0);
                i0Var.s(false);
            } else {
                if (i0Var2 != null) {
                    throw w.y(1544323361, i0Var, false);
                }
                i0Var.j0(1544336716);
                boolean zG = i0Var.g(str);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = w(str);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) objU;
                TextStyleV2 textStyleV2 = j0Var.o;
                if (textStyleV2 == null) {
                    int i4 = in.swiggy.android.widget.dish.compose.w.f71049a[menuCategoryHeaderKind.ordinal()];
                    if (i4 == 1) {
                        textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                    } else {
                        if (i4 != 2) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                    }
                }
                TextColor textColor = j0Var.p;
                if (textColor == null) {
                    int i5 = in.swiggy.android.widget.dish.compose.w.f71049a[menuCategoryHeaderKind.ordinal()];
                    if (i5 == 1) {
                        textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    } else {
                        if (i5 != 2) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                }
                x.d(null, hVar, textStyleV2, textColor, 2, null, 2, false, null, null, false, i0Var, 1597440, 1953);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(j0Var, i2, 17);
        }
    }

    public static final void k(h0 h0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        com.airbnb.lottie.compose.u uVarE;
        MapBuilder mapBuilderB;
        int i3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1214423662);
        int i4 = i2 | (i0Var2.g(h0Var) ? 4 : 2);
        if (i0Var2.Z(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            String str = h0Var.f70899a;
            Map map = h0Var.f70901d;
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 702);
            boolean zIsEmpty = map.isEmpty();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zIsEmpty) {
                i0Var2.j0(-1908471505);
                i0Var2.s(false);
                uVarE = null;
            } else {
                i0Var2.j0(-1920194092);
                i0Var2.g0(-1169941682, map);
                String str2 = b0.M;
                String[] strArr = {"**"};
                boolean z = (i4 & 14) == 4;
                Object objU = i0Var2.U();
                if (z || objU == w0Var) {
                    objU = new in.swiggy.android.swiggylynx.webchromeclient.a(h0Var, 27);
                    i0Var2.t0(objU);
                }
                uVarE = com.airbnb.lottie.compose.b.e(str2, strArr, (Function1) objU, i0Var2);
                i0Var2.s(false);
                i0Var2.s(false);
            }
            boolean zG = i0Var2.g(uVarE);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                com.airbnb.lottie.compose.t tVar = uVarE != null ? new com.airbnb.lottie.compose.t(kotlin.collections.z.c(uVarE)) : null;
                i0Var2.t0(tVar);
                objU2 = tVar;
            }
            com.airbnb.lottie.compose.t tVar2 = (com.airbnb.lottie.compose.t) objU2;
            boolean zG2 = i0Var2.g(lVarG.getValue()) | i0Var2.g(context);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                com.airbnb.lottie.j jVarC = lVarG.getValue();
                if (jVarC == null || jVarC.f14294f.isEmpty()) {
                    mapBuilderB = null;
                } else {
                    in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(context);
                    MapBuilder mapBuilder = new MapBuilder();
                    for (com.airbnb.lottie.model.c cVar : jVarC.f14294f.values()) {
                        Typeface typefaceCreate = cVar.f14346d;
                        String str3 = cVar.f14345c;
                        String str4 = cVar.f14344a;
                        if (typefaceCreate == null) {
                            typefaceCreate = aVar.a(str4);
                        }
                        str3.getClass();
                        boolean zK = StringsKt.K(str3, "Italic", false);
                        boolean zK2 = StringsKt.K(str3, "Bold", false);
                        if (zK && zK2) {
                            i3 = 3;
                        } else if (zK) {
                            i3 = 2;
                        } else {
                            i3 = zK2 ? 1 : 0;
                        }
                        if (typefaceCreate.getStyle() != i3) {
                            typefaceCreate = Typeface.create(typefaceCreate, i3);
                            typefaceCreate.getClass();
                        }
                        String str5 = cVar.b;
                        str5.getClass();
                        mapBuilder.put(str5, typefaceCreate);
                        mapBuilder.put(str4 + "-" + str3, typefaceCreate);
                    }
                    mapBuilderB = mapBuilder.b();
                }
                i0Var2.t0(mapBuilderB);
                objU3 = mapBuilderB;
            }
            Map map2 = (Map) objU3;
            com.airbnb.lottie.j jVarC2 = lVarG.getValue();
            androidx.compose.ui.q qVarP = n2.p(androidx.compose.ui.n.b, h0Var.b, h0Var.f70900c);
            boolean zG3 = i0Var2.g(fVarA);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == w0Var) {
                objU4 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 13);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(jVarC2, (Function0) objU4, qVarP, false, false, false, false, null, false, tVar2, null, androidx.compose.ui.layout.o.b, false, false, map2, null, false, i0Var, 1073741824, 48, 112120);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(h0Var, i2, 25);
        }
    }

    public static final void l(in.swiggy.android.widget.dish.compose.kit.f0 f0Var, Float f2, boolean z, androidx.compose.runtime.m mVar, int i2, int i3) {
        boolean z2;
        Object failure;
        long jE;
        String str = f0Var.f70893g;
        i0 i0Var = (i0) mVar;
        i0Var.l0(439115643);
        int i4 = (i0Var.g(f0Var) ? 4 : 2) | i2;
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(f2) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.h(z) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            Object obj = null;
            if (i5 != 0) {
                f2 = null;
            }
            boolean z3 = i6 != 0 ? true : z;
            TextColor textColor = f0Var.f70892f;
            boolean zG = i0Var.g(str) | i0Var.e(textColor.ordinal());
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (str != null) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    obj = (a0) (failure instanceof Result.Failure ? null : failure);
                }
                i0Var.t0(obj);
                objU = obj;
            }
            a0 a0Var = (a0) objU;
            if (a0Var == null) {
                i0Var.j0(1083351268);
                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(1083344076);
                i0Var.s(false);
                jE = a0Var.f7017a;
            }
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            float f3 = f0Var.b;
            float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f5 = z3 ? f0Var.f70889c : 0.0f;
            float f6 = f0Var.f70890d;
            if (z3) {
                f4 = f0Var.f70891e;
            }
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.n(qVarE, f3, f5, f6, f4), f2 != null ? f2.floatValue() : f0Var.f70888a);
            if (f0Var.f70894h) {
                i0Var.j0(-775394102);
                boolean zF = i0Var.f(jE);
                Object objU2 = i0Var.U();
                if (zF || objU2 == w0Var) {
                    objU2 = new androidx.compose.foundation.text.c(jE, 25);
                    i0Var.t0(objU2);
                }
                f2.c(qVarG, (Function1) objU2, i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-774958335);
                n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, jE, androidx.compose.ui.graphics.i0.b));
                i0Var.s(false);
            }
            z2 = z3;
        } else {
            i0Var.c0();
            z2 = z;
        }
        Float f7 = f2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.m(f0Var, f7, z2, i2, i3, 2);
        }
    }

    public static final void m(String str, boolean z, boolean z2, boolean z3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        u0 u0Var;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-853413765);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.h(z3) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = z3 ? 2 : 0;
            float f2 = 4.0f * i4;
            boolean z4 = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                if (z2) {
                    float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG);
                    objU = new c0(fArrG);
                } else {
                    objU = null;
                }
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) objU;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1221156506);
            while (true) {
                u0Var = androidx.compose.ui.graphics.i0.b;
                if (i4 <= 0) {
                    break;
                }
                float f3 = i4;
                float f4 = 7.0f * f3;
                float f5 = f3 * 4.0f;
                androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.j(n2.f3607c, new androidx.compose.foundation.layout.c2(f4, f2 - f5, f4, f5)), 3.0f, u0Var, false, 0L, 0L, 28);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), u0Var), i0Var, 0);
                i4--;
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarE2 = androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.o(n2.f3607c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 3.0f, u0Var, false, 0L, 0L, 28);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            z2.a(androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(qVarE2, wVar2.Q1(), u0Var), u0Var), androidx.compose.ui.b.f6882e, false, androidx.compose.runtime.internal.g.d(1964622935, new w4(z, str, b0Var, 2), i0Var), i0Var, 3120, 4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.common.c(str, z, z2, z3, qVar, i2);
        }
    }

    public static final void n(float f2, int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1148523794);
        int i3 = i2 | 54;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            qVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.s(qVar, 8.0f));
            androidx.compose.foundation.layout.r.a(n2.c(androidx.compose.foundation.p.d(n2.s(n2.g(qVar, 40.0f), 1.0f), in.swiggy.dls.componentkit.orderitemcard.ui.a.f81405g, androidx.compose.ui.graphics.i0.b), 1.0f), i0Var, 0);
            n1.a(i0Var, n2.s(qVar, 8.0f));
            f2 = 1.0f;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.i(qVar, f2, i2);
        }
    }

    public static final LabelEntity o(LabelEntity labelEntity, in.swiggy.android.tejas.feature.listing.aisuggestions.model.c cVar, AnalyticsData analyticsData, String str) {
        SearchLabel data = labelEntity.getData();
        AnalyticsData analyticsDataCopy$default = null;
        if (analyticsData != null) {
            String screenName = analyticsData.getScreenName();
            String str2 = StringsKt.T(screenName) ? str : screenName;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = cVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = cVar.getWidgetId();
            aVar.getClass();
            HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            mapC.putAll(extraData);
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, str2, null, null, null, null, null, null, mapC, 126, null);
        }
        LabelEntity labelEntity2 = new LabelEntity(data, analyticsDataCopy$default, labelEntity.getWidgetId());
        labelEntity2.setContextMetadata(cVar.getContextMetadata());
        labelEntity2.setCurrentPageTab(cVar.getCurrentPageTab());
        return labelEntity2;
    }

    public static final void p(String str, HashMap map, Map map2) {
        str.getClass();
        if (map2 == null) {
            return;
        }
        if (str.equals("menu")) {
            map.put("nav_search_meta_map", new HashMap(map2));
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str2 = (String) entry.getKey();
            map.put("nav_search_meta_" + str2, (String) entry.getValue());
        }
    }

    public static void q() {
        Exception exc = new Exception();
        String simpleName = _COROUTINE.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static ObjectAnimator r(View view, androidx.transition.d0 d0Var, int i2, int i3, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, androidx.transition.r rVar) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) d0Var.b.getTag(androidx.transition.m.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - i2) + translationX;
            f3 = (iArr[1] - i3) + translationY;
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f5));
        androidx.transition.e0 e0Var = new androidx.transition.e0(view, d0Var.b, translationX, translationY);
        rVar.a(e0Var);
        objectAnimatorOfPropertyValuesHolder.addListener(e0Var);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static final in.swiggy.guidedshopping.utils.a s(LifecycleCoroutineScope lifecycleCoroutineScope, Function1 function1) {
        lifecycleCoroutineScope.getClass();
        return new in.swiggy.guidedshopping.utils.a(lifecycleCoroutineScope, function1);
    }

    public static final float t(float f2, Context context) {
        Resources resources;
        return TypedValue.applyDimension(1, f2, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
    }

    public static byte u(int i2) {
        int iW = W(i2, 26);
        int iV = V(i2, 25) & W(i2, 52);
        return (byte) (X(V(i2, 51) & W(i2, 62), i2 - 4, 0) | X(iW, i2 + 65, 0) | X(iV, i2 + 71, 0) | X(U(i2, 62), 45, 0) | X(U(i2, 63), 95, 0));
    }

    public static final in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m v(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m mVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) aVar;
                if (mVar.R3()) {
                    return mVar;
                }
            }
        }
        return null;
    }

    public static final androidx.compose.ui.text.h w(String str) {
        Spanned spannedFromHtml = Html.fromHtml(str, 63);
        spannedFromHtml.getClass();
        androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
        dVar.c(spannedFromHtml.toString());
        Object[] spans = spannedFromHtml.getSpans(0, spannedFromHtml.length(), Object.class);
        spans.getClass();
        for (Object obj : spans) {
            int spanStart = spannedFromHtml.getSpanStart(obj);
            if (spanStart < 0) {
                spanStart = 0;
            }
            int spanEnd = spannedFromHtml.getSpanEnd(obj);
            int length = spannedFromHtml.length();
            if (spanEnd > length) {
                spanEnd = length;
            }
            if (spanStart < spanEnd) {
                if (obj instanceof StrikethroughSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8661d, null, 61439), spanStart, spanEnd);
                } else if (obj instanceof UnderlineSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61439), spanStart, spanEnd);
                } else if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if (style == 1) {
                        dVar.a(new s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531), spanStart, spanEnd);
                    } else if (style == 2) {
                        dVar.a(new s0(0L, 0L, null, new androidx.compose.ui.text.font.p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65527), spanStart, spanEnd);
                    } else if (style == 3) {
                        dVar.a(new s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, new androidx.compose.ui.text.font.p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65523), spanStart, spanEnd);
                    }
                }
            }
        }
        return dVar.j();
    }

    public static final Class x(String str) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(t.class)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, t.class);
            return null;
        }
    }

    public static final Method y(Class cls, String str, Class... clsArr) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(t.class)) {
            try {
                return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, t.class);
            }
        }
        return null;
    }

    public static androidx.compose.ui.platform.f z() {
        if (androidx.compose.ui.platform.f.f8036c == null) {
            androidx.compose.ui.platform.f.f8036c = new androidx.compose.ui.platform.f();
        }
        androidx.compose.ui.platform.f fVar = androidx.compose.ui.platform.f.f8036c;
        fVar.getClass();
        return fVar;
    }
}
