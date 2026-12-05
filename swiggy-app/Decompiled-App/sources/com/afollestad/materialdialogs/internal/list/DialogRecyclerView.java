package com.afollestad.materialdialogs.internal.list;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.u;
import androidx.recyclerview.widget.v0;
import com.afollestad.materialdialogs.utils.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogRecyclerView extends RecyclerView {
    public final u p2;

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.internal.list.DialogRecyclerView$onAttachedToWindow$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/afollestad/materialdialogs/internal/list/DialogRecyclerView;", "invoke"}, k = 3, mv = {1, 1, 16})
    final class AnonymousClass1 extends Lambda implements Function1<DialogRecyclerView, Unit> {
        public static final AnonymousClass1 b = new AnonymousClass1(1);

        /* JADX WARN: Code duplicated, block: B:32:0x0069  */
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            DialogRecyclerView dialogRecyclerView = (DialogRecyclerView) obj;
            dialogRecyclerView.getClass();
            if (dialogRecyclerView.getChildCount() != 0) {
                dialogRecyclerView.getMeasuredHeight();
            }
            int i2 = 2;
            if (dialogRecyclerView.getChildCount() != 0 && dialogRecyclerView.getMeasuredHeight() != 0) {
                v0 adapter = dialogRecyclerView.getAdapter();
                if (adapter == null) {
                    Intrinsics.j();
                }
                adapter.getClass();
                int iE = adapter.e() - 1;
                d1 layoutManager = dialogRecyclerView.getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager) ? (layoutManager instanceof GridLayoutManager) && ((GridLayoutManager) layoutManager).c1() == iE : ((LinearLayoutManager) layoutManager).c1() == iE) {
                    i2 = 1;
                } else {
                    d1 layoutManager2 = dialogRecyclerView.getLayoutManager();
                    if (!(layoutManager2 instanceof LinearLayoutManager) ? !(layoutManager2 instanceof GridLayoutManager) || ((GridLayoutManager) layoutManager2).Y0() != 0 : ((LinearLayoutManager) layoutManager2).Y0() != 0) {
                        i2 = 1;
                    }
                }
            }
            dialogRecyclerView.setOverScrollMode(i2);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.p2 = new u(this, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int measuredWidth = getMeasuredWidth();
        AnonymousClass1 anonymousClass1 = AnonymousClass1.b;
        if (measuredWidth <= 0 || getMeasuredHeight() <= 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a(this, anonymousClass1));
        } else {
            anonymousClass1.invoke(this);
        }
        l(this.p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        p0(this.p2);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        if (getChildCount() != 0) {
            getMeasuredHeight();
        }
    }

    public /* synthetic */ DialogRecyclerView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
