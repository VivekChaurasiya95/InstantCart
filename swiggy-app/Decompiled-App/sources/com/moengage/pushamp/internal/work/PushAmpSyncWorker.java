package com.moengage.pushamp.internal.work;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.moengage.core.internal.j;
import com.moengage.core.internal.logger.g;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moengage/pushamp/internal/work/PushAmpSyncWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "push-amp_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PushAmpSyncWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24653e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushAmpSyncWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f24653e = "PushAmp_6.3.0_PushAmpSyncWorker";
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        final int i2 = 0;
        try {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.pushamp.internal.work.a
                public final /* synthetic */ PushAmpSyncWorker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i3 = i2;
                    PushAmpSyncWorker pushAmpSyncWorker = this.b;
                    switch (i3) {
                        case 0:
                            sb = new StringBuilder();
                            str = pushAmpSyncWorker.f24653e;
                            str2 = " doWork(): PushAmp sync worker triggered";
                            break;
                        case 1:
                            sb = new StringBuilder();
                            str = pushAmpSyncWorker.f24653e;
                            str2 = " doWork(): ";
                            break;
                        default:
                            sb = new StringBuilder();
                            str = pushAmpSyncWorker.f24653e;
                            str2 = " doWork(): PushAmp sync worker completed.";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 7);
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            j.b(applicationContext, null);
            Context applicationContext2 = getApplicationContext();
            applicationContext2.getClass();
            com.moengage.pushamp.internal.a.a(applicationContext2);
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            final int i3 = 1;
            com.moengage.firebase.a.q(1, th, null, new Function0(this) { // from class: com.moengage.pushamp.internal.work.a
                public final /* synthetic */ PushAmpSyncWorker b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i4 = i3;
                    PushAmpSyncWorker pushAmpSyncWorker = this.b;
                    switch (i4) {
                        case 0:
                            sb = new StringBuilder();
                            str = pushAmpSyncWorker.f24653e;
                            str2 = " doWork(): PushAmp sync worker triggered";
                            break;
                        case 1:
                            sb = new StringBuilder();
                            str = pushAmpSyncWorker.f24653e;
                            str2 = " doWork(): ";
                            break;
                        default:
                            sb = new StringBuilder();
                            str = pushAmpSyncWorker.f24653e;
                            str2 = " doWork(): PushAmp sync worker completed.";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 4);
        }
        Lazy lazy3 = g.f24176c;
        final int i4 = 2;
        com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.pushamp.internal.work.a
            public final /* synthetic */ PushAmpSyncWorker b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb;
                String str;
                String str2;
                int i5 = i4;
                PushAmpSyncWorker pushAmpSyncWorker = this.b;
                switch (i5) {
                    case 0:
                        sb = new StringBuilder();
                        str = pushAmpSyncWorker.f24653e;
                        str2 = " doWork(): PushAmp sync worker triggered";
                        break;
                    case 1:
                        sb = new StringBuilder();
                        str = pushAmpSyncWorker.f24653e;
                        str2 = " doWork(): ";
                        break;
                    default:
                        sb = new StringBuilder();
                        str = pushAmpSyncWorker.f24653e;
                        str2 = " doWork(): PushAmp sync worker completed.";
                        break;
                }
                return l.v(sb, str, str2);
            }
        }, 7);
        return p.b();
    }
}
