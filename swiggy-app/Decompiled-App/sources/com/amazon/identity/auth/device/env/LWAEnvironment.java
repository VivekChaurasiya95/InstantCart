package com.amazon.identity.auth.device.env;

import android.content.Context;
import com.amazon.identity.auth.device.authorization.Stage;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import h.a;
import h.b;

/* JADX INFO: loaded from: classes3.dex */
public class LWAEnvironment {
    public static synchronized a getEndpointDomainBuilder(Context context, AppInfo appInfo) {
        b bVar;
        bVar = new b(context, appInfo);
        bVar.f27486a = Stage.PROD;
        return bVar;
    }
}
