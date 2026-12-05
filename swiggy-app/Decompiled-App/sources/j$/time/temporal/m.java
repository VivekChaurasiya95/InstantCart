package j$.time.temporal;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87157a;
    public final /* synthetic */ int b;

    public /* synthetic */ m(int i2, int i3) {
        this.f87157a = i3;
        this.b = i2;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        int i2 = this.f87157a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                int iG = temporal.g(ChronoField.DAY_OF_WEEK);
                if (iG == i3) {
                    return temporal;
                }
                int i4 = iG - i3;
                return temporal.b(i4 >= 0 ? 7 - i4 : -i4, a.DAYS);
            default:
                int iG2 = temporal.g(ChronoField.DAY_OF_WEEK);
                if (iG2 == i3) {
                    return temporal;
                }
                int i5 = i3 - iG2;
                return temporal.c(i5 >= 0 ? 7 - i5 : -i5, a.DAYS);
        }
    }
}
