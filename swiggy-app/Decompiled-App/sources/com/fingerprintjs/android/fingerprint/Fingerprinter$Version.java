package com.fingerprintjs.android.fingerprint;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"com/fingerprintjs/android/fingerprint/Fingerprinter$Version", "", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "", "intValue", "<init>", "(Ljava/lang/String;II)V", "I", "getIntValue$fingerprint_release", "()I", "Companion", "com/fingerprintjs/android/fingerprint/b", "V_1", "V_2", "V_3", "V_4", "V_5", "fingerprint_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum Fingerprinter$Version {
    V_1(1),
    V_2(2),
    V_3(3),
    V_4(4),
    V_5(5);

    private final int intValue;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final b Companion = new b();

    Fingerprinter$Version(int i2) {
        this.intValue = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getIntValue$fingerprint_release, reason: from getter */
    public final int getIntValue() {
        return this.intValue;
    }
}
