package com.afollestad.materialdialogs.internal.main;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogLayout f13930a;

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.internal.main.DialogScrollView$onAttachedToWindow$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/afollestad/materialdialogs/internal/main/DialogScrollView;", "invoke"}, k = 3, mv = {1, 1, 16})
    final class AnonymousClass1 extends Lambda implements Function1<DialogScrollView, Unit> {
        public static final AnonymousClass1 b = new AnonymousClass1(1);

        /* JADX WARN: Code duplicated, block: B:9:0x0028  */
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i2;
            DialogScrollView dialogScrollView = (DialogScrollView) obj;
            dialogScrollView.getClass();
            dialogScrollView.a();
            if (dialogScrollView.getChildCount() == 0 || dialogScrollView.getMeasuredHeight() == 0) {
                i2 = 2;
            } else {
                View childAt = dialogScrollView.getChildAt(0);
                childAt.getClass();
                if (childAt.getMeasuredHeight() > dialogScrollView.getHeight()) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            }
            dialogScrollView.setOverScrollMode(i2);
            return Unit.f87273a;
        }
    }

    public /* synthetic */ DialogScrollView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final void a() {
        if (getChildCount() != 0 && getMeasuredHeight() != 0) {
            View childAt = getChildAt(0);
            childAt.getClass();
            if (childAt.getMeasuredHeight() > getHeight()) {
                View childAt2 = getChildAt(getChildCount() - 1);
                childAt2.getClass();
                int bottom = childAt2.getBottom() - (getScrollY() + getMeasuredHeight());
                DialogLayout dialogLayout = this.f13930a;
                if (dialogLayout != null) {
                    boolean z = getScrollY() > 0;
                    boolean z2 = bottom > 0;
                    DialogTitleLayout dialogTitleLayout = dialogLayout.f13924h;
                    if (dialogTitleLayout == null) {
                        Intrinsics.l("titleLayout");
                        throw null;
                    }
                    dialogTitleLayout.setDrawDivider(z);
                    DialogActionButtonLayout dialogActionButtonLayout = dialogLayout.f13926j;
                    if (dialogActionButtonLayout != null) {
                        dialogActionButtonLayout.setDrawDivider(z2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        DialogLayout dialogLayout2 = this.f13930a;
        if (dialogLayout2 != null) {
            DialogTitleLayout dialogTitleLayout2 = dialogLayout2.f13924h;
            if (dialogTitleLayout2 == null) {
                Intrinsics.l("titleLayout");
                throw null;
            }
            dialogTitleLayout2.setDrawDivider(false);
            DialogActionButtonLayout dialogActionButtonLayout2 = dialogLayout2.f13926j;
            if (dialogActionButtonLayout2 != null) {
                dialogActionButtonLayout2.setDrawDivider(false);
            }
        }
    }

    @Override // android.view.View
    public final DialogLayout getRootView() {
        return this.f13930a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int measuredWidth = getMeasuredWidth();
        AnonymousClass1 anonymousClass1 = AnonymousClass1.b;
        if (measuredWidth <= 0 || getMeasuredHeight() <= 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(this, anonymousClass1));
        } else {
            anonymousClass1.invoke(this);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        a();
    }

    public final void setRootView(DialogLayout dialogLayout) {
        this.f13930a = dialogLayout;
    }

    public DialogScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
