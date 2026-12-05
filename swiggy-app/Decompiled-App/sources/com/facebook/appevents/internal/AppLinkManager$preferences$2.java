package com.facebook.appevents.internal;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppLinkManager$preferences$2 extends Lambda implements Function0<SharedPreferences> {
    public static final AppLinkManager$preferences$2 b = new AppLinkManager$preferences$2(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return com.facebook.k.a().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
    }
}
