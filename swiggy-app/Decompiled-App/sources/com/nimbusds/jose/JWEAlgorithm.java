package com.nimbusds.jose;

/* JADX INFO: loaded from: classes4.dex */
public final class JWEAlgorithm extends Algorithm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JWEAlgorithm f24959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JWEAlgorithm f24960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JWEAlgorithm f24961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JWEAlgorithm f24962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JWEAlgorithm f24963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JWEAlgorithm f24964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JWEAlgorithm f24965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JWEAlgorithm f24966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JWEAlgorithm f24967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final JWEAlgorithm f24968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final JWEAlgorithm f24969m;
    public static final JWEAlgorithm n;
    public static final JWEAlgorithm o;
    public static final JWEAlgorithm p;
    public static final JWEAlgorithm q;
    public static final JWEAlgorithm r;
    public static final JWEAlgorithm s;
    private static final long serialVersionUID = 1;

    static {
        Requirement requirement = Requirement.REQUIRED;
        f24959c = new JWEAlgorithm("RSA1_5");
        f24960d = new JWEAlgorithm("RSA-OAEP");
        f24961e = new JWEAlgorithm("RSA-OAEP-256");
        f24962f = new JWEAlgorithm("A128KW");
        f24963g = new JWEAlgorithm("A192KW");
        f24964h = new JWEAlgorithm("A256KW");
        f24965i = new JWEAlgorithm("dir");
        f24966j = new JWEAlgorithm("ECDH-ES");
        f24967k = new JWEAlgorithm("ECDH-ES+A128KW");
        f24968l = new JWEAlgorithm("ECDH-ES+A192KW");
        f24969m = new JWEAlgorithm("ECDH-ES+A256KW");
        n = new JWEAlgorithm("A128GCMKW");
        o = new JWEAlgorithm("A192GCMKW");
        p = new JWEAlgorithm("A256GCMKW");
        q = new JWEAlgorithm("PBES2-HS256+A128KW");
        r = new JWEAlgorithm("PBES2-HS384+A192KW");
        s = new JWEAlgorithm("PBES2-HS512+A256KW");
    }
}
