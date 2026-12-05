package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.SettingsProvider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23193a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23194c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f23193a = i2;
        this.b = obj;
        this.f23194c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23193a;
        Object obj = this.f23194c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((CrashlyticsController) obj2).lambda$openSession$1((String) obj);
                break;
            default:
                ((CrashlyticsCore) obj2).lambda$doBackgroundInitializationAsync$0((SettingsProvider) obj);
                break;
        }
    }
}
