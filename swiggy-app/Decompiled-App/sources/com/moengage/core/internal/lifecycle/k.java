package com.moengage.core.internal.lifecycle;

import android.content.Context;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.vegmode.VegModeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24165a;
    public final /* synthetic */ Context b;

    public /* synthetic */ k(Context context, int i2) {
        this.f24165a = i2;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24165a;
        Context context = this.b;
        switch (i2) {
            case 0:
                m.a(context);
                return Unit.f87273a;
            case 1:
                return Boolean.valueOf((context.getResources().getConfiguration().screenLayout & 15) >= 4);
            case 2:
                return LaunchSafeFeatureFlags.flagUpdateStorage_delegate$lambda$0(context);
            case 3:
                return LaunchSafeFeatureFlags.appLaunchStorage_delegate$lambda$0(context);
            case 4:
                return context.getSharedPreferences("pref_loyalty_store", 0);
            case 5:
                int i3 = BaseAddressSelectorItem.p;
                return Float.valueOf(kotlin.jvm.internal.m.T(context, in.swiggy.android.dls.f.cornerRadiusXS));
            case 6:
                int i4 = VegModeView.f82245i;
                return Float.valueOf(kotlin.jvm.internal.m.T(context, in.swiggy.android.dls.f.cornerRadiusS));
            default:
                int i5 = VegModeView.f82245i;
                return Integer.valueOf(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorPositive));
        }
    }
}
