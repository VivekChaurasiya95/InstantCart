package com.payu.payuanalytics.analytics.manager;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25213a;
    public final /* synthetic */ AnalyticsDataManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f25214c;

    public /* synthetic */ b(AnalyticsDataManager analyticsDataManager, String str, int i2) {
        this.f25213a = i2;
        this.b = analyticsDataManager;
        this.f25214c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f25213a;
        String str = this.f25214c;
        AnalyticsDataManager analyticsDataManager = this.b;
        switch (i2) {
            case 0:
                AnalyticsDataManager.b(analyticsDataManager, str);
                break;
            default:
                AnalyticsDataManager.a(analyticsDataManager, str);
                break;
        }
    }
}
