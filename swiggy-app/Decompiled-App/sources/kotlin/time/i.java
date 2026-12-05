package kotlin.time;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static final double a(double d2, DurationUnit durationUnit, DurationUnit durationUnit2) {
        durationUnit.getClass();
        durationUnit2.getClass();
        long jConvert = durationUnit2.getTimeUnit().convert(1L, durationUnit.getTimeUnit());
        return jConvert > 0 ? d2 * jConvert : d2 / durationUnit.getTimeUnit().convert(1L, durationUnit2.getTimeUnit());
    }
}
