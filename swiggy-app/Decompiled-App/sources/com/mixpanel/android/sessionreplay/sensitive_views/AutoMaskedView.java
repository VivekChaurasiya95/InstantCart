package com.mixpanel.android.sessionreplay.sensitive_views;

import in.swiggy.android.deeplinks.processor.CopyTextLinkProcessor;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mixpanel/android/sessionreplay/sensitive_views/AutoMaskedView;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "com/mixpanel/android/sessionreplay/sensitive_views/a", CopyTextLinkProcessor.CLIPBOARD_COPY_TAG, "Image", "Web", "mixpanel-android-session-replay_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum AutoMaskedView {
    Text,
    Image,
    Web;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
