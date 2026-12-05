package in.swiggy.android.dls.filterchip.dropdown;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f45066a;
    public final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f45068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f45069e;

    public p(q qVar, int[] iArr, int i2, View view, in.swiggy.android.dataencryption.c cVar) {
        this.f45066a = qVar;
        this.b = iArr;
        this.f45067c = i2;
        this.f45068d = view;
        this.f45069e = cVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Drawable drawable;
        q qVar = this.f45066a;
        qVar.getContentView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int measuredHeight = qVar.getContentView().getMeasuredHeight();
        int i2 = qVar.f45076h;
        int[] iArr = this.b;
        int i3 = i2 - iArr[1];
        Lazy lazy = qVar.f45079k;
        int iIntValue = i3 - ((Number) lazy.getF87262a()).intValue();
        int i4 = this.f45067c;
        if (iIntValue - i4 < measuredHeight) {
            qVar.b();
            qVar.showAtLocation(this.f45068d, 8388691, qVar.c(iArr[0]), ((qVar.f45076h - iArr[1]) - i4) - ((Number) lazy.getF87262a()).intValue());
        }
        Function0 function0 = this.f45069e;
        qVar.f45078j = function0;
        qVar.setOnDismissListener(new o(0, function0));
        Context context = qVar.f45070a;
        View contentView = qVar.getContentView();
        int i5 = qVar.f45072d;
        if (i5 == 0) {
            drawable = context.getDrawable(in.swiggy.android.dls.i.dropdown_popup_background);
        } else {
            drawable = i5 == 2 ? context.getDrawable(in.swiggy.android.dls.i.dropdown_popup_background_revamped) : context.getDrawable(in.swiggy.android.dls.i.dropdown_rectangle_popup_background);
        }
        contentView.setBackground(drawable);
        qVar.getContentView().setVisibility(0);
        if (qVar.f45073e) {
            View contentView2 = qVar.getContentView();
            contentView2.getClass();
            contentView2.setScaleX(0.5f);
            contentView2.setScaleY(0.5f);
            contentView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            contentView2.setPivotX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            contentView2.setPivotY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            contentView2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(200L).setStartDelay(0L).setInterpolator(new DecelerateInterpolator()).start();
        }
    }
}
