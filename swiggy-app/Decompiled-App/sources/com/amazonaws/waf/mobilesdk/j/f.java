package com.amazonaws.waf.mobilesdk.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.format.DateUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import com.newrelic.agent.android.aei.AEITraceReporter;
import in.swiggy.android.analytics.newrelic.h;
import in.swiggy.android.commons.utils.w;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventStorage;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14874a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f14874a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f14874a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((SDKError) obj).getMetricName();
            case 1:
                return ((CrashlyticsCore) obj).lambda$checkForPreviousCrash$10();
            case 2:
                return ((RemoteConfigComponent) obj).getDefault();
            case 3:
                return ((ConfigStorageClient) obj).read();
            case 4:
                return ((AEITraceReporter) obj).lambda$new$0();
            case 5:
                in.swiggy.android.commons.room.f fVar = (in.swiggy.android.commons.room.f) obj;
                SharedPreferences sharedPreferences = fVar.b;
                String str = in.swiggy.android.commons.room.f.f31913c;
                if (!(sharedPreferences.contains(str) ? DateUtils.isToday(sharedPreferences.getLong(str, 0L)) : false)) {
                    ((Number) androidx.room.util.a.e(fVar.f31915a.x().f31910a, false, true, new h(4))).intValue();
                    sharedPreferences.edit().putLong(str, System.currentTimeMillis()).apply();
                }
                return Boolean.TRUE;
            case 6:
                try {
                    in.swiggy.android.networkutils.c.f60313h = Integer.parseInt(in.swiggy.android.feature.logout.a.F((Context) obj).getString("android_poor_connection_trigger_barrier", "5"));
                    break;
                } catch (Exception e2) {
                    in.swiggy.android.networkutils.c.f60313h = Integer.parseInt("5");
                    w.l("c", e2);
                }
                return Boolean.TRUE;
            case 7:
                SharedPreferences.Editor editorEdit = ((in.swiggy.android.repositories.saveablecontexts.h) obj).b.edit();
                editorEdit.getClass();
                editorEdit.remove("xp_experiment.PRODUCTION");
                editorEdit.apply();
                return Unit.f87273a;
            case 8:
                in.swiggy.android.swiggylocation.persistable.a aVar = (in.swiggy.android.swiggylocation.persistable.a) obj;
                SharedPreferences.Editor editorEdit2 = aVar.b.edit();
                editorEdit2.getClass();
                editorEdit2.remove(aVar.d());
                editorEdit2.apply();
                return Unit.f87273a;
            default:
                ((CommonEventStorage) obj).f85403a.x().b();
                return new Object();
        }
    }
}
