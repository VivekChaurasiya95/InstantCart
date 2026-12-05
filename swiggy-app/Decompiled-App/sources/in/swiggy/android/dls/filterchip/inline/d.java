package in.swiggy.android.dls.filterchip.inline;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.ImageView;
import androidx.compose.foundation.lazy.layout.v0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45107c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Context context, int i2) {
        super(context, 5);
        this.f45107c = i2;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final boolean F(boolean z) {
        switch (this.f45107c) {
            case 0:
                return false;
            default:
                return z;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final boolean G(boolean z) {
        switch (this.f45107c) {
            case 0:
                return false;
            default:
                return !z;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final void l(CompactInlineChip compactInlineChip) {
        switch (this.f45107c) {
            case 0:
                break;
            default:
                Context context = (Context) this.b;
                compactInlineChip.setBackground(new n(context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp), context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_8dp), new int[]{kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH1), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH2), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH3)}, null, new int[]{kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiContainerH1), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiContainerH2), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiContainerH3)}, 16));
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final void m(CompactInlineChip compactInlineChip) {
        switch (this.f45107c) {
            case 0:
                break;
            default:
                Context context = (Context) this.b;
                float dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp);
                float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_8dp);
                int iS = kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiBorderH1);
                compactInlineChip.setBackground(new n(dimensionPixelSize, dimensionPixelSize2, new int[]{iS, kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiBorderH2), iS}, Integer.valueOf(kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.colorBackgroundQuaternary)), null, 32));
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final void n(DlsTextView dlsTextView, TextColor textColor, boolean z, long j2) {
        int i2 = this.f45107c;
        textColor.getClass();
        switch (i2) {
            case 0:
                if (dlsTextView.u()) {
                    dlsTextView.x();
                }
                dlsTextView.v();
                if (z && j2 > 0) {
                    dlsTextView.A(textColor, j2);
                } else {
                    dlsTextView.setTextColor(textColor);
                }
                break;
            default:
                dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                Context context = (Context) this.b;
                context.getClass();
                int[] iArr = {kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH1), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH2), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH3)};
                if (dlsTextView.u()) {
                    dlsTextView.x();
                }
                dlsTextView.o = null;
                dlsTextView.p = Arrays.copyOf(iArr, 3);
                dlsTextView.q = Arrays.copyOf(x.f45154a, 3);
                dlsTextView.s();
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final void t(ImageView imageView, boolean z) {
        switch (this.f45107c) {
            case 0:
                imageView.setImageResource(in.swiggy.android.dls.i.dls_generic_close_12dp);
                imageView.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S((Context) this.b, z ? in.swiggy.android.dls.f.textColorButtonSelected : in.swiggy.android.dls.f.textColorMedEmphasis)));
                break;
            default:
                imageView.setImageResource(in.swiggy.android.dls.i.swiggy_ai_cross);
                imageView.setImageTintList(null);
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final ValueAnimator w(int i2, int i3, long j2) {
        switch (this.f45107c) {
            case 0:
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i2), Integer.valueOf(i3));
                valueAnimatorOfObject.setDuration(j2);
                return valueAnimatorOfObject;
            default:
                return null;
        }
    }

    private final void J(CompactInlineChip compactInlineChip) {
    }

    private final void K(CompactInlineChip compactInlineChip) {
    }
}
