package com.google.firebase;

import android.content.Context;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23149a = 1;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23150c;

    public /* synthetic */ a(Context context, String str) {
        this.b = context;
        this.f23150c = str;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        int i2 = this.f23149a;
        Object obj = this.f23150c;
        Context context = this.b;
        switch (i2) {
            case 0:
                return ((FirebaseApp) obj).lambda$new$0(context);
            default:
                return DefaultHeartBeatController.lambda$new$2(context, (String) obj);
        }
    }

    public /* synthetic */ a(FirebaseApp firebaseApp, Context context) {
        this.f23150c = firebaseApp;
        this.b = context;
    }
}
