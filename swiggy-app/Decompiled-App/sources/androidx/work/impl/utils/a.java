package androidx.work.impl.utils;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.appcompat.app.n0;
import com.facebook.network.connectionclass.ConnectionQuality;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final ColorStateList a(Context context, int i2, int i3) {
        context.getClass();
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}}, new int[]{kotlin.jvm.internal.m.S(context, i2), kotlin.jvm.internal.m.S(context, i3)});
    }

    public static final ColorStateList b(Context context, Resources.Theme theme, int i2, int i3) {
        context.getClass();
        theme.getClass();
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}}, new int[]{kotlin.jvm.internal.m.R(i2, context, theme), kotlin.jvm.internal.m.R(i3, context, theme)});
    }

    public static final Activity c(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return c(baseContext);
    }

    public static final int d(TextStyleV2 textStyleV2, Context context, Resources resources) {
        textStyleV2.getClass();
        context.getClass();
        resources.getClass();
        return kotlin.math.c.b(TypedValue.applyDimension(1, (float) (((double) com.facebook.appevents.cloudbridge.c.p(context)) * textStyleV2.getMultiplier().getMultiplier() * ((double) textStyleV2.getLineHeightMultiplier())), context.getResources().getDisplayMetrics()));
    }

    public static String e() {
        String processName = Application.getProcessName();
        processName.getClass();
        return processName;
    }

    public static final void f(View view, boolean z) {
        view.getClass();
        g(view, 8, z);
    }

    public static final void g(View view, int i2, boolean z) {
        if (z) {
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setListener(new in.swiggy.android.searchcommons.b(view, i2, 3)).getClass();
        } else {
            view.setVisibility(i2);
        }
    }

    public static void h(Application application) {
        application.getClass();
        if (androidx.appcompat.app.t.b != 1) {
            androidx.appcompat.app.t.b = 1;
            synchronized (androidx.appcompat.app.t.f315h) {
                try {
                    androidx.collection.h hVar = androidx.appcompat.app.t.f314g;
                    hVar.getClass();
                    androidx.collection.f fVar = new androidx.collection.f(hVar);
                    while (fVar.hasNext()) {
                        androidx.appcompat.app.t tVar = (androidx.appcompat.app.t) ((WeakReference) fVar.next()).get();
                        if (tVar != null) {
                            ((n0) tVar).o(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            if (!Intrinsics.e(application.getPackageName(), processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }
        com.bumptech.glide.manager.q.d().getClass();
        com.facebook.network.connectionclass.c cVar = com.facebook.network.connectionclass.b.f16362a;
        com.facebook.network.connectionclass.f fVar2 = cVar.f16363a;
        if (fVar2 != null) {
            fVar2.b = -1.0d;
            fVar2.f16374c = 0;
        }
        cVar.f16364c.set(ConnectionQuality.UNKNOWN);
        com.google.android.play.core.appupdate.b.f22621d = new com.google.gson.internal.c(11);
    }

    public static final void i(View view) {
        view.getClass();
        view.setOnClickListener(null);
        view.setClickable(false);
        view.setFocusable(false);
    }

    public static final void j(View view) {
        view.getClass();
        view.setOnClickListener(null);
        view.setClickable(false);
        view.setFocusable(false);
    }

    public static final void k(View view) {
        view.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            view.setScreenReaderFocusable(true);
        } else {
            view.setFocusable(true);
        }
    }

    public static final void l(UnavailableItemButton unavailableItemButton) {
        if (Build.VERSION.SDK_INT >= 28) {
            unavailableItemButton.setScreenReaderFocusable(true);
        } else {
            unavailableItemButton.setFocusable(true);
        }
    }

    public static final void m(TextView textView, TextStyleV2 textStyleV2) {
        textView.getClass();
        textStyleV2.getClass();
        double multiplier = textStyleV2.getMultiplier().getMultiplier();
        Resources.Theme theme = textView.getContext().getTheme();
        theme.getClass();
        textView.setTextAppearance(kotlin.jvm.internal.m.O(theme, textStyleV2.getFontStyleAttr()));
        Context context = textView.getContext();
        context.getClass();
        double dP = ((double) com.facebook.appevents.cloudbridge.c.p(context)) * multiplier;
        float fApplyDimension = TypedValue.applyDimension(1, (float) (((double) textStyleV2.getLineHeightMultiplier()) * dP), textView.getContext().getResources().getDisplayMetrics());
        textView.setTextSize(1, (float) dP);
        int iB = kotlin.math.c.b(fApplyDimension) - (textView.getPaint().getFontMetricsInt().descent - textView.getPaint().getFontMetricsInt().ascent);
        if (iB < 0) {
            iB = 0;
        }
        textView.setLineSpacing(iB, 1.0f);
        int iApplyDimension = textStyleV2.getFirstBaselineToTopHeightDelta() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : (int) TypedValue.applyDimension(1, textStyleV2.getFirstBaselineToTopHeightDelta(), textView.getContext().getResources().getDisplayMetrics());
        int iApplyDimension2 = textStyleV2.getLastBaselineToBottomHeightDelta() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (int) TypedValue.applyDimension(1, textStyleV2.getLastBaselineToBottomHeightDelta(), textView.getContext().getResources().getDisplayMetrics()) : 0;
        Object tag = textView.getTag(in.swiggy.android.dls.k.tag_original_padding_top);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : textView.getPaddingTop();
        Object tag2 = textView.getTag(in.swiggy.android.dls.k.tag_original_padding_bottom);
        Integer num2 = tag2 instanceof Integer ? (Integer) tag2 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : textView.getPaddingBottom();
        textView.setTag(in.swiggy.android.dls.k.tag_original_padding_top, Integer.valueOf(iIntValue));
        textView.setTag(in.swiggy.android.dls.k.tag_original_padding_bottom, Integer.valueOf(iIntValue2));
        if (iApplyDimension != 0 || iApplyDimension2 != 0) {
            textView.setPaddingRelative(textView.getPaddingStart(), iIntValue + iApplyDimension, textView.getPaddingEnd(), iIntValue2 + iApplyDimension2);
        }
        Resources resources = textView.getResources();
        resources.getClass();
        textView.setLetterSpacing(com.facebook.appevents.cloudbridge.c.v(textStyleV2, resources));
    }

    public static final void n(View view, boolean z) {
        view.getClass();
        view.setVisibility(z ? 0 : 8);
    }

    public static final androidx.viewbinding.a o(ViewGroup viewGroup, Function2 function2) {
        viewGroup.getClass();
        function2.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        layoutInflaterFrom.getClass();
        return (androidx.viewbinding.a) function2.invoke(layoutInflaterFrom, viewGroup);
    }

    public static final androidx.viewbinding.a p(ViewGroup viewGroup, Function2 function2) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        layoutInflaterFrom.getClass();
        return (androidx.viewbinding.a) function2.invoke(layoutInflaterFrom, viewGroup);
    }

    public static final void q(View view, boolean z) {
        view.getClass();
        if (z) {
            view.animate().alpha(1.0f).setDuration(300L).setListener(new in.swiggy.android.food.utils.c(view, 6)).getClass();
        } else {
            view.setVisibility(0);
        }
    }
}
