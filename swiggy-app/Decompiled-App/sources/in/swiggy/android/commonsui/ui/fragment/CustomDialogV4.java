package in.swiggy.android.commonsui.ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.activities.l;
import in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/commonsui/ui/fragment/CustomDialogV4;", "Lin/swiggy/android/commonsui/ui/base/SwiggyBaseDialogFragment;", "<init>", "()V", "in/swiggy/android/commonsui/ui/fragment/e", "in/swiggy/android/commonsui/ui/fragment/f", "in/swiggy/android/commonsui/ui/fragment/g", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class CustomDialogV4 extends SwiggyBaseDialogFragment {
    public f Q;
    public g R;
    public Function0 S;
    public in.swiggy.android.commonsui.ui.databinding.f T;
    public i U;

    /* JADX INFO: renamed from: in.swiggy.android.commonsui.ui.fragment.CustomDialogV4$onCreate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CustomDialogV4 customDialogV4 = (CustomDialogV4) this.receiver;
            customDialogV4.dismiss();
            Function0 function0 = customDialogV4.S;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f87273a;
        }
    }

    public final void A1(f fVar) {
        this.Q = fVar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i iVar = new i(v1(), new AnonymousClass1(0, this, CustomDialogV4.class, "closeDialog", "closeDialog()V", 0));
        this.U = iVar;
        iVar.f32453m.observe(this, new l(4, new in.swiggy.android.commonsui.ui.arch.c(this, 3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Context context;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (this.T == null) {
            return;
        }
        Bundle bundleV1 = v1();
        if (bundleV1 != null && bundleV1.containsKey("dialogHeaderIconRes")) {
            Bundle bundleV2 = v1();
            Integer numValueOf = bundleV2 != null ? Integer.valueOf(bundleV2.getInt("dialogHeaderIconRes")) : null;
            Context context2 = getContext();
            if (context2 != null && numValueOf != null) {
                Drawable drawable = context2.getDrawable(numValueOf.intValue());
                i iVar = this.U;
                if (iVar == null) {
                    Intrinsics.l("customDialogViewModel");
                    throw null;
                }
                iVar.q.f(Boolean.TRUE);
                in.swiggy.android.commonsui.ui.databinding.f fVar = this.T;
                if (fVar == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar.C.setImageDrawable(drawable);
                in.swiggy.android.commonsui.ui.databinding.f fVar2 = this.T;
                if (fVar2 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = fVar2.B.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp), getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp), 0);
                in.swiggy.android.commonsui.ui.databinding.f fVar3 = this.T;
                if (fVar3 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar3.B.setLayoutParams(marginLayoutParams);
            }
        }
        Bundle bundleV3 = v1();
        if (bundleV3 != null) {
            in.swiggy.android.commonsui.ui.databinding.f fVar4 = this.T;
            if (fVar4 == null) {
                Intrinsics.l("customDialogBinding");
                throw null;
            }
            ConstraintLayout constraintLayout = fVar4.z;
            constraintLayout.getClass();
            if (bundleV3.containsKey("dialogWidth")) {
                int iX1 = getResources().getDisplayMetrics().widthPixels - (x1(16) * 2);
                ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
                layoutParams2.width = Math.min(x1(bundleV3.getInt("dialogWidth")), iX1);
                constraintLayout.setLayoutParams(layoutParams2);
            }
            if (bundleV3.containsKey("contentHorizontalPadding")) {
                constraintLayout.setPaddingRelative(x1(bundleV3.getInt("contentHorizontalPadding", 16)), constraintLayout.getPaddingTop(), constraintLayout.getPaddingEnd(), constraintLayout.getPaddingBottom());
            }
            if (bundleV3.containsKey("cornerRadius")) {
                in.swiggy.android.commonsui.ui.databinding.f fVar5 = this.T;
                if (fVar5 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar5.y.setRadius(x1(bundleV3.getInt("cornerRadius")));
            }
            String string = bundleV3.getString("headerImageUrl");
            if (string != null && string.length() != 0) {
                in.swiggy.android.commonsui.ui.databinding.f fVar6 = this.T;
                if (fVar6 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams3 = fVar6.B.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp), marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                }
            }
            if (bundleV3.containsKey("headerImageWidth") && bundleV3.containsKey("headerImageHeight")) {
                in.swiggy.android.commonsui.ui.databinding.f fVar7 = this.T;
                if (fVar7 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams4 = fVar7.C.getLayoutParams();
                layoutParams4.width = bundleV3.getInt("headerImageWidth");
                layoutParams4.height = bundleV3.getInt("headerImageHeight");
            }
            if (bundleV3.getBoolean("headerCentered", false)) {
                in.swiggy.android.commonsui.ui.databinding.f fVar8 = this.T;
                if (fVar8 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams5 = fVar8.C.getLayoutParams();
                androidx.constraintlayout.widget.e eVar = layoutParams5 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams5 : null;
                if (eVar != null) {
                    eVar.v = 0;
                    eVar.setMarginStart(-x1(bundleV3.getInt("contentHorizontalPadding", 16)));
                }
                in.swiggy.android.commonsui.ui.databinding.f fVar9 = this.T;
                if (fVar9 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar9.C.requestLayout();
            }
            if (bundleV3.containsKey("closeIconBGTint") && (context = getContext()) != null) {
                in.swiggy.android.commonsui.ui.databinding.f fVar10 = this.T;
                if (fVar10 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar10.w.setBackgroundTintList(androidx.compose.ui.graphics.b.b(context, bundleV3.getInt("closeIconBGTint")));
            }
            if (bundleV3.getBoolean("titleCentered", false)) {
                int iX2 = x1(bundleV3.getInt("contentHorizontalPadding", 16));
                in.swiggy.android.commonsui.ui.databinding.f fVar11 = this.T;
                if (fVar11 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams6 = fVar11.B.getLayoutParams();
                androidx.constraintlayout.widget.e eVar2 = layoutParams6 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams6 : null;
                if (eVar2 != null) {
                    eVar2.v = 0;
                    eVar2.u = -1;
                    eVar2.setMarginEnd(iX2);
                }
                in.swiggy.android.commonsui.ui.databinding.f fVar12 = this.T;
                if (fVar12 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                DlsTextView dlsTextView = fVar12.B;
                dlsTextView.setLayoutParams(dlsTextView.getLayoutParams());
                in.swiggy.android.commonsui.ui.databinding.f fVar13 = this.T;
                if (fVar13 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams7 = fVar13.A.getLayoutParams();
                androidx.constraintlayout.widget.e eVar3 = layoutParams7 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams7 : null;
                if (eVar3 != null) {
                    eVar3.setMarginEnd(iX2);
                }
                in.swiggy.android.commonsui.ui.databinding.f fVar14 = this.T;
                if (fVar14 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                DlsTextView dlsTextView2 = fVar14.A;
                dlsTextView2.setLayoutParams(dlsTextView2.getLayoutParams());
            }
            if (bundleV3.containsKey("titleLineHeight")) {
                int iApplyDimension = (int) TypedValue.applyDimension(2, bundleV3.getInt("titleLineHeight"), getResources().getDisplayMetrics());
                in.swiggy.android.commonsui.ui.databinding.f fVar15 = this.T;
                if (fVar15 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar15.B.setLineHeight(iApplyDimension);
            }
            if (bundleV3.containsKey("subtitleMarginTop")) {
                float f2 = getResources().getDisplayMetrics().density;
                in.swiggy.android.commonsui.ui.databinding.f fVar16 = this.T;
                if (fVar16 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams8 = fVar16.A.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.topMargin = (int) (bundleV3.getInt("subtitleMarginTop") * f2);
                }
            }
            if (bundleV3.containsKey("buttonMarginTop")) {
                int iX3 = x1(bundleV3.getInt("buttonMarginTop"));
                in.swiggy.android.commonsui.ui.databinding.f fVar17 = this.T;
                if (fVar17 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams9 = fVar17.F.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.topMargin = iX3;
                }
                in.swiggy.android.commonsui.ui.databinding.f fVar18 = this.T;
                if (fVar18 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams10 = fVar18.D.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
                if (marginLayoutParams5 != null) {
                    marginLayoutParams5.topMargin = iX3;
                }
                in.swiggy.android.commonsui.ui.databinding.f fVar19 = this.T;
                if (fVar19 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams11 = fVar19.H.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams11 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams11 : null;
                if (marginLayoutParams6 != null) {
                    marginLayoutParams6.topMargin = iX3;
                }
            }
            if (bundleV3.containsKey("contentHorizontalPadding")) {
                int iX4 = x1(bundleV3.getInt("contentHorizontalPadding", 16));
                in.swiggy.android.commonsui.ui.databinding.f fVar20 = this.T;
                if (fVar20 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams12 = fVar20.F.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams12 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams12 : null;
                if (marginLayoutParams7 != null) {
                    marginLayoutParams7.setMarginEnd(iX4);
                }
                in.swiggy.android.commonsui.ui.databinding.f fVar21 = this.T;
                if (fVar21 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams13 = fVar21.H.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams13 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams13 : null;
                if (marginLayoutParams8 != null) {
                    marginLayoutParams8.setMarginEnd(iX4);
                }
            }
            if (bundleV3.containsKey("buttonGap")) {
                in.swiggy.android.commonsui.ui.databinding.f fVar22 = this.T;
                if (fVar22 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams14 = fVar22.D.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams14 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams14 : null;
                if (marginLayoutParams9 != null) {
                    marginLayoutParams9.setMarginEnd(x1(bundleV3.getInt("buttonGap")));
                }
            }
            Serializable serializable = bundleV3.getSerializable("buttonSize");
            NormalButtonSize normalButtonSize = serializable instanceof NormalButtonSize ? (NormalButtonSize) serializable : null;
            if (normalButtonSize != null) {
                in.swiggy.android.commonsui.ui.databinding.f fVar23 = this.T;
                if (fVar23 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar23.F.setButtonSize(normalButtonSize);
                in.swiggy.android.commonsui.ui.databinding.f fVar24 = this.T;
                if (fVar24 == null) {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
                fVar24.D.setButtonSize(normalButtonSize);
                in.swiggy.android.commonsui.ui.databinding.f fVar25 = this.T;
                if (fVar25 != null) {
                    fVar25.G.setButtonSize(normalButtonSize);
                } else {
                    Intrinsics.l("customDialogBinding");
                    throw null;
                }
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment
    public View u1(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        Dialog dialog;
        Window window;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("themeType")) {
            i2 = q.Theme_Swiggy_Storefront_Light;
        } else {
            Bundle arguments2 = getArguments();
            Serializable serializable = arguments2 != null ? arguments2.getSerializable("themeType") : null;
            ThemeType themeType = serializable instanceof ThemeType ? (ThemeType) serializable : null;
            if (themeType == ThemeType.TOING) {
                i2 = q.Theme_Swiggy_Storefront_Toing;
            } else {
                i2 = themeType == ThemeType.POP ? q.Theme_Swiggy_Storefront_Pop : q.Theme_Swiggy_Storefront_Light;
            }
        }
        int i3 = 0;
        z zVarD = androidx.databinding.h.d(layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2)), in.swiggy.android.commonsui.ui.l.custom_dialog_v4_layout, viewGroup, false, null);
        zVarD.getClass();
        in.swiggy.android.commonsui.ui.databinding.f fVar = (in.swiggy.android.commonsui.ui.databinding.f) zVarD;
        this.T = fVar;
        i iVar = this.U;
        if (iVar == null) {
            Intrinsics.l("customDialogViewModel");
            throw null;
        }
        fVar.N(225, iVar);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        i iVar2 = this.U;
        if (iVar2 == null) {
            Intrinsics.l("customDialogViewModel");
            throw null;
        }
        if (iVar2.f32452l && (dialog = getDialog()) != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setOnKeyListener(new d(this, i3));
        }
        in.swiggy.android.commonsui.ui.databinding.f fVar2 = this.T;
        if (fVar2 != null) {
            return fVar2.f10142e;
        }
        Intrinsics.l("customDialogBinding");
        throw null;
    }

    public final int x1(int i2) {
        return (int) (i2 * getResources().getDisplayMetrics().density);
    }

    public final void y1(CharSequence charSequence) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putCharSequence("dialogMessageString", charSequence);
        }
    }

    public final void z1(int i2, int i3, String str) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("headerImageUrl", str);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putInt("headerImageWidth", i2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.putInt("headerImageHeight", i3);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment
    public final void w1() {
    }
}
