package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final class t extends f0 {
    @Override // androidx.work.f0
    public final g0 c() {
        if (!this.f12387a || !this.f12388c.f12662j.f12380d) {
            return new u(this.b, this.f12388c, this.f12389d);
        }
        com.google.gson.internal.c.t("Cannot set backoff criteria on an idle mode job");
        return null;
    }

    @Override // androidx.work.f0
    public final f0 d() {
        return this;
    }
}
