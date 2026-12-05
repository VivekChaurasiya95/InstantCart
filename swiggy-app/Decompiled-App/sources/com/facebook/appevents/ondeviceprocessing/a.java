package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import android.content.SharedPreferences;
import in.juspay.hypersdk.analytics.LogManager;
import java.util.Set;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16207a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16208c;

    public /* synthetic */ a(Context context, int i2, String str) {
        this.f16207a = i2;
        this.b = context;
        this.f16208c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f16212a;
        int i2 = this.f16207a;
        String str = this.f16208c;
        Context context = this.b;
        switch (i2) {
            case 0:
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (!set.contains(b.class)) {
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                        String strConcat = str.concat("pingForOnDevice");
                        if (sharedPreferences.getLong(strConcat, 0L) == 0) {
                            if (!set.contains(e.class)) {
                                try {
                                    eVar.b(RemoteServiceWrapper$EventType.MOBILE_APP_INSTALL, str, EmptyList.f87280a);
                                } catch (Throwable th) {
                                    com.facebook.internal.instrument.crashshield.a.a(th, e.class);
                                }
                            }
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putLong(strConcat, System.currentTimeMillis());
                            editorEdit.apply();
                        }
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, b.class);
                        return;
                    }
                    break;
                }
                break;
            default:
                LogManager.Companion.registerWorkspace$lambda$2(context, str);
                break;
        }
    }
}
