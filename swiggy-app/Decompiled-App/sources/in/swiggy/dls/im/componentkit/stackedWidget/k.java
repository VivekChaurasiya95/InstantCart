package in.swiggy.dls.im.componentkit.stackedWidget;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f84321a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f84322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f84323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.dynamicanimation.animation.h f84324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.dynamicanimation.animation.h f84325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ThemedImageWithTextBelowTabStrip f84326g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip, Context context, e eVar, int i2, float f2, int i3, int i4, int i5) {
        super(context);
        context.getClass();
        eVar.getClass();
        this.f84326g = themedImageWithTextBelowTabStrip;
        this.f84321a = eVar;
        this.b = f2;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new com.google.android.material.chip.b(this, 5));
        this.f84322c = imageView;
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, 0 == true ? 1 : 0);
        CharSequence charSequence = eVar.b;
        dlsTextView.setText(charSequence);
        dlsTextView.setMaxLines(2);
        dlsTextView.setGravity(1);
        dlsTextView.setTextAlignment(4);
        this.f84323d = dlsTextView;
        setOrientation(1);
        setGravity(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, i4, 0, 0);
        setContentDescription(charSequence);
        addView(imageView, new LinearLayout.LayoutParams(i2, i2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i3;
        layoutParams.setMarginStart(i5);
        layoutParams.setMarginEnd(i5);
        addView(dlsTextView, layoutParams);
        imageView.addOnLayoutChangeListener(new in.swiggy.dls.componentkit.orderTracking.orderStatus.l(1));
        in.swiggy.android.dls.imageloading.e eVar2 = eVar.f84299c;
        eVar2.f45174c.a(eVar2.b.b(i2, i2, eVar2.f45173a), imageView, new in.swiggy.dls.componentkit.restaurantlist.usecase.a(10));
    }
}
