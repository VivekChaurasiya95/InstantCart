package j$.time;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Clock {

    /* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
    public final /* synthetic */ class VivifiedWrapper extends Clock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.time.Clock f86959a;

        public VivifiedWrapper(java.time.Clock clock) {
            this.f86959a = clock;
        }

        public static /* synthetic */ Clock convert(java.time.Clock clock) {
            if (clock == null) {
                return null;
            }
            return new VivifiedWrapper(clock);
        }

        @Override // j$.time.Clock
        public final /* synthetic */ Instant a() {
            return TimeConversions.convert(this.f86959a.instant());
        }

        @Override // j$.time.Clock
        public final /* synthetic */ boolean equals(Object obj) {
            java.time.Clock clock = this.f86959a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f86959a;
            }
            return clock.equals(obj);
        }

        public final /* synthetic */ int hashCode() {
            return this.f86959a.hashCode();
        }

        @Override // j$.time.Clock
        public final /* synthetic */ long millis() {
            return this.f86959a.millis();
        }
    }

    public abstract Instant a();

    public boolean equals(Object obj) {
        return this == obj;
    }

    public long millis() {
        return a().toEpochMilli();
    }
}
