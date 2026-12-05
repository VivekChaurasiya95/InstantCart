package com.moe.pushlibrary.activities;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23841a;
    public final /* synthetic */ MoEActivity b;

    public /* synthetic */ a(MoEActivity moEActivity, int i2) {
        this.f23841a = i2;
        this.b = moEActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23841a;
        MoEActivity moEActivity = this.b;
        switch (i2) {
            case 0:
                return MoEActivity.onCreate$lambda$0(moEActivity);
            case 1:
                return MoEActivity.onCreate$lambda$1(moEActivity);
            case 2:
                return MoEActivity.onCreate$lambda$3(moEActivity);
            case 3:
                return MoEActivity.onCreate$lambda$4(moEActivity);
            default:
                return MoEActivity.AnonymousClass4.shouldOverrideUrlLoading$lambda$1(moEActivity);
        }
    }
}
