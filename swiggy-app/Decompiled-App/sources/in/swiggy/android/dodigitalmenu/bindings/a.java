package in.swiggy.android.dodigitalmenu.bindings;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.databinding.h;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.a0;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.menu.databinding.h0;
import in.swiggy.android.menu.f;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45827a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f45828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f45829d;

    public /* synthetic */ a(View view, String str, Function0 function0, int i2) {
        this.f45827a = i2;
        this.b = view;
        this.f45828c = str;
        this.f45829d = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f45827a;
        String str = this.f45828c;
        switch (i2) {
            case 0:
                final View view2 = this.b;
                if (view2.isAttachedToWindow() && str != null && !StringsKt.T(str)) {
                    WeakHashMap weakHashMap = d.f45837a;
                    PopupWindow popupWindow = (PopupWindow) weakHashMap.remove(view2);
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    float f2 = view2.getResources().getDisplayMetrics().density;
                    final int i3 = (int) (280.0f * f2);
                    final int i4 = (int) (6.0f * f2);
                    final int i5 = (int) (12.0f * f2);
                    View viewInflate = LayoutInflater.from(view2.getContext()).inflate(in.swiggy.dls.dodigitalmenu.d.dm_curation_info_tooltip, (ViewGroup) null, false);
                    ((TextView) viewInflate.findViewById(in.swiggy.dls.dodigitalmenu.c.curationTooltipText)).setText(str);
                    final View viewFindViewById = viewInflate.findViewById(in.swiggy.dls.dodigitalmenu.c.curationTooltipArrow);
                    final PopupWindow popupWindow2 = new PopupWindow(viewInflate, i3, -2, true);
                    popupWindow2.setOutsideTouchable(true);
                    popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
                    popupWindow2.setElevation(4.0f * f2);
                    popupWindow2.setClippingEnabled(false);
                    popupWindow2.setOnDismissListener(new in.swiggy.android.commonsui.ui.view.quickfilter.b(view2, 2));
                    ((ImageView) viewInflate.findViewById(in.swiggy.dls.dodigitalmenu.c.curationTooltipClose)).setOnClickListener(new b(popupWindow2, 0));
                    weakHashMap.put(view2, popupWindow2);
                    final Function0 function0 = this.f45829d;
                    view2.post(new Runnable() { // from class: in.swiggy.android.dodigitalmenu.bindings.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            View view3 = view2;
                            if (view3.isAttachedToWindow()) {
                                int[] iArr = new int[2];
                                view3.getLocationOnScreen(iArr);
                                int width = (view3.getWidth() / 2) + iArr[0];
                                int i6 = view3.getResources().getDisplayMetrics().widthPixels;
                                int i7 = i5;
                                int i8 = i4;
                                int i9 = i3;
                                int i10 = (width - i9) + i7 + i8;
                                int i11 = (i6 - i9) - i7;
                                if (i11 < i7) {
                                    i11 = i7;
                                }
                                int iD = r.d(i10, i7, i11);
                                View view4 = viewFindViewById;
                                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                                layoutParams.getClass();
                                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                                layoutParams2.gravity = 8388611;
                                layoutParams2.setMarginStart(r.d((width - iD) - i8, i7, (i9 - i7) - (i8 * 2)));
                                layoutParams2.setMarginEnd(0);
                                view4.setLayoutParams(layoutParams2);
                                View rootView = view3.getRootView();
                                int[] iArr2 = new int[2];
                                rootView.getLocationOnScreen(iArr2);
                                o.O(popupWindow2, rootView, iD - iArr2[0], (view3.getHeight() + iArr[1]) - iArr2[1]);
                                Function0 function1 = function0;
                                if (function1 != null) {
                                    function1.invoke();
                                }
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                View view3 = this.b;
                z zVarD = h.d(LayoutInflater.from(view3.getContext()), f.menu_rating_info_tooltip, null, false, null);
                zVarD.getClass();
                h0 h0Var = (h0) zVarD;
                View view4 = h0Var.f10142e;
                PopupWindow popupWindow3 = in.swiggy.android.menu.adapter.h.f55660a;
                if (popupWindow3 == null) {
                    Context context = view3.getContext();
                    context.getClass();
                    view4.getClass();
                    int dimensionPixelOffset = view3.getContext().getResources().getDimensionPixelOffset(g.dimen_230dp);
                    ColorDrawable colorDrawable = new ColorDrawable(0);
                    PopupWindow popupWindow4 = new PopupWindow(context);
                    popupWindow4.setContentView(view4);
                    popupWindow4.setOutsideTouchable(true);
                    popupWindow4.setWidth(dimensionPixelOffset);
                    popupWindow4.setHeight(-2);
                    popupWindow4.setAnimationStyle(R.style.Animation.Dialog);
                    popupWindow4.setBackgroundDrawable(colorDrawable);
                    in.swiggy.android.menu.adapter.h.f55660a = popupWindow4;
                } else if (popupWindow3.isShowing()) {
                    PopupWindow popupWindow5 = in.swiggy.android.menu.adapter.h.f55660a;
                    if (popupWindow5 != null) {
                        popupWindow5.dismiss();
                    }
                    in.swiggy.android.menu.adapter.h.f55660a = null;
                    Context context2 = view3.getContext();
                    context2.getClass();
                    view4.getClass();
                    int dimensionPixelOffset2 = view3.getContext().getResources().getDimensionPixelOffset(g.dimen_230dp);
                    ColorDrawable colorDrawable2 = new ColorDrawable(0);
                    PopupWindow popupWindow6 = new PopupWindow(context2);
                    popupWindow6.setContentView(view4);
                    popupWindow6.setOutsideTouchable(true);
                    popupWindow6.setWidth(dimensionPixelOffset2);
                    popupWindow6.setHeight(-2);
                    popupWindow6.setAnimationStyle(R.style.Animation.Dialog);
                    popupWindow6.setBackgroundDrawable(colorDrawable2);
                    in.swiggy.android.menu.adapter.h.f55660a = popupWindow6;
                }
                h0Var.w.setText(str);
                view4.getClass();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(view4.getContext(), in.swiggy.dls.componentkit.c.dls_ck_popup_show);
                animationLoadAnimation.getClass();
                view4.startAnimation(animationLoadAnimation);
                view4.animate();
                h0Var.x.setOnClickListener(new a0(4));
                int[] iArr = new int[2];
                view3.getLocationOnScreen(iArr);
                PopupWindow popupWindow7 = in.swiggy.android.menu.adapter.h.f55660a;
                if (popupWindow7 != null && !popupWindow7.isShowing()) {
                    PopupWindow popupWindow8 = in.swiggy.android.menu.adapter.h.f55660a;
                    if (popupWindow8 != null) {
                        in.swiggy.android.nux.fragments.b.f0(popupWindow8, view3, view3.getWidth() - view3.getContext().getResources().getDimensionPixelOffset(g.dimen_4dp), view3.getContext().getResources().getDimensionPixelOffset(g.dimen_20dp) + iArr[1]);
                    }
                    Function0 function1 = this.f45829d;
                    if (function1 != null) {
                        function1.invoke();
                    }
                    break;
                }
                break;
        }
    }
}
