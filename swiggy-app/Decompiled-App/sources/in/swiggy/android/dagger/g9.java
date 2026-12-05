package in.swiggy.android.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class g9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f39679a;
    public final /* synthetic */ j9 b;

    public g9(AppCompatActivity appCompatActivity, j9 j9Var) {
        this.f39679a = appCompatActivity;
        this.b = j9Var;
    }

    public final boolean a(ToolTipTargetData toolTipTargetData, Function0 function0) {
        toolTipTargetData.getClass();
        FragmentManager supportFragmentManager = this.f39679a.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (!supportFragmentManager.isDestroyed() && !supportFragmentManager.isStateSaved() && supportFragmentManager.findFragmentByTag("ExclusivityCommsBottomSheetFragment") == null) {
            String str = TooltipHighlightFragment.C0;
            if (supportFragmentManager.findFragmentByTag(str) == null) {
                TooltipHighlightFragment tooltipHighlightFragmentH = in.swiggy.android.nux.fragments.b.H(toolTipTargetData);
                tooltipHighlightFragmentH.T = function0;
                tooltipHighlightFragmentH.A0 = true;
                tooltipHighlightFragmentH.Q = this.b;
                in.swiggy.android.dodineoutwidgets.di.a.M(tooltipHighlightFragmentH, supportFragmentManager, str, false);
                return true;
            }
        }
        return false;
    }
}
