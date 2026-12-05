package in.swiggy.android.accounts.partnerRewards;

import in.swiggy.android.accounts.components.ui.header.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.account.partnerRewards.c;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f29632a = s.a(new e(10));

    public static c a(IFeatureFlags iFeatureFlags, String str, String str2) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue(str);
        if (value != null) {
            str2 = value;
        }
        try {
            r rVar = f29632a;
            rVar.getClass();
            return (c) rVar.b(str2, c.Companion.serializer());
        } catch (Exception e2) {
            w.l("PartnerRewardUtils", e2);
            return null;
        }
    }
}
