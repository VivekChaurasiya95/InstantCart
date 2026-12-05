package in.swiggy.android.dovoucher.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.h;
import androidx.databinding.z;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k;
import in.swiggy.android.dovoucher.databinding.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class VoucherCartCrouton extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f47566c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f47567a;
    public k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartCrouton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        a(context);
    }

    public final void a(Context context) {
        context.getClass();
        z zVarD = h.d(LayoutInflater.from(context), in.swiggy.android.dovoucher.c.layout_voucher_cart_crouton, this, true, null);
        zVarD.getClass();
        setMViewDataBinding((c) zVarD);
        getMViewDataBinding().Z(this.b);
    }

    @NotNull
    public final c getMViewDataBinding() {
        c cVar = this.f47567a;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("mViewDataBinding");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    public final void setMViewDataBinding(@NotNull c cVar) {
        cVar.getClass();
        this.f47567a = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartCrouton(Context context) {
        super(context);
        context.getClass();
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartCrouton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        a(context);
    }
}
