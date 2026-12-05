package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.h;
import in.swiggy.android.composer.feature.referral.data.d1;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.referral.databinding.f;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferralErrorView extends FrameLayout {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f62700a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralErrorView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f62700a = (f) h.d(LayoutInflater.from(context), in.swiggy.android.referral.f.layout_referral_error_content, this, true, null);
    }

    public final void setDataModel(in.swiggy.android.referral.xml.models.b bVar) {
        String str;
        if (bVar == null) {
            return;
        }
        int i2 = bVar.f62687c;
        float f2 = getResources().getDisplayMetrics().density;
        int i3 = (int) (16.0f * f2);
        if (i2 <= 0) {
            i2 = 0;
        }
        int i4 = i2 + ((int) (20.0f * f2));
        f fVar = this.f62700a;
        DlsIcon dlsIcon = fVar.w;
        DlsTextView dlsTextView = fVar.y;
        CardView cardView = fVar.z;
        ViewGroup.LayoutParams layoutParams = dlsIcon.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i3);
            marginLayoutParams.topMargin = i4;
        }
        dlsIcon.requestLayout();
        dlsIcon.setOnClickListener(new in.swiggy.android.dogallery.ui.a(bVar, 26));
        cardView.setVisibility(8);
        cardView.setOnClickListener(null);
        dlsTextView.setText("");
        d1 d1Var = bVar.f62686a;
        if (d1Var == null) {
            return;
        }
        fVar.B.setImageResource(d1Var.f38188c);
        DlsTextView dlsTextView2 = fVar.C;
        String str2 = d1Var.f38187a;
        if (str2 == null) {
            str2 = "";
        }
        dlsTextView2.setText(str2);
        DlsTextView dlsTextView3 = fVar.A;
        String str3 = d1Var.b;
        dlsTextView3.setText(str3 != null ? str3 : "");
        Function0 function0 = d1Var.f38191f;
        if (function0 == null || (str = d1Var.f38190e) == null) {
            return;
        }
        cardView.setVisibility(0);
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        dlsTextView.setText(upperCase);
        cardView.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(11, function0));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralErrorView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ReferralErrorView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
