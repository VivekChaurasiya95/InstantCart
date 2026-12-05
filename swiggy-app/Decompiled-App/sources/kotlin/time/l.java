package kotlin.time;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f87583a;

    static {
        Integer num = kotlin.internal.jdk8.a.b;
        int i2 = 14;
        f87583a = (num == null || num.intValue() >= 26) ? new in.swiggy.dls.componentkit.restaurantlist.usecase.a(i2) : new in.swiggy.dls.componentkit.snackbar.helpers.c(i2);
    }

    public static final Object a(Instant instant) {
        long j2 = instant.f87571a;
        int i2 = instant.b;
        InstantSerialized instantSerialized = new InstantSerialized();
        instantSerialized.f87572a = j2;
        instantSerialized.b = i2;
        return instantSerialized;
    }
}
