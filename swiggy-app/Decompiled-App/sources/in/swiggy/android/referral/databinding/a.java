package in.swiggy.android.referral.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.referral.xml.views.ReferralErrorView;
import in.swiggy.android.referral.xml.views.ReferralShimmerView;
import in.swiggy.android.referral.xml.views.ReferralTopBarView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends z {
    public final ReferralTopBarView A;
    public in.swiggy.android.referral.xml.models.d B;
    public final ReferralErrorView w;
    public final RecyclerView x;
    public final FrameLayout y;
    public final ReferralShimmerView z;

    public a(androidx.databinding.g gVar, View view, ReferralErrorView referralErrorView, RecyclerView recyclerView, FrameLayout frameLayout, ReferralShimmerView referralShimmerView, ReferralTopBarView referralTopBarView) {
        super(1, view, gVar);
        this.w = referralErrorView;
        this.x = recyclerView;
        this.y = frameLayout;
        this.z = referralShimmerView;
        this.A = referralTopBarView;
    }

    public static a Z(LayoutInflater layoutInflater) {
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        return (a) z.s(layoutInflater, in.swiggy.android.referral.f.activity_referral_xml, null, false, null);
    }

    public abstract void a0(in.swiggy.android.referral.xml.models.d dVar);
}
