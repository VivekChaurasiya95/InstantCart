package in.swiggy.android.swiggylynx.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.utils.AppType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/HelpOverlayCustomDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Companion", "in/swiggy/android/swiggylynx/ui/b", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class HelpOverlayCustomDialogFragment extends DialogFragment implements TraceFieldInterface {

    @NotNull
    public static final b Companion = new b();
    public in.swiggy.android.swiggylynx.databinding.c N;
    public in.swiggy.android.commons.utils.a O;
    public boolean P = true;

    public static Unit u1(HelpOverlayCustomDialogFragment helpOverlayCustomDialogFragment) {
        Window window;
        Window window2;
        WindowManager windowManager;
        Display defaultDisplay;
        super.onStart();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = helpOverlayCustomDialogFragment.getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        Dialog dialog = helpOverlayCustomDialogFragment.getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout((int) (((double) displayMetrics.widthPixels) * 0.85d), -2);
        }
        Dialog dialog2 = helpOverlayCustomDialogFragment.getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawableResource(in.swiggy.android.commonsui.ui.f.transparent);
        }
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AppType appTypeA;
        try {
            TraceMachine.enterMethod(null, "HelpOverlayCustomDialogFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "HelpOverlayCustomDialogFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        in.swiggy.android.commons.utils.a aVar = this.O;
        if (aVar == null || (appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a()) == null) {
            appTypeA = AppType.Swiggy;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.f(6, appTypeA, null)));
        int i2 = in.swiggy.android.swiggylynx.databinding.c.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        in.swiggy.android.swiggylynx.databinding.c cVar = (in.swiggy.android.swiggylynx.databinding.c) androidx.databinding.z.s(layoutInflaterCloneInContext, in.swiggy.android.swiggylynx.f.overlay_custom_dialog_layout, viewGroup, false, null);
        cVar.getClass();
        this.N = cVar;
        View view = cVar.f10142e;
        view.getClass();
        TraceMachine.exitMethod();
        return view;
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
        in.swiggy.android.swiggylynx.databinding.c cVar = this.N;
        if (cVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i2 = 0;
        cVar.w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.swiggylynx.ui.a
            public final /* synthetic */ HelpOverlayCustomDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Context applicationContext;
                FragmentActivity activity;
                int i3 = i2;
                HelpOverlayCustomDialogFragment helpOverlayCustomDialogFragment = this.b;
                switch (i3) {
                    case 0:
                        helpOverlayCustomDialogFragment.v1();
                        break;
                    case 1:
                        helpOverlayCustomDialogFragment.v1();
                        break;
                    default:
                        helpOverlayCustomDialogFragment.dismissAllowingStateLoss();
                        if (helpOverlayCustomDialogFragment.P && (activity = helpOverlayCustomDialogFragment.getActivity()) != null) {
                            activity.finish();
                        }
                        FragmentActivity activity2 = helpOverlayCustomDialogFragment.getActivity();
                        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + ((activity2 == null || (applicationContext = activity2.getApplicationContext()) == null) ? null : applicationContext.getPackageName())));
                        FragmentActivity activity3 = helpOverlayCustomDialogFragment.getActivity();
                        if (activity3 != null) {
                            activity3.startActivity(intent);
                        }
                        break;
                }
            }
        });
        in.swiggy.android.swiggylynx.databinding.c cVar2 = this.N;
        if (cVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i3 = 1;
        cVar2.y.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.swiggylynx.ui.a
            public final /* synthetic */ HelpOverlayCustomDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Context applicationContext;
                FragmentActivity activity;
                int i4 = i3;
                HelpOverlayCustomDialogFragment helpOverlayCustomDialogFragment = this.b;
                switch (i4) {
                    case 0:
                        helpOverlayCustomDialogFragment.v1();
                        break;
                    case 1:
                        helpOverlayCustomDialogFragment.v1();
                        break;
                    default:
                        helpOverlayCustomDialogFragment.dismissAllowingStateLoss();
                        if (helpOverlayCustomDialogFragment.P && (activity = helpOverlayCustomDialogFragment.getActivity()) != null) {
                            activity.finish();
                        }
                        FragmentActivity activity2 = helpOverlayCustomDialogFragment.getActivity();
                        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + ((activity2 == null || (applicationContext = activity2.getApplicationContext()) == null) ? null : applicationContext.getPackageName())));
                        FragmentActivity activity3 = helpOverlayCustomDialogFragment.getActivity();
                        if (activity3 != null) {
                            activity3.startActivity(intent);
                        }
                        break;
                }
            }
        });
        in.swiggy.android.swiggylynx.databinding.c cVar3 = this.N;
        if (cVar3 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i4 = 2;
        cVar3.x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.swiggylynx.ui.a
            public final /* synthetic */ HelpOverlayCustomDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Context applicationContext;
                FragmentActivity activity;
                int i5 = i4;
                HelpOverlayCustomDialogFragment helpOverlayCustomDialogFragment = this.b;
                switch (i5) {
                    case 0:
                        helpOverlayCustomDialogFragment.v1();
                        break;
                    case 1:
                        helpOverlayCustomDialogFragment.v1();
                        break;
                    default:
                        helpOverlayCustomDialogFragment.dismissAllowingStateLoss();
                        if (helpOverlayCustomDialogFragment.P && (activity = helpOverlayCustomDialogFragment.getActivity()) != null) {
                            activity.finish();
                        }
                        FragmentActivity activity2 = helpOverlayCustomDialogFragment.getActivity();
                        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + ((activity2 == null || (applicationContext = activity2.getApplicationContext()) == null) ? null : applicationContext.getPackageName())));
                        FragmentActivity activity3 = helpOverlayCustomDialogFragment.getActivity();
                        if (activity3 != null) {
                            activity3.startActivity(intent);
                        }
                        break;
                }
            }
        });
    }

    public final void v1() {
        FragmentActivity activity;
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(getActivity());
        int i2 = sharedPreferencesF.getInt("chat_open_count", 0);
        if (this.P) {
            SharedPreferences.Editor editorEdit = sharedPreferencesF.edit();
            editorEdit.putInt("chat_open_count", i2 + 1);
            editorEdit.apply();
        }
        dismissAllowingStateLoss();
        if (!this.P || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }
}
