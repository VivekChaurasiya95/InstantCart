package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import androidx.camera.camera2.internal.i;
import androidx.work.impl.model.z;
import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f16783a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(HexAttribute.HEX_ATTR_THREAD_PRI)).intValue();
        int i2 = intent.getExtras().getInt("attemptNumber");
        r.b(context);
        z zVarA = j.a();
        zVarA.N(queryParameter);
        zVarA.S(com.google.android.datatransport.runtime.util.a.valueOf(iIntValue));
        if (queryParameter2 != null) {
            zVarA.f12685c = Base64.decode(queryParameter2, 0);
        }
        t tVar = r.a().f16770d;
        ((Executor) tVar.f16684e).execute(new f(tVar, zVarA.e(), i2, new i(12)));
    }
}
