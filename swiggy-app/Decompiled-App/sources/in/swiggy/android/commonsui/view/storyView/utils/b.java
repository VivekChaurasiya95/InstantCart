package in.swiggy.android.commonsui.view.storyView.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.f;
import com.airbnb.lottie.n;
import com.airbnb.lottie.z;
import com.bumptech.glide.c;
import com.moengage.pushbase.internal.r;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.view.illustration.g;
import in.swiggy.android.commonsui.view.storyView.BrandPagesView;
import in.swiggy.android.commonsui.view.storyView.model.BrandPageMediaType;
import in.swiggy.android.commonsui.view.storyView.model.d;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f32981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BrandPagesView f32982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f32983f = new HashMap();

    public b(ArrayList arrayList, Context context, BrandPagesView brandPagesView) {
        this.f32980c = arrayList;
        this.f32981d = context;
        this.f32982e = brandPagesView;
    }

    @Override // androidx.viewpager.widget.a
    public final void a(ViewPager viewPager, Object obj) {
        viewPager.getClass();
        obj.getClass();
        viewPager.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public final int b() {
        return this.f32980c.size();
    }

    @Override // androidx.viewpager.widget.a
    public final Object d(ViewPager viewPager, final int i2) {
        Context context = this.f32981d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Object obj = this.f32980c.get(i2);
        obj.getClass();
        d dVar = (d) obj;
        View viewInflate = layoutInflaterFrom.inflate(l.layout_story_item, (ViewGroup) viewPager, false);
        viewInflate.setTag(String.valueOf(i2));
        final ImageView imageView = (ImageView) viewInflate.findViewById(j.mImageView);
        final DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) viewInflate.findViewById(j.lottie_layer_name);
        BrandPageMediaType brandPageMediaType = dVar.f32960a;
        String str = dVar.b;
        int i3 = 2;
        if (brandPageMediaType == BrandPageMediaType.IMAGE && str != null) {
            imageView.setVisibility(8);
            dLSLottieAnimationView.setVisibility(8);
            r rVar = new r(imageView, this, i2, i3);
            c.d(context).t(str).R(new in.swiggy.android.splashrevamped.helper.b(i3, new g(6), rVar)).P(imageView);
        }
        if (brandPageMediaType != BrandPageMediaType.LOTTIE || str == null) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(0);
            dLSLottieAnimationView.setVisibility(8);
            dLSLottieAnimationView.setRepeatCount(-1);
            String str2 = dVar.f32963e;
            if (str2 != null) {
                g gVar = new g(7);
                c.d(context).t(str2).R(new in.swiggy.android.splashrevamped.helper.b(i3, new g(8), gVar)).P(imageView);
            }
            dLSLottieAnimationView.c(new in.swiggy.android.clusterwidget.c(this, i2, 1));
            try {
                d0 d0VarK = n.k(dLSLottieAnimationView.getContext(), str);
                d0VarK.b(new z() { // from class: in.swiggy.android.commonsui.view.storyView.utils.a
                    @Override // com.airbnb.lottie.z
                    public final void onResult(Object obj2) {
                        DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                        dLSLottieAnimationView2.setComposition((com.airbnb.lottie.j) obj2);
                        this.f32983f.put(Integer.valueOf(i2), 1);
                        imageView.setVisibility(8);
                        dLSLottieAnimationView2.setVisibility(0);
                        dLSLottieAnimationView2.setImageAssetsFolder("remote_lottie_images/");
                    }
                });
                d0VarK.a(new f(1));
            } catch (Throwable unused) {
            }
        }
        viewPager.addView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean e(View view, Object obj) {
        view.getClass();
        obj.getClass();
        return view == obj;
    }
}
