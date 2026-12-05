package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11550a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11561m;
    public int n;

    public final void a(int i2) {
        if ((this.f11552d & i2) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i2) + " but it is " + Integer.toBinaryString(this.f11552d));
    }

    public final int b() {
        return this.f11555g ? this.b - this.f11551c : this.f11553e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State{mTargetPosition=");
        sb.append(this.f11550a);
        sb.append(", mData=null, mItemCount=");
        sb.append(this.f11553e);
        sb.append(", mIsMeasuring=");
        sb.append(this.f11557i);
        sb.append(", mPreviousLayoutItemCount=");
        sb.append(this.b);
        sb.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb.append(this.f11551c);
        sb.append(", mStructureChanged=");
        sb.append(this.f11554f);
        sb.append(", mInPreLayout=");
        sb.append(this.f11555g);
        sb.append(", mRunSimpleAnimations=");
        sb.append(this.f11558j);
        sb.append(", mRunPredictiveAnimations=");
        return androidx.camera.camera2.internal.l.x(sb, this.f11559k, '}');
    }
}
