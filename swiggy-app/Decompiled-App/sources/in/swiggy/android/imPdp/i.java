package in.swiggy.android.imPdp;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.apputils.v;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import in.swiggy.dls.im.componentkit.items.AttributesTag;
import java.util.WeakHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f52766a = new WeakHashMap();
    public static final OvershootInterpolator b = new OvershootInterpolator(1.4f);

    public static final void a(RecyclerView recyclerView) {
        if (recyclerView.getChildCount() == 0) {
            return;
        }
        Resources resources = recyclerView.getResources();
        float dimension = resources.getDimension(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        float dimension2 = resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            int iQ = RecyclerView.Q(childAt);
            if (iQ != -1) {
                childAt.setTranslationY(dimension);
                childAt.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                childAt.setTranslationX(iQ * (-1) * dimension2);
                childAt.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(400L).setStartDelay(((long) iQ) * 150).setInterpolator(b).start();
            }
        }
    }

    public static final void b(View view) {
        TextView textView = (TextView) view.findViewById(m.healthTagText);
        if (textView != null) {
            Object tag = textView.getTag(in.swiggy.android.widget_instamart_item.e.switch_health_tag_bau_text_color);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                textView.setTextColor(num.intValue());
            }
            textView.setTag(in.swiggy.android.widget_instamart_item.e.switch_health_tag_bau_text_color, null);
        }
    }

    public static final IMPdpChildLayout c(View view) {
        for (Object parent = view.getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
            if (parent instanceof IMPdpChildLayout) {
                return (IMPdpChildLayout) parent;
            }
        }
        return null;
    }

    public static final void d(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.getClass();
        Object tag = lottieAnimationView.getTag(v.wishlist_callback_key);
        androidx.databinding.m mVar = tag instanceof androidx.databinding.m ? (androidx.databinding.m) tag : null;
        Object tag2 = lottieAnimationView.getTag(v.wishlist_state_update_key);
        ObservableBoolean observableBoolean = tag2 instanceof ObservableBoolean ? (ObservableBoolean) tag2 : null;
        Object tag3 = lottieAnimationView.getTag(v.wishlist_helper_key);
        in.swiggy.dls.im.componentkit.utils.c cVar = tag3 instanceof in.swiggy.dls.im.componentkit.utils.c ? (in.swiggy.dls.im.componentkit.utils.c) tag3 : null;
        com.facebook.appevents.j.N(observableBoolean, mVar, new in.swiggy.android.dosplitbill.presentation.ui.c(8));
        if (cVar != null) {
            cVar.b();
        }
        lottieAnimationView.setTag(v.wishlist_callback_key, null);
        lottieAnimationView.setTag(v.wishlist_state_update_key, null);
        lottieAnimationView.setTag(v.wishlist_helper_key, null);
    }

    public static final void e(AttributesTag attributesTag, in.swiggy.dls.im.componentkit.items.a aVar) {
        attributesTag.getClass();
        if (aVar != null) {
            attributesTag.setDataModel(aVar);
        }
    }

    public static final void f(DlsTextView dlsTextView, String str) {
        Drawable drawableMutate;
        dlsTextView.getClass();
        if (str == null || StringsKt.T(str)) {
            dlsTextView.setText(str);
            return;
        }
        Drawable drawable = dlsTextView.getContext().getDrawable(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            dlsTextView.setText(str);
            return;
        }
        int dimensionPixelSize = dlsTextView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        drawableMutate.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawableMutate.setTint(dlsTextView.getCurrentTextColor());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((char) 160);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        spannableStringBuilder.setSpan(new in.swiggy.android.commonsui.ui.view.f(drawableMutate, 1), length, length + 1, 33);
        dlsTextView.setText(spannableStringBuilder);
    }

    public static final void g(Integer num, TextView textView, View view, float f2) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (textView != null) {
                Context context = view.getContext();
                context.getClass();
                textView.setTextColor(in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(f2, iIntValue, in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE)));
            }
        }
    }

    public static final void h(View view, boolean z) {
        view.getClass();
        view.setVisibility(z ? 0 : 8);
        if (z) {
            Context context = view.getContext();
            context.getClass();
            Activity activityC = androidx.work.impl.utils.a.c(context);
            AppCompatActivity appCompatActivity = activityC instanceof AppCompatActivity ? (AppCompatActivity) activityC : null;
            if (appCompatActivity == null) {
                return;
            }
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new PdpBindingAdapterKt$setMaxHeight$2(view, null), 3);
        }
    }
}
