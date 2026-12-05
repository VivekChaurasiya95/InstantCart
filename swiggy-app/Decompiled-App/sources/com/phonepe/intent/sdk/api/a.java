package com.phonepe.intent.sdk.api;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements RequestCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25349a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f25349a = i2;
        this.b = obj;
    }

    @Override // com.phonepe.intent.sdk.api.RequestCallback
    public final void onResponse(String str) {
        int i2 = this.f25349a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                PhonePe.irjuc((ShowPhonePeCallback) obj, str);
                break;
            case 1:
                PhonePe.irjuc((ShouldShowMandateCallback) obj, str);
                break;
            default:
                PhonePe.irjuc((CheckPhonePeAvailabilityCallback) obj, str);
                break;
        }
    }
}
