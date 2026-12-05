package com.newrelic.agent.android.sessionReplay;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24925a;
    public final /* synthetic */ MobileSessionReplayConfiguration b;

    public /* synthetic */ c(MobileSessionReplayConfiguration mobileSessionReplayConfiguration, int i2) {
        this.f24925a = i2;
        this.b = mobileSessionReplayConfiguration;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f24925a;
        MobileSessionReplayConfiguration mobileSessionReplayConfiguration = this.b;
        MobileSessionReplayConfiguration.CustomMaskingRule customMaskingRule = (MobileSessionReplayConfiguration.CustomMaskingRule) obj;
        switch (i2) {
            case 0:
                mobileSessionReplayConfiguration.lambda$getUnMaskedViewTags$1(customMaskingRule);
                break;
            default:
                mobileSessionReplayConfiguration.lambda$getMaskedViewTags$0(customMaskingRule);
                break;
        }
    }
}
