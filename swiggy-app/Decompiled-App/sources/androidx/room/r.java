package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11838a = 0;
    public final Object b;

    public r(androidx.work.s sVar) {
        sVar.getClass();
        this.b = sVar;
    }

    public final void a(androidx.sqlite.db.framework.b bVar) {
        int i2 = this.f11838a;
        Object obj = this.b;
        bVar.getClass();
        switch (i2) {
            case 0:
                ((androidx.compose.foundation.w) obj).invoke(bVar);
                return;
            default:
                bVar.a();
                try {
                    StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                    ((androidx.work.s) obj).getClass();
                    sb.append(System.currentTimeMillis() - 86400000);
                    sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    bVar.q(sb.toString());
                    bVar.v();
                    return;
                } finally {
                    bVar.k();
                }
        }
    }

    public r(androidx.compose.foundation.w wVar) {
        this.b = wVar;
    }
}
