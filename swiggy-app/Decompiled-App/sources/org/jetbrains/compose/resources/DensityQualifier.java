package org.jetbrains.compose.resources;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \n2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lorg/jetbrains/compose/resources/DensityQualifier;", "Lorg/jetbrains/compose/resources/i;", "", "", "dpi", "<init>", "(Ljava/lang/String;II)V", "I", "getDpi", "()I", "Companion", "org/jetbrains/compose/resources/c", "LDPI", "MDPI", "HDPI", "XHDPI", "XXHDPI", "XXXHDPI", "library_release"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DensityQualifier implements i {
    LDPI(120),
    MDPI(160),
    HDPI(240),
    XHDPI(320),
    XXHDPI(480),
    XXXHDPI(640);

    private final int dpi;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final c Companion = new c();

    DensityQualifier(int i2) {
        this.dpi = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getDpi() {
        return this.dpi;
    }
}
