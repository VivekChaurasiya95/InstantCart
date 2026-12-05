package com.nimbusds.jose;

/* JADX INFO: loaded from: classes4.dex */
public final class EncryptionMethod extends Algorithm {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EncryptionMethod f24942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EncryptionMethod f24943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EncryptionMethod f24944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EncryptionMethod f24945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EncryptionMethod f24946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EncryptionMethod f24947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EncryptionMethod f24948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EncryptionMethod f24949k;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24950c;

    static {
        Requirement requirement = Requirement.REQUIRED;
        f24942d = new EncryptionMethod("A128CBC-HS256", 256);
        f24943e = new EncryptionMethod("A192CBC-HS384", 384);
        f24944f = new EncryptionMethod("A256CBC-HS512", 512);
        f24945g = new EncryptionMethod("A128CBC+HS256", 256);
        f24946h = new EncryptionMethod("A256CBC+HS512", 512);
        f24947i = new EncryptionMethod("A128GCM", 128);
        f24948j = new EncryptionMethod("A192GCM", 192);
        f24949k = new EncryptionMethod("A256GCM", 256);
    }

    public EncryptionMethod(String str, int i2) {
        super(str);
        this.f24950c = i2;
    }
}
