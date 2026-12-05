package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.ui.graphics.i0;
import androidx.databinding.h;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.referral.databinding.j;
import in.swiggy.android.referral.f;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferralTopBarView extends LinearLayout {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f62714a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralTopBarView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f62714a = (j) h.d(LayoutInflater.from(context), f.layout_referral_top_bar_content, this, true, null);
    }

    public final void setDataModel(final in.swiggy.android.referral.xml.models.f fVar) {
        if (fVar == null) {
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        int i2 = fVar.f62696e + ((int) (20.0f * f2));
        boolean z = fVar.f62698g;
        int i3 = z ? (int) (24.0f * f2) : i2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium);
        j jVar = this.f62714a;
        LinearLayout linearLayout = jVar.A;
        DlsIcon dlsIcon = jVar.x;
        DlsIcon dlsIcon2 = jVar.w;
        DlsTextView dlsTextView = jVar.z;
        View view = jVar.y;
        linearLayout.setPaddingRelative(dimensionPixelSize, i2, dimensionPixelSize, i3);
        dlsTextView.setText(fVar.f62693a.f38284a);
        final int i4 = 0;
        dlsIcon2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.referral.xml.views.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i4;
                in.swiggy.android.referral.xml.models.f fVar2 = fVar;
                switch (i5) {
                    case 0:
                        int i6 = ReferralTopBarView.b;
                        fVar2.b.invoke();
                        break;
                    default:
                        int i7 = ReferralTopBarView.b;
                        fVar2.f62694c.invoke();
                        break;
                }
            }
        });
        final int i5 = 1;
        dlsIcon.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.referral.xml.views.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i5;
                in.swiggy.android.referral.xml.models.f fVar2 = fVar;
                switch (i6) {
                    case 0:
                        int i7 = ReferralTopBarView.b;
                        fVar2.b.invoke();
                        break;
                    default:
                        int i8 = ReferralTopBarView.b;
                        fVar2.f62694c.invoke();
                        break;
                }
            }
        });
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        IconColor iconColor = IconColor.TEXT_COLOR_HIGH_EMPHASIS;
        dlsIcon2.setIconTint(iconColor);
        dlsIcon.setIconTint(iconColor);
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(in.swiggy.android.dls.f.containerBorderTertiary, typedValue, true)) {
            view.setBackgroundColor(typedValue.data);
        }
        if (z) {
            setElevation(getResources().getDimension(in.swiggy.android.dls.h.spacing_medium));
            view.setVisibility(0);
            n0 n0Var = fVar.f62697f;
            if (n0Var != null) {
                linearLayout.setBackgroundColor(i0.o(n0Var.f38255c));
            }
        } else {
            setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setVisibility(8);
            linearLayout.setBackgroundColor(0);
        }
        fVar.f62695d.invoke();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralTopBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralTopBarView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ReferralTopBarView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
