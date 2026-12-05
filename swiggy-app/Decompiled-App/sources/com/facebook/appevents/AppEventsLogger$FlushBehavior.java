package com.facebook.appevents;

import com.amazon.identity.auth.device.authorization.RegionUtil;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/facebook/appevents/AppEventsLogger$FlushBehavior", "", "Lcom/facebook/appevents/AppEventsLogger$FlushBehavior;", "<init>", "(Ljava/lang/String;I)V", RegionUtil.REGION_STRING_AUTO, "EXPLICIT_ONLY", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum AppEventsLogger$FlushBehavior {
    AUTO,
    EXPLICIT_ONLY
}
