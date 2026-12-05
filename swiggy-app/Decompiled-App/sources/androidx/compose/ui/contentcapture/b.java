package androidx.compose.ui.contentcapture;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.appcompat.app.q;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.h;
import com.bumptech.glide.l;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final void a(View view, View view2) {
        view.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            view.setRenderEffect(RenderEffect.createBlurEffect(20.0f, 20.0f, Shader.TileMode.CLAMP));
        } else if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    public static void b(d dVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        u uVar;
        t tVar;
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        int size = longSparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            long jKeyAt = longSparseArray.keyAt(i2);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (uVar = (u) dVar.d().b((int) jKeyAt)) != null && (tVar = uVar.f8251a) != null && (aVar = (androidx.compose.ui.semantics.a) o.e(tVar.f8248d, m.f8239l)) != null && (function1 = (Function1) aVar.b) != null) {
            }
        }
    }

    public static final float c(float f2, Context context) {
        Resources resources;
        return TypedValue.applyDimension(1, f2, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
    }

    public static final float d(Context context, int i2) {
        Resources resources;
        return TypedValue.applyDimension(1, i2, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
    }

    public static Shader.TileMode e() {
        return Shader.TileMode.DECAL;
    }

    public static final boolean f(Location location) {
        try {
            return Build.VERSION.SDK_INT >= 31 ? location.isMock() : location.isFromMockProvider();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public static void g(d dVar, long[] jArr, Consumer consumer) {
        t tVar;
        for (long j2 : jArr) {
            u uVar = (u) dVar.d().b((int) j2);
            if (uVar != null && (tVar = uVar.f8251a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(dVar.f6897a.getAutofillId(), tVar.f8250f);
                List list = (List) o.e(tVar.f8248d, w.C);
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new h(androidx.compose.ui.util.a.b(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static void h(d dVar, LongSparseArray longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (Intrinsics.e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            b(dVar, longSparseArray);
        } else {
            dVar.f6897a.post(new q(25, dVar, longSparseArray));
        }
    }

    public static final void i(View view, View view2) {
        view.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            view.setRenderEffect(null);
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public static final void j(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        dlsTextView.getClass();
        if (doTextInfoV2 == null) {
            return;
        }
        dlsTextView.setText(doTextInfoV2.f79601a);
        dlsTextView.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    public static final void k(DlsTextView dlsTextView, String str, String str2) {
        dlsTextView.getClass();
        if (str != null) {
            int dimensionPixelSize = dlsTextView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
            dlsTextView.setText(str2);
            l lVarT = com.bumptech.glide.c.d(dlsTextView.getContext()).t(str);
            lVarT.Q(new in.swiggy.android.instamart_widgets.headerwidget.c(dimensionPixelSize, dlsTextView, str2), null, lVarT, com.bumptech.glide.util.f.f15609a);
        }
    }

    public static final int l(Context context, TextColor textColor) {
        Object next;
        context.getClass();
        if (textColor != null) {
            Iterator<E> it = TextColor.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((TextColor) next).name(), textColor.name()));
            TextColor textColor2 = (TextColor) next;
            if (textColor2 != null) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{textColor2.getColorAttr()});
                typedArrayObtainStyledAttributes.getClass();
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                return color;
            }
        }
        return 0;
    }

    public static final float m(float f2, Resources resources) {
        return TypedValue.applyDimension(1, f2, resources != null ? resources.getDisplayMetrics() : null);
    }
}
