package kotlin.time;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87587a;
    public final CharSequence b;

    public n(CharSequence charSequence, String str) {
        charSequence.getClass();
        this.f87587a = str;
        this.b = charSequence;
    }

    @Override // kotlin.time.p
    public final Instant toInstant() {
        throw new InstantFormatException(this.f87587a + " when parsing an Instant from \"" + m.i(64, this.b) + '\"');
    }
}
