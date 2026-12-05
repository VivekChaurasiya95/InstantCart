package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.h;
import in.swiggy.android.composer.feature.referral.data.g1;
import in.swiggy.android.referral.databinding.d;
import in.swiggy.android.referral.databinding.e;
import in.swiggy.android.referral.f;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferralCompactTrackerView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f62699a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralCompactTrackerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f62699a = (e) h.d(LayoutInflater.from(context), f.layout_referral_compact_tracker_content, this, true, null);
    }

    public final void setDataModel(in.swiggy.android.referral.xml.models.a aVar) {
        if (aVar == null) {
            return;
        }
        List list = aVar.f62685a;
        boolean zIsEmpty = list.isEmpty();
        e eVar = this.f62699a;
        d dVar = eVar.x;
        d dVar2 = eVar.y;
        dVar.f10142e.setVisibility(!zIsEmpty ? 0 : 8);
        if (!zIsEmpty) {
            d dVar3 = eVar.x;
            dVar3.x.setText(((g1) list.get(0)).f38224a);
            dVar3.w.setText(((g1) list.get(0)).b);
        }
        boolean z = list.size() >= 2;
        eVar.w.setVisibility(z ? 0 : 8);
        dVar2.f10142e.setVisibility(z ? 0 : 8);
        if (z) {
            dVar2.x.setText(((g1) list.get(1)).f38224a);
            dVar2.w.setText(((g1) list.get(1)).b);
        }
        aVar.b.invoke();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralCompactTrackerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralCompactTrackerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ReferralCompactTrackerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
