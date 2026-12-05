package in.swiggy.android.overlays.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.overlays.f;
import in.swiggy.android.overlays.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/overlays/dialog/AppRatingDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "in/swiggy/android/restaurantlistingpage/repeatitems/e", "overlays"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class AppRatingDialog extends DialogFragment implements TraceFieldInterface {
    public Function0 N;
    public Function0 O;

    public static Unit u1(AppRatingDialog appRatingDialog) {
        Window window;
        super.onStart();
        Dialog dialog = appRatingDialog.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout((int) (((double) appRatingDialog.getResources().getDisplayMetrics().widthPixels) * 0.85d), -2);
        }
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "AppRatingDialog#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "AppRatingDialog#onCreateView", null);
        }
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(g.dialog_app_rating, viewGroup, false);
        viewInflate.getClass();
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.N = null;
        this.O = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            u1(this);
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        DlsTextView dlsTextView = (DlsTextView) view.findViewById(f.tv_rating_title);
        Bundle arguments = getArguments();
        dlsTextView.setText(arguments != null ? arguments.getString("arg_title") : null);
        DlsTextView dlsTextView2 = (DlsTextView) view.findViewById(f.tv_rating_subtitle);
        Bundle arguments2 = getArguments();
        dlsTextView2.setText(arguments2 != null ? arguments2.getString("arg_subtitle") : null);
        DlsTextView dlsTextView3 = (DlsTextView) view.findViewById(f.tv_btn_yes);
        Bundle arguments3 = getArguments();
        dlsTextView3.setText(arguments3 != null ? arguments3.getString("arg_yes_text") : null);
        DlsTextView dlsTextView4 = (DlsTextView) view.findViewById(f.tv_btn_no);
        Bundle arguments4 = getArguments();
        dlsTextView4.setText(arguments4 != null ? arguments4.getString("arg_no_text") : null);
        final int i2 = 0;
        view.findViewById(f.btn_rating_yes).setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.overlays.dialog.a
            public final /* synthetic */ AppRatingDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                AppRatingDialog appRatingDialog = this.b;
                switch (i3) {
                    case 0:
                        Function0 function0 = appRatingDialog.N;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        appRatingDialog.dismiss();
                        break;
                    default:
                        Function0 function1 = appRatingDialog.O;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        appRatingDialog.dismiss();
                        break;
                }
            }
        });
        final int i3 = 1;
        view.findViewById(f.btn_rating_no).setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.overlays.dialog.a
            public final /* synthetic */ AppRatingDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                AppRatingDialog appRatingDialog = this.b;
                switch (i4) {
                    case 0:
                        Function0 function0 = appRatingDialog.N;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        appRatingDialog.dismiss();
                        break;
                    default:
                        Function0 function1 = appRatingDialog.O;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        appRatingDialog.dismiss();
                        break;
                }
            }
        });
    }
}
