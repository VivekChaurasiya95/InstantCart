package in.swiggy.android.feature.rating.ui;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.google.android.material.bottomsheet.g;
import in.swiggy.android.commonapp.databinding.b6;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.feature.rating.viewmodel.f;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/rating/ui/RatingBottomSheetDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/rating/viewmodel/f;", "Lin/swiggy/android/commonapp/databinding/b6;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingBottomSheetDialogFragment extends BaseBottomSheetDialogFragment<f, b6> {
    public static final /* synthetic */ int a2 = 0;
    public ValueAnimator Z1;

    public RatingBottomSheetDialogFragment() {
        super(i.rating_half_card_layout, q.a(f.class));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) throws JSONException {
        dialogInterface.getClass();
        ((f) E1()).Y3(false);
        dismiss();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Window.Callback callback;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        int i2 = 1;
        if (window != null && (callback = window.getCallback()) != null) {
            window.setCallback(new in.swiggy.android.feature.rating.sampling.ui.f(callback, (g) dialogOnCreateDialog, this, 1));
        }
        dialogOnCreateDialog.setOnShowListener(new in.swiggy.android.feature.rating.sampling.ui.a((g) dialogOnCreateDialog, this, i2));
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.e(6, null, BusinessLine.Instamart)));
        this.P = false;
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.Z1 = null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("order_id")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        String[] stringArray = arguments2 != null ? arguments2.getStringArray("rating_type") : null;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("rate_source")) == null) {
            string2 = "rating_bottom_sheet";
        }
        ((f) E1()).W3(string, stringArray, string2, false);
        final int i2 = 0;
        ((b6) D1()).w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.rating.ui.c
            public final /* synthetic */ RatingBottomSheetDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                int i3 = i2;
                RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RatingBottomSheetDialogFragment.a2;
                        ((f) ratingBottomSheetDialogFragment.E1()).Z3();
                        ((f) ratingBottomSheetDialogFragment.E1()).Y3(false);
                        ratingBottomSheetDialogFragment.dismiss();
                        break;
                    default:
                        int i5 = RatingBottomSheetDialogFragment.a2;
                        if (((f) ratingBottomSheetDialogFragment.E1()).t.b) {
                            ((f) ratingBottomSheetDialogFragment.E1()).Y3(true);
                            ratingBottomSheetDialogFragment.dismiss();
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        ((b6) D1()).F.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.rating.ui.c
            public final /* synthetic */ RatingBottomSheetDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                int i4 = i3;
                RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = RatingBottomSheetDialogFragment.a2;
                        ((f) ratingBottomSheetDialogFragment.E1()).Z3();
                        ((f) ratingBottomSheetDialogFragment.E1()).Y3(false);
                        ratingBottomSheetDialogFragment.dismiss();
                        break;
                    default:
                        int i6 = RatingBottomSheetDialogFragment.a2;
                        if (((f) ratingBottomSheetDialogFragment.E1()).t.b) {
                            ((f) ratingBottomSheetDialogFragment.E1()).Y3(true);
                            ratingBottomSheetDialogFragment.dismiss();
                        }
                        break;
                }
            }
        });
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return null;
    }
}
