package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10484a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f10485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10486d;

    public x0(z zVar, String str, Object[] objArr) {
        this.f10484a = zVar;
        this.b = str;
        this.f10485c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f10486d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        int i4 = 1;
        while (true) {
            int i5 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f10486d = i2 | (cCharAt2 << i3);
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i4 = i5;
            }
        }
    }

    public final ProtoSyntax a() {
        int i2 = this.f10486d;
        if ((i2 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i2 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }
}
