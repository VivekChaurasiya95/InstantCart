package in.swiggy.android.commonsui.bindingadapters;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.CropType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u {
    public static final void A(View view, int i2) {
        view.getClass();
        view.setVisibility(i2);
    }

    public static final void B(RecyclerView recyclerView, in.swiggy.android.commonsui.analytics.d dVar) {
        recyclerView.getClass();
        if (dVar == null) {
            return;
        }
        if (recyclerView.getTag(-221) != null) {
            Object tag = recyclerView.getTag(-221);
            tag.getClass();
            recyclerView.p0((in.swiggy.android.commonsui.analytics.d) tag);
        }
        recyclerView.setTag(-221, dVar);
        recyclerView.l(dVar);
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(1, recyclerView, dVar, recyclerView));
    }

    public static final void C(ViewPager2 viewPager2, boolean z, long j2) {
        in.swiggy.android.commonsui.viewpager.g gVar;
        u1 u1Var;
        in.swiggy.android.commonsui.viewpager.g gVar2;
        in.swiggy.android.commonsui.viewpager.g gVar3;
        viewPager2.getClass();
        v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.ui.binding.b bVar = adapter instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter : null;
        if (!z) {
            if (bVar == null || (gVar = bVar.o) == null || (u1Var = gVar.f33030c) == null) {
                return;
            }
            u1Var.e(null);
            return;
        }
        if (bVar != null && (gVar3 = bVar.o) != null) {
            gVar3.a(in.swiggy.android.widget.griddishfirst.view.di.a.E(viewPager2));
            return;
        }
        if (bVar != null) {
            bVar.o = new in.swiggy.android.commonsui.viewpager.g(viewPager2, j2);
        }
        if (bVar == null || (gVar2 = bVar.o) == null) {
            return;
        }
        gVar2.a(in.swiggy.android.widget.griddishfirst.view.di.a.E(viewPager2));
    }

    public static final void D(RecyclerView recyclerView, x xVar, Boolean bool, int i2) {
        int iY0;
        int iC1;
        recyclerView.getClass();
        if ((xVar != null && xVar.a()) || i2 <= 0 || !bool.booleanValue()) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iY0 = linearLayoutManager.Y0() % i2) > (iC1 = linearLayoutManager.c1() % i2)) {
            return;
        }
        while (true) {
            if (xVar != null) {
                xVar.b(iY0);
            }
            if (iY0 == iC1) {
                return;
            } else {
                iY0++;
            }
        }
    }

    public static final void a(DLSLottieAnimationView dLSLottieAnimationView, Function0 function0, Boolean bool, boolean z, boolean z2) {
        if (dLSLottieAnimationView == null || function0 == null || !z) {
            return;
        }
        if (bool != null) {
            if (!bool.booleanValue() || dLSLottieAnimationView.getComposition() == null) {
                dLSLottieAnimationView.i();
                function0.invoke();
            } else {
                dLSLottieAnimationView.j();
            }
        }
        dLSLottieAnimationView.k();
        dLSLottieAnimationView.c(new c0(z, z2, dLSLottieAnimationView, function0));
    }

    public static final void b(LottieAnimationView lottieAnimationView, boolean z) {
        lottieAnimationView.getClass();
        if (z) {
            lottieAnimationView.f();
            lottieAnimationView.k();
        }
    }

    public static final void c(ImageView imageView, String str, float f2, float f3, ColorDrawable colorDrawable, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z, long j2) {
        imageView.getClass();
        colorDrawable.getClass();
        bucketKey$BucketKeyValue.getClass();
        Context applicationContext = imageView.getContext().getApplicationContext();
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(applicationContext);
        eVar.getClass();
        com.bumptech.glide.load.engine.o oVar = com.bumptech.glide.load.engine.o.f15274c;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    r rVar = z ? new r(applicationContext, 1, str) : new r(applicationContext, 0, str);
                    com.bumptech.glide.l lVarA = ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(rVar).a(new in.swiggy.android.commonsui.glide.b().w(colorDrawable));
                    if (!z) {
                        oVar = com.bumptech.glide.load.engine.o.f15276e;
                    }
                    ((com.bumptech.glide.l) lVarA.g(oVar)).P(imageView);
                    if (z) {
                        kotlinx.coroutines.n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(imageView), null, null, new ImageBindingAdapterKt$loadImage$5(j2, imageView, colorDrawable, eVar, str, bucketKey$BucketKeyValue, rVar, null), 3);
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("l", th);
                return;
            }
        }
        eVar.q(colorDrawable).a(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().g(oVar)).u((int) f2, (int) f3)).c()).P(imageView);
    }

    public static final void d(ImageView imageView, String str, float f2, float f3, Drawable drawable, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, Uri uri, long j2, CropType cropType, in.swiggy.android.widget.multisizemxn.item.m mVar) {
        Drawable drawable2;
        imageView.getClass();
        drawable.getClass();
        bucketKey$BucketKeyValue.getClass();
        uri.getClass();
        cropType.getClass();
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext().getApplicationContext());
            eVar.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue));
            sb.append(System.currentTimeMillis());
            String string = sb.toString();
            String string2 = uri.toString();
            string2.getClass();
            Object obj = null;
            if (string2.length() > 0) {
                drawable2 = drawable;
                kotlinx.coroutines.n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(imageView), null, null, new ImageBindingAdapterKt$loadImage$3(j2, imageView, drawable2, eVar, uri, string, f2, f3, null), 3);
            } else {
                drawable2 = drawable;
            }
            if (TextUtils.isEmpty(str)) {
                ((com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.r(uri).w(drawable2)).C(new com.bumptech.glide.signature.d(string))).a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().u((int) f2, (int) f3)).c()).P(imageView);
                return;
            }
            com.bumptech.glide.request.a bVar = new in.swiggy.android.commonsui.glide.b();
            if (cropType == CropType.CROP_TYPE_FIXED_WIDTH_FROM_TOP) {
                bVar = (com.bumptech.glide.request.g) bVar.F(new in.swiggy.android.commonsui.glide.transformations.a(), true);
            }
            bVar.getClass();
            com.bumptech.glide.l lVarR = ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.d) ((in.swiggy.android.commonsui.glide.d) eVar.k()).Y(str)).w(drawable2)).a(bVar).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new q(0, str, obj));
            lVarR.Q(new t(imageView, drawable2, mVar), null, lVarR, com.bumptech.glide.util.f.f15609a);
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("l", th);
        }
    }

    public static final void e(AppCompatImageView appCompatImageView, String str, Drawable drawable, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, float f2, float f3, in.swiggy.android.widget.multisizemxn.item.b bVar, Uri uri, long j2, in.swiggy.android.widget.multisizemxn.item.m mVar) {
        float f4;
        float f5;
        appCompatImageView.getClass();
        drawable.getClass();
        bucketKey$BucketKeyValue.getClass();
        uri.getClass();
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(appCompatImageView.getContext().getApplicationContext());
            eVar.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue));
            sb.append(System.currentTimeMillis());
            String string = sb.toString();
            String string2 = uri.toString();
            string2.getClass();
            if (string2.length() > 0) {
                f4 = f2;
                f5 = f3;
                kotlinx.coroutines.n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(appCompatImageView), null, null, new ImageBindingAdapterKt$loadImage$1(j2, appCompatImageView, drawable, eVar, uri, string, f4, f5, null), 3);
            } else {
                f4 = f2;
                f5 = f3;
            }
            if (TextUtils.isEmpty(str)) {
                ((com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.r(uri).w(drawable)).C(new com.bumptech.glide.signature.d(string))).a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().u((int) f4, (int) f5)).c()).P(appCompatImageView);
            } else {
                com.bumptech.glide.l lVarA = ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.d) ((in.swiggy.android.commonsui.glide.d) eVar.k()).Y(str)).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new q(0, str, bVar)).a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().u((int) f4, (int) f5)).c());
                lVarA.Q(new s(appCompatImageView, drawable, bVar, str, mVar), null, lVarA, com.bumptech.glide.util.f.f15609a);
            }
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("l", th);
        }
    }

    public static final void f(ImageCard imageCard, String str, in.swiggy.android.dls.imageloading.h hVar, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        imageCard.getClass();
        str.getClass();
        hVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        if (com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            Context context = imageCard.getContext();
            context.getClass();
            new in.swiggy.android.commonsui.utils.dls.c(-1, context, bucketKey$BucketKeyValue).a(hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard, 22));
        }
    }

    public static final void g(ImageCard imageCard, String str, String str2, in.swiggy.android.dls.imageloading.h hVar, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        imageCard.getClass();
        str.getClass();
        str2.getClass();
        hVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        if (com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            Context context = imageCard.getContext();
            context.getClass();
            String strB = hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str);
            ImageView imageView$lib_release = imageCard.getImageView$lib_release();
            com.google.android.gms.dynamic.d dVar = new com.google.android.gms.dynamic.d(imageCard, 22);
            strB.getClass();
            imageView$lib_release.getClass();
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
            typedArrayObtainStyledAttributes.getClass();
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            in.swiggy.android.commonsui.utils.dls.b bVar = new in.swiggy.android.commonsui.utils.dls.b(context, strB, dVar);
            com.bumptech.glide.request.a aVarV = new in.swiggy.android.commonsui.glide.b().v(resourceId);
            aVarV.getClass();
            in.swiggy.android.utils.toolargetool.d.u(imageView$lib_release, strB, str2, z, null, bVar, (com.bumptech.glide.request.g) aVarV, bucketKey$BucketKeyValue, false);
        }
    }

    public static final void h(ImageCard imageCard, String str, in.swiggy.android.dls.imageloading.h hVar, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, int i2) {
        imageCard.getClass();
        str.getClass();
        hVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        if (com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            Context context = imageCard.getContext();
            context.getClass();
            new in.swiggy.android.commonsui.utils.dls.c(i2, context, bucketKey$BucketKeyValue).a(hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard, 22));
        }
    }

    public static void i(LottieAnimationView lottieAnimationView, Map map, BusinessLine businessLine, in.swiggy.android.commonsui.utils.dls.j jVar) {
        Map mapC;
        try {
            com.airbnb.lottie.j composition = lottieAnimationView.getComposition();
            if (composition == null || (mapC = composition.c()) == null) {
                return;
            }
            HashMap map2 = (HashMap) mapC;
            if (map2.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                e0 e0Var = (e0) entry.getValue();
                if (map2.containsKey(str) && !StringsKt.T(e0Var.f32172a)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            int size = linkedHashMap.size();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            Object obj = new Object();
            float f2 = lottieAnimationView.getResources().getDisplayMetrics().density;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                e0 e0Var2 = (e0) entry2.getValue();
                com.airbnb.lottie.y yVar = (com.airbnb.lottie.y) map2.get(str2);
                if (yVar != null) {
                    int i2 = yVar.b;
                    int i3 = yVar.f14606a;
                    String strB = (jVar == null || businessLine == null) ? e0Var2.f32172a : in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, Integer.valueOf(i3), Integer.valueOf(i2), false, false, 1010).b(i2, i3, e0Var2.f32172a);
                    ConcurrentHashMap concurrentHashMap = in.swiggy.android.commonsui.utils.v.f32681a;
                    Context context = lottieAnimationView.getContext();
                    context.getClass();
                    in.swiggy.android.commonsui.utils.v.d(context, lottieAnimationView, str2, strB, yVar.f14606a, yVar.b, e0Var2.b * f2, new b0(obj, ref$IntRef, size, lottieAnimationView), new androidx.compose.foundation.lazy.j(obj, ref$IntRef, size, lottieAnimationView), null, 1088);
                }
            }
        } catch (Exception unused) {
            lottieAnimationView.setAlpha(1.0f);
        }
    }

    public static final void j(ViewPager2 viewPager2, HashMap map, Function1 function1, Integer num) {
        if (viewPager2.getAdapter() == null) {
            map.getClass();
            viewPager2.setAdapter(new in.swiggy.android.commonsui.ui.binding.b(map, null, 8));
            if (num != null) {
                viewPager2.post(new androidx.camera.camera2.internal.m(viewPager2, num.intValue(), 6));
            }
        }
        Object tag = viewPager2.getTag(in.swiggy.android.commonsui.ui.k.view_pager_adapter_key);
        androidx.viewpager2.widget.j jVar = tag instanceof androidx.viewpager2.widget.j ? (androidx.viewpager2.widget.j) tag : null;
        if (jVar != null) {
            viewPager2.k(jVar);
        }
        v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.ui.binding.b bVar = adapter instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter : null;
        if (bVar == null) {
            return;
        }
        androidx.viewpager2.widget.j f0Var = new f0(bVar, viewPager2, function1);
        viewPager2.setTag(in.swiggy.android.commonsui.ui.k.view_pager_adapter_key, f0Var);
        viewPager2.f(f0Var);
    }

    public static final void k(View view, int i2) {
        view.getClass();
        if (i2 == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = view.getContext().getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        if (color != 0) {
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(color);
            view.setBackground(colorDrawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void l(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        if (!z) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        Object tag = recyclerView.getTag(-221);
        in.swiggy.android.commonsui.analytics.d dVar = tag instanceof in.swiggy.android.commonsui.analytics.d ? (in.swiggy.android.commonsui.analytics.d) tag : null;
        if (dVar == null) {
            return;
        }
        SparseIntArray sparseIntArray = dVar.f32112l;
        if (iB1 > iD1) {
            return;
        }
        while (true) {
            in.swiggy.android.commonsui.analytics.b bVar = dVar.f32109i;
            if (bVar != null) {
                bVar.A(iB1);
            }
            in.swiggy.android.commonsui.analytics.c cVar = (in.swiggy.android.commonsui.analytics.c) dVar.f32111k.get(Integer.valueOf(iB1));
            if (cVar != null) {
                float f2 = cVar.f32101a;
                in.swiggy.android.commonsui.analytics.g gVar = dVar.f32107g;
                if (f2 < gVar.f32114a || cVar.b < gVar.b || f2 < 100.0f) {
                    int iIndexOfKey = sparseIntArray.indexOfKey(iB1);
                    Integer numValueOf = Integer.valueOf(iIndexOfKey);
                    if (iIndexOfKey < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        sparseIntArray.removeAt(numValueOf.intValue());
                    }
                }
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    public static final void m(View view, TextColor textColor) {
        view.getClass();
        if (textColor != null) {
            Context context = view.getContext();
            int colorAttr = textColor.getColorAttr();
            Resources.Theme theme = context.getTheme();
            theme.getClass();
            view.setBackgroundColor(context.getColor(kotlin.jvm.internal.m.O(theme, colorAttr)));
        }
    }

    public static final void n(DlsTextView dlsTextView, TextColor textColor) {
        dlsTextView.getClass();
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
    }

    public static final void o(DlsTextView dlsTextView, TextStyle textStyle) {
        dlsTextView.getClass();
        if (textStyle != null) {
            dlsTextView.setTextStyle(textStyle);
        }
    }

    public static final void p(DlsTextView dlsTextView, TextStyleV2 textStyleV2) {
        dlsTextView.getClass();
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    public static final void q(ViewPager2 viewPager2, HashMap map, List list, boolean z, Function1 function1) {
        viewPager2.getClass();
        map.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        j(viewPager2, map, function1, null);
        v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.ui.binding.b bVar = adapter instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter : null;
        if (bVar != null) {
            bVar.f32403f = z;
        }
        if (bVar != null) {
            bVar.y(list);
        }
        if (bVar == null || bVar.f32405h <= 1) {
            return;
        }
        viewPager2.i(1, false);
    }

    public static final void r(ViewPager2 viewPager2, HashMap map, List list, Function1 function1, Integer num) {
        viewPager2.getClass();
        map.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        j(viewPager2, map, function1, num);
        v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.ui.binding.b bVar = adapter instanceof in.swiggy.android.commonsui.ui.binding.b ? (in.swiggy.android.commonsui.ui.binding.b) adapter : null;
        if (bVar != null) {
            bVar.f32403f = false;
        }
        if (bVar != null) {
            bVar.y(list);
        }
    }

    public static final void s(final LottieAnimationView lottieAnimationView, final Map map, final BusinessLine businessLine, final in.swiggy.android.commonsui.utils.dls.j jVar) {
        lottieAnimationView.getClass();
        if (map == null || map.isEmpty()) {
            return;
        }
        if (lottieAnimationView.getComposition() != null) {
            i(lottieAnimationView, map, businessLine, jVar);
        } else {
            lottieAnimationView.d(new com.airbnb.lottie.a0() { // from class: in.swiggy.android.commonsui.bindingadapters.a0
                @Override // com.airbnb.lottie.a0
                public final void a(com.airbnb.lottie.j jVar2) {
                    u.i(lottieAnimationView, map, businessLine, jVar);
                }
            });
        }
    }

    public static final void t(LottieAnimationView lottieAnimationView, String str, Boolean bool) {
        lottieAnimationView.getClass();
        if (str != null && str.length() != 0 && bool.equals(Boolean.FALSE)) {
            lottieAnimationView.setAnimationFromUrl(str);
        }
        if (!bool.equals(Boolean.TRUE)) {
            lottieAnimationView.j();
        } else {
            lottieAnimationView.setProgress(1.0f);
            lottieAnimationView.i();
        }
    }

    public static final void u(LottieAnimationView lottieAnimationView, Animator.AnimatorListener animatorListener) {
        lottieAnimationView.getClass();
        animatorListener.getClass();
        lottieAnimationView.c(animatorListener);
    }

    public static final void v(LottieAnimationView lottieAnimationView, String str, int i2, int i3, Drawable drawable, String str2, Function2 function2, String str3, Boolean bool, String str4, in.swiggy.android.commonsui.utils.f fVar, Boolean bool2) {
        lottieAnimationView.getClass();
        if (str3 != null && !StringsKt.T(str3) && Intrinsics.e(bool, Boolean.TRUE)) {
            lottieAnimationView.f();
            ((com.bumptech.glide.l) com.bumptech.glide.c.e(lottieAnimationView).k().w(drawable)).X(str3).P(lottieAnimationView);
            return;
        }
        if (str4 == null || str4.length() == 0) {
            ConcurrentHashMap concurrentHashMap = in.swiggy.android.commonsui.utils.v.f32681a;
            in.swiggy.android.commonsui.utils.v.e(lottieAnimationView, str, i2, i3, drawable, false, str2 == null ? "" : str2, bool2 != null ? bool2.booleanValue() : true, function2, fVar);
        } else {
            com.bumptech.glide.l lVarK = ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.e(lottieAnimationView).k().w(drawable)).X(str4).C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.MODERATE_LOW))).a(new in.swiggy.android.commonsui.glide.b()).K(new q(fVar, str4));
            lVarK.Q(new d0(lottieAnimationView, drawable, fVar, str4), null, lVarK, com.bumptech.glide.util.f.f15609a);
            ConcurrentHashMap concurrentHashMap2 = in.swiggy.android.commonsui.utils.v.f32681a;
            in.swiggy.android.commonsui.utils.v.e(lottieAnimationView, str, i2, i3, drawable, true, str2 == null ? "" : str2, bool2 != null ? bool2.booleanValue() : true, function2, fVar);
        }
    }

    public static final void w(String str, LottieAnimationView lottieAnimationView, String str2) {
        lottieAnimationView.getClass();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        lottieAnimationView.setImageAssetsFolder(str2);
        lottieAnimationView.setAnimation(str);
    }

    public static final void x(LottieAnimationView lottieAnimationView, Map map) {
        lottieAnimationView.getClass();
        com.airbnb.lottie.j0 j0Var = new com.airbnb.lottie.j0(lottieAnimationView);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                j0Var.a((String) entry.getKey(), (String) entry.getValue());
            }
        }
        lottieAnimationView.setTextDelegate(j0Var);
    }

    public static final void y(String str, LottieAnimationView lottieAnimationView, String str2) {
        lottieAnimationView.getClass();
        if (((str == null || StringsKt.T(str)) ? null : str) != null) {
            lottieAnimationView.setTag(-321, str);
            com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(lottieAnimationView.getContext(), str);
            d0VarK.b(new k(d0VarK, lottieAnimationView, str2, 1));
        }
    }

    public static final void z(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        if (!z) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        Object tag = recyclerView.getTag(-221);
        in.swiggy.android.commonsui.analytics.d dVar = tag instanceof in.swiggy.android.commonsui.analytics.d ? (in.swiggy.android.commonsui.analytics.d) tag : null;
        if (dVar != null) {
            dVar.f32102a = true;
        }
        if (dVar != null) {
            dVar.f(recyclerView);
        }
        if (dVar == null || iB1 > iD1) {
            return;
        }
        while (true) {
            if (dVar.f32110j == 0 && dVar.e(iB1)) {
                dVar.j(iB1);
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }
}
