package in.swiggy.android.track.remindNudge;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import dagger.android.support.DaggerDialogFragment;
import defpackage.w;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.u;
import in.swiggy.android.track.o;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/track/remindNudge/RemindNudgeBottomSheetFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RemindNudgeBottomSheetFragment extends DaggerDialogFragment {
    public static final /* synthetic */ k[] S;
    public final in.swiggy.android.mvvm.utils.c O = new in.swiggy.android.mvvm.utils.c(this);
    public u P;
    public final Lazy Q;
    public in.swiggy.android.track.v4.repository.e R;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RemindNudgeBottomSheetFragment.class, "callback", "getCallback()Lin/swiggy/android/track/remindNudge/RemindNudgeBottomSheetCallback;", 0);
        q.f87457a.getClass();
        S = new k[]{propertyReference1Impl};
    }

    public RemindNudgeBottomSheetFragment() {
        f fVar = new f(this, q.a(a.class), this);
        Lazy lazy = p.f32020a;
        this.Q = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) fVar);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, o.BottomSheetDialogStyle);
        HalfCardInfoData halfCardInfoData = null;
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                halfCardInfoData = (HalfCardInfoData) arguments.getParcelable("cardInfo", HalfCardInfoData.class);
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                halfCardInfoData = (HalfCardInfoData) arguments2.getParcelable("cardInfo");
            }
        }
        if (halfCardInfoData == null) {
            dismiss();
            return;
        }
        a aVar = (a) this.Q.getF87262a();
        aVar.getClass();
        aVar.f66394e = halfCardInfoData;
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'").format(new Date());
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f66393d;
        String str2 = aVar.f66394e.f66389c;
        if (str2 == null) {
            str2 = "-";
        }
        aVar.f66393d.a(aVar2.f(9999, "track_v3", "impression-track-popup-widget", str2, w.D("{\"currentTime\": \"", str, "\"}")));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new c(this, 1), true, -1730590997));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        try {
            super.onStart();
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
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
}
