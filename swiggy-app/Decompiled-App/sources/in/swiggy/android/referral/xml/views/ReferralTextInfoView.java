package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.referral.databinding.i;
import in.swiggy.android.referral.f;
import in.swiggy.android.referral.xml.models.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferralTextInfoView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f62713a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralTextInfoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f62713a = (i) h.d(LayoutInflater.from(context), f.layout_referral_text_info_content, this, true, null);
    }

    public final void setDataModel(e eVar) {
        if (eVar == null) {
            return;
        }
        i iVar = this.f62713a;
        ImageView imageView = iVar.w;
        imageView.getClass();
        coil.util.h.c(imageView).a();
        iVar.y.setText(eVar.b);
        iVar.x.setText(eVar.f62692c);
        int i2 = (int) (104.0f * getResources().getDisplayMetrics().density);
        int i3 = (int) (24.0f * getResources().getDisplayMetrics().density);
        Context context = getContext();
        context.getClass();
        String strJ = g.j(context, eVar.f62691a, i2, i3, false, false, false, BusinessLine.Food, false, false, 1728);
        ImageView imageView2 = iVar.w;
        imageView2.getClass();
        coil.g gVarA = coil.a.a(imageView2.getContext());
        coil.request.i iVar2 = new coil.request.i(imageView2.getContext());
        iVar2.f13340c = strJ;
        iVar2.f13341d = new coil.target.a(imageView2);
        iVar2.h();
        gVarA.b(iVar2.b());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralTextInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralTextInfoView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ReferralTextInfoView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
