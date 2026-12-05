package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.k1;
import java.util.ArrayDeque;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class s0 {
    public static final boolean a(View view, float f2, h hVar) {
        in.swiggy.dls.im.componentkit.items.switchstyle.a aVar;
        Drawable background = view.getBackground();
        in.swiggy.dls.im.componentkit.items.switchstyle.a aVar2 = background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a ? (in.swiggy.dls.im.componentkit.items.switchstyle.a) background : null;
        if (view.getBackgroundTintList() != null) {
            view.setBackgroundTintList(null);
        }
        if (aVar2 == null) {
            if (hVar != null) {
                hVar.c(view);
            }
            int color = view.getContext().getColor(in.swiggy.android.widget_instamart_item.b.im_ck_switch_attribute_bau_stroke);
            float dimension = view.getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_attribute_border_width);
            if (hVar != null) {
                float f3 = view.getResources().getDisplayMetrics().density;
                CustomViewPool$Key customViewPool$Key = CustomViewPool$Key.SWITCH_ATTRIBUTE_ARROW;
                Map map = (Map) hVar.f73957a.getF87262a();
                Object arrayDeque = map.get(customViewPool$Key);
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    map.put(customViewPool$Key, arrayDeque);
                }
                Object objPollFirst = ((ArrayDeque) arrayDeque).pollFirst();
                aVar = objPollFirst instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a ? (in.swiggy.dls.im.componentkit.items.switchstyle.a) objPollFirst : null;
                if (aVar == null) {
                    aVar = new in.swiggy.dls.im.componentkit.items.switchstyle.a(f3, dimension, color);
                }
                aVar.c();
                Paint paint = aVar.f84028f;
                Rect rect = aVar.f84031i;
                boolean z = (aVar.f84024a == f3 && aVar.b == color && aVar.f84025c == dimension) ? false : true;
                aVar.f84024a = f3;
                aVar.b = color;
                aVar.f84025c = dimension;
                paint.setColor(color);
                paint.setStrokeWidth(dimension);
                Paint paint2 = aVar.f84026d;
                if (paint2.getColor() != -1643010) {
                    paint2.setColor(-1643010);
                    aVar.invalidateSelf();
                }
                if (!aVar.getBounds().isEmpty() && (z || !Intrinsics.e(rect, aVar.getBounds()))) {
                    rect.setEmpty();
                    Rect bounds = aVar.getBounds();
                    bounds.getClass();
                    aVar.b(bounds);
                    rect.set(aVar.getBounds());
                    aVar.invalidateSelf();
                }
            } else {
                aVar = new in.swiggy.dls.im.componentkit.items.switchstyle.a(view.getResources().getDisplayMetrics().density, dimension, color);
            }
            view.setBackground(aVar);
        } else {
            aVar = aVar2;
        }
        Paint paint3 = aVar.f84026d;
        if (paint3.getColor() != -1643010) {
            paint3.setColor(-1643010);
            aVar.invalidateSelf();
        }
        aVar.d(f2);
        int iJ = j(view, 4.0f);
        int iJ2 = j(view, 8.0f);
        if (view.getPaddingLeft() != iJ || view.getPaddingTop() != 0 || view.getPaddingRight() != iJ2 || view.getPaddingBottom() != 0) {
            view.setPadding(iJ, 0, iJ2, 0);
        }
        int iJ3 = j(view, 19.0f);
        if (view.getMinimumHeight() != iJ3) {
            view.setMinimumHeight(iJ3);
        }
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            if (linearLayout.getGravity() != 16) {
                linearLayout.setGravity(16);
            }
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getGravity() != 16) {
                textView.setGravity(16);
            }
        }
        return aVar2 == null;
    }

    public static final void b(View view, boolean z, float f2, TextView textView) {
        if (z) {
            Drawable background = view.getBackground();
            in.swiggy.dls.im.componentkit.items.switchstyle.a aVar = background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a ? (in.swiggy.dls.im.componentkit.items.switchstyle.a) background : null;
            if (aVar == null) {
                return;
            }
            aVar.d(f2);
            e(textView, f2);
        }
    }

    public static final void c(SwiggyFlowView swiggyFlowView, boolean z, float f2) {
        if (z) {
            int childCount = swiggyFlowView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = swiggyFlowView.getChildAt(i2);
                TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
                if (textView != null) {
                    b(textView, z, f2, textView);
                }
            }
        }
    }

    public static final void d(SwiggyFlowView swiggyFlowView, boolean z, float f2) {
        if (z) {
            if (swiggyFlowView.getBackground() != null) {
                swiggyFlowView.setBackground(null);
            }
            if (swiggyFlowView.getBackgroundTintList() != null) {
                swiggyFlowView.setBackgroundTintList(null);
            }
            if (swiggyFlowView.getPaddingLeft() != 0 || swiggyFlowView.getPaddingTop() != 0 || swiggyFlowView.getPaddingRight() != 0 || swiggyFlowView.getPaddingBottom() != 0) {
                swiggyFlowView.setPadding(0, 0, 0, 0);
            }
            if (swiggyFlowView.getMinimumHeight() != 0) {
                swiggyFlowView.setMinimumHeight(0);
            }
            int childCount = swiggyFlowView.getChildCount();
            boolean z2 = false;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = swiggyFlowView.getChildAt(i2);
                if (childAt instanceof TextView) {
                    z2 = a(childAt, f2, swiggyFlowView.d()) || z2;
                    TextView textView = (TextView) childAt;
                    if (textView.getBackground() instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a) {
                        e(textView, f2);
                    }
                }
            }
            if (z2) {
                swiggyFlowView.requestLayout();
            }
            if (z2) {
                swiggyFlowView.invalidate();
            }
        }
    }

    public static final void e(TextView textView, float f2) {
        int color;
        Object tag = textView.getTag(in.swiggy.android.widget_instamart_item.e.switch_ftue_bau_text_color);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            color = num.intValue();
        } else {
            color = textView.getContext().getColor(in.swiggy.android.widget_instamart_item.b.im_ck_switch_attribute_bau_text);
            textView.setTag(in.swiggy.android.widget_instamart_item.e.switch_ftue_bau_text_color, Integer.valueOf(color));
        }
        int iY = in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(f2, color, m(textView));
        if (textView.getCurrentTextColor() != iY) {
            textView.setTextColor(iY);
        }
    }

    public static final void f(DlsTextView dlsTextView, boolean z, in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
        int iIntValue;
        if (z) {
            Drawable background = dlsTextView.getBackground();
            in.swiggy.dls.im.componentkit.items.switchstyle.c cVar = background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c ? (in.swiggy.dls.im.componentkit.items.switchstyle.c) background : null;
            if (cVar == null) {
                return;
            }
            Object tag = dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = a1Var != null ? a1Var.b : null;
                iIntValue = num2 != null ? num2.intValue() : dlsTextView.getCurrentTextColor();
            }
            dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color, Integer.valueOf(iIntValue));
            cVar.a(f2);
            int iY = in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(f2, iIntValue, m(dlsTextView));
            if (dlsTextView.getCurrentTextColor() != iY) {
                dlsTextView.setTextColor(iY);
            }
        }
    }

    public static final void g(DlsTextView dlsTextView, boolean z, in.swiggy.dls.im.componentkit.items.a1 a1Var, int i2) {
        Integer num;
        if (!z) {
            if (dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding) instanceof int[]) {
                Drawable background = dlsTextView.getBackground();
                in.swiggy.dls.im.componentkit.items.switchstyle.c cVar = background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c ? (in.swiggy.dls.im.componentkit.items.switchstyle.c) background : null;
                if (cVar != null) {
                    cVar.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                Object tag = dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_background);
                dlsTextView.setBackground(tag instanceof Drawable ? (Drawable) tag : null);
                dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_background, null);
                Object tag2 = dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding);
                int[] iArr = tag2 instanceof int[] ? (int[]) tag2 : null;
                if (iArr != null && iArr.length >= 4) {
                    dlsTextView.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
                    dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding, null);
                }
                Object tag3 = dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_gravity);
                Integer num2 = tag3 instanceof Integer ? (Integer) tag3 : null;
                if (num2 != null) {
                    dlsTextView.setGravity(num2.intValue());
                    dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_gravity, null);
                }
                dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color, null);
                h(dlsTextView, null, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                return;
            }
            return;
        }
        if (!(dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding) instanceof int[])) {
            dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_background, dlsTextView.getBackground());
        }
        if (dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding) == null) {
            dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding, new int[]{dlsTextView.getPaddingLeft(), dlsTextView.getPaddingTop(), dlsTextView.getPaddingRight(), dlsTextView.getPaddingBottom()});
        }
        int currentTextColor = (a1Var == null || (num = a1Var.b) == null) ? dlsTextView.getCurrentTextColor() : num.intValue();
        Drawable background2 = dlsTextView.getBackground();
        in.swiggy.dls.im.componentkit.items.switchstyle.c cVar2 = background2 instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c ? (in.swiggy.dls.im.componentkit.items.switchstyle.c) background2 : null;
        if (cVar2 == null) {
            cVar2 = new in.swiggy.dls.im.componentkit.items.switchstyle.c(dlsTextView.getResources().getDisplayMetrics().density);
            dlsTextView.setBackground(cVar2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (cVar2.f84049j != i2) {
            cVar2.f84049j = i2;
            cVar2.f84045f.setEmpty();
            Rect bounds = cVar2.getBounds();
            bounds.getClass();
            cVar2.onBoundsChange(bounds);
            cVar2.invalidateSelf();
        }
        dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color, Integer.valueOf(currentTextColor));
        cVar2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iY = in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, currentTextColor, m(dlsTextView));
        if (dlsTextView.getCurrentTextColor() != iY) {
            dlsTextView.setTextColor(iY);
        }
        int iJ = j(dlsTextView, 4.0f);
        int iJ2 = j(dlsTextView, 6.0f);
        if (dlsTextView.getPaddingStart() != iJ || dlsTextView.getPaddingTop() != 0 || dlsTextView.getPaddingEnd() != iJ2 || dlsTextView.getPaddingBottom() != 0) {
            dlsTextView.setPaddingRelative(iJ, 0, iJ2, 0);
        }
        if (dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_gravity) == null) {
            dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_gravity, Integer.valueOf(dlsTextView.getGravity()));
        }
        int gravity = (dlsTextView.getGravity() & (-113)) | 16;
        if (dlsTextView.getGravity() != gravity) {
            dlsTextView.setGravity(gravity);
        }
    }

    public static final void h(DlsTextView dlsTextView, in.swiggy.dls.im.componentkit.items.a1 a1Var, TextColor textColor) {
        int iP0;
        Integer num;
        textColor.getClass();
        if (a1Var == null || (num = a1Var.b) == null) {
            Context context = dlsTextView.getContext();
            context.getClass();
            iP0 = in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, textColor);
        } else {
            iP0 = num.intValue();
        }
        if (dlsTextView.getBackground() instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c) {
            dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color, Integer.valueOf(iP0));
            Drawable background = dlsTextView.getBackground();
            in.swiggy.dls.im.componentkit.items.switchstyle.c cVar = background instanceof in.swiggy.dls.im.componentkit.items.switchstyle.c ? (in.swiggy.dls.im.componentkit.items.switchstyle.c) background : null;
            iP0 = in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(cVar != null ? cVar.f84047h : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iP0, m(dlsTextView));
        } else {
            dlsTextView.setTag(in.swiggy.android.widget_instamart_item.e.switch_price_bau_text_color, null);
        }
        if (dlsTextView.getCurrentTextColor() != iP0) {
            dlsTextView.setTextColor(iP0);
        }
    }

    public static final void i(in.swiggy.android.blpathways.databinding.h hVar, k1 k1Var) {
        int color;
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        Drawable drawableMutate;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        if (k1Var != null) {
            CharSequence charSequence = k1Var.f83877a;
            if (!StringsKt.T(charSequence)) {
                DlsTextView dlsTextView2 = (DlsTextView) hVar.f30564c;
                dlsTextView.setVisibility(0);
                dlsTextView2.setTextColor(k1Var.b);
                int currentTextColor = dlsTextView2.getCurrentTextColor();
                Context context = dlsTextView.getContext();
                context.getClass();
                Drawable drawable = context.getDrawable(in.swiggy.dls.componentkit.f.dls_chevron_right_secondary);
                if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                    drawableMutate.setBounds(0, 0, context.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp), context.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp));
                    drawableMutate.setTint(currentTextColor);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                    spannableStringBuilder.append((char) 160);
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((char) 65532);
                    spannableStringBuilder.setSpan(new in.swiggy.android.commonsui.ui.view.f(drawableMutate, 1), length, length + 1, 33);
                    charSequence = spannableStringBuilder;
                }
                dlsTextView2.setText(charSequence);
                String str = k1Var.f83879d;
                if (str != null) {
                    try {
                        color = Color.parseColor(str);
                    } catch (Exception unused) {
                        color = 0;
                    }
                } else {
                    color = 0;
                }
                GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
                CornerRadius cornerRadius = k1Var.f83880e;
                Context context2 = dlsTextView.getContext();
                context2.getClass();
                float fFloatValue = 3.0f;
                float fJ = in.swiggy.android.menupage.fragment.g.j((cornerRadius == null || (f5 = cornerRadius.f79598a) == null) ? 3.0f : f5.floatValue(), context2);
                float fJ2 = in.swiggy.android.menupage.fragment.g.j((cornerRadius == null || (f4 = cornerRadius.b) == null) ? 3.0f : f4.floatValue(), context2);
                float fJ3 = in.swiggy.android.menupage.fragment.g.j((cornerRadius == null || (f3 = cornerRadius.f79600d) == null) ? 3.0f : f3.floatValue(), context2);
                if (cornerRadius != null && (f2 = cornerRadius.f79599c) != null) {
                    fFloatValue = f2.floatValue();
                }
                float fJ4 = in.swiggy.android.menupage.fragment.g.j(fFloatValue, context2);
                gradientDrawableD.setCornerRadii(new float[]{fJ, fJ, fJ2, fJ2, fJ3, fJ3, fJ4, fJ4});
                gradientDrawableD.setColor(color);
                dlsTextView.setBackground(gradientDrawableD);
                dlsTextView.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(k1Var, 16));
                return;
            }
        }
        dlsTextView.setVisibility(8);
    }

    public static final int j(View view, float f2) {
        return kotlin.math.c.b(view.getResources().getDisplayMetrics().density * f2);
    }

    public static final int[] k(p pVar) {
        pVar.getClass();
        String str = pVar.f73989c;
        String str2 = pVar.b;
        boolean zT = StringsKt.T(str);
        String str3 = pVar.f73988a;
        return zT ? new int[]{in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str3, 0), in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str2, 0)} : new int[]{in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str3, 0), in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str2, 0), in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str, 0)};
    }

    public static final boolean l(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        n0Var.getClass();
        boolean z = n0Var.m0;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        if (z && a0Var == null) {
            if ((wVar != null ? wVar.f84182a.intValue() : 0) <= 0) {
                return true;
            }
        }
        return false;
    }

    public static final int m(TextView textView) {
        Object tag = textView.getTag(in.swiggy.android.widget_instamart_item.e.switch_ftue_text_color);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            return num.intValue();
        }
        textView.setTag(in.swiggy.android.widget_instamart_item.e.switch_ftue_text_color, -335544321);
        return -335544321;
    }

    public static final void n(DlsTextView dlsTextView) {
        if (dlsTextView.getTag(in.swiggy.android.widget_instamart_item.e.switch_price_original_padding) instanceof int[]) {
            g(dlsTextView, false, null, 0);
            if (dlsTextView.getPaddingLeft() == 0 && dlsTextView.getPaddingTop() == 0 && dlsTextView.getPaddingRight() == 0 && dlsTextView.getPaddingBottom() == 0) {
                return;
            }
            dlsTextView.setPadding(0, 0, 0, 0);
        }
    }

    public static final void o(DlsTextView dlsTextView, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (dlsTextView.getWidth() == 0) {
            dlsTextView.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(4, dlsTextView, str, str2));
        }
        dlsTextView.post(new com.moengage.pushbase.activities.d(29, dlsTextView, str, str2));
    }

    public static final void p(DlsTextView dlsTextView, String str, String str2) {
        CharSequence text = dlsTextView.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            dlsTextView.getPaint().setShader(null);
            dlsTextView.invalidate();
            return;
        }
        float fMeasureText = dlsTextView.getPaint().measureText(string);
        Float fValueOf = fMeasureText > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(fMeasureText) : null;
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : dlsTextView.getWidth();
        if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        dlsTextView.setAlpha(1.0f);
        dlsTextView.setTextColor(dlsTextView.getCurrentTextColor() | (-16777216));
        LinearGradient linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{Color.parseColor(str), Color.parseColor(str2)}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, Shader.TileMode.CLAMP);
        dlsTextView.getPaint().setAlpha(255);
        dlsTextView.getPaint().setShader(linearGradient);
        dlsTextView.invalidate();
    }
}
