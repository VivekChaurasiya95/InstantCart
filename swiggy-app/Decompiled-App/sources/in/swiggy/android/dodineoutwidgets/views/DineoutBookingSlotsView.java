package in.swiggy.android.dodineoutwidgets.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.work.impl.model.p;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dodineoutwidgets.databinding.a0;
import in.swiggy.android.dodineoutwidgets.databinding.x;
import in.swiggy.android.dodineoutwidgets.e;
import in.swiggy.android.dodineoutwidgets.models.bookingslots.d;
import in.swiggy.android.dodineoutwidgets.models.bookingslots.f;
import in.swiggy.android.dodineoutwidgets.models.bookingslots.g;
import in.swiggy.android.dodineoutwidgets.models.bookingslots.i;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.c;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class DineoutBookingSlotsView extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f47018e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutInflater f47019a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f47020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f47021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutBookingSlotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f47019a = layoutInflaterFrom;
        int i2 = a0.B;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        a0 a0Var = (a0) z.s(layoutInflaterFrom, e.view_dineout_booking_slots, this, true, null);
        a0Var.getClass();
        this.b = a0Var;
    }

    public static void l(View view, Padding padding) {
        if (padding == null) {
            return;
        }
        view.setPadding(c.b(androidx.compose.ui.contentcapture.b.c(padding.getLeft(), view.getContext())), c.b(androidx.compose.ui.contentcapture.b.c(padding.getTop(), view.getContext())), c.b(androidx.compose.ui.contentcapture.b.c(padding.getRight(), view.getContext())), c.b(androidx.compose.ui.contentcapture.b.c(padding.getBottom(), view.getContext())));
    }

    public final void m(View view, in.swiggy.android.dodineoutwidgets.models.bookingslots.a aVar, boolean z, String str, Padding padding, CornerRadius cornerRadius) {
        if (aVar == null && str == null && padding == null && cornerRadius == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (str == null) {
            str = aVar != null ? aVar.f46625c : null;
        }
        gradientDrawable.setColor(s(str));
        if (cornerRadius == null) {
            cornerRadius = aVar != null ? aVar.f46627e : null;
        }
        if (cornerRadius != null) {
            float fC = androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopLeft(), view.getContext());
            float fC2 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopRight(), view.getContext());
            float fC3 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomRight(), view.getContext());
            float fC4 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomLeft(), view.getContext());
            gradientDrawable.setCornerRadii(new float[]{fC, fC, fC2, fC2, fC3, fC3, fC4, fC4});
        }
        view.setBackground(gradientDrawable);
        if (z || padding != null) {
            if (padding == null) {
                padding = aVar != null ? aVar.f46626d : null;
            }
            l(view, padding);
        }
    }

    public final void n(DlsTextView dlsTextView, in.swiggy.android.dodineoutwidgets.models.bookingslots.b bVar) {
        DoTextInfoV2 doTextInfoV2C = g0.c(bVar.f46629a);
        TextStyleV2 textStyleV2 = doTextInfoV2C.f79602c;
        if (textStyleV2 == null) {
            textStyleV2 = TextStyleV2.BODY1_NEUTRAL_REGULAR;
        }
        dlsTextView.setTextStyleV2(textStyleV2);
        androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2C);
        dlsTextView.setPaintFlags(bVar.b ? dlsTextView.getPaintFlags() | 16 : dlsTextView.getPaintFlags() & (-17));
        String str = bVar.f46630c;
        dlsTextView.setBackground(str != null ? new ColorDrawable(s(str)) : null);
    }

    public final LinearLayout.LayoutParams o(in.swiggy.android.dodineoutwidgets.models.bookingslots.a aVar, boolean z) {
        Float f2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((aVar == null || (f2 = aVar.f46624a) == null) ? -2 : c.b(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext())), -2);
        Integer numValueOf = Integer.valueOf(q(aVar));
        if (!z) {
            numValueOf = null;
        }
        layoutParams.setMarginEnd(numValueOf != null ? numValueOf.intValue() : 0);
        return layoutParams;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        Integer num = this.f47021d;
        boolean z = false;
        if (num != null) {
            int iIntValue = num.intValue();
            a0 a0Var = this.b;
            LinearLayout linearLayout = a0Var.z;
            LinearLayout linearLayout2 = a0Var.z;
            int childCount = linearLayout.getChildCount();
            int measuredWidth = (linearLayout2.getMeasuredWidth() - linearLayout2.getPaddingLeft()) - linearLayout2.getPaddingRight();
            if (childCount != 0 && measuredWidth > 0) {
                i iVar = this.f47020c;
                int iQ = q(iVar != null ? iVar.f46651c : null);
                if (measuredWidth <= 0 || childCount <= 0) {
                    i4 = 0;
                } else {
                    if (iIntValue < 1) {
                        iIntValue = 1;
                    }
                    int iMin = Math.min(childCount, iIntValue);
                    i4 = (measuredWidth - ((iMin - 1) * (iQ < 0 ? 0 : iQ))) / iMin;
                    if (i4 < 1) {
                        i4 = 1;
                    }
                }
                boolean z2 = false;
                for (int i5 = 0; i5 < childCount; i5++) {
                    ViewGroup.LayoutParams layoutParams = linearLayout2.getChildAt(i5).getLayoutParams();
                    LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        Integer numValueOf = Integer.valueOf(iQ);
                        if (i5 >= childCount - 1) {
                            numValueOf = null;
                        }
                        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                        if (layoutParams2.width != i4 || layoutParams2.getMarginEnd() != iIntValue2) {
                            layoutParams2.width = i4;
                            layoutParams2.setMarginEnd(iIntValue2);
                            z2 = true;
                        }
                    }
                }
                z = z2;
            }
        }
        if (z) {
            super.onMeasure(i2, i3);
        }
    }

    public final View p(in.swiggy.android.dodineoutwidgets.models.bookingslots.b bVar, in.swiggy.android.dodineoutwidgets.models.bookingslots.b bVar2, Function0 function0, in.swiggy.android.dodineoutwidgets.models.bookingslots.a aVar) {
        Float f2;
        LinearLayout linearLayout = this.b.z;
        int i2 = x.A;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        x xVar = (x) z.s(this.f47019a, e.item_dineout_booking_slot, linearLayout, false, null);
        xVar.getClass();
        View view = xVar.f10142e;
        view.getClass();
        view.setMinimumHeight((aVar == null || (f2 = aVar.b) == null) ? 0 : c.b(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), view.getContext())));
        LinearLayout linearLayout2 = xVar.w;
        linearLayout2.getClass();
        linearLayout2.setVisibility(0);
        AppCompatImageView appCompatImageView = xVar.x;
        appCompatImageView.getClass();
        appCompatImageView.setVisibility(8);
        DlsTextView dlsTextView = xVar.z;
        dlsTextView.getClass();
        dlsTextView.setVisibility(bVar != null ? 0 : 8);
        if (bVar != null) {
            n(dlsTextView, bVar);
        }
        DlsTextView dlsTextView2 = xVar.y;
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(bVar2 != null ? 0 : 8);
        if (bVar2 != null) {
            n(dlsTextView2, bVar2);
        }
        m(view, aVar, true, null, null, null);
        String str = bVar != null ? bVar.f46631d : null;
        if (str == null) {
            str = "";
        }
        String str2 = bVar2 != null ? bVar2.f46631d : null;
        List listJ = kotlin.collections.a0.j(str, str2 != null ? str2 : "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        view.setContentDescription(CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
        view.setClickable(function0 != null);
        view.setFocusable(function0 != null);
        view.setOnClickListener(function0 != null ? new in.swiggy.android.commonsui.view.errorview.a(6, function0) : null);
        return view;
    }

    public final int q(in.swiggy.android.dodineoutwidgets.models.bookingslots.a aVar) {
        return aVar != null ? c.b(androidx.compose.ui.contentcapture.b.c(aVar.f46628f, getContext())) : getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp);
    }

    public final void r(i iVar) {
        Integer numValueOf;
        in.swiggy.android.dodineoutwidgets.models.bookingslots.h hVar = iVar.b;
        in.swiggy.android.dodineoutwidgets.models.bookingslots.a aVar = iVar.f46651c;
        Integer num = this.f47021d;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            if (hVar instanceof f) {
                int size = ((f) hVar).f46648a.size();
                if (size <= iIntValue) {
                    iIntValue = size;
                }
                numValueOf = Integer.valueOf(iIntValue);
            } else {
                if (!(hVar instanceof g)) {
                    p.j();
                    return;
                }
                numValueOf = 1;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue2 = numValueOf.intValue();
            a0 a0Var = this.b;
            LinearLayout linearLayout = a0Var.z;
            FrameLayout frameLayout = a0Var.w;
            LinearLayout linearLayout2 = a0Var.z;
            linearLayout.removeAllViews();
            linearLayout2.setPaddingRelative(0, 0, 0, 0);
            in.swiggy.android.dodineoutwidgets.models.bookingslots.h hVar2 = iVar.b;
            if (hVar2 instanceof f) {
                List listW0 = CollectionsKt.w0(((f) hVar2).f46648a, iIntValue2);
                int i2 = 0;
                for (Object obj : listW0) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodineoutwidgets.models.bookingslots.c cVar = (in.swiggy.android.dodineoutwidgets.models.bookingslots.c) obj;
                    linearLayout2.addView(p(cVar.b, cVar.f46633c, cVar.f46634d, aVar), o(aVar, i2 < kotlin.collections.a0.i(listW0)));
                    i2 = i3;
                }
            } else if (!(hVar2 instanceof g)) {
                p.j();
                return;
            } else {
                g gVar = (g) hVar2;
                linearLayout2.addView(p(gVar.f46649a, gVar.b, null, aVar), o(aVar, false));
            }
            d dVar = iVar.f46652d;
            in.swiggy.android.dodineoutwidgets.models.bookingslots.a aVar2 = iVar.f46651c;
            frameLayout.removeAllViews();
            frameLayout.setVisibility(dVar != null ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(dVar == null ? 0 : q(aVar2));
                frameLayout.setLayoutParams(marginLayoutParams);
            }
            if (dVar != null) {
                Float f2 = dVar.f46637c;
                int i4 = x.A;
                DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                x xVar = (x) z.s(this.f47019a, e.item_dineout_booking_slot, frameLayout, false, null);
                xVar.getClass();
                View view = xVar.f10142e;
                view.getClass();
                LinearLayout linearLayout3 = xVar.w;
                linearLayout3.getClass();
                linearLayout3.setVisibility(8);
                String str = dVar.f46641g;
                boolean z = dVar.f46636a;
                Function0 function0 = dVar.f46644j;
                if (StringsKt.T(str)) {
                    str = null;
                }
                m(view, aVar2, false, str, dVar.f46642h, dVar.f46643i);
                Float f3 = f2 == null ? aVar2 != null ? aVar2.b : null : f2;
                float fFloatValue = f3 != null ? f3.floatValue() / 2.0f : 20.0f;
                AppCompatImageView appCompatImageView = xVar.x;
                appCompatImageView.getClass();
                appCompatImageView.setVisibility(z ? 0 : 8);
                if (z) {
                    Float f4 = dVar.f46638d;
                    int iB = c.b(androidx.compose.ui.contentcapture.b.c(f4 != null ? f4.floatValue() : fFloatValue, appCompatImageView.getContext()));
                    Float f5 = dVar.f46639e;
                    if (f5 != null) {
                        fFloatValue = f5.floatValue();
                    }
                    int iB2 = c.b(androidx.compose.ui.contentcapture.b.c(fFloatValue, appCompatImageView.getContext()));
                    ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                    layoutParams2.width = iB;
                    layoutParams2.height = iB2;
                    appCompatImageView.setLayoutParams(layoutParams2);
                }
                String str2 = dVar.f46640f;
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(s(str2)));
                }
                appCompatImageView.setImportantForAccessibility(2);
                view.setContentDescription(view.getContext().getString(in.swiggy.android.dodineoutwidgets.f.dineout_booking_slots_view_more));
                view.setClickable(function0 != null);
                view.setFocusable(function0 != null);
                view.setOnClickListener(function0 != null ? new in.swiggy.android.commonsui.view.errorview.a(5, function0) : null);
                Float f6 = aVar2 != null ? aVar2.b : null;
                Float f7 = dVar.b;
                if (f7 == null) {
                    f7 = f6;
                }
                Integer numValueOf2 = f7 != null ? Integer.valueOf(c.b(androidx.compose.ui.contentcapture.b.c(f7.floatValue(), getContext()))) : null;
                if (f2 == null) {
                    f2 = f6;
                }
                Integer numValueOf3 = f2 != null ? Integer.valueOf(c.b(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext()))) : null;
                frameLayout.addView(view, new FrameLayout.LayoutParams(numValueOf2 != null ? numValueOf2.intValue() : -2, numValueOf3 != null ? numValueOf3.intValue() : -2));
            }
            requestLayout();
        }
    }

    public final int s(String str) {
        if (str == null || StringsKt.T(str)) {
            return 0;
        }
        if (in.swiggy.android.dlsutils.e.h(str)) {
            try {
                return Color.parseColor(str);
            } catch (Exception unused) {
                return 0;
            }
        }
        Context context = getContext();
        context.getClass();
        return in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary"));
    }

    public final void setBookingSlots(i iVar) {
        this.f47020c = iVar;
        setVisibility(iVar != null ? 0 : 8);
        a0 a0Var = this.b;
        if (iVar == null) {
            ConstraintLayout constraintLayout = a0Var.x;
            FrameLayout frameLayout = a0Var.w;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            a0Var.z.removeAllViews();
            frameLayout.removeAllViews();
            frameLayout.getClass();
            frameLayout.setVisibility(8);
            return;
        }
        in.swiggy.android.dodineoutwidgets.models.bookingslots.e eVar = iVar.f46650a;
        ConstraintLayout constraintLayout2 = a0Var.x;
        constraintLayout2.getClass();
        constraintLayout2.setVisibility(eVar != null ? 0 : 8);
        if (eVar != null) {
            DlsTextView dlsTextView = a0Var.A;
            dlsTextView.getClass();
            n(dlsTextView, eVar.f46646a);
            View view = a0Var.y;
            view.getClass();
            view.setVisibility(eVar.b ? 0 : 8);
            constraintLayout2.setPadding(0, 0, 0, 0);
            l(constraintLayout2, eVar.f46647c);
        }
        r(iVar);
    }

    public final void setMaxVisibleSlots(int i2) {
        if (i2 < 1) {
            i2 = 1;
        }
        Integer num = this.f47021d;
        if (num != null && num.intValue() == i2) {
            return;
        }
        this.f47021d = Integer.valueOf(i2);
        i iVar = this.f47020c;
        if (iVar != null) {
            r(iVar);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DineoutBookingSlotsView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DineoutBookingSlotsView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
