package in.swiggy.android.mxn.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.databinding.z;
import in.swiggy.android.mxn.grid.viewmodels.remotelottie.e;
import in.swiggy.android.mxn.l;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RemoteLottieOrImageView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f60109a;
    public ViewStub b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f60110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Mode f60111d;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/mxn/view/RemoteLottieOrImageView$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "LOTTIE", "IMAGE", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum Mode {
        LOTTIE,
        IMAGE;

        private static final /* synthetic */ a $ENTRIES = b.a(values());

        @NotNull
        public static a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RemoteLottieOrImageView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public final void l(e eVar) {
        z zVar;
        CharSequence charSequence;
        if (eVar == null) {
            return;
        }
        int i2 = eVar.f59696m;
        int i3 = eVar.f59695l;
        Mode mode = (!Intrinsics.e(eVar.V1.b, Boolean.TRUE) || (charSequence = (CharSequence) eVar.W1.b) == null || StringsKt.T(charSequence)) ? Mode.LOTTIE : Mode.IMAGE;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        z zVar2 = null;
        androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar2 == null) {
            eVar2 = new androidx.constraintlayout.widget.e(i3, i2);
        }
        ((ViewGroup.MarginLayoutParams) eVar2).width = i3;
        ((ViewGroup.MarginLayoutParams) eVar2).height = i2;
        setLayoutParams(eVar2);
        if (this.f60111d == mode && (zVar = this.f60110c) != null) {
            if (zVar != null) {
                zVar.N(225, eVar);
            }
            z zVar3 = this.f60110c;
            if (zVar3 != null) {
                zVar3.j();
                return;
            }
            return;
        }
        View view = this.f60109a;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.b;
        if (view2 != null && view2.getParent() == this) {
            removeView(view2);
        }
        this.f60109a = null;
        this.b = null;
        this.f60110c = null;
        this.f60111d = null;
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(mode == Mode.IMAGE ? l.grid_remote_lottie_image : l.grid_remote_lottie_view);
        androidx.constraintlayout.widget.e eVar3 = new androidx.constraintlayout.widget.e(i3, i2);
        eVar3.f9449e = 0;
        eVar3.f9452h = 0;
        eVar3.f9453i = 0;
        viewStub.setLayoutParams(eVar3);
        this.b = viewStub;
        addView(viewStub);
        View viewInflate = viewStub.inflate();
        this.f60109a = viewInflate;
        z zVarA = h.a(viewInflate);
        if (zVarA != null) {
            zVarA.N(225, eVar);
            zVarA.j();
            zVar2 = zVarA;
        }
        this.f60110c = zVar2;
        this.f60111d = mode;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLottieOrImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public /* synthetic */ RemoteLottieOrImageView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
