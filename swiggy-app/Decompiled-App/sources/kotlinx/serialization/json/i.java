package kotlinx.serialization.json;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f88623a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f88624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f88625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f88626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f88627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f88628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ClassDiscriminatorMode f88629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f88630i;

    public i(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, boolean z5, ClassDiscriminatorMode classDiscriminatorMode, boolean z6) {
        str.getClass();
        str2.getClass();
        classDiscriminatorMode.getClass();
        this.f88623a = z;
        this.b = z2;
        this.f88624c = z3;
        this.f88625d = z4;
        this.f88626e = str;
        this.f88627f = str2;
        this.f88628g = z5;
        this.f88629h = classDiscriminatorMode;
        this.f88630i = z6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb.append(this.f88623a);
        sb.append(", ignoreUnknownKeys=");
        sb.append(this.b);
        sb.append(", isLenient=false, allowStructuredMapKeys=false, prettyPrint=");
        sb.append(this.f88624c);
        sb.append(", explicitNulls=");
        sb.append(this.f88625d);
        sb.append(", prettyPrintIndent='");
        sb.append(this.f88626e);
        sb.append("', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='");
        sb.append(this.f88627f);
        sb.append("', allowSpecialFloatingPointValues=false, useAlternativeNames=");
        sb.append(this.f88628g);
        sb.append(", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=");
        sb.append(this.f88629h);
        sb.append(", exceptionsWithDebugInfo=");
        return androidx.camera.camera2.internal.l.x(sb, this.f88630i, ')');
    }
}
