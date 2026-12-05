package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f54415a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f54416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ToolTipTargetData f54417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f54418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f54419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.concurrent.futures.q f54420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f54421h;

    public q1(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, boolean z) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f54415a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f54416c = z;
    }

    public final LabelViewAttributes a() {
        LabelViewAttributes labelViewAttributes = new LabelViewAttributes(0, 0, 0, 0);
        View view = this.f54418e;
        if (view == null) {
            return labelViewAttributes;
        }
        in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q(view);
        return new LabelViewAttributes(eVarQ.f32302a, eVarQ.b, eVarQ.f32303c, eVarQ.f32304d);
    }

    public final void b(boolean z) {
        View view;
        try {
            if (!z) {
                androidx.concurrent.futures.q qVar = this.f54420g;
                if (qVar != null) {
                    kotlinx.coroutines.n.h(qVar, null);
                }
                this.f54420g = null;
                return;
            }
            boolean z2 = this.f54416c;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            u.f54449i = z2;
            if (z2 && ((view = this.f54418e) == null || !view.hasWindowFocus())) {
                u.D();
                return;
            }
            if (this.f54420g == null) {
                androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
                this.f54420g = qVarA;
                kotlinx.coroutines.n.w(qVarA, null, null, new TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1(this, z2, qVarA, null), 3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(View view, ToolTipTargetData toolTipTargetData, Function1 function1) {
        toolTipTargetData.getClass();
        this.f54418e = view;
        this.f54419f = function1;
        this.f54417d = toolTipTargetData;
        this.f54421h = null;
    }
}
