package com.moengage.core.internal.data.reports.work;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.gestures.h;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.j;
import com.moengage.core.internal.logger.g;
import in.juspay.hyper.constants.LogCategory;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moengage/core/internal/data/reports/work/DataSyncWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DataSyncWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f24049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WorkerParameters f24050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSyncWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f24049e = context;
        this.f24050f = workerParameters;
        this.f24051g = "Core_DataSyncWorker";
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        ReportSyncTriggerPoint reportSyncTriggerPointValueOf;
        WorkerParameters workerParameters = this.f24050f;
        final int i2 = 1;
        int i3 = 7;
        final int i4 = 0;
        try {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.work.a
                public final /* synthetic */ DataSyncWorker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i5 = i4;
                    DataSyncWorker dataSyncWorker = this.b;
                    switch (i5) {
                        case 0:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync worker triggered.";
                            break;
                        case 1:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync aborted, sync type missing.";
                            break;
                        case 2:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync aborted, trigger point missing.";
                            break;
                        case 3:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork() : Scheduling background sync if required.";
                            break;
                        case 4:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): ";
                            break;
                        default:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync worker completed.";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 7);
            androidx.work.g gVar = workerParameters.b;
            gVar.getClass();
            String strB = gVar.b("sync_type");
            if (strB == null) {
                com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.work.a
                    public final /* synthetic */ DataSyncWorker b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sb;
                        String str;
                        String str2;
                        int i5 = i2;
                        DataSyncWorker dataSyncWorker = this.b;
                        switch (i5) {
                            case 0:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync worker triggered.";
                                break;
                            case 1:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync aborted, sync type missing.";
                                break;
                            case 2:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync aborted, trigger point missing.";
                                break;
                            case 3:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork() : Scheduling background sync if required.";
                                break;
                            case 4:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): ";
                                break;
                            default:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync worker completed.";
                                break;
                        }
                        return l.v(sb, str, str2);
                    }
                }, 7);
                return p.b();
            }
            String strB2 = gVar.b("trigger_point");
            if (strB2 != null && (reportSyncTriggerPointValueOf = ReportSyncTriggerPoint.valueOf(strB2)) != null) {
                com.moengage.firebase.a.q(0, null, null, new h(i3, this, strB, reportSyncTriggerPointValueOf), 7);
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                j.b(applicationContext, null);
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                Context applicationContext2 = getApplicationContext();
                applicationContext2.getClass();
                boolean zA = r.a(applicationContext2, strB, reportSyncTriggerPointValueOf);
                Context context = this.f24049e;
                if (!zA) {
                    androidx.work.g gVar2 = workerParameters.b;
                    gVar2.getClass();
                    Object obj = gVar2.f12390a.get("ATTEMPT_COUNT");
                    r.g(context, ((Number) (obj instanceof Integer ? obj : -1)).intValue());
                }
                if (strB.equals("SYNC_TYPE_PERIODIC_BACKGROUND_SYNC") || strB.equals("SYNC_TYPE_BACKGROUND_MODE_PERIODIC_SYNC")) {
                    final int i5 = 3;
                    com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.work.a
                        public final /* synthetic */ DataSyncWorker b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            StringBuilder sb;
                            String str;
                            String str2;
                            int i6 = i5;
                            DataSyncWorker dataSyncWorker = this.b;
                            switch (i6) {
                                case 0:
                                    sb = new StringBuilder();
                                    str = dataSyncWorker.f24051g;
                                    str2 = " doWork(): Data sync worker triggered.";
                                    break;
                                case 1:
                                    sb = new StringBuilder();
                                    str = dataSyncWorker.f24051g;
                                    str2 = " doWork(): Data sync aborted, sync type missing.";
                                    break;
                                case 2:
                                    sb = new StringBuilder();
                                    str = dataSyncWorker.f24051g;
                                    str2 = " doWork(): Data sync aborted, trigger point missing.";
                                    break;
                                case 3:
                                    sb = new StringBuilder();
                                    str = dataSyncWorker.f24051g;
                                    str2 = " doWork() : Scheduling background sync if required.";
                                    break;
                                case 4:
                                    sb = new StringBuilder();
                                    str = dataSyncWorker.f24051g;
                                    str2 = " doWork(): ";
                                    break;
                                default:
                                    sb = new StringBuilder();
                                    str = dataSyncWorker.f24051g;
                                    str2 = " doWork(): Data sync worker completed.";
                                    break;
                            }
                            return l.v(sb, str, str2);
                        }
                    }, 7);
                    context.getClass();
                    r.b.z(context, strB);
                }
                Lazy lazy2 = g.f24176c;
                final int i6 = 5;
                com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.work.a
                    public final /* synthetic */ DataSyncWorker b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sb;
                        String str;
                        String str2;
                        int i7 = i6;
                        DataSyncWorker dataSyncWorker = this.b;
                        switch (i7) {
                            case 0:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync worker triggered.";
                                break;
                            case 1:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync aborted, sync type missing.";
                                break;
                            case 2:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync aborted, trigger point missing.";
                                break;
                            case 3:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork() : Scheduling background sync if required.";
                                break;
                            case 4:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): ";
                                break;
                            default:
                                sb = new StringBuilder();
                                str = dataSyncWorker.f24051g;
                                str2 = " doWork(): Data sync worker completed.";
                                break;
                        }
                        return l.v(sb, str, str2);
                    }
                }, 7);
                return p.b();
            }
            final int i7 = 2;
            com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.work.a
                public final /* synthetic */ DataSyncWorker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i8 = i7;
                    DataSyncWorker dataSyncWorker = this.b;
                    switch (i8) {
                        case 0:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync worker triggered.";
                            break;
                        case 1:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync aborted, sync type missing.";
                            break;
                        case 2:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync aborted, trigger point missing.";
                            break;
                        case 3:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork() : Scheduling background sync if required.";
                            break;
                        case 4:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): ";
                            break;
                        default:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync worker completed.";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 7);
            return p.b();
        } catch (Throwable th) {
            Lazy lazy3 = g.f24176c;
            final int i8 = 4;
            com.moengage.firebase.a.q(1, th, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.work.a
                public final /* synthetic */ DataSyncWorker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i9 = i8;
                    DataSyncWorker dataSyncWorker = this.b;
                    switch (i9) {
                        case 0:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync worker triggered.";
                            break;
                        case 1:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync aborted, sync type missing.";
                            break;
                        case 2:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync aborted, trigger point missing.";
                            break;
                        case 3:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork() : Scheduling background sync if required.";
                            break;
                        case 4:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): ";
                            break;
                        default:
                            sb = new StringBuilder();
                            str = dataSyncWorker.f24051g;
                            str2 = " doWork(): Data sync worker completed.";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 4);
        }
    }
}
