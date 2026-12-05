package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21550a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f21551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f21552d;

    public /* synthetic */ p(b bVar, String str, long j2, int i2) {
        this.f21550a = i2;
        this.b = str;
        this.f21551c = j2;
        this.f21552d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21550a;
        long j2 = this.f21551c;
        String str = this.b;
        b bVar = this.f21552d;
        switch (i2) {
            case 0:
                bVar.v();
                androidx.collection.g gVar = bVar.f21345c;
                com.google.android.gms.common.internal.c0.f(str);
                androidx.collection.g gVar2 = bVar.f21346d;
                Integer num = (Integer) gVar2.get(str);
                if (num == null) {
                    bVar.zzj().f21443g.c("Call to endAdUnitExposure for unknown ad unit id", str);
                } else {
                    r2 r2VarC = bVar.x().C(false);
                    int iIntValue = num.intValue() - 1;
                    if (iIntValue != 0) {
                        gVar2.put(str, Integer.valueOf(iIntValue));
                    } else {
                        gVar2.remove(str);
                        Long l2 = (Long) gVar.get(str);
                        if (l2 == null) {
                            bVar.zzj().f21443g.b("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j2 - l2.longValue();
                            gVar.remove(str);
                            bVar.C(str, jLongValue, r2VarC);
                        }
                        if (gVar2.isEmpty()) {
                            long j3 = bVar.f21347e;
                            if (j3 != 0) {
                                bVar.A(j2 - j3, r2VarC);
                                bVar.f21347e = 0L;
                            } else {
                                bVar.zzj().f21443g.b("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
            default:
                bVar.v();
                com.google.android.gms.common.internal.c0.f(str);
                androidx.collection.g gVar3 = bVar.f21346d;
                if (gVar3.isEmpty()) {
                    bVar.f21347e = j2;
                }
                Integer num2 = (Integer) gVar3.get(str);
                if (num2 != null) {
                    gVar3.put(str, Integer.valueOf(num2.intValue() + 1));
                } else if (gVar3.f2218c < 100) {
                    gVar3.put(str, 1);
                    bVar.f21345c.put(str, Long.valueOf(j2));
                } else {
                    bVar.zzj().f21446j.b("Too many ads visible");
                }
                break;
        }
    }
}
