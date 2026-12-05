package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.datetime.internal.format.u f88308a;
    public static final kotlinx.datetime.internal.format.u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final kotlinx.datetime.internal.format.u f88309c;

    static {
        e0 e0Var = new e0();
        f88308a = new kotlinx.datetime.internal.format.u(new kotlinx.datetime.internal.format.q(OffsetFields$totalHoursAbs$1.b), 18, e0Var, 8);
        b = new kotlinx.datetime.internal.format.u(new kotlinx.datetime.internal.format.q(OffsetFields$minutesOfHour$1.b), 59, e0Var, 8);
        f88309c = new kotlinx.datetime.internal.format.u(new kotlinx.datetime.internal.format.q(OffsetFields$secondsOfMinute$1.b), 59, e0Var, 8);
    }
}
