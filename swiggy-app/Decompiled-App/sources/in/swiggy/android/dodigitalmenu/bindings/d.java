package in.swiggy.android.dodigitalmenu.bindings;

import android.view.View;
import androidx.core.view.m0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.internal.m;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f45837a = new WeakHashMap();

    public static final void a(View view, float f2) {
        Object tag = view.getTag(in.swiggy.dls.dodigitalmenu.c.tag_initial_padding_top);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object tag2 = view.getTag(in.swiggy.dls.dodigitalmenu.c.tag_status_bar_height);
        Integer num2 = tag2 instanceof Integer ? (Integer) tag2 : null;
        int iMax = iIntValue + ((int) ((Math.max(iIntValue, num2 != null ? num2.intValue() : 0) - iIntValue) * f2));
        if (view.getPaddingTop() != iMax) {
            view.setPadding(view.getPaddingLeft(), iMax, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public static final void b(View view, float f2) {
        view.getClass();
        Object tag = view.getTag(in.swiggy.dls.dodigitalmenu.c.tag_listener_set);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(tag, bool)) {
            view.setTag(in.swiggy.dls.dodigitalmenu.c.tag_initial_padding_top, Integer.valueOf(view.getPaddingTop()));
            in.swiggy.android.docamerapaybill.fragments.a aVar = new in.swiggy.android.docamerapaybill.fragments.a(2);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(view, aVar);
            view.setTag(in.swiggy.dls.dodigitalmenu.c.tag_listener_set, bool);
            if (view.isAttachedToWindow()) {
                m0.c(view);
            } else {
                view.addOnAttachStateChangeListener(new m(6));
            }
        }
        view.setTag(in.swiggy.dls.dodigitalmenu.c.tag_apply_top_inset, Float.valueOf(f2));
        Object tag2 = view.getTag(in.swiggy.dls.dodigitalmenu.c.tag_status_bar_height);
        if ((tag2 instanceof Integer ? (Integer) tag2 : null) != null) {
            a(view, f2);
        }
    }

    public static final void c(ShimmerFrameLayout shimmerFrameLayout, Boolean bool) {
        if (shimmerFrameLayout != null) {
            if (bool.equals(Boolean.TRUE)) {
                shimmerFrameLayout.setVisibility(0);
                shimmerFrameLayout.startShimmer();
            } else {
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(8);
            }
        }
    }
}
