package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayDeque;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f73957a;

    public h(Context context) {
        context.getClass();
        this.f73957a = LazyKt.lazy(new in.swiggy.android.widget.dish.compose.kit.q(24));
    }

    public final void a(CustomViewPool$Key customViewPool$Key, Object obj) {
        Map map = (Map) this.f73957a.getF87262a();
        Object arrayDeque = map.get(customViewPool$Key);
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            map.put(customViewPool$Key, arrayDeque);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) arrayDeque;
        if (arrayDeque2.size() >= 8) {
            return;
        }
        arrayDeque2.addLast(obj);
    }

    public final void b(View view) {
        if (!(view instanceof DlsTextView)) {
            if (view instanceof r0) {
                View view2 = (r0) view;
                ViewParent parent = view2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view2);
                }
                c(view2);
                view2.setClipToOutline(false);
                view2.setPadding(0, 0, 0, 0);
                a(CustomViewPool$Key.SWATCH, view2);
                return;
            }
            return;
        }
        DlsTextView dlsTextView = (DlsTextView) view;
        ViewParent parent2 = dlsTextView.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(dlsTextView);
        }
        c(dlsTextView);
        dlsTextView.setText("");
        dlsTextView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        dlsTextView.setMaxWidth(Integer.MAX_VALUE);
        dlsTextView.setMinimumHeight(0);
        dlsTextView.setMinimumWidth(0);
        dlsTextView.setGravity(8388659);
        dlsTextView.setAlpha(1.0f);
        dlsTextView.setSelected(false);
        dlsTextView.setActivated(false);
        dlsTextView.setBackgroundTintList(null);
        dlsTextView.setClipToOutline(false);
        dlsTextView.setPadding(0, 0, 0, 0);
        a(CustomViewPool$Key.TEXT_VIEW, dlsTextView);
    }

    public final void c(View view) {
        Drawable background = view.getBackground();
        view.setBackground(null);
        if (background instanceof GradientDrawable) {
            a(CustomViewPool$Key.GRADIENT_DRAWABLE, background);
        } else if (background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a) {
            in.swiggy.dls.im.componentkit.items.switchstyle.a aVar = (in.swiggy.dls.im.componentkit.items.switchstyle.a) background;
            aVar.setCallback(null);
            aVar.c();
            a(CustomViewPool$Key.SWITCH_ATTRIBUTE_ARROW, background);
        }
    }
}
