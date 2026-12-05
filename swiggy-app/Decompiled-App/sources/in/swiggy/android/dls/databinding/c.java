package in.swiggy.android.dls.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import in.swiggy.android.dls.bottomhalfcards.TopRoundedCardView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends z {
    public final LinearLayout A;
    public final FrameLayout w;
    public final TopRoundedCardView x;
    public final ImageView y;
    public final NestedScrollView z;

    public c(androidx.databinding.g gVar, View view, FrameLayout frameLayout, TopRoundedCardView topRoundedCardView, ImageView imageView, NestedScrollView nestedScrollView, LinearLayout linearLayout) {
        super(0, view, gVar);
        this.w = frameLayout;
        this.x = topRoundedCardView;
        this.y = imageView;
        this.z = nestedScrollView;
        this.A = linearLayout;
    }

    public static c Z(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        return (c) z.s(layoutInflater, in.swiggy.android.dls.m.bottom_half_card, viewGroup, false, null);
    }
}
