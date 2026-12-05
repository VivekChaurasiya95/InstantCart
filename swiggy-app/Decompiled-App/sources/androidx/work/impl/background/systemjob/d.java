package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.appcompat.app.w;
import androidx.sqlite.db.framework.h;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.g;
import androidx.work.impl.model.i;
import androidx.work.impl.model.j;
import androidx.work.impl.model.k;
import androidx.work.impl.model.s;
import androidx.work.impl.model.x;
import androidx.work.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f12495f = r.g("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12496a;
    public final JobScheduler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f12497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WorkDatabase f12498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.b f12499e;

    public d(Context context, WorkDatabase workDatabase, androidx.work.b bVar) {
        JobScheduler jobSchedulerB = a.b(context);
        c cVar = new c(context, bVar.f12353d, bVar.o);
        this.f12496a = context;
        this.b = jobSchedulerB;
        this.f12497c = cVar;
        this.f12498d = workDatabase;
        this.f12499e = bVar;
    }

    public static void c(JobScheduler jobScheduler, int i2) {
        try {
            jobScheduler.cancel(i2);
        } catch (Throwable th) {
            r.e().d(f12495f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i2)), th);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listA = a.a(jobScheduler);
        if (listA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listA.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listA) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static k f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.g
    public final void a(String str) {
        ArrayList arrayList;
        Context context = this.f12496a;
        JobScheduler jobScheduler = this.b;
        ArrayList<JobInfo> arrayListE = e(context, jobScheduler);
        if (arrayListE == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListE) {
                k kVarF = f(jobInfo);
                if (kVarF != null && str.equals(kVarF.f12632a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c(jobScheduler, ((Integer) it.next()).intValue());
        }
        j jVarA = this.f12498d.A();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jVarA.f12629a;
        workDatabase_Impl.b();
        i iVar = (i) jVarA.f12631d;
        h hVarG = iVar.g();
        hVarG.n0(1, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    @Override // androidx.work.impl.g
    public final void b(s... sVarArr) {
        int iIntValue;
        androidx.work.b bVar = this.f12499e;
        WorkDatabase workDatabase = this.f12498d;
        w wVar = new w(workDatabase);
        int i2 = 0;
        for (s sVar : sVarArr) {
            workDatabase.c();
            try {
                x xVarD = workDatabase.D();
                String str = sVar.f12654a;
                s sVarJ = xVarD.j(str);
                String str2 = f12495f;
                if (sVarJ == null) {
                    r.e().h(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.v();
                } else if (sVarJ.b != WorkInfo$State.ENQUEUED) {
                    r.e().h(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.v();
                } else {
                    k kVarE = in.swiggy.android.feature.logout.a.E(sVar);
                    androidx.work.impl.model.h hVarA = workDatabase.A().A(kVarE);
                    if (hVarA != null) {
                        iIntValue = hVarA.f12627c;
                    } else {
                        bVar.getClass();
                        int i3 = bVar.f12361l;
                        WorkDatabase workDatabase2 = (WorkDatabase) wVar.f330a;
                        androidx.work.impl.utils.h hVar = new androidx.work.impl.utils.h(wVar, i3, i2);
                        workDatabase2.getClass();
                        Object objU = workDatabase2.u(new androidx.compose.foundation.relocation.b(hVar, 17));
                        objU.getClass();
                        iIntValue = ((Number) objU).intValue();
                    }
                    if (hVarA == null) {
                        workDatabase.A().D(new androidx.work.impl.model.h(kVarE.f12632a, kVarE.b, iIntValue));
                    }
                    g(sVar, iIntValue);
                    workDatabase.v();
                }
                workDatabase.r();
            } catch (Throwable th) {
                workDatabase.r();
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.g
    public final boolean d() {
        return true;
    }

    public final void g(s sVar, int i2) {
        String str;
        JobInfo jobInfoA = this.f12497c.a(sVar, i2);
        r rVarE = r.e();
        StringBuilder sb = new StringBuilder("Scheduling work ID ");
        String str2 = sVar.f12654a;
        sb.append(str2);
        sb.append("Job ID ");
        sb.append(i2);
        String string = sb.toString();
        String str3 = f12495f;
        rVarE.a(str3, string);
        try {
            if (this.b.schedule(jobInfoA) == 0) {
                r.e().h(str3, "Unable to schedule work ID " + str2);
                if (sVar.q && sVar.r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    sVar.q = false;
                    r.e().a(str3, "Scheduling a non-expedited job (work ID " + str2 + ")");
                    g(sVar, i2);
                }
            }
        } catch (IllegalStateException e2) {
            String str4 = a.f12490a;
            Context context = this.f12496a;
            context.getClass();
            WorkDatabase workDatabase = this.f12498d;
            workDatabase.getClass();
            androidx.work.b bVar = this.f12499e;
            bVar.getClass();
            int i3 = Build.VERSION.SDK_INT;
            int i4 = i3 >= 31 ? 150 : 100;
            int size = workDatabase.D().h().size();
            String strB0 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i3 >= 34) {
                JobScheduler jobSchedulerB = a.b(context);
                List listA = a.a(jobSchedulerB);
                if (listA != null) {
                    ArrayList arrayListE = e(context, jobSchedulerB);
                    int size2 = arrayListE != null ? listA.size() - arrayListE.size() : 0;
                    String str5 = null;
                    if (size2 == 0) {
                        str = null;
                    } else {
                        str = size2 + " of which are not owned by WorkManager";
                    }
                    Object systemService = context.getSystemService("jobscheduler");
                    systemService.getClass();
                    ArrayList arrayListE2 = e(context, (JobScheduler) systemService);
                    int size3 = arrayListE2 != null ? arrayListE2.size() : 0;
                    if (size3 != 0) {
                        str5 = size3 + " from WorkManager in the default namespace";
                    }
                    strB0 = CollectionsKt.b0(kotlin.collections.x.v(new String[]{listA.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str5}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListE3 = e(context, a.b(context));
                if (arrayListE3 != null) {
                    strB0 = arrayListE3.size() + " jobs from WorkManager";
                }
            }
            StringBuilder sbN = androidx.compose.ui.unit.a.n(i4, "JobScheduler ", " job limit exceeded.\nIn JobScheduler there are ", strB0, ".\nThere are ");
            sbN.append(size);
            sbN.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
            String strO = defpackage.w.o(sbN, bVar.n, FilenameUtils.EXTENSION_SEPARATOR);
            r.e().c(str3, strO);
            IllegalStateException illegalStateException = new IllegalStateException(strO, e2);
            in.swiggy.android.h hVar = bVar.f12358i;
            if (hVar == null) {
                throw illegalStateException;
            }
            hVar.accept(illegalStateException);
        } catch (Throwable th) {
            r.e().d(str3, "Unable to schedule " + sVar, th);
        }
    }
}
