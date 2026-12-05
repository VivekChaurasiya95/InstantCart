package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54373a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f54374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f54375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f54376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f54377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f54378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f54379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ToolTipTargetData f54380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f54381j;

    public l0(String str, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.a aVar, Function1 function1, boolean z, ArrayList arrayList) {
        arrayList.getClass();
        this.f54373a = str;
        this.b = kVar;
        this.f54374c = iFeatureFlags;
        this.f54375d = sharedPreferences;
        this.f54376e = aVar;
        this.f54377f = function1;
        this.f54378g = z;
        this.f54379h = arrayList;
        this.f54381j = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 24));
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        ToolTipTargetData toolTipTargetData = this.f54380i;
        if (toolTipTargetData != null) {
            q1 q1Var = (q1) this.f54381j.getF87262a();
            q1Var.c(toolTipTargetData.a(), toolTipTargetData, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 16));
            u.f54447g = false;
            if (u.f54446f) {
                return;
            }
            q1Var.b(true);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        if (this.f54380i != null) {
            ((q1) this.f54381j.getF87262a()).b(false);
            if (u.f54445e) {
                this.f54377f.invoke(i0.f54361a);
            }
        }
    }
}
